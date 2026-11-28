.class public final LN5/V;
.super Landroidx/room/x;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroidx/work/impl/WorkDatabase_Impl;


# direct methods
.method public constructor <init>(Landroidx/work/impl/WorkDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, LN5/V;->a:Landroidx/work/impl/WorkDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "149fd8ad55885d3fe3549a37a0163243"

    .line 4
    .line 5
    const/16 v0, 0x18

    .line 6
    .line 7
    const-string v1, "08b926448d86528e697981ddd30459f7"

    .line 8
    .line 9
    invoke-direct {p0, v0, v1, p1}, Landroidx/room/x;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final createAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x\'\', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))"

    .line 22
    .line 23
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)"

    .line 27
    .line 28
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)"

    .line 32
    .line 33
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"

    .line 37
    .line 38
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 39
    .line 40
    .line 41
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)"

    .line 42
    .line 43
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 44
    .line 45
    .line 46
    const-string p0, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"

    .line 47
    .line 48
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"

    .line 52
    .line 53
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 54
    .line 55
    .line 56
    const-string p0, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)"

    .line 57
    .line 58
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 59
    .line 60
    .line 61
    const-string p0, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"

    .line 62
    .line 63
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 64
    .line 65
    .line 66
    const-string p0, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))"

    .line 67
    .line 68
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 69
    .line 70
    .line 71
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 72
    .line 73
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 74
    .line 75
    .line 76
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'08b926448d86528e697981ddd30459f7\')"

    .line 77
    .line 78
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final dropAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `Dependency`"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "DROP TABLE IF EXISTS `WorkSpec`"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "DROP TABLE IF EXISTS `WorkTag`"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "DROP TABLE IF EXISTS `SystemIdInfo`"

    .line 22
    .line 23
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "DROP TABLE IF EXISTS `WorkName`"

    .line 27
    .line 28
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "DROP TABLE IF EXISTS `WorkProgress`"

    .line 32
    .line 33
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 34
    .line 35
    .line 36
    const-string p0, "DROP TABLE IF EXISTS `Preference`"

    .line 37
    .line 38
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final onCreate(Lo5/a;)V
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

.method public final onOpen(Lo5/a;)V
    .locals 1

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "PRAGMA foreign_keys = ON"

    .line 7
    .line 8
    invoke-static {v0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LN5/V;->a:Landroidx/work/impl/WorkDatabase_Impl;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/room/w;->internalInitInvalidationTracker(Lo5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onPostMigrate(Lo5/a;)V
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

.method public final onPreMigrate(Lo5/a;)V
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

.method public final onValidateSchema(Lo5/a;)Landroidx/room/x$a;
    .locals 23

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
    const-string v4, "work_spec_id"

    .line 18
    .line 19
    const-string v5, "TEXT"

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
    const-string v3, "work_spec_id"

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
    const/4 v5, 0x2

    .line 35
    const-string v6, "prerequisite_id"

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
    const-string v2, "prerequisite_id"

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
    new-instance v5, Lj5/j$c;

    .line 55
    .line 56
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    const-string v11, "id"

    .line 61
    .line 62
    invoke-static {v11}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    const-string v7, "CASCADE"

    .line 67
    .line 68
    const-string v8, "CASCADE"

    .line 69
    .line 70
    const-string v6, "WorkSpec"

    .line 71
    .line 72
    invoke-direct/range {v5 .. v10}, Lj5/j$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v4, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    new-instance v12, Lj5/j$c;

    .line 79
    .line 80
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v16

    .line 84
    invoke-static {v11}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v17

    .line 88
    const-string v14, "CASCADE"

    .line 89
    .line 90
    const-string v15, "CASCADE"

    .line 91
    .line 92
    const-string v13, "WorkSpec"

    .line 93
    .line 94
    invoke-direct/range {v12 .. v17}, Lj5/j$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v4, v12}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 101
    .line 102
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 103
    .line 104
    .line 105
    new-instance v6, Lj5/j$d;

    .line 106
    .line 107
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    const-string v8, "ASC"

    .line 112
    .line 113
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    const-string v10, "index_Dependency_work_spec_id"

    .line 118
    .line 119
    const/4 v12, 0x0

    .line 120
    invoke-direct {v6, v10, v12, v7, v9}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    new-instance v6, Lj5/j$d;

    .line 127
    .line 128
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    const-string v9, "index_Dependency_prerequisite_id"

    .line 137
    .line 138
    invoke-direct {v6, v9, v12, v2, v7}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    new-instance v2, Lj5/j;

    .line 145
    .line 146
    const-string v6, "Dependency"

    .line 147
    .line 148
    invoke-direct {v2, v6, v1, v4, v5}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v6, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v2, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    const-string v5, "\n Found:\n"

    .line 160
    .line 161
    if-nez v4, :cond_0

    .line 162
    .line 163
    new-instance v0, Landroidx/room/x$a;

    .line 164
    .line 165
    new-instance v3, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    const-string v4, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n"

    .line 168
    .line 169
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-direct {v0, v12, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 186
    .line 187
    .line 188
    return-object v0

    .line 189
    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 190
    .line 191
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 192
    .line 193
    .line 194
    new-instance v13, Lj5/j$a;

    .line 195
    .line 196
    const-string v15, "id"

    .line 197
    .line 198
    const-string v16, "TEXT"

    .line 199
    .line 200
    const/16 v17, 0x0

    .line 201
    .line 202
    const/16 v19, 0x1

    .line 203
    .line 204
    const/16 v18, 0x1

    .line 205
    .line 206
    const/4 v14, 0x1

    .line 207
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 208
    .line 209
    .line 210
    invoke-interface {v1, v11, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    new-instance v14, Lj5/j$a;

    .line 214
    .line 215
    const-string v16, "state"

    .line 216
    .line 217
    const-string v17, "INTEGER"

    .line 218
    .line 219
    const/16 v18, 0x0

    .line 220
    .line 221
    const/16 v20, 0x1

    .line 222
    .line 223
    const/4 v15, 0x0

    .line 224
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 225
    .line 226
    .line 227
    const-string v2, "state"

    .line 228
    .line 229
    invoke-interface {v1, v2, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    new-instance v15, Lj5/j$a;

    .line 233
    .line 234
    const-string v17, "worker_class_name"

    .line 235
    .line 236
    const-string v18, "TEXT"

    .line 237
    .line 238
    const/16 v19, 0x0

    .line 239
    .line 240
    const/16 v21, 0x1

    .line 241
    .line 242
    const/16 v16, 0x0

    .line 243
    .line 244
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 245
    .line 246
    .line 247
    const-string v2, "worker_class_name"

    .line 248
    .line 249
    invoke-interface {v1, v2, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    new-instance v16, Lj5/j$a;

    .line 253
    .line 254
    const-string v18, "input_merger_class_name"

    .line 255
    .line 256
    const-string v19, "TEXT"

    .line 257
    .line 258
    const/16 v20, 0x0

    .line 259
    .line 260
    const/16 v22, 0x1

    .line 261
    .line 262
    const/16 v17, 0x0

    .line 263
    .line 264
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 265
    .line 266
    .line 267
    move-object/from16 v2, v16

    .line 268
    .line 269
    const-string v4, "input_merger_class_name"

    .line 270
    .line 271
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    new-instance v13, Lj5/j$a;

    .line 275
    .line 276
    const-string v15, "input"

    .line 277
    .line 278
    const-string v16, "BLOB"

    .line 279
    .line 280
    const/16 v17, 0x0

    .line 281
    .line 282
    const/16 v19, 0x1

    .line 283
    .line 284
    const/16 v18, 0x1

    .line 285
    .line 286
    const/4 v14, 0x0

    .line 287
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 288
    .line 289
    .line 290
    const-string v2, "input"

    .line 291
    .line 292
    invoke-interface {v1, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    new-instance v14, Lj5/j$a;

    .line 296
    .line 297
    const-string v16, "output"

    .line 298
    .line 299
    const-string v17, "BLOB"

    .line 300
    .line 301
    const/16 v18, 0x0

    .line 302
    .line 303
    const/16 v20, 0x1

    .line 304
    .line 305
    const/4 v15, 0x0

    .line 306
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 307
    .line 308
    .line 309
    const-string v2, "output"

    .line 310
    .line 311
    invoke-interface {v1, v2, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    new-instance v15, Lj5/j$a;

    .line 315
    .line 316
    const-string v17, "initial_delay"

    .line 317
    .line 318
    const-string v18, "INTEGER"

    .line 319
    .line 320
    const/16 v19, 0x0

    .line 321
    .line 322
    const/16 v16, 0x0

    .line 323
    .line 324
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 325
    .line 326
    .line 327
    const-string v2, "initial_delay"

    .line 328
    .line 329
    invoke-interface {v1, v2, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    new-instance v16, Lj5/j$a;

    .line 333
    .line 334
    const-string v18, "interval_duration"

    .line 335
    .line 336
    const-string v19, "INTEGER"

    .line 337
    .line 338
    const/16 v20, 0x0

    .line 339
    .line 340
    const/16 v17, 0x0

    .line 341
    .line 342
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 343
    .line 344
    .line 345
    move-object/from16 v2, v16

    .line 346
    .line 347
    const-string v4, "interval_duration"

    .line 348
    .line 349
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    new-instance v13, Lj5/j$a;

    .line 353
    .line 354
    const-string v15, "flex_duration"

    .line 355
    .line 356
    const-string v16, "INTEGER"

    .line 357
    .line 358
    const/16 v17, 0x0

    .line 359
    .line 360
    const/16 v19, 0x1

    .line 361
    .line 362
    const/16 v18, 0x1

    .line 363
    .line 364
    const/4 v14, 0x0

    .line 365
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 366
    .line 367
    .line 368
    const-string v2, "flex_duration"

    .line 369
    .line 370
    invoke-interface {v1, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    new-instance v14, Lj5/j$a;

    .line 374
    .line 375
    const-string v16, "run_attempt_count"

    .line 376
    .line 377
    const-string v17, "INTEGER"

    .line 378
    .line 379
    const/16 v18, 0x0

    .line 380
    .line 381
    const/16 v20, 0x1

    .line 382
    .line 383
    const/4 v15, 0x0

    .line 384
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 385
    .line 386
    .line 387
    const-string v2, "run_attempt_count"

    .line 388
    .line 389
    invoke-interface {v1, v2, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    new-instance v15, Lj5/j$a;

    .line 393
    .line 394
    const-string v17, "backoff_policy"

    .line 395
    .line 396
    const-string v18, "INTEGER"

    .line 397
    .line 398
    const/16 v19, 0x0

    .line 399
    .line 400
    const/16 v16, 0x0

    .line 401
    .line 402
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 403
    .line 404
    .line 405
    const-string v2, "backoff_policy"

    .line 406
    .line 407
    invoke-interface {v1, v2, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    new-instance v16, Lj5/j$a;

    .line 411
    .line 412
    const-string v18, "backoff_delay_duration"

    .line 413
    .line 414
    const-string v19, "INTEGER"

    .line 415
    .line 416
    const/16 v20, 0x0

    .line 417
    .line 418
    const/16 v17, 0x0

    .line 419
    .line 420
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 421
    .line 422
    .line 423
    move-object/from16 v2, v16

    .line 424
    .line 425
    const-string v4, "backoff_delay_duration"

    .line 426
    .line 427
    invoke-interface {v1, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    new-instance v13, Lj5/j$a;

    .line 431
    .line 432
    const-string v15, "last_enqueue_time"

    .line 433
    .line 434
    const-string v16, "INTEGER"

    .line 435
    .line 436
    const/16 v19, 0x1

    .line 437
    .line 438
    const/16 v18, 0x1

    .line 439
    .line 440
    const/4 v14, 0x0

    .line 441
    const-string v17, "-1"

    .line 442
    .line 443
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 444
    .line 445
    .line 446
    const-string v2, "last_enqueue_time"

    .line 447
    .line 448
    invoke-interface {v1, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    new-instance v14, Lj5/j$a;

    .line 452
    .line 453
    const-string v16, "minimum_retention_duration"

    .line 454
    .line 455
    const-string v17, "INTEGER"

    .line 456
    .line 457
    const/16 v18, 0x0

    .line 458
    .line 459
    const/16 v20, 0x1

    .line 460
    .line 461
    const/4 v15, 0x0

    .line 462
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 463
    .line 464
    .line 465
    const-string v4, "minimum_retention_duration"

    .line 466
    .line 467
    invoke-interface {v1, v4, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    new-instance v15, Lj5/j$a;

    .line 471
    .line 472
    const-string v17, "schedule_requested_at"

    .line 473
    .line 474
    const-string v18, "INTEGER"

    .line 475
    .line 476
    const/16 v19, 0x0

    .line 477
    .line 478
    const/16 v16, 0x0

    .line 479
    .line 480
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 481
    .line 482
    .line 483
    const-string v4, "schedule_requested_at"

    .line 484
    .line 485
    invoke-interface {v1, v4, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    new-instance v16, Lj5/j$a;

    .line 489
    .line 490
    const-string v18, "run_in_foreground"

    .line 491
    .line 492
    const-string v19, "INTEGER"

    .line 493
    .line 494
    const/16 v20, 0x0

    .line 495
    .line 496
    const/16 v17, 0x0

    .line 497
    .line 498
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 499
    .line 500
    .line 501
    move-object/from16 v6, v16

    .line 502
    .line 503
    const-string v7, "run_in_foreground"

    .line 504
    .line 505
    invoke-interface {v1, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    new-instance v13, Lj5/j$a;

    .line 509
    .line 510
    const-string v15, "out_of_quota_policy"

    .line 511
    .line 512
    const-string v16, "INTEGER"

    .line 513
    .line 514
    const/16 v17, 0x0

    .line 515
    .line 516
    const/16 v19, 0x1

    .line 517
    .line 518
    const/16 v18, 0x1

    .line 519
    .line 520
    const/4 v14, 0x0

    .line 521
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 522
    .line 523
    .line 524
    const-string v6, "out_of_quota_policy"

    .line 525
    .line 526
    invoke-interface {v1, v6, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    new-instance v14, Lj5/j$a;

    .line 530
    .line 531
    const-string v16, "period_count"

    .line 532
    .line 533
    const-string v17, "INTEGER"

    .line 534
    .line 535
    const/16 v20, 0x1

    .line 536
    .line 537
    const/4 v15, 0x0

    .line 538
    const-string v18, "0"

    .line 539
    .line 540
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 541
    .line 542
    .line 543
    const-string v6, "period_count"

    .line 544
    .line 545
    invoke-interface {v1, v6, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    new-instance v15, Lj5/j$a;

    .line 549
    .line 550
    const-string v17, "generation"

    .line 551
    .line 552
    const-string v18, "INTEGER"

    .line 553
    .line 554
    const/16 v16, 0x0

    .line 555
    .line 556
    const-string v19, "0"

    .line 557
    .line 558
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 559
    .line 560
    .line 561
    const-string v6, "generation"

    .line 562
    .line 563
    invoke-interface {v1, v6, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    new-instance v16, Lj5/j$a;

    .line 567
    .line 568
    const-string v18, "next_schedule_time_override"

    .line 569
    .line 570
    const-string v19, "INTEGER"

    .line 571
    .line 572
    const/16 v17, 0x0

    .line 573
    .line 574
    const-string v20, "9223372036854775807"

    .line 575
    .line 576
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 577
    .line 578
    .line 579
    move-object/from16 v7, v16

    .line 580
    .line 581
    const-string v9, "next_schedule_time_override"

    .line 582
    .line 583
    invoke-interface {v1, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    new-instance v13, Lj5/j$a;

    .line 587
    .line 588
    const-string v15, "next_schedule_time_override_generation"

    .line 589
    .line 590
    const-string v16, "INTEGER"

    .line 591
    .line 592
    const/16 v19, 0x1

    .line 593
    .line 594
    const/16 v18, 0x1

    .line 595
    .line 596
    const/4 v14, 0x0

    .line 597
    const-string v17, "0"

    .line 598
    .line 599
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 600
    .line 601
    .line 602
    const-string v7, "next_schedule_time_override_generation"

    .line 603
    .line 604
    invoke-interface {v1, v7, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    new-instance v14, Lj5/j$a;

    .line 608
    .line 609
    const-string v16, "stop_reason"

    .line 610
    .line 611
    const-string v17, "INTEGER"

    .line 612
    .line 613
    const/16 v20, 0x1

    .line 614
    .line 615
    const/4 v15, 0x0

    .line 616
    const-string v18, "-256"

    .line 617
    .line 618
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 619
    .line 620
    .line 621
    const-string v7, "stop_reason"

    .line 622
    .line 623
    invoke-interface {v1, v7, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    new-instance v15, Lj5/j$a;

    .line 627
    .line 628
    const-string v17, "trace_tag"

    .line 629
    .line 630
    const-string v18, "TEXT"

    .line 631
    .line 632
    const/16 v19, 0x0

    .line 633
    .line 634
    const/16 v20, 0x0

    .line 635
    .line 636
    const/16 v16, 0x0

    .line 637
    .line 638
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 639
    .line 640
    .line 641
    const-string v7, "trace_tag"

    .line 642
    .line 643
    invoke-interface {v1, v7, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    new-instance v16, Lj5/j$a;

    .line 647
    .line 648
    const-string v18, "backoff_on_system_interruptions"

    .line 649
    .line 650
    const-string v19, "INTEGER"

    .line 651
    .line 652
    const/16 v20, 0x0

    .line 653
    .line 654
    const/16 v21, 0x0

    .line 655
    .line 656
    const/16 v17, 0x0

    .line 657
    .line 658
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 659
    .line 660
    .line 661
    move-object/from16 v7, v16

    .line 662
    .line 663
    const-string v9, "backoff_on_system_interruptions"

    .line 664
    .line 665
    invoke-interface {v1, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    new-instance v13, Lj5/j$a;

    .line 669
    .line 670
    const-string v15, "required_network_type"

    .line 671
    .line 672
    const-string v16, "INTEGER"

    .line 673
    .line 674
    const/16 v17, 0x0

    .line 675
    .line 676
    const/16 v19, 0x1

    .line 677
    .line 678
    const/16 v18, 0x1

    .line 679
    .line 680
    const/4 v14, 0x0

    .line 681
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 682
    .line 683
    .line 684
    const-string v7, "required_network_type"

    .line 685
    .line 686
    invoke-interface {v1, v7, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 687
    .line 688
    .line 689
    new-instance v14, Lj5/j$a;

    .line 690
    .line 691
    const-string v16, "required_network_request"

    .line 692
    .line 693
    const-string v17, "BLOB"

    .line 694
    .line 695
    const/16 v20, 0x1

    .line 696
    .line 697
    const/4 v15, 0x0

    .line 698
    const-string v18, "x\'\'"

    .line 699
    .line 700
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 701
    .line 702
    .line 703
    const-string v7, "required_network_request"

    .line 704
    .line 705
    invoke-interface {v1, v7, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 706
    .line 707
    .line 708
    new-instance v15, Lj5/j$a;

    .line 709
    .line 710
    const-string v17, "requires_charging"

    .line 711
    .line 712
    const-string v18, "INTEGER"

    .line 713
    .line 714
    const/16 v19, 0x0

    .line 715
    .line 716
    const/16 v21, 0x1

    .line 717
    .line 718
    const/16 v16, 0x0

    .line 719
    .line 720
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 721
    .line 722
    .line 723
    const-string v7, "requires_charging"

    .line 724
    .line 725
    invoke-interface {v1, v7, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 726
    .line 727
    .line 728
    new-instance v16, Lj5/j$a;

    .line 729
    .line 730
    const-string v18, "requires_device_idle"

    .line 731
    .line 732
    const-string v19, "INTEGER"

    .line 733
    .line 734
    const/16 v20, 0x0

    .line 735
    .line 736
    const/16 v17, 0x0

    .line 737
    .line 738
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 739
    .line 740
    .line 741
    move-object/from16 v7, v16

    .line 742
    .line 743
    const-string v9, "requires_device_idle"

    .line 744
    .line 745
    invoke-interface {v1, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    new-instance v13, Lj5/j$a;

    .line 749
    .line 750
    const-string v15, "requires_battery_not_low"

    .line 751
    .line 752
    const-string v16, "INTEGER"

    .line 753
    .line 754
    const/16 v17, 0x0

    .line 755
    .line 756
    const/16 v19, 0x1

    .line 757
    .line 758
    const/16 v18, 0x1

    .line 759
    .line 760
    const/4 v14, 0x0

    .line 761
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 762
    .line 763
    .line 764
    const-string v7, "requires_battery_not_low"

    .line 765
    .line 766
    invoke-interface {v1, v7, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    new-instance v14, Lj5/j$a;

    .line 770
    .line 771
    const-string v16, "requires_storage_not_low"

    .line 772
    .line 773
    const-string v17, "INTEGER"

    .line 774
    .line 775
    const/16 v18, 0x0

    .line 776
    .line 777
    const/16 v20, 0x1

    .line 778
    .line 779
    const/4 v15, 0x0

    .line 780
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 781
    .line 782
    .line 783
    const-string v7, "requires_storage_not_low"

    .line 784
    .line 785
    invoke-interface {v1, v7, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    new-instance v15, Lj5/j$a;

    .line 789
    .line 790
    const-string v17, "trigger_content_update_delay"

    .line 791
    .line 792
    const-string v18, "INTEGER"

    .line 793
    .line 794
    const/16 v19, 0x0

    .line 795
    .line 796
    const/16 v16, 0x0

    .line 797
    .line 798
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 799
    .line 800
    .line 801
    const-string v7, "trigger_content_update_delay"

    .line 802
    .line 803
    invoke-interface {v1, v7, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 804
    .line 805
    .line 806
    new-instance v16, Lj5/j$a;

    .line 807
    .line 808
    const-string v18, "trigger_max_content_delay"

    .line 809
    .line 810
    const-string v19, "INTEGER"

    .line 811
    .line 812
    const/16 v20, 0x0

    .line 813
    .line 814
    const/16 v17, 0x0

    .line 815
    .line 816
    invoke-direct/range {v16 .. v22}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 817
    .line 818
    .line 819
    move-object/from16 v7, v16

    .line 820
    .line 821
    const-string v9, "trigger_max_content_delay"

    .line 822
    .line 823
    invoke-interface {v1, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    new-instance v13, Lj5/j$a;

    .line 827
    .line 828
    const-string v15, "content_uri_triggers"

    .line 829
    .line 830
    const-string v16, "BLOB"

    .line 831
    .line 832
    const/16 v17, 0x0

    .line 833
    .line 834
    const/16 v19, 0x1

    .line 835
    .line 836
    const/16 v18, 0x1

    .line 837
    .line 838
    const/4 v14, 0x0

    .line 839
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 840
    .line 841
    .line 842
    const-string v7, "content_uri_triggers"

    .line 843
    .line 844
    invoke-interface {v1, v7, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    new-instance v7, Ljava/util/LinkedHashSet;

    .line 848
    .line 849
    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    .line 850
    .line 851
    .line 852
    new-instance v9, Ljava/util/LinkedHashSet;

    .line 853
    .line 854
    invoke-direct {v9}, Ljava/util/LinkedHashSet;-><init>()V

    .line 855
    .line 856
    .line 857
    new-instance v10, Lj5/j$d;

    .line 858
    .line 859
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 860
    .line 861
    .line 862
    move-result-object v4

    .line 863
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 864
    .line 865
    .line 866
    move-result-object v13

    .line 867
    const-string v14, "index_WorkSpec_schedule_requested_at"

    .line 868
    .line 869
    invoke-direct {v10, v14, v12, v4, v13}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 870
    .line 871
    .line 872
    invoke-interface {v9, v10}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 873
    .line 874
    .line 875
    new-instance v4, Lj5/j$d;

    .line 876
    .line 877
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 878
    .line 879
    .line 880
    move-result-object v2

    .line 881
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 882
    .line 883
    .line 884
    move-result-object v10

    .line 885
    const-string v13, "index_WorkSpec_last_enqueue_time"

    .line 886
    .line 887
    invoke-direct {v4, v13, v12, v2, v10}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 888
    .line 889
    .line 890
    invoke-interface {v9, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 891
    .line 892
    .line 893
    new-instance v2, Lj5/j;

    .line 894
    .line 895
    const-string v4, "WorkSpec"

    .line 896
    .line 897
    invoke-direct {v2, v4, v1, v7, v9}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 898
    .line 899
    .line 900
    invoke-static {v4, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 901
    .line 902
    .line 903
    move-result-object v1

    .line 904
    invoke-virtual {v2, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 905
    .line 906
    .line 907
    move-result v4

    .line 908
    if-nez v4, :cond_1

    .line 909
    .line 910
    new-instance v0, Landroidx/room/x$a;

    .line 911
    .line 912
    new-instance v3, Ljava/lang/StringBuilder;

    .line 913
    .line 914
    const-string v4, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n"

    .line 915
    .line 916
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 917
    .line 918
    .line 919
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 920
    .line 921
    .line 922
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 923
    .line 924
    .line 925
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 926
    .line 927
    .line 928
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 929
    .line 930
    .line 931
    move-result-object v1

    .line 932
    invoke-direct {v0, v12, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 933
    .line 934
    .line 935
    return-object v0

    .line 936
    :cond_1
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 937
    .line 938
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 939
    .line 940
    .line 941
    new-instance v13, Lj5/j$a;

    .line 942
    .line 943
    const/16 v18, 0x1

    .line 944
    .line 945
    const/4 v14, 0x1

    .line 946
    const-string v15, "tag"

    .line 947
    .line 948
    const-string v16, "TEXT"

    .line 949
    .line 950
    const/16 v17, 0x0

    .line 951
    .line 952
    const/16 v19, 0x1

    .line 953
    .line 954
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 955
    .line 956
    .line 957
    const-string v2, "tag"

    .line 958
    .line 959
    invoke-interface {v1, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    new-instance v14, Lj5/j$a;

    .line 963
    .line 964
    const/4 v15, 0x2

    .line 965
    const-string v16, "work_spec_id"

    .line 966
    .line 967
    const-string v17, "TEXT"

    .line 968
    .line 969
    const/16 v18, 0x0

    .line 970
    .line 971
    const/16 v20, 0x1

    .line 972
    .line 973
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 974
    .line 975
    .line 976
    invoke-interface {v1, v3, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 977
    .line 978
    .line 979
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 980
    .line 981
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 982
    .line 983
    .line 984
    new-instance v13, Lj5/j$c;

    .line 985
    .line 986
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 987
    .line 988
    .line 989
    move-result-object v17

    .line 990
    invoke-static {v11}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 991
    .line 992
    .line 993
    move-result-object v18

    .line 994
    const-string v15, "CASCADE"

    .line 995
    .line 996
    const-string v16, "CASCADE"

    .line 997
    .line 998
    const-string v14, "WorkSpec"

    .line 999
    .line 1000
    invoke-direct/range {v13 .. v18}, Lj5/j$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 1001
    .line 1002
    .line 1003
    invoke-interface {v2, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1004
    .line 1005
    .line 1006
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 1007
    .line 1008
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1009
    .line 1010
    .line 1011
    new-instance v7, Lj5/j$d;

    .line 1012
    .line 1013
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v9

    .line 1017
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v10

    .line 1021
    const-string v13, "index_WorkTag_work_spec_id"

    .line 1022
    .line 1023
    invoke-direct {v7, v13, v12, v9, v10}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 1024
    .line 1025
    .line 1026
    invoke-interface {v4, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1027
    .line 1028
    .line 1029
    new-instance v7, Lj5/j;

    .line 1030
    .line 1031
    const-string v9, "WorkTag"

    .line 1032
    .line 1033
    invoke-direct {v7, v9, v1, v2, v4}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 1034
    .line 1035
    .line 1036
    invoke-static {v9, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v1

    .line 1040
    invoke-virtual {v7, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 1041
    .line 1042
    .line 1043
    move-result v2

    .line 1044
    if-nez v2, :cond_2

    .line 1045
    .line 1046
    new-instance v0, Landroidx/room/x$a;

    .line 1047
    .line 1048
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1049
    .line 1050
    const-string v3, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n"

    .line 1051
    .line 1052
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1053
    .line 1054
    .line 1055
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1056
    .line 1057
    .line 1058
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1062
    .line 1063
    .line 1064
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v1

    .line 1068
    invoke-direct {v0, v12, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 1069
    .line 1070
    .line 1071
    return-object v0

    .line 1072
    :cond_2
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 1073
    .line 1074
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 1075
    .line 1076
    .line 1077
    new-instance v13, Lj5/j$a;

    .line 1078
    .line 1079
    const/16 v18, 0x1

    .line 1080
    .line 1081
    const/4 v14, 0x1

    .line 1082
    const-string v15, "work_spec_id"

    .line 1083
    .line 1084
    const-string v16, "TEXT"

    .line 1085
    .line 1086
    const/16 v17, 0x0

    .line 1087
    .line 1088
    const/16 v19, 0x1

    .line 1089
    .line 1090
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1091
    .line 1092
    .line 1093
    invoke-interface {v1, v3, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1094
    .line 1095
    .line 1096
    new-instance v14, Lj5/j$a;

    .line 1097
    .line 1098
    const/4 v15, 0x2

    .line 1099
    const-string v16, "generation"

    .line 1100
    .line 1101
    const-string v17, "INTEGER"

    .line 1102
    .line 1103
    const-string v18, "0"

    .line 1104
    .line 1105
    const/16 v20, 0x1

    .line 1106
    .line 1107
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1108
    .line 1109
    .line 1110
    invoke-interface {v1, v6, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1111
    .line 1112
    .line 1113
    new-instance v15, Lj5/j$a;

    .line 1114
    .line 1115
    const/16 v16, 0x0

    .line 1116
    .line 1117
    const-string v17, "system_id"

    .line 1118
    .line 1119
    const-string v18, "INTEGER"

    .line 1120
    .line 1121
    const/16 v19, 0x0

    .line 1122
    .line 1123
    const/16 v21, 0x1

    .line 1124
    .line 1125
    invoke-direct/range {v15 .. v21}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1126
    .line 1127
    .line 1128
    const-string v2, "system_id"

    .line 1129
    .line 1130
    invoke-interface {v1, v2, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1131
    .line 1132
    .line 1133
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 1134
    .line 1135
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1136
    .line 1137
    .line 1138
    new-instance v13, Lj5/j$c;

    .line 1139
    .line 1140
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v17

    .line 1144
    invoke-static {v11}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v18

    .line 1148
    const-string v15, "CASCADE"

    .line 1149
    .line 1150
    const-string v16, "CASCADE"

    .line 1151
    .line 1152
    const-string v14, "WorkSpec"

    .line 1153
    .line 1154
    invoke-direct/range {v13 .. v18}, Lj5/j$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 1155
    .line 1156
    .line 1157
    invoke-interface {v2, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1158
    .line 1159
    .line 1160
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 1161
    .line 1162
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1163
    .line 1164
    .line 1165
    new-instance v6, Lj5/j;

    .line 1166
    .line 1167
    const-string v7, "SystemIdInfo"

    .line 1168
    .line 1169
    invoke-direct {v6, v7, v1, v2, v4}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 1170
    .line 1171
    .line 1172
    invoke-static {v7, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v1

    .line 1176
    invoke-virtual {v6, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 1177
    .line 1178
    .line 1179
    move-result v2

    .line 1180
    if-nez v2, :cond_3

    .line 1181
    .line 1182
    new-instance v0, Landroidx/room/x$a;

    .line 1183
    .line 1184
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1185
    .line 1186
    const-string v3, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n"

    .line 1187
    .line 1188
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1189
    .line 1190
    .line 1191
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1192
    .line 1193
    .line 1194
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1195
    .line 1196
    .line 1197
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1198
    .line 1199
    .line 1200
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v1

    .line 1204
    invoke-direct {v0, v12, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 1205
    .line 1206
    .line 1207
    return-object v0

    .line 1208
    :cond_3
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 1209
    .line 1210
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 1211
    .line 1212
    .line 1213
    new-instance v13, Lj5/j$a;

    .line 1214
    .line 1215
    const/16 v18, 0x1

    .line 1216
    .line 1217
    const/4 v14, 0x1

    .line 1218
    const-string v15, "name"

    .line 1219
    .line 1220
    const-string v16, "TEXT"

    .line 1221
    .line 1222
    const/16 v17, 0x0

    .line 1223
    .line 1224
    const/16 v19, 0x1

    .line 1225
    .line 1226
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1227
    .line 1228
    .line 1229
    const-string v2, "name"

    .line 1230
    .line 1231
    invoke-interface {v1, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1232
    .line 1233
    .line 1234
    new-instance v14, Lj5/j$a;

    .line 1235
    .line 1236
    const/4 v15, 0x2

    .line 1237
    const-string v16, "work_spec_id"

    .line 1238
    .line 1239
    const-string v17, "TEXT"

    .line 1240
    .line 1241
    const/16 v18, 0x0

    .line 1242
    .line 1243
    const/16 v20, 0x1

    .line 1244
    .line 1245
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1246
    .line 1247
    .line 1248
    invoke-interface {v1, v3, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1249
    .line 1250
    .line 1251
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 1252
    .line 1253
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1254
    .line 1255
    .line 1256
    new-instance v13, Lj5/j$c;

    .line 1257
    .line 1258
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v17

    .line 1262
    invoke-static {v11}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v18

    .line 1266
    const-string v15, "CASCADE"

    .line 1267
    .line 1268
    const-string v16, "CASCADE"

    .line 1269
    .line 1270
    const-string v14, "WorkSpec"

    .line 1271
    .line 1272
    invoke-direct/range {v13 .. v18}, Lj5/j$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 1273
    .line 1274
    .line 1275
    invoke-interface {v2, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1276
    .line 1277
    .line 1278
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 1279
    .line 1280
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1281
    .line 1282
    .line 1283
    new-instance v6, Lj5/j$d;

    .line 1284
    .line 1285
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v7

    .line 1289
    invoke-static {v8}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v8

    .line 1293
    const-string v9, "index_WorkName_work_spec_id"

    .line 1294
    .line 1295
    invoke-direct {v6, v9, v12, v7, v8}, Lj5/j$d;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V

    .line 1296
    .line 1297
    .line 1298
    invoke-interface {v4, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1299
    .line 1300
    .line 1301
    new-instance v6, Lj5/j;

    .line 1302
    .line 1303
    const-string v7, "WorkName"

    .line 1304
    .line 1305
    invoke-direct {v6, v7, v1, v2, v4}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 1306
    .line 1307
    .line 1308
    invoke-static {v7, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 1309
    .line 1310
    .line 1311
    move-result-object v1

    .line 1312
    invoke-virtual {v6, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 1313
    .line 1314
    .line 1315
    move-result v2

    .line 1316
    if-nez v2, :cond_4

    .line 1317
    .line 1318
    new-instance v0, Landroidx/room/x$a;

    .line 1319
    .line 1320
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1321
    .line 1322
    const-string v3, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n"

    .line 1323
    .line 1324
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1325
    .line 1326
    .line 1327
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1328
    .line 1329
    .line 1330
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1331
    .line 1332
    .line 1333
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1334
    .line 1335
    .line 1336
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v1

    .line 1340
    invoke-direct {v0, v12, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 1341
    .line 1342
    .line 1343
    return-object v0

    .line 1344
    :cond_4
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 1345
    .line 1346
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 1347
    .line 1348
    .line 1349
    new-instance v13, Lj5/j$a;

    .line 1350
    .line 1351
    const/16 v18, 0x1

    .line 1352
    .line 1353
    const/4 v14, 0x1

    .line 1354
    const-string v15, "work_spec_id"

    .line 1355
    .line 1356
    const-string v16, "TEXT"

    .line 1357
    .line 1358
    const/16 v17, 0x0

    .line 1359
    .line 1360
    const/16 v19, 0x1

    .line 1361
    .line 1362
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1363
    .line 1364
    .line 1365
    invoke-interface {v1, v3, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1366
    .line 1367
    .line 1368
    new-instance v14, Lj5/j$a;

    .line 1369
    .line 1370
    const/4 v15, 0x0

    .line 1371
    const-string v16, "progress"

    .line 1372
    .line 1373
    const-string v17, "BLOB"

    .line 1374
    .line 1375
    const/16 v18, 0x0

    .line 1376
    .line 1377
    const/16 v20, 0x1

    .line 1378
    .line 1379
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1380
    .line 1381
    .line 1382
    const-string v2, "progress"

    .line 1383
    .line 1384
    invoke-interface {v1, v2, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1385
    .line 1386
    .line 1387
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 1388
    .line 1389
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1390
    .line 1391
    .line 1392
    new-instance v13, Lj5/j$c;

    .line 1393
    .line 1394
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v17

    .line 1398
    invoke-static {v11}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v18

    .line 1402
    const-string v15, "CASCADE"

    .line 1403
    .line 1404
    const-string v16, "CASCADE"

    .line 1405
    .line 1406
    const-string v14, "WorkSpec"

    .line 1407
    .line 1408
    invoke-direct/range {v13 .. v18}, Lj5/j$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 1409
    .line 1410
    .line 1411
    invoke-interface {v2, v13}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1412
    .line 1413
    .line 1414
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 1415
    .line 1416
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1417
    .line 1418
    .line 1419
    new-instance v4, Lj5/j;

    .line 1420
    .line 1421
    const-string v6, "WorkProgress"

    .line 1422
    .line 1423
    invoke-direct {v4, v6, v1, v2, v3}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 1424
    .line 1425
    .line 1426
    invoke-static {v6, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v1

    .line 1430
    invoke-virtual {v4, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 1431
    .line 1432
    .line 1433
    move-result v2

    .line 1434
    if-nez v2, :cond_5

    .line 1435
    .line 1436
    new-instance v0, Landroidx/room/x$a;

    .line 1437
    .line 1438
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1439
    .line 1440
    const-string v3, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n"

    .line 1441
    .line 1442
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1443
    .line 1444
    .line 1445
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1446
    .line 1447
    .line 1448
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1449
    .line 1450
    .line 1451
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1452
    .line 1453
    .line 1454
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v1

    .line 1458
    invoke-direct {v0, v12, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 1459
    .line 1460
    .line 1461
    return-object v0

    .line 1462
    :cond_5
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 1463
    .line 1464
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 1465
    .line 1466
    .line 1467
    new-instance v13, Lj5/j$a;

    .line 1468
    .line 1469
    const/16 v18, 0x1

    .line 1470
    .line 1471
    const/4 v14, 0x1

    .line 1472
    const-string v15, "key"

    .line 1473
    .line 1474
    const-string v16, "TEXT"

    .line 1475
    .line 1476
    const/16 v17, 0x0

    .line 1477
    .line 1478
    const/16 v19, 0x1

    .line 1479
    .line 1480
    invoke-direct/range {v13 .. v19}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1481
    .line 1482
    .line 1483
    const-string v2, "key"

    .line 1484
    .line 1485
    invoke-interface {v1, v2, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1486
    .line 1487
    .line 1488
    new-instance v14, Lj5/j$a;

    .line 1489
    .line 1490
    const/16 v19, 0x0

    .line 1491
    .line 1492
    const/4 v15, 0x0

    .line 1493
    const-string v16, "long_value"

    .line 1494
    .line 1495
    const-string v17, "INTEGER"

    .line 1496
    .line 1497
    const/16 v18, 0x0

    .line 1498
    .line 1499
    const/16 v20, 0x1

    .line 1500
    .line 1501
    invoke-direct/range {v14 .. v20}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 1502
    .line 1503
    .line 1504
    const-string v2, "long_value"

    .line 1505
    .line 1506
    invoke-interface {v1, v2, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1507
    .line 1508
    .line 1509
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 1510
    .line 1511
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1512
    .line 1513
    .line 1514
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 1515
    .line 1516
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 1517
    .line 1518
    .line 1519
    new-instance v4, Lj5/j;

    .line 1520
    .line 1521
    const-string v6, "Preference"

    .line 1522
    .line 1523
    invoke-direct {v4, v6, v1, v2, v3}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 1524
    .line 1525
    .line 1526
    invoke-static {v6, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v0

    .line 1530
    invoke-virtual {v4, v0}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 1531
    .line 1532
    .line 1533
    move-result v1

    .line 1534
    if-nez v1, :cond_6

    .line 1535
    .line 1536
    new-instance v1, Landroidx/room/x$a;

    .line 1537
    .line 1538
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1539
    .line 1540
    const-string v3, "Preference(androidx.work.impl.model.Preference).\n Expected:\n"

    .line 1541
    .line 1542
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1543
    .line 1544
    .line 1545
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1546
    .line 1547
    .line 1548
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1549
    .line 1550
    .line 1551
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1552
    .line 1553
    .line 1554
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1555
    .line 1556
    .line 1557
    move-result-object v0

    .line 1558
    invoke-direct {v1, v12, v0}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 1559
    .line 1560
    .line 1561
    return-object v1

    .line 1562
    :cond_6
    new-instance v0, Landroidx/room/x$a;

    .line 1563
    .line 1564
    const/4 v1, 0x1

    .line 1565
    const/4 v2, 0x0

    .line 1566
    invoke-direct {v0, v1, v2}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 1567
    .line 1568
    .line 1569
    return-object v0
.end method
