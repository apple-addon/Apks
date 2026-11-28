.class public final LRe/u;
.super Lcom/google/android/gms/internal/measurement/b0;
.source "MusicApp"


# instance fields
.field public final synthetic a:LRe/o;


# direct methods
.method public constructor <init>(LRe/o;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/u;->a:LRe/o;

    .line 2
    .line 3
    const-string p1, "google_app_measurement.db"

    .line 4
    .line 5
    invoke-direct {p0, p2, p1}, Lcom/google/android/gms/internal/measurement/b0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;
    .locals 8

    .line 1
    iget-object v0, p0, LRe/u;->a:LRe/o;

    .line 2
    .line 3
    iget-object v1, v0, LRe/o;->e:LRe/L3;

    .line 4
    .line 5
    iget-wide v2, v1, LRe/L3;->b:J

    .line 6
    .line 7
    const-wide/16 v4, 0x0

    .line 8
    .line 9
    cmp-long v2, v2, v4

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v2, v1, LRe/L3;->a:Lse/a;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    iget-wide v6, v1, LRe/L3;->b:J

    .line 24
    .line 25
    sub-long/2addr v2, v6

    .line 26
    const-wide/32 v6, 0x36ee80

    .line 27
    .line 28
    .line 29
    cmp-long v1, v2, v6

    .line 30
    .line 31
    if-ltz v1, :cond_2

    .line 32
    .line 33
    :goto_0
    :try_start_0
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 34
    .line 35
    .line 36
    move-result-object p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    return-object p0

    .line 38
    :catch_0
    iget-object v1, v0, LRe/o;->e:LRe/L3;

    .line 39
    .line 40
    iget-object v2, v1, LRe/L3;->a:Lse/a;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    iput-wide v2, v1, LRe/L3;->b:J

    .line 50
    .line 51
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string v3, "Opening the database failed, dropping and recreating it"

    .line 56
    .line 57
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 58
    .line 59
    invoke-virtual {v2, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v2, v0, LRe/u1;->a:LRe/R0;

    .line 63
    .line 64
    iget-object v2, v2, LRe/R0;->a:Landroid/content/Context;

    .line 65
    .line 66
    const-string v3, "google_app_measurement.db"

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_1

    .line 77
    .line 78
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const-string v6, "Failed to delete corrupted db file"

    .line 83
    .line 84
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 85
    .line 86
    invoke-virtual {v2, v3, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    :try_start_1
    invoke-super {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    iput-wide v4, v1, LRe/L3;->b:J
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 94
    .line 95
    return-object p0

    .line 96
    :catch_1
    move-exception p0

    .line 97
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const-string v1, "Failed to open freshly created database"

    .line 102
    .line 103
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 104
    .line 105
    invoke-virtual {v0, p0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :cond_2
    new-instance p0, Landroid/database/sqlite/SQLiteException;

    .line 110
    .line 111
    const-string v0, "Database open failed"

    .line 112
    .line 113
    invoke-direct {p0, v0}, Landroid/database/sqlite/SQLiteException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p0
.end method

.method public final onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    iget-object p0, p0, LRe/u;->a:LRe/o;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0, p1}, LRe/x;->b(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onDowngrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 12

    .line 1
    iget-object p0, p0, LRe/u;->a:LRe/o;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v5, LRe/o;->f:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v3, "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;"

    .line 10
    .line 11
    const-string v4, "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp"

    .line 12
    .line 13
    const-string v2, "events"

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    invoke-static/range {v0 .. v5}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    move-object v7, v1

    .line 20
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    const-string v8, "events_snapshot"

    .line 25
    .line 26
    const-string v9, "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;"

    .line 27
    .line 28
    const-string v10, "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count"

    .line 29
    .line 30
    const/4 v11, 0x0

    .line 31
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    const-string v8, "conditional_properties"

    .line 39
    .line 40
    const-string v9, "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;"

    .line 41
    .line 42
    const-string v10, "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event"

    .line 43
    .line 44
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    sget-object v11, LRe/o;->h:[Ljava/lang/String;

    .line 52
    .line 53
    const-string v9, "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;"

    .line 54
    .line 55
    const-string v10, "app_id,name,set_timestamp,value"

    .line 56
    .line 57
    const-string v8, "user_attributes"

    .line 58
    .line 59
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    sget-object v11, LRe/o;->j:[Ljava/lang/String;

    .line 67
    .line 68
    const-string v9, "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;"

    .line 69
    .line 70
    const-string v10, "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp"

    .line 71
    .line 72
    const-string v8, "apps"

    .line 73
    .line 74
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    sget-object v11, LRe/o;->l:[Ljava/lang/String;

    .line 82
    .line 83
    const-string v9, "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);"

    .line 84
    .line 85
    const-string v10, "app_id,bundle_end_timestamp,data"

    .line 86
    .line 87
    const-string v8, "queue"

    .line 88
    .line 89
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    const-string v8, "raw_events_metadata"

    .line 97
    .line 98
    const-string v9, "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));"

    .line 99
    .line 100
    const-string v10, "app_id,metadata_fingerprint,metadata"

    .line 101
    .line 102
    const/4 v11, 0x0

    .line 103
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    sget-object v11, LRe/o;->k:[Ljava/lang/String;

    .line 111
    .line 112
    const-string v9, "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);"

    .line 113
    .line 114
    const-string v10, "app_id,name,timestamp,metadata_fingerprint,data"

    .line 115
    .line 116
    const-string v8, "raw_events"

    .line 117
    .line 118
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    sget-object v11, LRe/o;->x:[Ljava/lang/String;

    .line 126
    .line 127
    const-string v9, "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));"

    .line 128
    .line 129
    const-string v10, "app_id,audience_id,filter_id,event_name,data"

    .line 130
    .line 131
    const-string v8, "event_filters"

    .line 132
    .line 133
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    sget-object v11, LRe/o;->y:[Ljava/lang/String;

    .line 141
    .line 142
    const-string v9, "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));"

    .line 143
    .line 144
    const-string v10, "app_id,audience_id,filter_id,property_name,data"

    .line 145
    .line 146
    const-string v8, "property_filters"

    .line 147
    .line 148
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    const-string v8, "audience_filter_values"

    .line 156
    .line 157
    const-string v9, "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));"

    .line 158
    .line 159
    const-string v10, "app_id,audience_id,current_results"

    .line 160
    .line 161
    const/4 v11, 0x0

    .line 162
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    sget-object v11, LRe/o;->H:[Ljava/lang/String;

    .line 170
    .line 171
    const-string v9, "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));"

    .line 172
    .line 173
    const-string v10, "app_id,first_open_count"

    .line 174
    .line 175
    const-string v8, "app2"

    .line 176
    .line 177
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    const-string v8, "main_event_params"

    .line 185
    .line 186
    const-string v9, "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));"

    .line 187
    .line 188
    const-string v10, "app_id,event_id,children_to_process,main_event"

    .line 189
    .line 190
    const/4 v11, 0x0

    .line 191
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    const-string v8, "default_event_params"

    .line 199
    .line 200
    const-string v9, "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));"

    .line 201
    .line 202
    const-string v10, "app_id,parameters"

    .line 203
    .line 204
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    sget-object v11, LRe/o;->L:[Ljava/lang/String;

    .line 212
    .line 213
    const-string v9, "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));"

    .line 214
    .line 215
    const-string v10, "app_id,consent_state"

    .line 216
    .line 217
    const-string v8, "consent_settings"

    .line 218
    .line 219
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    sget-object v11, LRe/o;->M:[Ljava/lang/String;

    .line 230
    .line 231
    const-string v9, "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);"

    .line 232
    .line 233
    const-string v10, "app_id,trigger_uri,source,timestamp_millis"

    .line 234
    .line 235
    const-string v8, "trigger_uris"

    .line 236
    .line 237
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    sget-object v11, LRe/o;->g:[Ljava/lang/String;

    .line 245
    .line 246
    const-string v9, "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );"

    .line 247
    .line 248
    const-string v10, "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp"

    .line 249
    .line 250
    const-string v8, "upload_queue"

    .line 251
    .line 252
    invoke-static/range {v6 .. v11}, LRe/x;->c(LRe/m0;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    return-void
.end method

.method public final onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    return-void
.end method
