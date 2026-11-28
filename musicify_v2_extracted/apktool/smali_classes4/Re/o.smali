.class public final LRe/o;
.super LRe/Y3;
.source "MusicApp"


# static fields
.field public static final H:[Ljava/lang/String;

.field public static final L:[Ljava/lang/String;

.field public static final M:[Ljava/lang/String;

.field public static final f:[Ljava/lang/String;

.field public static final g:[Ljava/lang/String;

.field public static final h:[Ljava/lang/String;

.field public static final j:[Ljava/lang/String;

.field public static final k:[Ljava/lang/String;

.field public static final l:[Ljava/lang/String;

.field public static final x:[Ljava/lang/String;

.field public static final y:[Ljava/lang/String;


# instance fields
.field public final d:LRe/u;

.field public final e:LRe/L3;


# direct methods
.method static constructor <clinit>()V
    .locals 93

    .line 1
    const-string v10, "current_session_count"

    .line 2
    .line 3
    const-string v11, "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"

    .line 4
    .line 5
    const-string v0, "last_bundled_timestamp"

    .line 6
    .line 7
    const-string v1, "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;"

    .line 8
    .line 9
    const-string v2, "last_bundled_day"

    .line 10
    .line 11
    const-string v3, "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;"

    .line 12
    .line 13
    const-string v4, "last_sampled_complex_event_id"

    .line 14
    .line 15
    const-string v5, "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;"

    .line 16
    .line 17
    const-string v6, "last_sampling_rate"

    .line 18
    .line 19
    const-string v7, "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;"

    .line 20
    .line 21
    const-string v8, "last_exempt_from_sampling"

    .line 22
    .line 23
    const-string v9, "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LRe/o;->f:[Ljava/lang/String;

    .line 30
    .line 31
    const-string v0, "last_upload_timestamp"

    .line 32
    .line 33
    const-string v1, "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"

    .line 34
    .line 35
    const-string v2, "associated_row_id"

    .line 36
    .line 37
    const-string v3, "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;"

    .line 38
    .line 39
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, LRe/o;->g:[Ljava/lang/String;

    .line 44
    .line 45
    const-string v0, "origin"

    .line 46
    .line 47
    const-string v1, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"

    .line 48
    .line 49
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LRe/o;->h:[Ljava/lang/String;

    .line 54
    .line 55
    const-string v91, "client_upload_eligibility"

    .line 56
    .line 57
    const-string v92, "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"

    .line 58
    .line 59
    const-string v1, "app_version"

    .line 60
    .line 61
    const-string v2, "ALTER TABLE apps ADD COLUMN app_version TEXT;"

    .line 62
    .line 63
    const-string v3, "app_store"

    .line 64
    .line 65
    const-string v4, "ALTER TABLE apps ADD COLUMN app_store TEXT;"

    .line 66
    .line 67
    const-string v5, "gmp_version"

    .line 68
    .line 69
    const-string v6, "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;"

    .line 70
    .line 71
    const-string v7, "dev_cert_hash"

    .line 72
    .line 73
    const-string v8, "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;"

    .line 74
    .line 75
    const-string v9, "measurement_enabled"

    .line 76
    .line 77
    const-string v10, "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;"

    .line 78
    .line 79
    const-string v11, "last_bundle_start_timestamp"

    .line 80
    .line 81
    const-string v12, "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;"

    .line 82
    .line 83
    const-string v13, "day"

    .line 84
    .line 85
    const-string v14, "ALTER TABLE apps ADD COLUMN day INTEGER;"

    .line 86
    .line 87
    const-string v15, "daily_public_events_count"

    .line 88
    .line 89
    const-string v16, "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;"

    .line 90
    .line 91
    const-string v17, "daily_events_count"

    .line 92
    .line 93
    const-string v18, "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;"

    .line 94
    .line 95
    const-string v19, "daily_conversions_count"

    .line 96
    .line 97
    const-string v20, "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;"

    .line 98
    .line 99
    const-string v21, "remote_config"

    .line 100
    .line 101
    const-string v22, "ALTER TABLE apps ADD COLUMN remote_config BLOB;"

    .line 102
    .line 103
    const-string v23, "config_fetched_time"

    .line 104
    .line 105
    const-string v24, "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;"

    .line 106
    .line 107
    const-string v25, "failed_config_fetch_time"

    .line 108
    .line 109
    const-string v26, "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;"

    .line 110
    .line 111
    const-string v27, "app_version_int"

    .line 112
    .line 113
    const-string v28, "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;"

    .line 114
    .line 115
    const-string v29, "firebase_instance_id"

    .line 116
    .line 117
    const-string v30, "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;"

    .line 118
    .line 119
    const-string v31, "daily_error_events_count"

    .line 120
    .line 121
    const-string v32, "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;"

    .line 122
    .line 123
    const-string v33, "daily_realtime_events_count"

    .line 124
    .line 125
    const-string v34, "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;"

    .line 126
    .line 127
    const-string v35, "health_monitor_sample"

    .line 128
    .line 129
    const-string v36, "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;"

    .line 130
    .line 131
    const-string v37, "android_id"

    .line 132
    .line 133
    const-string v38, "ALTER TABLE apps ADD COLUMN android_id INTEGER;"

    .line 134
    .line 135
    const-string v39, "adid_reporting_enabled"

    .line 136
    .line 137
    const-string v40, "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;"

    .line 138
    .line 139
    const-string v41, "ssaid_reporting_enabled"

    .line 140
    .line 141
    const-string v42, "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;"

    .line 142
    .line 143
    const-string v43, "admob_app_id"

    .line 144
    .line 145
    const-string v44, "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;"

    .line 146
    .line 147
    const-string v45, "linked_admob_app_id"

    .line 148
    .line 149
    const-string v46, "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;"

    .line 150
    .line 151
    const-string v47, "dynamite_version"

    .line 152
    .line 153
    const-string v48, "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;"

    .line 154
    .line 155
    const-string v49, "safelisted_events"

    .line 156
    .line 157
    const-string v50, "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;"

    .line 158
    .line 159
    const-string v51, "ga_app_id"

    .line 160
    .line 161
    const-string v52, "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"

    .line 162
    .line 163
    const-string v53, "config_last_modified_time"

    .line 164
    .line 165
    const-string v54, "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;"

    .line 166
    .line 167
    const-string v55, "e_tag"

    .line 168
    .line 169
    const-string v56, "ALTER TABLE apps ADD COLUMN e_tag TEXT;"

    .line 170
    .line 171
    const-string v57, "session_stitching_token"

    .line 172
    .line 173
    const-string v58, "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"

    .line 174
    .line 175
    const-string v59, "sgtm_upload_enabled"

    .line 176
    .line 177
    const-string v60, "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;"

    .line 178
    .line 179
    const-string v61, "target_os_version"

    .line 180
    .line 181
    const-string v62, "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;"

    .line 182
    .line 183
    const-string v63, "session_stitching_token_hash"

    .line 184
    .line 185
    const-string v64, "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;"

    .line 186
    .line 187
    const-string v65, "ad_services_version"

    .line 188
    .line 189
    const-string v66, "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;"

    .line 190
    .line 191
    const-string v67, "unmatched_first_open_without_ad_id"

    .line 192
    .line 193
    const-string v68, "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;"

    .line 194
    .line 195
    const-string v69, "npa_metadata_value"

    .line 196
    .line 197
    const-string v70, "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;"

    .line 198
    .line 199
    const-string v71, "attribution_eligibility_status"

    .line 200
    .line 201
    const-string v72, "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;"

    .line 202
    .line 203
    const-string v73, "sgtm_preview_key"

    .line 204
    .line 205
    const-string v74, "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;"

    .line 206
    .line 207
    const-string v75, "dma_consent_state"

    .line 208
    .line 209
    const-string v76, "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;"

    .line 210
    .line 211
    const-string v77, "daily_realtime_dcu_count"

    .line 212
    .line 213
    const-string v78, "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;"

    .line 214
    .line 215
    const-string v79, "bundle_delivery_index"

    .line 216
    .line 217
    const-string v80, "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;"

    .line 218
    .line 219
    const-string v81, "serialized_npa_metadata"

    .line 220
    .line 221
    const-string v82, "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;"

    .line 222
    .line 223
    const-string v83, "unmatched_pfo"

    .line 224
    .line 225
    const-string v84, "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;"

    .line 226
    .line 227
    const-string v85, "unmatched_uwa"

    .line 228
    .line 229
    const-string v86, "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;"

    .line 230
    .line 231
    const-string v87, "ad_campaign_info"

    .line 232
    .line 233
    const-string v88, "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;"

    .line 234
    .line 235
    const-string v89, "daily_registered_triggers_count"

    .line 236
    .line 237
    const-string v90, "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;"

    .line 238
    .line 239
    filled-new-array/range {v1 .. v92}, [Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    sput-object v0, LRe/o;->j:[Ljava/lang/String;

    .line 244
    .line 245
    const-string v0, "realtime"

    .line 246
    .line 247
    const-string v1, "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"

    .line 248
    .line 249
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    sput-object v0, LRe/o;->k:[Ljava/lang/String;

    .line 254
    .line 255
    const-string v0, "retry_count"

    .line 256
    .line 257
    const-string v1, "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"

    .line 258
    .line 259
    const-string v2, "has_realtime"

    .line 260
    .line 261
    const-string v3, "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;"

    .line 262
    .line 263
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    sput-object v0, LRe/o;->l:[Ljava/lang/String;

    .line 268
    .line 269
    const-string v0, "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"

    .line 270
    .line 271
    const-string v1, "session_scoped"

    .line 272
    .line 273
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    sput-object v0, LRe/o;->x:[Ljava/lang/String;

    .line 278
    .line 279
    const-string v0, "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"

    .line 280
    .line 281
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    sput-object v0, LRe/o;->y:[Ljava/lang/String;

    .line 286
    .line 287
    const-string v0, "previous_install_count"

    .line 288
    .line 289
    const-string v1, "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"

    .line 290
    .line 291
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    sput-object v0, LRe/o;->H:[Ljava/lang/String;

    .line 296
    .line 297
    const-string v5, "storage_consent_at_bundling"

    .line 298
    .line 299
    const-string v6, "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"

    .line 300
    .line 301
    const-string v1, "consent_source"

    .line 302
    .line 303
    const-string v2, "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;"

    .line 304
    .line 305
    const-string v3, "dma_consent_settings"

    .line 306
    .line 307
    const-string v4, "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;"

    .line 308
    .line 309
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    sput-object v0, LRe/o;->L:[Ljava/lang/String;

    .line 314
    .line 315
    const-string v0, "idempotent"

    .line 316
    .line 317
    const-string v1, "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"

    .line 318
    .line 319
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    sput-object v0, LRe/o;->M:[Ljava/lang/String;

    .line 324
    .line 325
    return-void
.end method

.method public constructor <init>(LRe/c4;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LRe/Y3;-><init>(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LRe/L3;

    .line 5
    .line 6
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 7
    .line 8
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 9
    .line 10
    invoke-direct {p1, v0}, LRe/L3;-><init>(Lse/a;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LRe/o;->e:LRe/L3;

    .line 14
    .line 15
    new-instance p1, LRe/u;

    .line 16
    .line 17
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 18
    .line 19
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 20
    .line 21
    invoke-direct {p1, p0, v0}, LRe/u;-><init>(LRe/o;Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LRe/o;->d:LRe/u;

    .line 25
    .line 26
    return-void
.end method

.method public static F(Landroid/content/ContentValues;Ljava/lang/Object;)V
    .locals 2

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    instance-of v1, p1, Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast p1, Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    instance-of v1, p1, Ljava/lang/Long;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    check-cast p1, Ljava/lang/Long;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    instance-of v1, p1, Ljava/lang/Double;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    check-cast p1, Ljava/lang/Double;

    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Double;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string p1, "Invalid value type"

    .line 42
    .line 43
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0
.end method

.method public static Z(Ljava/util/ArrayList;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, ""

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string v0, ", "

    .line 11
    .line 12
    invoke-static {v0, p0}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, " AND (upload_type IN ("

    .line 17
    .line 18
    const-string v1, "))"

    .line 19
    .line 20
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/lang/String;LRe/U3;I)Ljava/util/List;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LRe/U3;",
            "I)",
            "Ljava/util/List<",
            "LRe/h4;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 6
    .line 7
    sget-object v2, LRe/I;->O0:LRe/S;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    invoke-static/range {p1 .. p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 26
    .line 27
    .line 28
    :try_start_0
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const-string v5, "upload_queue"

    .line 33
    .line 34
    const-string v6, "rowId"

    .line 35
    .line 36
    const-string v7, "app_id"

    .line 37
    .line 38
    const-string v8, "measurement_batch"

    .line 39
    .line 40
    const-string v9, "upload_uri"

    .line 41
    .line 42
    const-string v10, "upload_headers"

    .line 43
    .line 44
    const-string v11, "upload_type"

    .line 45
    .line 46
    const-string v12, "retry_count"

    .line 47
    .line 48
    const-string v13, "creation_timestamp"

    .line 49
    .line 50
    const-string v14, "associated_row_id"

    .line 51
    .line 52
    const-string v15, "last_upload_timestamp"

    .line 53
    .line 54
    filled-new-array/range {v6 .. v15}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    move-object/from16 v0, p2

    .line 59
    .line 60
    iget-object v0, v0, LRe/U3;->a:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-static {v0}, LRe/o;->Z(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v1}, LRe/o;->V()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-instance v7, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v8, "app_id=?"

    .line 73
    .line 74
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v0, " AND NOT "

    .line 81
    .line 82
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    filled-new-array/range {p1 .. p1}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    const-string v11, "creation_timestamp ASC"

    .line 97
    .line 98
    if-lez p3, :cond_1

    .line 99
    .line 100
    invoke-static/range {p3 .. p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    move-object v12, v0

    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    goto/16 :goto_4

    .line 108
    .line 109
    :catch_0
    move-exception v0

    .line 110
    goto :goto_3

    .line 111
    :cond_1
    move-object v12, v3

    .line 112
    :goto_0
    const/4 v9, 0x0

    .line 113
    const/4 v10, 0x0

    .line 114
    invoke-virtual/range {v4 .. v12}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 115
    .line 116
    .line 117
    move-result-object v14
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 118
    :try_start_1
    new-instance v0, Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 121
    .line 122
    .line 123
    :goto_1
    invoke-interface {v14}, Landroid/database/Cursor;->moveToNext()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_3

    .line 128
    .line 129
    const/4 v2, 0x0

    .line 130
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 131
    .line 132
    .line 133
    move-result-wide v3

    .line 134
    const/4 v2, 0x2

    .line 135
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    const/4 v2, 0x3

    .line 140
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    const/4 v2, 0x4

    .line 145
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    const/4 v2, 0x5

    .line 150
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    const/4 v2, 0x6

    .line 155
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 156
    .line 157
    .line 158
    move-result v9

    .line 159
    const/4 v2, 0x7

    .line 160
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 161
    .line 162
    .line 163
    const/16 v2, 0x8

    .line 164
    .line 165
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 166
    .line 167
    .line 168
    move-result-wide v10

    .line 169
    const/16 v2, 0x9

    .line 170
    .line 171
    invoke-interface {v14, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 172
    .line 173
    .line 174
    move-result-wide v12

    .line 175
    move-object/from16 v2, p1

    .line 176
    .line 177
    invoke-virtual/range {v1 .. v13}, LRe/o;->x(Ljava/lang/String;J[BLjava/lang/String;Ljava/lang/String;IIJJ)LRe/h4;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    if-eqz v3, :cond_2

    .line 182
    .line 183
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 184
    .line 185
    .line 186
    goto :goto_2

    .line 187
    :catchall_1
    move-exception v0

    .line 188
    move-object v3, v14

    .line 189
    goto :goto_4

    .line 190
    :catch_1
    move-exception v0

    .line 191
    move-object v3, v14

    .line 192
    goto :goto_3

    .line 193
    :cond_2
    :goto_2
    move-object/from16 v1, p0

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_3
    invoke-interface {v14}, Landroid/database/Cursor;->close()V

    .line 197
    .line 198
    .line 199
    return-object v0

    .line 200
    :goto_3
    :try_start_2
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 205
    .line 206
    const-string v2, "Error to querying MeasurementBatch from upload_queue. appId"

    .line 207
    .line 208
    move-object/from16 v4, p1

    .line 209
    .line 210
    invoke-virtual {v1, v2, v4, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 214
    .line 215
    if-eqz v3, :cond_4

    .line 216
    .line 217
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 218
    .line 219
    .line 220
    :cond_4
    return-object v0

    .line 221
    :goto_4
    if-eqz v3, :cond_5

    .line 222
    .line 223
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 224
    .line 225
    .line 226
    :cond_5
    throw v0
.end method

.method public final B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LRe/i;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    new-instance p1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v1, "app_id=?"

    .line 22
    .line 23
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    const-string p2, " and origin=?"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-nez p2, :cond_1

    .line 45
    .line 46
    new-instance p2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p3, "*"

    .line 55
    .line 56
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    const-string p2, " and name glob ?"

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    new-array p2, p2, [Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    check-cast p2, [Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p0, p1, p2}, LRe/o;->C(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0
.end method

.method public final C(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LRe/i;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual/range {p0 .. p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "conditional_properties"

    .line 18
    .line 19
    const-string v4, "app_id"

    .line 20
    .line 21
    const-string v5, "origin"

    .line 22
    .line 23
    const-string v6, "name"

    .line 24
    .line 25
    const-string v7, "value"

    .line 26
    .line 27
    const-string v8, "active"

    .line 28
    .line 29
    const-string v9, "trigger_event_name"

    .line 30
    .line 31
    const-string v10, "trigger_timeout"

    .line 32
    .line 33
    const-string v11, "timed_out_event"

    .line 34
    .line 35
    const-string v12, "creation_timestamp"

    .line 36
    .line 37
    const-string v13, "triggered_event"

    .line 38
    .line 39
    const-string v14, "triggered_timestamp"

    .line 40
    .line 41
    const-string v15, "time_to_live"

    .line 42
    .line 43
    const-string v16, "expired_event"

    .line 44
    .line 45
    filled-new-array/range {v4 .. v16}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const-string v9, "rowid"

    .line 50
    .line 51
    const-string v10, "1001"

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v8, 0x0

    .line 55
    move-object/from16 v5, p1

    .line 56
    .line 57
    move-object/from16 v6, p2

    .line 58
    .line 59
    invoke-virtual/range {v2 .. v10}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 64
    .line 65
    .line 66
    move-result v2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    if-nez v2, :cond_0

    .line 68
    .line 69
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    const/16 v3, 0x3e8

    .line 78
    .line 79
    if-lt v2, v3, :cond_1

    .line 80
    .line 81
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 86
    .line 87
    const-string v4, "Read more than the max allowed conditional properties, ignoring extra"

    .line 88
    .line 89
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v2, v3, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :catchall_0
    move-exception v0

    .line 99
    goto/16 :goto_2

    .line 100
    .line 101
    :catch_0
    move-exception v0

    .line 102
    goto/16 :goto_1

    .line 103
    .line 104
    :cond_1
    const/4 v2, 0x0

    .line 105
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    const/4 v3, 0x1

    .line 110
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    const/4 v6, 0x2

    .line 115
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    const/4 v6, 0x3

    .line 120
    move-object/from16 v11, p0

    .line 121
    .line 122
    invoke-virtual {v11, v1, v6}, LRe/o;->y(Landroid/database/Cursor;I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    const/4 v6, 0x4

    .line 127
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_2

    .line 132
    .line 133
    move v2, v3

    .line 134
    :cond_2
    const/4 v3, 0x5

    .line 135
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    const/4 v6, 0x6

    .line 140
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 141
    .line 142
    .line 143
    move-result-wide v12

    .line 144
    invoke-virtual {v11}, LRe/T3;->h()LRe/j4;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    const/4 v7, 0x7

    .line 149
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getBlob(I)[B

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    sget-object v10, LRe/G;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 154
    .line 155
    invoke-virtual {v6, v7, v10}, LRe/j4;->v([BLandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    move-object v14, v6

    .line 160
    check-cast v14, LRe/G;

    .line 161
    .line 162
    const/16 v6, 0x8

    .line 163
    .line 164
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 165
    .line 166
    .line 167
    move-result-wide v15

    .line 168
    invoke-virtual {v11}, LRe/T3;->h()LRe/j4;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    const/16 v7, 0x9

    .line 173
    .line 174
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getBlob(I)[B

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    invoke-virtual {v6, v7, v10}, LRe/j4;->v([BLandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    move-object/from16 v17, v6

    .line 183
    .line 184
    check-cast v17, LRe/G;

    .line 185
    .line 186
    const/16 v6, 0xa

    .line 187
    .line 188
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 189
    .line 190
    .line 191
    move-result-wide v6

    .line 192
    move/from16 p1, v2

    .line 193
    .line 194
    const/16 v2, 0xb

    .line 195
    .line 196
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 197
    .line 198
    .line 199
    move-result-wide v18

    .line 200
    invoke-virtual {v11}, LRe/T3;->h()LRe/j4;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    move-object/from16 p2, v3

    .line 205
    .line 206
    const/16 v3, 0xc

    .line 207
    .line 208
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    invoke-virtual {v2, v3, v10}, LRe/j4;->v([BLandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    check-cast v2, LRe/G;

    .line 217
    .line 218
    move-object v10, v5

    .line 219
    new-instance v5, LRe/i4;

    .line 220
    .line 221
    invoke-direct/range {v5 .. v10}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    new-instance v3, LRe/i;

    .line 225
    .line 226
    move/from16 v9, p1

    .line 227
    .line 228
    move-object v6, v5

    .line 229
    move-object v5, v10

    .line 230
    move-object v11, v14

    .line 231
    move-wide v7, v15

    .line 232
    move-object/from16 v14, v17

    .line 233
    .line 234
    move-wide/from16 v15, v18

    .line 235
    .line 236
    move-object/from16 v10, p2

    .line 237
    .line 238
    move-object/from16 v17, v2

    .line 239
    .line 240
    invoke-direct/range {v3 .. v17}, LRe/i;-><init>(Ljava/lang/String;Ljava/lang/String;LRe/i4;JZLjava/lang/String;LRe/G;JLRe/G;JLRe/G;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 247
    .line 248
    .line 249
    move-result v2
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 250
    if-nez v2, :cond_0

    .line 251
    .line 252
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 253
    .line 254
    .line 255
    return-object v0

    .line 256
    :goto_1
    :try_start_2
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 261
    .line 262
    const-string v3, "Error querying conditional user property value"

    .line 263
    .line 264
    invoke-virtual {v2, v0, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 268
    .line 269
    if-eqz v1, :cond_3

    .line 270
    .line 271
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 272
    .line 273
    .line 274
    :cond_3
    return-object v0

    .line 275
    :goto_2
    if-eqz v1, :cond_4

    .line 276
    .line 277
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 278
    .line 279
    .line 280
    :cond_4
    throw v0
.end method

.method public final D(LRe/P;Z)V
    .locals 10

    .line 1
    const-string v0, "apps"

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LRe/P;->f()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Landroid/content/ContentValues;

    .line 17
    .line 18
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v3, "app_id"

    .line 22
    .line 23
    invoke-virtual {v2, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v3, "app_instance_id"

    .line 27
    .line 28
    iget-object v4, p0, LRe/T3;->b:LRe/c4;

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v2, v3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v4, v1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    sget-object v6, LRe/y1$a;->zzb:LRe/y1$a;

    .line 42
    .line 43
    invoke-virtual {p2, v6}, LRe/y1;->i(LRe/y1$a;)Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_1

    .line 48
    .line 49
    invoke-virtual {p1}, LRe/P;->g()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {v2, v3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    const-string p2, "gmp_app_id"

    .line 57
    .line 58
    invoke-virtual {p1}, LRe/P;->j()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v2, p2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    sget-object v3, LRe/y1$a;->zza:LRe/y1$a;

    .line 70
    .line 71
    invoke-virtual {p2, v3}, LRe/y1;->i(LRe/y1$a;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    iget-object v3, p1, LRe/P;->a:LRe/R0;

    .line 76
    .line 77
    if-eqz p2, :cond_2

    .line 78
    .line 79
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 80
    .line 81
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 85
    .line 86
    .line 87
    iget-object p2, p1, LRe/P;->e:Ljava/lang/String;

    .line 88
    .line 89
    const-string v6, "resettable_device_id_hash"

    .line 90
    .line 91
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 95
    .line 96
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 100
    .line 101
    .line 102
    iget-wide v6, p1, LRe/P;->g:J

    .line 103
    .line 104
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    const-string v6, "last_bundle_index"

    .line 109
    .line 110
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 111
    .line 112
    .line 113
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 114
    .line 115
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 119
    .line 120
    .line 121
    iget-wide v6, p1, LRe/P;->h:J

    .line 122
    .line 123
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    const-string v6, "last_bundle_start_timestamp"

    .line 128
    .line 129
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 130
    .line 131
    .line 132
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 133
    .line 134
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 138
    .line 139
    .line 140
    iget-wide v6, p1, LRe/P;->i:J

    .line 141
    .line 142
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    const-string v6, "last_bundle_end_timestamp"

    .line 147
    .line 148
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 149
    .line 150
    .line 151
    const-string p2, "app_version"

    .line 152
    .line 153
    invoke-virtual {p1}, LRe/P;->h()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    invoke-virtual {v2, p2, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 161
    .line 162
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 166
    .line 167
    .line 168
    iget-object p2, p1, LRe/P;->l:Ljava/lang/String;

    .line 169
    .line 170
    const-string v6, "app_store"

    .line 171
    .line 172
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 176
    .line 177
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 181
    .line 182
    .line 183
    iget-wide v6, p1, LRe/P;->m:J

    .line 184
    .line 185
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    const-string v6, "gmp_version"

    .line 190
    .line 191
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 192
    .line 193
    .line 194
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 195
    .line 196
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 200
    .line 201
    .line 202
    iget-wide v6, p1, LRe/P;->n:J

    .line 203
    .line 204
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    const-string v6, "dev_cert_hash"

    .line 209
    .line 210
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 211
    .line 212
    .line 213
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 214
    .line 215
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 219
    .line 220
    .line 221
    iget-boolean p2, p1, LRe/P;->o:Z

    .line 222
    .line 223
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    const-string v6, "measurement_enabled"

    .line 228
    .line 229
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 230
    .line 231
    .line 232
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 233
    .line 234
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 238
    .line 239
    .line 240
    iget-wide v6, p1, LRe/P;->K:J

    .line 241
    .line 242
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    const-string v6, "day"

    .line 247
    .line 248
    invoke-virtual {v2, v6, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 249
    .line 250
    .line 251
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 252
    .line 253
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 257
    .line 258
    .line 259
    iget-wide v6, p1, LRe/P;->L:J

    .line 260
    .line 261
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    const-string v7, "daily_public_events_count"

    .line 266
    .line 267
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 268
    .line 269
    .line 270
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 274
    .line 275
    .line 276
    iget-wide v6, p1, LRe/P;->M:J

    .line 277
    .line 278
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    const-string v7, "daily_events_count"

    .line 283
    .line 284
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 285
    .line 286
    .line 287
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 291
    .line 292
    .line 293
    iget-wide v6, p1, LRe/P;->N:J

    .line 294
    .line 295
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    const-string v7, "daily_conversions_count"

    .line 300
    .line 301
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 302
    .line 303
    .line 304
    iget-object v6, v3, LRe/R0;->k:LRe/O0;

    .line 305
    .line 306
    invoke-static {v6}, LRe/R0;->h(LRe/x1;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v6}, LRe/O0;->g()V

    .line 310
    .line 311
    .line 312
    iget-wide v6, p1, LRe/P;->S:J

    .line 313
    .line 314
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 315
    .line 316
    .line 317
    move-result-object v6

    .line 318
    const-string v7, "config_fetched_time"

    .line 319
    .line 320
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 321
    .line 322
    .line 323
    iget-object v6, v3, LRe/R0;->k:LRe/O0;

    .line 324
    .line 325
    invoke-static {v6}, LRe/R0;->h(LRe/x1;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v6}, LRe/O0;->g()V

    .line 329
    .line 330
    .line 331
    iget-wide v6, p1, LRe/P;->T:J

    .line 332
    .line 333
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    const-string v7, "failed_config_fetch_time"

    .line 338
    .line 339
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {p1}, LRe/P;->y()J

    .line 343
    .line 344
    .line 345
    move-result-wide v6

    .line 346
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    const-string v7, "app_version_int"

    .line 351
    .line 352
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 353
    .line 354
    .line 355
    const-string v6, "firebase_instance_id"

    .line 356
    .line 357
    invoke-virtual {p1}, LRe/P;->i()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    invoke-virtual {v2, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 368
    .line 369
    .line 370
    iget-wide v6, p1, LRe/P;->O:J

    .line 371
    .line 372
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 373
    .line 374
    .line 375
    move-result-object v6

    .line 376
    const-string v7, "daily_error_events_count"

    .line 377
    .line 378
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 379
    .line 380
    .line 381
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 385
    .line 386
    .line 387
    iget-wide v6, p1, LRe/P;->P:J

    .line 388
    .line 389
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 390
    .line 391
    .line 392
    move-result-object v6

    .line 393
    const-string v7, "daily_realtime_events_count"

    .line 394
    .line 395
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 396
    .line 397
    .line 398
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 402
    .line 403
    .line 404
    iget-object v6, p1, LRe/P;->Q:Ljava/lang/String;

    .line 405
    .line 406
    const-string v7, "health_monitor_sample"

    .line 407
    .line 408
    invoke-virtual {v2, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    const-wide/16 v6, 0x0

    .line 412
    .line 413
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 414
    .line 415
    .line 416
    move-result-object v8

    .line 417
    const-string v9, "android_id"

    .line 418
    .line 419
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 420
    .line 421
    .line 422
    iget-object v8, v3, LRe/R0;->k:LRe/O0;

    .line 423
    .line 424
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 428
    .line 429
    .line 430
    iget-boolean v8, p1, LRe/P;->p:Z

    .line 431
    .line 432
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 433
    .line 434
    .line 435
    move-result-object v8

    .line 436
    const-string v9, "adid_reporting_enabled"

    .line 437
    .line 438
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 439
    .line 440
    .line 441
    const-string v8, "admob_app_id"

    .line 442
    .line 443
    invoke-virtual {p1}, LRe/P;->d()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v9

    .line 447
    invoke-virtual {v2, v8, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {p1}, LRe/P;->N()J

    .line 451
    .line 452
    .line 453
    move-result-wide v8

    .line 454
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 455
    .line 456
    .line 457
    move-result-object v8

    .line 458
    const-string v9, "dynamite_version"

    .line 459
    .line 460
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v4, v1}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 464
    .line 465
    .line 466
    move-result-object v4

    .line 467
    sget-object v8, LRe/y1$a;->zzb:LRe/y1$a;

    .line 468
    .line 469
    invoke-virtual {v4, v8}, LRe/y1;->i(LRe/y1$a;)Z

    .line 470
    .line 471
    .line 472
    move-result v4

    .line 473
    if-eqz v4, :cond_3

    .line 474
    .line 475
    iget-object v4, v3, LRe/R0;->k:LRe/O0;

    .line 476
    .line 477
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v4}, LRe/O0;->g()V

    .line 481
    .line 482
    .line 483
    iget-object v4, p1, LRe/P;->u:Ljava/lang/String;

    .line 484
    .line 485
    const-string v8, "session_stitching_token"

    .line 486
    .line 487
    invoke-virtual {v2, v8, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    :cond_3
    invoke-virtual {p1}, LRe/P;->n()Z

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    const-string v8, "sgtm_upload_enabled"

    .line 499
    .line 500
    invoke-virtual {v2, v8, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 501
    .line 502
    .line 503
    iget-object v4, v3, LRe/R0;->k:LRe/O0;

    .line 504
    .line 505
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v4}, LRe/O0;->g()V

    .line 509
    .line 510
    .line 511
    iget-wide v8, p1, LRe/P;->w:J

    .line 512
    .line 513
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    const-string v8, "target_os_version"

    .line 518
    .line 519
    invoke-virtual {v2, v8, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 520
    .line 521
    .line 522
    iget-object v4, v3, LRe/R0;->k:LRe/O0;

    .line 523
    .line 524
    invoke-static {v4}, LRe/R0;->h(LRe/x1;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v4}, LRe/O0;->g()V

    .line 528
    .line 529
    .line 530
    iget-wide v8, p1, LRe/P;->x:J

    .line 531
    .line 532
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 533
    .line 534
    .line 535
    move-result-object v4

    .line 536
    const-string v8, "session_stitching_token_hash"

    .line 537
    .line 538
    invoke-virtual {v2, v8, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 539
    .line 540
    .line 541
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 542
    .line 543
    .line 544
    iget-object v4, p0, LRe/u1;->a:LRe/R0;

    .line 545
    .line 546
    iget-object v8, v4, LRe/R0;->g:LRe/j;

    .line 547
    .line 548
    sget-object v9, LRe/I;->U0:LRe/S;

    .line 549
    .line 550
    invoke-virtual {v8, v1, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 551
    .line 552
    .line 553
    move-result v8

    .line 554
    if-eqz v8, :cond_4

    .line 555
    .line 556
    iget-object v8, v3, LRe/R0;->k:LRe/O0;

    .line 557
    .line 558
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 562
    .line 563
    .line 564
    iget v8, p1, LRe/P;->y:I

    .line 565
    .line 566
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 567
    .line 568
    .line 569
    move-result-object v8

    .line 570
    const-string v9, "ad_services_version"

    .line 571
    .line 572
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 573
    .line 574
    .line 575
    iget-object v8, v3, LRe/R0;->k:LRe/O0;

    .line 576
    .line 577
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 581
    .line 582
    .line 583
    iget-wide v8, p1, LRe/P;->C:J

    .line 584
    .line 585
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 586
    .line 587
    .line 588
    move-result-object v8

    .line 589
    const-string v9, "attribution_eligibility_status"

    .line 590
    .line 591
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 592
    .line 593
    .line 594
    :cond_4
    iget-object v8, v3, LRe/R0;->k:LRe/O0;

    .line 595
    .line 596
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 600
    .line 601
    .line 602
    iget-boolean v8, p1, LRe/P;->z:Z

    .line 603
    .line 604
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 605
    .line 606
    .line 607
    move-result-object v8

    .line 608
    const-string v9, "unmatched_first_open_without_ad_id"

    .line 609
    .line 610
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 611
    .line 612
    .line 613
    const-string v8, "npa_metadata_value"

    .line 614
    .line 615
    invoke-virtual {p1}, LRe/P;->U()Ljava/lang/Boolean;

    .line 616
    .line 617
    .line 618
    move-result-object v9

    .line 619
    invoke-virtual {v2, v8, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 620
    .line 621
    .line 622
    iget-object v8, v3, LRe/R0;->k:LRe/O0;

    .line 623
    .line 624
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 628
    .line 629
    .line 630
    iget-wide v8, p1, LRe/P;->G:J

    .line 631
    .line 632
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 633
    .line 634
    .line 635
    move-result-object v8

    .line 636
    const-string v9, "bundle_delivery_index"

    .line 637
    .line 638
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 639
    .line 640
    .line 641
    const-string v8, "sgtm_preview_key"

    .line 642
    .line 643
    invoke-virtual {p1}, LRe/P;->l()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v9

    .line 647
    invoke-virtual {v2, v8, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 654
    .line 655
    .line 656
    iget v8, p1, LRe/P;->E:I

    .line 657
    .line 658
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 659
    .line 660
    .line 661
    move-result-object v8

    .line 662
    const-string v9, "dma_consent_state"

    .line 663
    .line 664
    invoke-virtual {v2, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 665
    .line 666
    .line 667
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 671
    .line 672
    .line 673
    iget p2, p1, LRe/P;->F:I

    .line 674
    .line 675
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 676
    .line 677
    .line 678
    move-result-object p2

    .line 679
    const-string v8, "daily_realtime_dcu_count"

    .line 680
    .line 681
    invoke-virtual {v2, v8, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 682
    .line 683
    .line 684
    const-string p2, "serialized_npa_metadata"

    .line 685
    .line 686
    invoke-virtual {p1}, LRe/P;->k()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v8

    .line 690
    invoke-virtual {v2, p2, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 691
    .line 692
    .line 693
    iget-object p2, v4, LRe/R0;->g:LRe/j;

    .line 694
    .line 695
    sget-object v8, LRe/I;->O0:LRe/S;

    .line 696
    .line 697
    invoke-virtual {p2, v1, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 698
    .line 699
    .line 700
    move-result p2

    .line 701
    if-eqz p2, :cond_5

    .line 702
    .line 703
    invoke-virtual {p1}, LRe/P;->o()I

    .line 704
    .line 705
    .line 706
    move-result p2

    .line 707
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 708
    .line 709
    .line 710
    move-result-object p2

    .line 711
    const-string v8, "client_upload_eligibility"

    .line 712
    .line 713
    invoke-virtual {v2, v8, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 714
    .line 715
    .line 716
    :cond_5
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 717
    .line 718
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 719
    .line 720
    .line 721
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 722
    .line 723
    .line 724
    iget-object p2, p1, LRe/P;->t:Ljava/util/ArrayList;

    .line 725
    .line 726
    const-string v8, "safelisted_events"

    .line 727
    .line 728
    if-eqz p2, :cond_7

    .line 729
    .line 730
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 731
    .line 732
    .line 733
    move-result v9

    .line 734
    if-eqz v9, :cond_6

    .line 735
    .line 736
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 737
    .line 738
    .line 739
    move-result-object p2

    .line 740
    const-string v9, "Safelisted events should not be an empty list. appId"

    .line 741
    .line 742
    iget-object p2, p2, LRe/m0;->j:LRe/o0;

    .line 743
    .line 744
    invoke-virtual {p2, v1, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 745
    .line 746
    .line 747
    goto :goto_1

    .line 748
    :cond_6
    const-string v9, ","

    .line 749
    .line 750
    invoke-static {v9, p2}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    move-result-object p2

    .line 754
    invoke-virtual {v2, v8, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    :cond_7
    :goto_1
    sget-object p2, Lcom/google/android/gms/internal/measurement/U4;->b:Lcom/google/android/gms/internal/measurement/U4;

    .line 758
    .line 759
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/U4;->get()Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    sget-object p2, LRe/I;->I0:LRe/S;

    .line 763
    .line 764
    iget-object v4, v4, LRe/R0;->g:LRe/j;

    .line 765
    .line 766
    invoke-virtual {v4, v5, p2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 767
    .line 768
    .line 769
    move-result p2

    .line 770
    if-eqz p2, :cond_8

    .line 771
    .line 772
    invoke-virtual {v2, v8}, Landroid/content/ContentValues;->containsKey(Ljava/lang/String;)Z

    .line 773
    .line 774
    .line 775
    move-result p2

    .line 776
    if-nez p2, :cond_8

    .line 777
    .line 778
    invoke-virtual {v2, v8, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 779
    .line 780
    .line 781
    :cond_8
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 782
    .line 783
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 784
    .line 785
    .line 786
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 787
    .line 788
    .line 789
    iget-object p2, p1, LRe/P;->A:Ljava/lang/Long;

    .line 790
    .line 791
    const-string v4, "unmatched_pfo"

    .line 792
    .line 793
    invoke-virtual {v2, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 794
    .line 795
    .line 796
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 797
    .line 798
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 802
    .line 803
    .line 804
    iget-object p2, p1, LRe/P;->B:Ljava/lang/Long;

    .line 805
    .line 806
    const-string v4, "unmatched_uwa"

    .line 807
    .line 808
    invoke-virtual {v2, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 809
    .line 810
    .line 811
    iget-object p2, v3, LRe/R0;->k:LRe/O0;

    .line 812
    .line 813
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 814
    .line 815
    .line 816
    invoke-virtual {p2}, LRe/O0;->g()V

    .line 817
    .line 818
    .line 819
    iget-object p1, p1, LRe/P;->I:[B

    .line 820
    .line 821
    const-string p2, "ad_campaign_info"

    .line 822
    .line 823
    invoke-virtual {v2, p2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 824
    .line 825
    .line 826
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 827
    .line 828
    .line 829
    move-result-object p1

    .line 830
    const-string p2, "app_id = ?"

    .line 831
    .line 832
    filled-new-array {v1}, [Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    invoke-virtual {p1, v0, v2, p2, v3}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 837
    .line 838
    .line 839
    move-result p2

    .line 840
    int-to-long v3, p2

    .line 841
    cmp-long p2, v3, v6

    .line 842
    .line 843
    if-nez p2, :cond_9

    .line 844
    .line 845
    const/4 p2, 0x5

    .line 846
    invoke-virtual {p1, v0, v5, v2, p2}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 847
    .line 848
    .line 849
    move-result-wide p1

    .line 850
    const-wide/16 v2, -0x1

    .line 851
    .line 852
    cmp-long p1, p1, v2

    .line 853
    .line 854
    if-nez p1, :cond_9

    .line 855
    .line 856
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 857
    .line 858
    .line 859
    move-result-object p1

    .line 860
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 861
    .line 862
    const-string p2, "Failed to insert/update app (got -1). appId"

    .line 863
    .line 864
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 865
    .line 866
    .line 867
    move-result-object v0

    .line 868
    invoke-virtual {p1, v0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 869
    .line 870
    .line 871
    return-void

    .line 872
    :catch_0
    move-exception p1

    .line 873
    goto :goto_2

    .line 874
    :cond_9
    return-void

    .line 875
    :goto_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 876
    .line 877
    .line 878
    move-result-object p0

    .line 879
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 880
    .line 881
    .line 882
    move-result-object p2

    .line 883
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 884
    .line 885
    const-string v0, "Error storing app. appId"

    .line 886
    .line 887
    invoke-virtual {p0, v0, p2, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 888
    .line 889
    .line 890
    return-void
.end method

.method public final E(Landroid/content/ContentValues;)V
    .locals 7

    .line 1
    const-string v0, "consent_settings"

    .line 2
    .line 3
    const-string v1, "app_id"

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p1, v1}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object p1, p1, LRe/m0;->h:LRe/o0;

    .line 20
    .line 21
    const-string v2, "Value of the primary key is not set."

    .line 22
    .line 23
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1, v3, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v4, "app_id = ?"

    .line 34
    .line 35
    filled-new-array {v3}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v0, p1, v4, v3}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    int-to-long v3, v3

    .line 44
    const-wide/16 v5, 0x0

    .line 45
    .line 46
    cmp-long v3, v3, v5

    .line 47
    .line 48
    if-nez v3, :cond_1

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x5

    .line 52
    invoke-virtual {v2, v0, v3, p1, v4}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 53
    .line 54
    .line 55
    move-result-wide v2

    .line 56
    const-wide/16 v4, -0x1

    .line 57
    .line 58
    cmp-long p1, v2, v4

    .line 59
    .line 60
    if-nez p1, :cond_1

    .line 61
    .line 62
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 67
    .line 68
    const-string v2, "Failed to insert/update table (got -1). key"

    .line 69
    .line 70
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {p1, v2, v3, v4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void

    .line 82
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 95
    .line 96
    const-string v2, "Error storing into table. key"

    .line 97
    .line 98
    invoke-virtual {p0, v2, v0, v1, p1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final G(Lcom/google/android/gms/internal/measurement/O1;Z)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->C0()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    invoke-virtual {p0}, LRe/o;->y0()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 24
    .line 25
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    sget-object v4, LRe/I;->Q:LRe/S;

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    invoke-virtual {v4, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Ljava/lang/Long;

    .line 46
    .line 47
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v6

    .line 51
    sub-long v6, v0, v6

    .line 52
    .line 53
    cmp-long v2, v2, v6

    .line 54
    .line 55
    if-ltz v2, :cond_0

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    invoke-virtual {v4, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Ljava/lang/Long;

    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 68
    .line 69
    .line 70
    move-result-wide v6

    .line 71
    add-long/2addr v6, v0

    .line 72
    cmp-long v2, v2, v6

    .line 73
    .line 74
    if-lez v2, :cond_1

    .line 75
    .line 76
    :cond_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-static {v3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 93
    .line 94
    .line 95
    move-result-wide v6

    .line 96
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object v2, v2, LRe/m0;->j:LRe/o0;

    .line 101
    .line 102
    const-string v4, "Storing bundle outside of the max uploading time span. appId, now, timestamp"

    .line 103
    .line 104
    invoke-virtual {v2, v4, v3, v0, v1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    :try_start_0
    invoke-virtual {p0}, LRe/T3;->h()LRe/j4;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v1, v0}, LRe/j4;->T([B)[B

    .line 116
    .line 117
    .line 118
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 119
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    array-length v2, v0

    .line 124
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 129
    .line 130
    const-string v3, "Saving bundle, size"

    .line 131
    .line 132
    invoke-virtual {v1, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    new-instance v1, Landroid/content/ContentValues;

    .line 136
    .line 137
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 138
    .line 139
    .line 140
    const-string v2, "app_id"

    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->X1()J

    .line 150
    .line 151
    .line 152
    move-result-wide v2

    .line 153
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    const-string v3, "bundle_end_timestamp"

    .line 158
    .line 159
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 160
    .line 161
    .line 162
    const-string v2, "data"

    .line 163
    .line 164
    invoke-virtual {v1, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 165
    .line 166
    .line 167
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    const-string v0, "has_realtime"

    .line 172
    .line 173
    invoke-virtual {v1, v0, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J0()Z

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    if-eqz p2, :cond_2

    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->s1()I

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    const-string v0, "retry_count"

    .line 191
    .line 192
    invoke-virtual {v1, v0, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 193
    .line 194
    .line 195
    :cond_2
    :try_start_1
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    const-string v0, "queue"

    .line 200
    .line 201
    invoke-virtual {p2, v0, v5, v1}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 202
    .line 203
    .line 204
    move-result-wide v0

    .line 205
    const-wide/16 v2, -0x1

    .line 206
    .line 207
    cmp-long p2, v0, v2

    .line 208
    .line 209
    if-nez p2, :cond_3

    .line 210
    .line 211
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 216
    .line 217
    const-string v0, "Failed to insert bundle (got -1). appId"

    .line 218
    .line 219
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {p2, v1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :catch_0
    move-exception p2

    .line 232
    goto :goto_0

    .line 233
    :cond_3
    return-void

    .line 234
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 247
    .line 248
    const-string v0, "Error storing bundle. appId"

    .line 249
    .line 250
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :catch_1
    move-exception p2

    .line 255
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 268
    .line 269
    const-string v0, "Data loss. Failed to serialize bundle. appId"

    .line 270
    .line 271
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 276
    .line 277
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 278
    .line 279
    .line 280
    throw p0
.end method

.method public final H(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 10
    .line 11
    sget-object v1, LRe/I;->L0:LRe/S;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v2, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    filled-new-array {p1}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    :try_start_0
    const-string v1, "upload_queue"

    .line 34
    .line 35
    const-string v2, "rowid=?"

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2, p1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    const/4 v0, 0x1

    .line 42
    if-eq p1, v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object p1, p1, LRe/m0;->j:LRe/o0;

    .line 49
    .line 50
    const-string v0, "Deleted fewer rows from upload_queue than expected"

    .line 51
    .line 52
    invoke-virtual {p1, v0}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :catch_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    :goto_0
    return-void

    .line 59
    :goto_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const-string v0, "Failed to delete a MeasurementBatch in a upload_queue table"

    .line 64
    .line 65
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 66
    .line 67
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1
.end method

.method public final I(Ljava/lang/String;LRe/C;)V
    .locals 5

    .line 1
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/content/ContentValues;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "app_id"

    .line 16
    .line 17
    iget-object v2, p2, LRe/C;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "name"

    .line 23
    .line 24
    iget-object v3, p2, LRe/C;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-wide v3, p2, LRe/C;->c:J

    .line 30
    .line 31
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const-string v3, "lifetime_count"

    .line 36
    .line 37
    invoke-virtual {v0, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 38
    .line 39
    .line 40
    iget-wide v3, p2, LRe/C;->d:J

    .line 41
    .line 42
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v3, "current_bundle_count"

    .line 47
    .line 48
    invoke-virtual {v0, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 49
    .line 50
    .line 51
    iget-wide v3, p2, LRe/C;->f:J

    .line 52
    .line 53
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v3, "last_fire_timestamp"

    .line 58
    .line 59
    invoke-virtual {v0, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 60
    .line 61
    .line 62
    iget-wide v3, p2, LRe/C;->g:J

    .line 63
    .line 64
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const-string v3, "last_bundled_timestamp"

    .line 69
    .line 70
    invoke-virtual {v0, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 71
    .line 72
    .line 73
    const-string v1, "last_bundled_day"

    .line 74
    .line 75
    iget-object v3, p2, LRe/C;->h:Ljava/lang/Long;

    .line 76
    .line 77
    invoke-virtual {v0, v1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 78
    .line 79
    .line 80
    const-string v1, "last_sampled_complex_event_id"

    .line 81
    .line 82
    iget-object v3, p2, LRe/C;->i:Ljava/lang/Long;

    .line 83
    .line 84
    invoke-virtual {v0, v1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 85
    .line 86
    .line 87
    const-string v1, "last_sampling_rate"

    .line 88
    .line 89
    iget-object v3, p2, LRe/C;->j:Ljava/lang/Long;

    .line 90
    .line 91
    invoke-virtual {v0, v1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 92
    .line 93
    .line 94
    iget-wide v3, p2, LRe/C;->e:J

    .line 95
    .line 96
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const-string v3, "current_session_count"

    .line 101
    .line 102
    invoke-virtual {v0, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 103
    .line 104
    .line 105
    const/4 v1, 0x0

    .line 106
    iget-object p2, p2, LRe/C;->k:Ljava/lang/Boolean;

    .line 107
    .line 108
    if-eqz p2, :cond_0

    .line 109
    .line 110
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_0

    .line 115
    .line 116
    const-wide/16 v3, 0x1

    .line 117
    .line 118
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    goto :goto_0

    .line 123
    :cond_0
    move-object p2, v1

    .line 124
    :goto_0
    const-string v3, "last_exempt_from_sampling"

    .line 125
    .line 126
    invoke-virtual {v0, v3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 127
    .line 128
    .line 129
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    const/4 v3, 0x5

    .line 134
    invoke-virtual {p2, p1, v1, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 135
    .line 136
    .line 137
    move-result-wide p1

    .line 138
    const-wide/16 v0, -0x1

    .line 139
    .line 140
    cmp-long p1, p1, v0

    .line 141
    .line 142
    if-nez p1, :cond_1

    .line 143
    .line 144
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 149
    .line 150
    const-string p2, "Failed to insert/update event aggregates (got -1). appId"

    .line 151
    .line 152
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p1, v0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :catch_0
    move-exception p1

    .line 161
    goto :goto_1

    .line 162
    :cond_1
    return-void

    .line 163
    :goto_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 172
    .line 173
    const-string v0, "Error storing event aggregates. appId"

    .line 174
    .line 175
    invoke-virtual {p0, v0, p2, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    return-void
.end method

.method public final J(Ljava/lang/String;LRe/y1;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, LRe/o;->n0(Ljava/lang/String;)LRe/y1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, p1, v0}, LRe/o;->c0(Ljava/lang/String;LRe/y1;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Landroid/content/ContentValues;

    .line 18
    .line 19
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "app_id"

    .line 23
    .line 24
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p1, "storage_consent_at_bundling"

    .line 28
    .line 29
    invoke-virtual {p2}, LRe/y1;->l()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {v0, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, LRe/o;->E(Landroid/content/ContentValues;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final K(Ljava/lang/String;LRe/O3;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 11
    .line 12
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    sget-object v2, LRe/I;->t0:LRe/S;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {v2, v3}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Ljava/lang/Long;

    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    sub-long v4, v0, v4

    .line 35
    .line 36
    iget-wide v6, p2, LRe/O3;->b:J

    .line 37
    .line 38
    cmp-long v4, v6, v4

    .line 39
    .line 40
    if-ltz v4, :cond_0

    .line 41
    .line 42
    invoke-virtual {v2, v3}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Ljava/lang/Long;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v4

    .line 52
    add-long/2addr v4, v0

    .line 53
    cmp-long v2, v6, v4

    .line 54
    .line 55
    if-lez v2, :cond_1

    .line 56
    .line 57
    :cond_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v2, v2, LRe/m0;->j:LRe/o0;

    .line 74
    .line 75
    const-string v5, "Storing trigger URI outside of the max retention time span. appId, now, timestamp"

    .line 76
    .line 77
    invoke-virtual {v2, v5, v4, v0, v1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v1, "Saving trigger URI"

    .line 85
    .line 86
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 87
    .line 88
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Landroid/content/ContentValues;

    .line 92
    .line 93
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v1, "app_id"

    .line 97
    .line 98
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v1, "trigger_uri"

    .line 102
    .line 103
    iget-object v2, p2, LRe/O3;->a:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget p2, p2, LRe/O3;->c:I

    .line 109
    .line 110
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    const-string v1, "source"

    .line 115
    .line 116
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    const-string v1, "timestamp_millis"

    .line 124
    .line 125
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 126
    .line 127
    .line 128
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    const-string v1, "trigger_uris"

    .line 133
    .line 134
    invoke-virtual {p2, v1, v3, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 135
    .line 136
    .line 137
    move-result-wide v0

    .line 138
    const-wide/16 v2, -0x1

    .line 139
    .line 140
    cmp-long p2, v0, v2

    .line 141
    .line 142
    if-nez p2, :cond_2

    .line 143
    .line 144
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 149
    .line 150
    const-string v0, "Failed to insert trigger URI (got -1). appId"

    .line 151
    .line 152
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {p2, v1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :catch_0
    move-exception p2

    .line 161
    goto :goto_0

    .line 162
    :cond_2
    return-void

    .line 163
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 172
    .line 173
    const-string v0, "Error storing trigger URI. appId"

    .line 174
    .line 175
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    return-void
.end method

.method public final L(Ljava/lang/String;Ljava/lang/Long;JLcom/google/android/gms/internal/measurement/J1;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    invoke-static {p5}, Lne/m;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p5}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 14
    .line 15
    .line 16
    move-result-object p5

    .line 17
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 22
    .line 23
    iget-object v1, v1, LRe/R0;->y:LRe/f0;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    array-length v2, p5

    .line 30
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 35
    .line 36
    const-string v3, "Saving complex main event, appId, data size"

    .line 37
    .line 38
    invoke-virtual {v0, v3, v1, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Landroid/content/ContentValues;

    .line 42
    .line 43
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v1, "app_id"

    .line 47
    .line 48
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v1, "event_id"

    .line 52
    .line 53
    invoke-virtual {v0, v1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    const-string p3, "children_to_process"

    .line 61
    .line 62
    invoke-virtual {v0, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 63
    .line 64
    .line 65
    const-string p2, "main_event"

    .line 66
    .line 67
    invoke-virtual {v0, p2, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 68
    .line 69
    .line 70
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    const-string p3, "main_event_params"

    .line 75
    .line 76
    const/4 p4, 0x0

    .line 77
    const/4 p5, 0x5

    .line 78
    invoke-virtual {p2, p3, p4, v0, p5}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 79
    .line 80
    .line 81
    move-result-wide p2

    .line 82
    const-wide/16 p4, -0x1

    .line 83
    .line 84
    cmp-long p2, p2, p4

    .line 85
    .line 86
    if-nez p2, :cond_0

    .line 87
    .line 88
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 93
    .line 94
    const-string p3, "Failed to insert complex main event (got -1). appId"

    .line 95
    .line 96
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 97
    .line 98
    .line 99
    move-result-object p4

    .line 100
    invoke-virtual {p2, p4, p3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :catch_0
    move-exception p2

    .line 105
    goto :goto_0

    .line 106
    :cond_0
    return-void

    .line 107
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 116
    .line 117
    const-string p3, "Error storing complex main event. appId"

    .line 118
    .line 119
    invoke-virtual {p0, p3, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final M(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    invoke-static/range {p4 .. p4}, Lne/m;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v1, LRe/u1;->a:LRe/R0;

    .line 15
    .line 16
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 17
    .line 18
    sget-object v2, LRe/I;->e1:LRe/S;

    .line 19
    .line 20
    const/4 v12, 0x0

    .line 21
    invoke-virtual {v0, v12, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    new-instance v0, LRe/t;

    .line 30
    .line 31
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Long;->longValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    invoke-direct {v0, v1, v5, v2, v3}, LRe/t;-><init>(LRe/o;Ljava/lang/String;J)V

    .line 36
    .line 37
    .line 38
    :goto_0
    move-object v13, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    new-instance v0, LRe/t;

    .line 41
    .line 42
    invoke-direct {v0, v1, v5}, LRe/t;-><init>(LRe/o;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_1
    invoke-virtual {v13}, LRe/t;->a()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :goto_2
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_10

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v14

    .line 60
    :goto_3
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_f

    .line 65
    .line 66
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    move-object v15, v0

    .line 71
    check-cast v15, LRe/r;

    .line 72
    .line 73
    invoke-static/range {p3 .. p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_6

    .line 78
    .line 79
    iget-wide v2, v15, LRe/r;->b:J

    .line 80
    .line 81
    :try_start_0
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 82
    .line 83
    .line 84
    move-result-object v16

    .line 85
    const-string v17, "raw_events_metadata"

    .line 86
    .line 87
    const-string v0, "metadata"

    .line 88
    .line 89
    filled-new-array {v0}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v18

    .line 93
    const-string v19, "app_id = ? and metadata_fingerprint = ?"

    .line 94
    .line 95
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    filled-new-array {v5, v0}, [Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v20

    .line 103
    const-string v23, "rowid"

    .line 104
    .line 105
    const-string v24, "2"

    .line 106
    .line 107
    const/16 v21, 0x0

    .line 108
    .line 109
    const/16 v22, 0x0

    .line 110
    .line 111
    invoke-virtual/range {v16 .. v24}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 112
    .line 113
    .line 114
    move-result-object v2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 115
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_1

    .line 120
    .line 121
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 126
    .line 127
    const-string v3, "Raw event metadata record is missing. appId"

    .line 128
    .line 129
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v0, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    .line 135
    .line 136
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 137
    .line 138
    .line 139
    :goto_4
    move-object v3, v12

    .line 140
    goto/16 :goto_7

    .line 141
    .line 142
    :catchall_0
    move-exception v0

    .line 143
    move-object v12, v2

    .line 144
    goto/16 :goto_8

    .line 145
    .line 146
    :catch_0
    move-exception v0

    .line 147
    move-object v3, v12

    .line 148
    goto :goto_6

    .line 149
    :cond_1
    const/4 v0, 0x0

    .line 150
    :try_start_2
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 151
    .line 152
    .line 153
    move-result-object v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 154
    :try_start_3
    invoke-static {}, Lcom/google/android/gms/internal/measurement/O1;->p2()Lcom/google/android/gms/internal/measurement/O1$a;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-static {v3, v0}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Lcom/google/android/gms/internal/measurement/O1$a;

    .line 163
    .line 164
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    move-object v3, v0

    .line 169
    check-cast v3, Lcom/google/android/gms/internal/measurement/O1;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 170
    .line 171
    :try_start_4
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_2

    .line 176
    .line 177
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 182
    .line 183
    const-string v4, "Get multiple raw event metadata records, expected one. appId"

    .line 184
    .line 185
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    invoke-virtual {v0, v6, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    goto :goto_5

    .line 193
    :catch_1
    move-exception v0

    .line 194
    goto :goto_6

    .line 195
    :cond_2
    :goto_5
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 196
    .line 197
    .line 198
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 199
    .line 200
    .line 201
    goto :goto_7

    .line 202
    :catch_2
    move-exception v0

    .line 203
    :try_start_5
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 208
    .line 209
    const-string v4, "Data loss. Failed to merge raw event metadata. appId"

    .line 210
    .line 211
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    invoke-virtual {v3, v4, v6, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 216
    .line 217
    .line 218
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :catchall_1
    move-exception v0

    .line 223
    goto :goto_8

    .line 224
    :catch_3
    move-exception v0

    .line 225
    move-object v2, v12

    .line 226
    move-object v3, v2

    .line 227
    :goto_6
    :try_start_6
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 232
    .line 233
    const-string v6, "Data loss. Error selecting raw event. appId"

    .line 234
    .line 235
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    invoke-virtual {v4, v6, v7, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 240
    .line 241
    .line 242
    if-eqz v2, :cond_3

    .line 243
    .line 244
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 245
    .line 246
    .line 247
    :cond_3
    :goto_7
    if-eqz v3, :cond_6

    .line 248
    .line 249
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/O1;->c0()Lcom/google/android/gms/internal/measurement/C3;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_6

    .line 262
    .line 263
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    check-cast v2, Lcom/google/android/gms/internal/measurement/T1;

    .line 268
    .line 269
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/T1;->H()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    move-object/from16 v3, p3

    .line 274
    .line 275
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    if-eqz v2, :cond_4

    .line 280
    .line 281
    goto/16 :goto_3

    .line 282
    .line 283
    :goto_8
    if-eqz v12, :cond_5

    .line 284
    .line 285
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 286
    .line 287
    .line 288
    :cond_5
    throw v0

    .line 289
    :cond_6
    move-object/from16 v3, p3

    .line 290
    .line 291
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    iget-object v2, v15, LRe/r;->d:Lcom/google/android/gms/internal/measurement/J1;

    .line 296
    .line 297
    new-instance v11, Landroid/os/Bundle;

    .line 298
    .line 299
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/J1;->J()Lcom/google/android/gms/internal/measurement/C3;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    if-eqz v4, :cond_c

    .line 315
    .line 316
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    check-cast v4, Lcom/google/android/gms/internal/measurement/L1;

    .line 321
    .line 322
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->M()Z

    .line 323
    .line 324
    .line 325
    move-result v6

    .line 326
    if-eqz v6, :cond_7

    .line 327
    .line 328
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v6

    .line 332
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->t()D

    .line 333
    .line 334
    .line 335
    move-result-wide v7

    .line 336
    invoke-virtual {v11, v6, v7, v8}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 337
    .line 338
    .line 339
    goto :goto_9

    .line 340
    :cond_7
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->N()Z

    .line 341
    .line 342
    .line 343
    move-result v6

    .line 344
    if-eqz v6, :cond_8

    .line 345
    .line 346
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->A()F

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    invoke-virtual {v11, v6, v4}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 355
    .line 356
    .line 357
    goto :goto_9

    .line 358
    :cond_8
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->O()Z

    .line 359
    .line 360
    .line 361
    move-result v6

    .line 362
    if-eqz v6, :cond_9

    .line 363
    .line 364
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->F()J

    .line 369
    .line 370
    .line 371
    move-result-wide v7

    .line 372
    invoke-virtual {v11, v6, v7, v8}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 373
    .line 374
    .line 375
    goto :goto_9

    .line 376
    :cond_9
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->Q()Z

    .line 377
    .line 378
    .line 379
    move-result v6

    .line 380
    if-eqz v6, :cond_a

    .line 381
    .line 382
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v6

    .line 386
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->K()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v4

    .line 390
    invoke-virtual {v11, v6, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    goto :goto_9

    .line 394
    :cond_a
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 395
    .line 396
    .line 397
    move-result-object v6

    .line 398
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 399
    .line 400
    .line 401
    move-result v6

    .line 402
    if-nez v6, :cond_b

    .line 403
    .line 404
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->J()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/L1;->L()Ljava/util/List;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    check-cast v4, Lcom/google/android/gms/internal/measurement/C3;

    .line 413
    .line 414
    invoke-static {v4}, LRe/j4;->U(Lcom/google/android/gms/internal/measurement/C3;)[Landroid/os/Bundle;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    invoke-virtual {v11, v6, v4}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 419
    .line 420
    .line 421
    goto :goto_9

    .line 422
    :cond_b
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 423
    .line 424
    .line 425
    move-result-object v6

    .line 426
    const-string v7, "Unexpected parameter type for parameter"

    .line 427
    .line 428
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 429
    .line 430
    invoke-virtual {v6, v4, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    goto :goto_9

    .line 434
    :cond_c
    const-string v0, "_o"

    .line 435
    .line 436
    invoke-virtual {v11, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    invoke-virtual {v11, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    if-nez v2, :cond_d

    .line 444
    .line 445
    const-string v2, ""

    .line 446
    .line 447
    :cond_d
    move-object v4, v2

    .line 448
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    move-object/from16 v2, p4

    .line 453
    .line 454
    invoke-virtual {v0, v11, v2}, LRe/o4;->D(Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 455
    .line 456
    .line 457
    new-instance v2, LRe/D;

    .line 458
    .line 459
    iget-object v0, v15, LRe/r;->d:Lcom/google/android/gms/internal/measurement/J1;

    .line 460
    .line 461
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/J1;->I()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v6

    .line 465
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/J1;->F()J

    .line 466
    .line 467
    .line 468
    move-result-wide v7

    .line 469
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/J1;->E()J

    .line 470
    .line 471
    .line 472
    move-result-wide v9

    .line 473
    iget-object v3, v1, LRe/u1;->a:LRe/R0;

    .line 474
    .line 475
    invoke-direct/range {v2 .. v11}, LRe/D;-><init>(LRe/R0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLandroid/os/Bundle;)V

    .line 476
    .line 477
    .line 478
    iget-wide v3, v15, LRe/r;->a:J

    .line 479
    .line 480
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 484
    .line 485
    .line 486
    iget-object v5, v2, LRe/D;->a:Ljava/lang/String;

    .line 487
    .line 488
    invoke-static {v5}, Lne/m;->e(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-virtual {v0, v2}, LRe/j4;->w(LRe/D;)Lcom/google/android/gms/internal/measurement/J1;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    new-instance v6, Landroid/content/ContentValues;

    .line 504
    .line 505
    invoke-direct {v6}, Landroid/content/ContentValues;-><init>()V

    .line 506
    .line 507
    .line 508
    const-string v7, "app_id"

    .line 509
    .line 510
    invoke-virtual {v6, v7, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    const-string v7, "name"

    .line 514
    .line 515
    iget-object v8, v2, LRe/D;->b:Ljava/lang/String;

    .line 516
    .line 517
    invoke-virtual {v6, v7, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 518
    .line 519
    .line 520
    iget-wide v7, v2, LRe/D;->d:J

    .line 521
    .line 522
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    const-string v7, "timestamp"

    .line 527
    .line 528
    invoke-virtual {v6, v7, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 529
    .line 530
    .line 531
    iget-wide v7, v15, LRe/r;->b:J

    .line 532
    .line 533
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 534
    .line 535
    .line 536
    move-result-object v2

    .line 537
    const-string v7, "metadata_fingerprint"

    .line 538
    .line 539
    invoke-virtual {v6, v7, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 540
    .line 541
    .line 542
    const-string v2, "data"

    .line 543
    .line 544
    invoke-virtual {v6, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 545
    .line 546
    .line 547
    iget-boolean v0, v15, LRe/r;->c:Z

    .line 548
    .line 549
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    const-string v2, "realtime"

    .line 554
    .line 555
    invoke-virtual {v6, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 556
    .line 557
    .line 558
    :try_start_7
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    const-string v2, "raw_events"

    .line 563
    .line 564
    const-string v7, "rowid = ?"

    .line 565
    .line 566
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v3

    .line 570
    filled-new-array {v3}, [Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v3

    .line 574
    invoke-virtual {v0, v2, v6, v7, v3}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 575
    .line 576
    .line 577
    move-result v0

    .line 578
    int-to-long v2, v0

    .line 579
    const-wide/16 v6, 0x1

    .line 580
    .line 581
    cmp-long v0, v2, v6

    .line 582
    .line 583
    if-eqz v0, :cond_e

    .line 584
    .line 585
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 590
    .line 591
    const-string v4, "Failed to update raw event. appId, updatedRows"

    .line 592
    .line 593
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 594
    .line 595
    .line 596
    move-result-object v6

    .line 597
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 598
    .line 599
    .line 600
    move-result-object v2

    .line 601
    invoke-virtual {v0, v4, v6, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_4

    .line 602
    .line 603
    .line 604
    goto :goto_a

    .line 605
    :catch_4
    move-exception v0

    .line 606
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    invoke-static {v5}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 615
    .line 616
    const-string v4, "Error updating raw event. appId"

    .line 617
    .line 618
    invoke-virtual {v2, v4, v3, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 619
    .line 620
    .line 621
    :cond_e
    :goto_a
    move-object/from16 v5, p1

    .line 622
    .line 623
    goto/16 :goto_3

    .line 624
    .line 625
    :cond_f
    invoke-virtual {v13}, LRe/t;->a()Ljava/util/List;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    move-object/from16 v5, p1

    .line 630
    .line 631
    goto/16 :goto_2

    .line 632
    .line 633
    :cond_10
    return-void
.end method

.method public final N(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "conditional_properties"

    .line 18
    .line 19
    const-string v2, "app_id=? and name=?"

    .line 20
    .line 21
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v0, v1, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    move-exception v0

    .line 30
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 39
    .line 40
    iget-object p0, p0, LRe/R0;->y:LRe/f0;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object p2, v1, LRe/m0;->f:LRe/o0;

    .line 47
    .line 48
    const-string v1, "Error deleting conditional property"

    .line 49
    .line 50
    invoke-virtual {p2, v1, p1, p0, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final O(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0}, LRe/o;->U()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    const-string v0, ","

    .line 24
    .line 25
    invoke-static {v0, p1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "("

    .line 30
    .line 31
    const-string v1, ")"

    .line 32
    .line 33
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v1, "SELECT COUNT(1) FROM queue WHERE rowid IN "

    .line 40
    .line 41
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v1, " AND retry_count =  2147483647 LIMIT 1"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-virtual {p0, v0, v1}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    const-wide/16 v2, 0x0

    .line 62
    .line 63
    cmp-long v0, v0, v2

    .line 64
    .line 65
    if-lez v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "The number of upload retries exceeds the limit. Will remain unchanged."

    .line 72
    .line 73
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    const-string v2, "UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN "

    .line 85
    .line 86
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string p1, " AND (retry_count IS NULL OR retry_count < 2147483647)"

    .line 93
    .line 94
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :catch_0
    move-exception p1

    .line 106
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    const-string v0, "Error incrementing retry count. error"

    .line 111
    .line 112
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 113
    .line 114
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 119
    .line 120
    const-string p1, "Given Integer is zero"

    .line 121
    .line 122
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p0
.end method

.method public final P(LRe/i;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, LRe/i;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p1, LRe/i;->c:LRe/i4;

    .line 13
    .line 14
    iget-object v1, v1, LRe/i4;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    const-string v1, "SELECT COUNT(1) FROM conditional_properties WHERE app_id=?"

    .line 23
    .line 24
    filled-new-array {v0}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {p0, v1, v2}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    const-wide/16 v3, 0x3e8

    .line 33
    .line 34
    cmp-long v1, v1, v3

    .line 35
    .line 36
    if-ltz v1, :cond_0

    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_0
    new-instance v1, Landroid/content/ContentValues;

    .line 41
    .line 42
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v2, "app_id"

    .line 46
    .line 47
    invoke-virtual {v1, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v2, "origin"

    .line 51
    .line 52
    iget-object v3, p1, LRe/i;->b:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, p1, LRe/i;->c:LRe/i4;

    .line 58
    .line 59
    iget-object v2, v2, LRe/i4;->b:Ljava/lang/String;

    .line 60
    .line 61
    const-string v3, "name"

    .line 62
    .line 63
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, p1, LRe/i;->c:LRe/i4;

    .line 67
    .line 68
    invoke-virtual {v2}, LRe/i4;->a()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1, v2}, LRe/o;->F(Landroid/content/ContentValues;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-boolean v2, p1, LRe/i;->e:Z

    .line 79
    .line 80
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const-string v3, "active"

    .line 85
    .line 86
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 87
    .line 88
    .line 89
    const-string v2, "trigger_event_name"

    .line 90
    .line 91
    iget-object v3, p1, LRe/i;->f:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-wide v2, p1, LRe/i;->h:J

    .line 97
    .line 98
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const-string v3, "trigger_timeout"

    .line 103
    .line 104
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 108
    .line 109
    .line 110
    iget-object v2, p1, LRe/i;->g:LRe/G;

    .line 111
    .line 112
    invoke-static {v2}, LRe/o4;->Y(Landroid/os/Parcelable;)[B

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    const-string v3, "timed_out_event"

    .line 117
    .line 118
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 119
    .line 120
    .line 121
    iget-wide v2, p1, LRe/i;->d:J

    .line 122
    .line 123
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    const-string v3, "creation_timestamp"

    .line 128
    .line 129
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 133
    .line 134
    .line 135
    iget-object v2, p1, LRe/i;->j:LRe/G;

    .line 136
    .line 137
    invoke-static {v2}, LRe/o4;->Y(Landroid/os/Parcelable;)[B

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const-string v3, "triggered_event"

    .line 142
    .line 143
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 144
    .line 145
    .line 146
    iget-object v2, p1, LRe/i;->c:LRe/i4;

    .line 147
    .line 148
    iget-wide v2, v2, LRe/i4;->c:J

    .line 149
    .line 150
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    const-string v3, "triggered_timestamp"

    .line 155
    .line 156
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 157
    .line 158
    .line 159
    iget-wide v2, p1, LRe/i;->k:J

    .line 160
    .line 161
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    const-string v3, "time_to_live"

    .line 166
    .line 167
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 171
    .line 172
    .line 173
    iget-object p1, p1, LRe/i;->l:LRe/G;

    .line 174
    .line 175
    invoke-static {p1}, LRe/o4;->Y(Landroid/os/Parcelable;)[B

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    const-string v2, "expired_event"

    .line 180
    .line 181
    invoke-virtual {v1, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 182
    .line 183
    .line 184
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    const-string v2, "conditional_properties"

    .line 189
    .line 190
    const/4 v3, 0x0

    .line 191
    const/4 v4, 0x5

    .line 192
    invoke-virtual {p1, v2, v3, v1, v4}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 193
    .line 194
    .line 195
    move-result-wide v1

    .line 196
    const-wide/16 v3, -0x1

    .line 197
    .line 198
    cmp-long p1, v1, v3

    .line 199
    .line 200
    if-nez p1, :cond_1

    .line 201
    .line 202
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 207
    .line 208
    const-string v1, "Failed to insert/update conditional user property (got -1)"

    .line 209
    .line 210
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-virtual {p1, v2, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 215
    .line 216
    .line 217
    goto :goto_0

    .line 218
    :catch_0
    move-exception p1

    .line 219
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 228
    .line 229
    const-string v1, "Error storing conditional user property"

    .line 230
    .line 231
    invoke-virtual {p0, v1, v0, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 235
    return p0
.end method

.method public final Q(LRe/D;JZ)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, LRe/D;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LRe/T3;->h()LRe/j4;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, p1}, LRe/j4;->w(LRe/D;)Lcom/google/android/gms/internal/measurement/J1;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Landroid/content/ContentValues;

    .line 25
    .line 26
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "app_id"

    .line 30
    .line 31
    invoke-virtual {v2, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v3, "name"

    .line 35
    .line 36
    iget-object v4, p1, LRe/D;->b:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v2, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-wide v3, p1, LRe/D;->d:J

    .line 42
    .line 43
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string v3, "timestamp"

    .line 48
    .line 49
    invoke-virtual {v2, v3, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const-string p2, "metadata_fingerprint"

    .line 57
    .line 58
    invoke-virtual {v2, p2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 59
    .line 60
    .line 61
    const-string p1, "data"

    .line 62
    .line 63
    invoke-virtual {v2, p1, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 64
    .line 65
    .line 66
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const-string p2, "realtime"

    .line 71
    .line 72
    invoke-virtual {v2, p2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x0

    .line 76
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    const-string p3, "raw_events"

    .line 81
    .line 82
    const/4 p4, 0x0

    .line 83
    invoke-virtual {p2, p3, p4, v2}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 84
    .line 85
    .line 86
    move-result-wide p2

    .line 87
    const-wide/16 v1, -0x1

    .line 88
    .line 89
    cmp-long p2, p2, v1

    .line 90
    .line 91
    if-nez p2, :cond_0

    .line 92
    .line 93
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 98
    .line 99
    const-string p3, "Failed to insert raw event (got -1). appId"

    .line 100
    .line 101
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 102
    .line 103
    .line 104
    move-result-object p4

    .line 105
    invoke-virtual {p2, p4, p3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    .line 107
    .line 108
    return p1

    .line 109
    :catch_0
    move-exception p2

    .line 110
    goto :goto_0

    .line 111
    :cond_0
    const/4 p0, 0x1

    .line 112
    return p0

    .line 113
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 118
    .line 119
    .line 120
    move-result-object p3

    .line 121
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 122
    .line 123
    const-string p4, "Error storing raw event. appId"

    .line 124
    .line 125
    invoke-virtual {p0, p4, p3, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    return p1
.end method

.method public final R(LRe/l4;)Z
    .locals 8

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p1, LRe/l4;->a:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v1, p1, LRe/l4;->c:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, LRe/o;->j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p1, LRe/l4;->b:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    invoke-static {v1}, LRe/o4;->o0(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    const-string v2, "select count(1) from user_attributes where app_id=? and name not like \'!_%\' escape \'!\'"

    .line 26
    .line 27
    filled-new-array {v0}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {p0, v2, v4}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v4

    .line 35
    iget-object v2, p0, LRe/u1;->a:LRe/R0;

    .line 36
    .line 37
    iget-object v2, v2, LRe/R0;->g:LRe/j;

    .line 38
    .line 39
    sget-object v6, LRe/I;->U:LRe/S;

    .line 40
    .line 41
    invoke-virtual {v2, v0, v6}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/16 v6, 0x64

    .line 46
    .line 47
    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/16 v6, 0x19

    .line 52
    .line 53
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    int-to-long v6, v2

    .line 58
    cmp-long v2, v4, v6

    .line 59
    .line 60
    if-ltz v2, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    const-string v2, "_npa"

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_1

    .line 70
    .line 71
    const-string v2, "select count(1) from user_attributes where app_id=? and origin=? AND name like \'!_%\' escape \'!\'"

    .line 72
    .line 73
    filled-new-array {v0, v3}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {p0, v2, v4}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    const-wide/16 v6, 0x19

    .line 82
    .line 83
    cmp-long v2, v4, v6

    .line 84
    .line 85
    if-ltz v2, :cond_1

    .line 86
    .line 87
    :goto_0
    const/4 p0, 0x0

    .line 88
    return p0

    .line 89
    :cond_1
    new-instance v2, Landroid/content/ContentValues;

    .line 90
    .line 91
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v4, "app_id"

    .line 95
    .line 96
    invoke-virtual {v2, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string v4, "origin"

    .line 100
    .line 101
    invoke-virtual {v2, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string v3, "name"

    .line 105
    .line 106
    invoke-virtual {v2, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-wide v3, p1, LRe/l4;->d:J

    .line 110
    .line 111
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const-string v3, "set_timestamp"

    .line 116
    .line 117
    invoke-virtual {v2, v3, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p1, LRe/l4;->e:Ljava/lang/Object;

    .line 121
    .line 122
    invoke-static {v2, p1}, LRe/o;->F(Landroid/content/ContentValues;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    const-string v1, "user_attributes"

    .line 130
    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v4, 0x5

    .line 133
    invoke-virtual {p1, v1, v3, v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 134
    .line 135
    .line 136
    move-result-wide v1

    .line 137
    const-wide/16 v3, -0x1

    .line 138
    .line 139
    cmp-long p1, v1, v3

    .line 140
    .line 141
    if-nez p1, :cond_2

    .line 142
    .line 143
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 148
    .line 149
    const-string v1, "Failed to insert/update user property (got -1). appId"

    .line 150
    .line 151
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {p1, v2, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :catch_0
    move-exception p1

    .line 160
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 169
    .line 170
    const-string v1, "Error storing user property. appId"

    .line 171
    .line 172
    invoke-virtual {p0, v1, v0, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 176
    return p0
.end method

.method public final S(Ljava/lang/String;ILcom/google/android/gms/internal/measurement/j1;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->B()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :cond_0
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 56
    .line 57
    const-string v0, "Event filter had no event name. Audience definition ignored. appId, audienceId, filterId"

    .line 58
    .line 59
    invoke-virtual {p0, v0, p1, p2, p3}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return v1

    .line 63
    :cond_1
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v3, Landroid/content/ContentValues;

    .line 68
    .line 69
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v4, "app_id"

    .line 73
    .line 74
    invoke-virtual {v3, v4, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    const-string v4, "audience_id"

    .line 82
    .line 83
    invoke-virtual {v3, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_2

    .line 91
    .line 92
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->x()I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    goto :goto_0

    .line 101
    :cond_2
    move-object p2, v2

    .line 102
    :goto_0
    const-string v4, "filter_id"

    .line 103
    .line 104
    invoke-virtual {v3, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 105
    .line 106
    .line 107
    const-string p2, "event_name"

    .line 108
    .line 109
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->B()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v3, p2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->I()Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eqz p2, :cond_3

    .line 121
    .line 122
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/j1;->F()Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    goto :goto_1

    .line 131
    :cond_3
    move-object p2, v2

    .line 132
    :goto_1
    const-string p3, "session_scoped"

    .line 133
    .line 134
    invoke-virtual {v3, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 135
    .line 136
    .line 137
    const-string p2, "data"

    .line 138
    .line 139
    invoke-virtual {v3, p2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 140
    .line 141
    .line 142
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    const-string p3, "event_filters"

    .line 147
    .line 148
    const/4 v0, 0x5

    .line 149
    invoke-virtual {p2, p3, v2, v3, v0}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 150
    .line 151
    .line 152
    move-result-wide p2

    .line 153
    const-wide/16 v2, -0x1

    .line 154
    .line 155
    cmp-long p2, p2, v2

    .line 156
    .line 157
    if-nez p2, :cond_4

    .line 158
    .line 159
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 164
    .line 165
    const-string p3, "Failed to insert event filter (got -1). appId"

    .line 166
    .line 167
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p2, v0, p3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 172
    .line 173
    .line 174
    goto :goto_2

    .line 175
    :catch_0
    move-exception p2

    .line 176
    goto :goto_3

    .line 177
    :cond_4
    :goto_2
    const/4 p0, 0x1

    .line 178
    return p0

    .line 179
    :goto_3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 188
    .line 189
    const-string p3, "Error storing event filter. appId"

    .line 190
    .line 191
    invoke-virtual {p0, p3, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    return v1
.end method

.method public final T(Ljava/lang/String;ILcom/google/android/gms/internal/measurement/m1;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->y()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    :cond_0
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 56
    .line 57
    const-string v0, "Property filter had no property name. Audience definition ignored. appId, audienceId, filterId"

    .line 58
    .line 59
    invoke-virtual {p0, v0, p1, p2, p3}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return v1

    .line 63
    :cond_1
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v3, Landroid/content/ContentValues;

    .line 68
    .line 69
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v4, "app_id"

    .line 73
    .line 74
    invoke-virtual {v3, v4, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    const-string v4, "audience_id"

    .line 82
    .line 83
    invoke-virtual {v3, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_2

    .line 91
    .line 92
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->t()I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    goto :goto_0

    .line 101
    :cond_2
    move-object p2, v2

    .line 102
    :goto_0
    const-string v4, "filter_id"

    .line 103
    .line 104
    invoke-virtual {v3, v4, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 105
    .line 106
    .line 107
    const-string p2, "property_name"

    .line 108
    .line 109
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->y()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v3, p2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->D()Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eqz p2, :cond_3

    .line 121
    .line 122
    invoke-virtual {p3}, Lcom/google/android/gms/internal/measurement/m1;->B()Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    goto :goto_1

    .line 131
    :cond_3
    move-object p2, v2

    .line 132
    :goto_1
    const-string p3, "session_scoped"

    .line 133
    .line 134
    invoke-virtual {v3, p3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 135
    .line 136
    .line 137
    const-string p2, "data"

    .line 138
    .line 139
    invoke-virtual {v3, p2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 140
    .line 141
    .line 142
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    const-string p3, "property_filters"

    .line 147
    .line 148
    const/4 v0, 0x5

    .line 149
    invoke-virtual {p2, p3, v2, v3, v0}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 150
    .line 151
    .line 152
    move-result-wide p2

    .line 153
    const-wide/16 v2, -0x1

    .line 154
    .line 155
    cmp-long p2, p2, v2

    .line 156
    .line 157
    if-nez p2, :cond_4

    .line 158
    .line 159
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 164
    .line 165
    const-string p3, "Failed to insert property filter (got -1). appId"

    .line 166
    .line 167
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p2, v0, p3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 172
    .line 173
    .line 174
    return v1

    .line 175
    :catch_0
    move-exception p2

    .line 176
    goto :goto_2

    .line 177
    :cond_4
    const/4 p0, 0x1

    .line 178
    return p0

    .line 179
    :goto_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 188
    .line 189
    const-string p3, "Error storing property filter. appId"

    .line 190
    .line 191
    invoke-virtual {p0, p3, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    return v1
.end method

.method public final U()Z
    .locals 1

    .line 1
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 2
    .line 3
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-string v0, "google_app_measurement.db"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final V()Ljava/lang/String;
    .locals 10

    .line 1
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 2
    .line 3
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 13
    .line 14
    sget-object p0, LRe/B2;->zzb:LRe/B2;

    .line 15
    .line 16
    invoke-virtual {p0}, LRe/B2;->a()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    sget-object v3, LRe/I;->R:LRe/S;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-virtual {v3, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Ljava/lang/Long;

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    new-instance v5, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v6, "(upload_type = "

    .line 35
    .line 36
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, " AND ABS(creation_timestamp - "

    .line 43
    .line 44
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v6, ") > "

    .line 51
    .line 52
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v3, ")"

    .line 59
    .line 60
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {p0}, LRe/B2;->a()I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    sget-object v7, LRe/I;->Q:LRe/S;

    .line 72
    .line 73
    invoke-virtual {v7, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Ljava/lang/Long;

    .line 78
    .line 79
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 80
    .line 81
    .line 82
    move-result-wide v7

    .line 83
    new-instance v4, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    const-string v9, "(upload_type != "

    .line 86
    .line 87
    invoke-direct {v4, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    const-string v0, "("

    .line 113
    .line 114
    const-string v1, " OR "

    .line 115
    .line 116
    invoke-static {v0, v5, v1, p0, v3}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
.end method

.method public final W(Ljava/lang/String;)J
    .locals 14

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "first_open_count"

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 20
    .line 21
    .line 22
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    :try_start_0
    const-string v4, "select first_open_count from app2 where app_id=?"

    .line 25
    .line 26
    filled-new-array {p1}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    const-wide/16 v6, -0x1

    .line 31
    .line 32
    invoke-virtual {p0, v6, v7, v4, v5}, LRe/o;->r(JLjava/lang/String;[Ljava/lang/String;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v4
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    cmp-long v8, v4, v6

    .line 37
    .line 38
    const-string v9, "app2"

    .line 39
    .line 40
    const-string v10, "app_id"

    .line 41
    .line 42
    if-nez v8, :cond_1

    .line 43
    .line 44
    :try_start_1
    new-instance v4, Landroid/content/ContentValues;

    .line 45
    .line 46
    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4, v10, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {v4, v0, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 58
    .line 59
    .line 60
    const-string v8, "previous_install_count"

    .line 61
    .line 62
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v4, v8, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 67
    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    const/4 v8, 0x5

    .line 71
    invoke-virtual {v1, v9, v5, v4, v8}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 72
    .line 73
    .line 74
    move-result-wide v4

    .line 75
    cmp-long v4, v4, v6

    .line 76
    .line 77
    if-nez v4, :cond_0

    .line 78
    .line 79
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 84
    .line 85
    const-string v5, "Failed to insert column (got -1). appId"

    .line 86
    .line 87
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    invoke-virtual {v4, v5, v8, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 95
    .line 96
    .line 97
    return-wide v6

    .line 98
    :catchall_0
    move-exception p0

    .line 99
    goto :goto_1

    .line 100
    :catch_0
    move-exception v4

    .line 101
    goto :goto_0

    .line 102
    :cond_0
    move-wide v4, v2

    .line 103
    :cond_1
    :try_start_2
    new-instance v8, Landroid/content/ContentValues;

    .line 104
    .line 105
    invoke-direct {v8}, Landroid/content/ContentValues;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v8, v10, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const-wide/16 v10, 0x1

    .line 112
    .line 113
    add-long/2addr v10, v4

    .line 114
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    invoke-virtual {v8, v0, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 119
    .line 120
    .line 121
    const-string v10, "app_id = ?"

    .line 122
    .line 123
    filled-new-array {p1}, [Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    invoke-virtual {v1, v9, v8, v10, v11}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    int-to-long v8, v8

    .line 132
    cmp-long v2, v8, v2

    .line 133
    .line 134
    if-nez v2, :cond_2

    .line 135
    .line 136
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 141
    .line 142
    const-string v3, "Failed to update column (got 0). appId"

    .line 143
    .line 144
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-virtual {v2, v3, v8, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 152
    .line 153
    .line 154
    return-wide v6

    .line 155
    :catch_1
    move-exception v2

    .line 156
    move-wide v12, v4

    .line 157
    move-object v4, v2

    .line 158
    move-wide v2, v12

    .line 159
    goto :goto_0

    .line 160
    :cond_2
    :try_start_3
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 164
    .line 165
    .line 166
    return-wide v4

    .line 167
    :goto_0
    :try_start_4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 172
    .line 173
    const-string v5, "Error inserting column. appId"

    .line 174
    .line 175
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p0, v5, p1, v0, v4}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 183
    .line 184
    .line 185
    return-wide v2

    .line 186
    :goto_1
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 187
    .line 188
    .line 189
    throw p0
.end method

.method public final X(Ljava/lang/String;[Ljava/lang/String;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {v0, p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-interface {v1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 22
    .line 23
    .line 24
    return-wide p0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    move-exception p2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :try_start_1
    new-instance p2, Landroid/database/sqlite/SQLiteException;

    .line 30
    .line 31
    const-string v0, "Database returned empty set"

    .line 32
    .line 33
    invoke-direct {p2, v0}, Landroid/database/sqlite/SQLiteException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p2
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    :goto_0
    :try_start_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 42
    .line 43
    const-string v0, "Database error"

    .line 44
    .line 45
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    :goto_1
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 52
    .line 53
    .line 54
    :cond_1
    throw p0
.end method

.method public final Y(J)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    filled-new-array {p1}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v1, v2, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 23
    .line 24
    .line 25
    move-result-object p1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    :try_start_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-nez p2, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p2, p2, LRe/m0;->H:LRe/o0;

    .line 37
    .line 38
    const-string v1, "No expired configs for apps with pending events"

    .line 39
    .line 40
    invoke-virtual {p2, v1}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    move-object v0, p1

    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception p2

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 p2, 0x0

    .line 53
    :try_start_2
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 57
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :catchall_1
    move-exception p0

    .line 62
    goto :goto_1

    .line 63
    :catch_1
    move-exception p2

    .line 64
    move-object p1, v0

    .line 65
    :goto_0
    :try_start_3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 70
    .line 71
    const-string v1, "Error selecting expired configs"

    .line 72
    .line 73
    invoke-virtual {p0, p2, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    .line 75
    .line 76
    if-eqz p1, :cond_1

    .line 77
    .line 78
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-object v0

    .line 82
    :goto_1
    if-eqz v0, :cond_2

    .line 83
    .line 84
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 85
    .line 86
    .line 87
    :cond_2
    throw p0
.end method

.method public final a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LRe/l4;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p0}, LRe/u1;->g()V

    .line 7
    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, LRe/Y3;->m()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    new-instance v3, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/4 v4, 0x3

    .line 21
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    move-object/from16 v6, p1

    .line 25
    .line 26
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    new-instance v5, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v7, "app_id=?"

    .line 32
    .line 33
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static/range {p2 .. p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v7
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    if-nez v7, :cond_0

    .line 41
    .line 42
    move-object/from16 v7, p2

    .line 43
    .line 44
    :try_start_1
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    const-string v8, " and origin=?"

    .line 48
    .line 49
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :catch_0
    move-exception v0

    .line 57
    move-object/from16 v12, p0

    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_0
    move-object/from16 v7, p2

    .line 62
    .line 63
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-nez v8, :cond_1

    .line 68
    .line 69
    new-instance v8, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v9, "*"

    .line 78
    .line 79
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    const-string v8, " and name glob ?"

    .line 90
    .line 91
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    new-array v8, v8, [Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    move-object v12, v3

    .line 105
    check-cast v12, [Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual/range {p0 .. p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    const-string v9, "user_attributes"

    .line 112
    .line 113
    const-string v3, "name"

    .line 114
    .line 115
    const-string v10, "set_timestamp"

    .line 116
    .line 117
    const-string v11, "value"

    .line 118
    .line 119
    const-string v13, "origin"

    .line 120
    .line 121
    filled-new-array {v3, v10, v11, v13}, [Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    const-string v15, "rowid"

    .line 130
    .line 131
    const-string v16, "1001"

    .line 132
    .line 133
    const/4 v13, 0x0

    .line 134
    const/4 v14, 0x0

    .line 135
    invoke-virtual/range {v8 .. v16}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 140
    .line 141
    .line 142
    move-result v3
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    if-nez v3, :cond_2

    .line 144
    .line 145
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 146
    .line 147
    .line 148
    return-object v1

    .line 149
    :cond_2
    :goto_1
    :try_start_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    const/16 v5, 0x3e8

    .line 154
    .line 155
    if-lt v3, v5, :cond_3

    .line 156
    .line 157
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 162
    .line 163
    const-string v3, "Read more than the max allowed user properties, ignoring excess"

    .line 164
    .line 165
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    invoke-virtual {v0, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_3
    const/4 v3, 0x0

    .line 174
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    const/4 v3, 0x1

    .line 179
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 180
    .line 181
    .line 182
    move-result-wide v9
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 183
    const/4 v3, 0x2

    .line 184
    move-object/from16 v12, p0

    .line 185
    .line 186
    :try_start_3
    invoke-virtual {v12, v2, v3}, LRe/o;->y(Landroid/database/Cursor;I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v11

    .line 190
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    if-nez v11, :cond_4

    .line 195
    .line 196
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 201
    .line 202
    const-string v5, "(2)Read invalid user property value, ignoring it"

    .line 203
    .line 204
    invoke-static {v6}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    invoke-virtual {v3, v5, v8, v7, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :catch_1
    move-exception v0

    .line 213
    goto :goto_4

    .line 214
    :cond_4
    new-instance v5, LRe/l4;

    .line 215
    .line 216
    invoke-direct/range {v5 .. v11}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    :goto_2
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 223
    .line 224
    .line 225
    move-result v3
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 226
    if-nez v3, :cond_5

    .line 227
    .line 228
    :goto_3
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 229
    .line 230
    .line 231
    return-object v1

    .line 232
    :cond_5
    move-object/from16 v6, p1

    .line 233
    .line 234
    goto :goto_1

    .line 235
    :catch_2
    move-exception v0

    .line 236
    move-object/from16 v12, p0

    .line 237
    .line 238
    move-object/from16 v7, p2

    .line 239
    .line 240
    :goto_4
    :try_start_4
    invoke-virtual {v12}, LRe/u1;->j()LRe/m0;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 245
    .line 246
    const-string v3, "(2)Error querying user properties"

    .line 247
    .line 248
    invoke-static/range {p1 .. p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    invoke-virtual {v1, v3, v4, v7, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 256
    .line 257
    if-eqz v2, :cond_6

    .line 258
    .line 259
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 260
    .line 261
    .line 262
    :cond_6
    return-object v0

    .line 263
    :goto_5
    if-eqz v2, :cond_7

    .line 264
    .line 265
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 266
    .line 267
    .line 268
    :cond_7
    throw v0
.end method

.method public final b0(Ljava/lang/Long;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    iget-object v1, v0, LRe/R0;->g:LRe/j;

    .line 10
    .line 11
    sget-object v2, LRe/I;->L0:LRe/S;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {v1, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, LRe/o;->U()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    :goto_0
    return-void

    .line 28
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v2, "SELECT COUNT(1) FROM upload_queue WHERE rowid = "

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, " AND retry_count =  2147483647 LIMIT 1"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p0, v1, v3}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    const-wide/16 v4, 0x0

    .line 52
    .line 53
    cmp-long v1, v1, v4

    .line 54
    .line 55
    if-lez v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v2, "The number of upload retries exceeds the limit. Will remain unchanged."

    .line 62
    .line 63
    iget-object v1, v1, LRe/m0;->j:LRe/o0;

    .line 64
    .line 65
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v2, v0, LRe/R0;->g:LRe/j;

    .line 73
    .line 74
    sget-object v4, LRe/I;->O0:LRe/S;

    .line 75
    .line 76
    invoke-virtual {v2, v3, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 88
    .line 89
    .line 90
    move-result-wide v2

    .line 91
    new-instance v0, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string v4, " SET retry_count = retry_count + 1, last_upload_timestamp = "

    .line 94
    .line 95
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    goto :goto_1

    .line 106
    :catch_0
    move-exception p1

    .line 107
    goto :goto_2

    .line 108
    :cond_3
    const-string v0, " SET retry_count = retry_count + 1 "

    .line 109
    .line 110
    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    const-string v3, "UPDATE upload_queue"

    .line 113
    .line 114
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v0, " WHERE rowid = "

    .line 121
    .line 122
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string p1, " AND retry_count < 2147483647"

    .line 129
    .line 130
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :goto_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    const-string v0, "Error incrementing retry count. error"

    .line 146
    .line 147
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 148
    .line 149
    invoke-virtual {p0, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final c0(Ljava/lang/String;LRe/y1;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 11
    .line 12
    .line 13
    new-instance v0, Landroid/content/ContentValues;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "app_id"

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string p1, "consent_state"

    .line 24
    .line 25
    invoke-virtual {p2}, LRe/y1;->l()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, p1, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget p1, p2, LRe/y1;->b:I

    .line 33
    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string p2, "consent_source"

    .line 39
    .line 40
    invoke-virtual {v0, p2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, LRe/o;->E(Landroid/content/ContentValues;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final d0(Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 6

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :try_start_0
    const-string v1, "select count(1) from audience_filter_values where app_id=?"

    .line 15
    .line 16
    filled-new-array {p1}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p0, v1, v2}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 25
    .line 26
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 27
    .line 28
    sget-object v3, LRe/I;->T:LRe/S;

    .line 29
    .line 30
    invoke-virtual {p0, p1, v3}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const/16 v3, 0x7d0

    .line 35
    .line 36
    invoke-static {v3, p0}, Ljava/lang/Math;->min(II)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-static {v3, p0}, Ljava/lang/Math;->max(II)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    int-to-long v4, p0

    .line 46
    cmp-long v1, v1, v4

    .line 47
    .line 48
    if-gtz v1, :cond_0

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-ge v3, v2, :cond_2

    .line 61
    .line 62
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/Integer;

    .line 67
    .line 68
    if-nez v2, :cond_1

    .line 69
    .line 70
    :goto_1
    return-void

    .line 71
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    add-int/lit8 v3, v3, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    const-string p2, ","

    .line 86
    .line 87
    invoke-static {p2, v1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    const-string v1, "("

    .line 92
    .line 93
    const-string v2, ")"

    .line 94
    .line 95
    invoke-static {v1, p2, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    const-string v1, "audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in "

    .line 100
    .line 101
    const-string v2, " order by rowid desc limit -1 offset ?)"

    .line 102
    .line 103
    invoke-static {v1, p2, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    filled-new-array {p1, p0}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    const-string p1, "audience_filter_values"

    .line 116
    .line 117
    invoke-virtual {v0, p1, p2, p0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :catch_0
    move-exception p2

    .line 122
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 131
    .line 132
    const-string v0, "Database error querying filters. appId"

    .line 133
    .line 134
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method public final e0(Ljava/lang/String;)J
    .locals 3

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    filled-new-array {p1}, [Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    const-string v2, "select count(1) from events where app_id=? and name not like \'!_%\' escape \'!\'"

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, v2, p1}, LRe/o;->r(JLjava/lang/String;[Ljava/lang/String;)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public final f0(Ljava/lang/String;Ljava/lang/String;)LRe/i;
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v8, v1, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static/range {p2 .. p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 15
    .line 16
    .line 17
    const/4 v9, 0x0

    .line 18
    :try_start_0
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 19
    .line 20
    .line 21
    move-result-object v10

    .line 22
    const-string v11, "conditional_properties"

    .line 23
    .line 24
    const-string v12, "origin"

    .line 25
    .line 26
    const-string v13, "value"

    .line 27
    .line 28
    const-string v14, "active"

    .line 29
    .line 30
    const-string v15, "trigger_event_name"

    .line 31
    .line 32
    const-string v16, "trigger_timeout"

    .line 33
    .line 34
    const-string v17, "timed_out_event"

    .line 35
    .line 36
    const-string v18, "creation_timestamp"

    .line 37
    .line 38
    const-string v19, "triggered_event"

    .line 39
    .line 40
    const-string v20, "triggered_timestamp"

    .line 41
    .line 42
    const-string v21, "time_to_live"

    .line 43
    .line 44
    const-string v22, "expired_event"

    .line 45
    .line 46
    filled-new-array/range {v12 .. v22}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v12

    .line 50
    const-string v13, "app_id=? and name=?"

    .line 51
    .line 52
    filled-new-array/range {p1 .. p2}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v14

    .line 56
    const/16 v17, 0x0

    .line 57
    .line 58
    const/4 v15, 0x0

    .line 59
    const/16 v16, 0x0

    .line 60
    .line 61
    invoke-virtual/range {v10 .. v17}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 62
    .line 63
    .line 64
    move-result-object v10
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 65
    :try_start_1
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 66
    .line 67
    .line 68
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    if-nez v0, :cond_0

    .line 70
    .line 71
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 72
    .line 73
    .line 74
    return-object v9

    .line 75
    :cond_0
    const/4 v0, 0x0

    .line 76
    :try_start_2
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-nez v2, :cond_1

    .line 81
    .line 82
    const-string v2, ""

    .line 83
    .line 84
    :cond_1
    move-object v13, v2

    .line 85
    goto :goto_0

    .line 86
    :catchall_0
    move-exception v0

    .line 87
    move-object v9, v10

    .line 88
    goto/16 :goto_4

    .line 89
    .line 90
    :catch_0
    move-exception v0

    .line 91
    move-object/from16 v6, p2

    .line 92
    .line 93
    goto/16 :goto_3

    .line 94
    .line 95
    :goto_0
    const/4 v2, 0x1

    .line 96
    invoke-virtual {v1, v10, v2}, LRe/o;->y(Landroid/database/Cursor;I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    const/4 v3, 0x2

    .line 101
    invoke-interface {v10, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_2

    .line 106
    .line 107
    move/from16 v17, v2

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_2
    move/from16 v17, v0

    .line 111
    .line 112
    :goto_1
    const/4 v0, 0x3

    .line 113
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v18

    .line 117
    const/4 v0, 0x4

    .line 118
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 119
    .line 120
    .line 121
    move-result-wide v20

    .line 122
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const/4 v2, 0x5

    .line 127
    invoke-interface {v10, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    sget-object v3, LRe/G;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 132
    .line 133
    invoke-virtual {v0, v2, v3}, LRe/j4;->v([BLandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    move-object/from16 v19, v0

    .line 138
    .line 139
    check-cast v19, LRe/G;

    .line 140
    .line 141
    const/4 v0, 0x6

    .line 142
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 143
    .line 144
    .line 145
    move-result-wide v15

    .line 146
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    const/4 v2, 0x7

    .line 151
    invoke-interface {v10, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v0, v2, v3}, LRe/j4;->v([BLandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    move-object/from16 v22, v0

    .line 160
    .line 161
    check-cast v22, LRe/G;

    .line 162
    .line 163
    const/16 v0, 0x8

    .line 164
    .line 165
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 166
    .line 167
    .line 168
    move-result-wide v6

    .line 169
    const/16 v0, 0x9

    .line 170
    .line 171
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 172
    .line 173
    .line 174
    move-result-wide v23

    .line 175
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    const/16 v2, 0xa

    .line 180
    .line 181
    invoke-interface {v10, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v0, v2, v3}, LRe/j4;->v([BLandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    move-object/from16 v25, v0

    .line 190
    .line 191
    check-cast v25, LRe/G;

    .line 192
    .line 193
    new-instance v14, LRe/i4;
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 194
    .line 195
    move-wide v3, v6

    .line 196
    move-object v7, v13

    .line 197
    move-object v2, v14

    .line 198
    move-object/from16 v6, p2

    .line 199
    .line 200
    :try_start_3
    invoke-direct/range {v2 .. v7}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    move-object v14, v2

    .line 204
    move-object v13, v7

    .line 205
    new-instance v11, LRe/i;

    .line 206
    .line 207
    move-object/from16 v12, p1

    .line 208
    .line 209
    invoke-direct/range {v11 .. v25}, LRe/i;-><init>(Ljava/lang/String;Ljava/lang/String;LRe/i4;JZLjava/lang/String;LRe/G;JLRe/G;JLRe/G;)V

    .line 210
    .line 211
    .line 212
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_3

    .line 217
    .line 218
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 223
    .line 224
    const-string v2, "Got multiple records for conditional property, expected one"

    .line 225
    .line 226
    invoke-static/range {p1 .. p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    iget-object v4, v8, LRe/R0;->y:LRe/f0;

    .line 231
    .line 232
    invoke-virtual {v4, v6}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-virtual {v0, v2, v3, v4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 237
    .line 238
    .line 239
    goto :goto_2

    .line 240
    :catch_1
    move-exception v0

    .line 241
    goto :goto_3

    .line 242
    :cond_3
    :goto_2
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 243
    .line 244
    .line 245
    return-object v11

    .line 246
    :catchall_1
    move-exception v0

    .line 247
    goto :goto_4

    .line 248
    :catch_2
    move-exception v0

    .line 249
    move-object/from16 v6, p2

    .line 250
    .line 251
    move-object v10, v9

    .line 252
    :goto_3
    :try_start_4
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 257
    .line 258
    const-string v2, "Error querying conditional property"

    .line 259
    .line 260
    invoke-static/range {p1 .. p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    iget-object v4, v8, LRe/R0;->y:LRe/f0;

    .line 265
    .line 266
    invoke-virtual {v4, v6}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    invoke-virtual {v1, v2, v3, v4, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 271
    .line 272
    .line 273
    if-eqz v10, :cond_4

    .line 274
    .line 275
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 276
    .line 277
    .line 278
    :cond_4
    return-object v9

    .line 279
    :goto_4
    if-eqz v9, :cond_5

    .line 280
    .line 281
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 282
    .line 283
    .line 284
    :cond_5
    throw v0
.end method

.method public final g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;
    .locals 28

    .line 1
    invoke-static/range {p2 .. p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static/range {p3 .. p3}, Lne/m;->e(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual/range {p0 .. p0}, LRe/u1;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p0 .. p0}, LRe/Y3;->m()V

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    const-string v6, "last_sampled_complex_event_id"

    .line 16
    .line 17
    const-string v7, "last_sampling_rate"

    .line 18
    .line 19
    const-string v1, "lifetime_count"

    .line 20
    .line 21
    const-string v2, "current_bundle_count"

    .line 22
    .line 23
    const-string v3, "last_fire_timestamp"

    .line 24
    .line 25
    const-string v4, "last_bundled_timestamp"

    .line 26
    .line 27
    const-string v5, "last_bundled_day"

    .line 28
    .line 29
    const-string v8, "last_exempt_from_sampling"

    .line 30
    .line 31
    const-string v9, "current_session_count"

    .line 32
    .line 33
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 42
    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const/4 v10, 0x0

    .line 50
    new-array v3, v10, [Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    move-object v4, v0

    .line 57
    check-cast v4, [Ljava/lang/String;

    .line 58
    .line 59
    const-string v5, "app_id=? and name=?"

    .line 60
    .line 61
    filled-new-array/range {p2 .. p3}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    const/4 v9, 0x0

    .line 66
    const/4 v7, 0x0

    .line 67
    const/4 v8, 0x0

    .line 68
    move-object/from16 v3, p1

    .line 69
    .line 70
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 71
    .line 72
    .line 73
    move-result-object v2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 74
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 75
    .line 76
    .line 77
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    if-nez v0, :cond_0

    .line 79
    .line 80
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 81
    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_0
    :try_start_2
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 85
    .line 86
    .line 87
    move-result-wide v14

    .line 88
    const/4 v0, 0x1

    .line 89
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 90
    .line 91
    .line 92
    move-result-wide v16

    .line 93
    const/4 v3, 0x2

    .line 94
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 95
    .line 96
    .line 97
    move-result-wide v20

    .line 98
    const/4 v3, 0x3

    .line 99
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    const-wide/16 v5, 0x0

    .line 104
    .line 105
    if-eqz v4, :cond_1

    .line 106
    .line 107
    move-wide/from16 v22, v5

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_1
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 111
    .line 112
    .line 113
    move-result-wide v3

    .line 114
    move-wide/from16 v22, v3

    .line 115
    .line 116
    :goto_0
    const/4 v3, 0x4

    .line 117
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_2

    .line 122
    .line 123
    move-object/from16 v24, v1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 127
    .line 128
    .line 129
    move-result-wide v3

    .line 130
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    move-object/from16 v24, v3

    .line 135
    .line 136
    :goto_1
    const/4 v3, 0x5

    .line 137
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    if-eqz v4, :cond_3

    .line 142
    .line 143
    move-object/from16 v25, v1

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_3
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 147
    .line 148
    .line 149
    move-result-wide v3

    .line 150
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    move-object/from16 v25, v3

    .line 155
    .line 156
    :goto_2
    const/4 v3, 0x6

    .line 157
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_4

    .line 162
    .line 163
    move-object/from16 v26, v1

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_4
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 167
    .line 168
    .line 169
    move-result-wide v3

    .line 170
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    move-object/from16 v26, v3

    .line 175
    .line 176
    :goto_3
    const/4 v3, 0x7

    .line 177
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-nez v4, :cond_6

    .line 182
    .line 183
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 184
    .line 185
    .line 186
    move-result-wide v3

    .line 187
    const-wide/16 v7, 0x1

    .line 188
    .line 189
    cmp-long v3, v3, v7

    .line 190
    .line 191
    if-nez v3, :cond_5

    .line 192
    .line 193
    move v10, v0

    .line 194
    :cond_5
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    move-object/from16 v27, v0

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :catchall_0
    move-exception v0

    .line 202
    move-object v1, v2

    .line 203
    goto :goto_8

    .line 204
    :catch_0
    move-exception v0

    .line 205
    goto :goto_7

    .line 206
    :cond_6
    move-object/from16 v27, v1

    .line 207
    .line 208
    :goto_4
    const/16 v0, 0x8

    .line 209
    .line 210
    invoke-interface {v2, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_7

    .line 215
    .line 216
    :goto_5
    move-wide/from16 v18, v5

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_7
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 220
    .line 221
    .line 222
    move-result-wide v5

    .line 223
    goto :goto_5

    .line 224
    :goto_6
    new-instance v11, LRe/C;

    .line 225
    .line 226
    move-object/from16 v12, p2

    .line 227
    .line 228
    move-object/from16 v13, p3

    .line 229
    .line 230
    invoke-direct/range {v11 .. v27}, LRe/C;-><init>(Ljava/lang/String;Ljava/lang/String;JJJJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V

    .line 231
    .line 232
    .line 233
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_8

    .line 238
    .line 239
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 244
    .line 245
    const-string v3, "Got multiple records for event aggregates, expected one. appId"

    .line 246
    .line 247
    invoke-static/range {p2 .. p2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    invoke-virtual {v0, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 252
    .line 253
    .line 254
    :cond_8
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 255
    .line 256
    .line 257
    return-object v11

    .line 258
    :catchall_1
    move-exception v0

    .line 259
    goto :goto_8

    .line 260
    :catch_1
    move-exception v0

    .line 261
    move-object v2, v1

    .line 262
    :goto_7
    :try_start_3
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 267
    .line 268
    const-string v4, "Error querying events. appId"

    .line 269
    .line 270
    invoke-static/range {p2 .. p2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    move-object/from16 v6, p0

    .line 275
    .line 276
    iget-object v6, v6, LRe/u1;->a:LRe/R0;

    .line 277
    .line 278
    iget-object v6, v6, LRe/R0;->y:LRe/f0;

    .line 279
    .line 280
    move-object/from16 v13, p3

    .line 281
    .line 282
    invoke-virtual {v6, v13}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    invoke-virtual {v3, v4, v5, v6, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 287
    .line 288
    .line 289
    if-eqz v2, :cond_9

    .line 290
    .line 291
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 292
    .line 293
    .line 294
    :cond_9
    return-object v1

    .line 295
    :goto_8
    if-eqz v1, :cond_a

    .line 296
    .line 297
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 298
    .line 299
    .line 300
    :cond_a
    throw v0
.end method

.method public final h0(Ljava/lang/String;)LRe/P;
    .locals 51

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-object v0, v1, LRe/T3;->b:LRe/c4;

    .line 6
    .line 7
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    :try_start_0
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    const-string v5, "apps"

    .line 22
    .line 23
    const-string v6, "app_instance_id"

    .line 24
    .line 25
    const-string v7, "gmp_app_id"

    .line 26
    .line 27
    const-string v8, "resettable_device_id_hash"

    .line 28
    .line 29
    const-string v9, "last_bundle_index"

    .line 30
    .line 31
    const-string v10, "last_bundle_start_timestamp"

    .line 32
    .line 33
    const-string v11, "last_bundle_end_timestamp"

    .line 34
    .line 35
    const-string v12, "app_version"

    .line 36
    .line 37
    const-string v13, "app_store"

    .line 38
    .line 39
    const-string v14, "gmp_version"

    .line 40
    .line 41
    const-string v15, "dev_cert_hash"

    .line 42
    .line 43
    const-string v16, "measurement_enabled"

    .line 44
    .line 45
    const-string v17, "day"

    .line 46
    .line 47
    const-string v18, "daily_public_events_count"

    .line 48
    .line 49
    const-string v19, "daily_events_count"

    .line 50
    .line 51
    const-string v20, "daily_conversions_count"

    .line 52
    .line 53
    const-string v21, "config_fetched_time"

    .line 54
    .line 55
    const-string v22, "failed_config_fetch_time"

    .line 56
    .line 57
    const-string v23, "app_version_int"

    .line 58
    .line 59
    const-string v24, "firebase_instance_id"

    .line 60
    .line 61
    const-string v25, "daily_error_events_count"

    .line 62
    .line 63
    const-string v26, "daily_realtime_events_count"

    .line 64
    .line 65
    const-string v27, "health_monitor_sample"

    .line 66
    .line 67
    const-string v28, "android_id"

    .line 68
    .line 69
    const-string v29, "adid_reporting_enabled"

    .line 70
    .line 71
    const-string v30, "admob_app_id"

    .line 72
    .line 73
    const-string v31, "dynamite_version"

    .line 74
    .line 75
    const-string v32, "safelisted_events"

    .line 76
    .line 77
    const-string v33, "ga_app_id"

    .line 78
    .line 79
    const-string v34, "session_stitching_token"

    .line 80
    .line 81
    const-string v35, "sgtm_upload_enabled"

    .line 82
    .line 83
    const-string v36, "target_os_version"

    .line 84
    .line 85
    const-string v37, "session_stitching_token_hash"

    .line 86
    .line 87
    const-string v38, "ad_services_version"

    .line 88
    .line 89
    const-string v39, "unmatched_first_open_without_ad_id"

    .line 90
    .line 91
    const-string v40, "npa_metadata_value"

    .line 92
    .line 93
    const-string v41, "attribution_eligibility_status"

    .line 94
    .line 95
    const-string v42, "sgtm_preview_key"

    .line 96
    .line 97
    const-string v43, "dma_consent_state"

    .line 98
    .line 99
    const-string v44, "daily_realtime_dcu_count"

    .line 100
    .line 101
    const-string v45, "bundle_delivery_index"

    .line 102
    .line 103
    const-string v46, "serialized_npa_metadata"

    .line 104
    .line 105
    const-string v47, "unmatched_pfo"

    .line 106
    .line 107
    const-string v48, "unmatched_uwa"

    .line 108
    .line 109
    const-string v49, "ad_campaign_info"

    .line 110
    .line 111
    const-string v50, "client_upload_eligibility"

    .line 112
    .line 113
    filled-new-array/range {v6 .. v50}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    const-string v7, "app_id=?"

    .line 118
    .line 119
    filled-new-array {v2}, [Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    const/4 v11, 0x0

    .line 124
    const/4 v9, 0x0

    .line 125
    const/4 v10, 0x0

    .line 126
    invoke-virtual/range {v4 .. v11}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 127
    .line 128
    .line 129
    move-result-object v4
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 130
    :try_start_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    .line 131
    .line 132
    .line 133
    move-result v5
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    if-nez v5, :cond_0

    .line 135
    .line 136
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 137
    .line 138
    .line 139
    return-object v3

    .line 140
    :cond_0
    :try_start_2
    new-instance v5, LRe/P;

    .line 141
    .line 142
    iget-object v6, v0, LRe/c4;->x:LRe/R0;

    .line 143
    .line 144
    invoke-direct {v5, v6, v2}, LRe/P;-><init>(LRe/R0;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object v6, v5, LRe/P;->a:LRe/R0;

    .line 148
    .line 149
    invoke-virtual {v0, v2}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    sget-object v8, LRe/y1$a;->zzb:LRe/y1$a;

    .line 154
    .line 155
    invoke-virtual {v7, v8}, LRe/y1;->i(LRe/y1$a;)Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    const/4 v9, 0x0

    .line 160
    if-eqz v7, :cond_1

    .line 161
    .line 162
    invoke-interface {v4, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    invoke-virtual {v5, v7}, LRe/P;->q(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :catchall_0
    move-exception v0

    .line 171
    move-object v3, v4

    .line 172
    goto/16 :goto_15

    .line 173
    .line 174
    :catch_0
    move-exception v0

    .line 175
    goto/16 :goto_14

    .line 176
    .line 177
    :cond_1
    :goto_0
    const/4 v7, 0x1

    .line 178
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    invoke-virtual {v5, v10}, LRe/P;->C(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v2}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    sget-object v11, LRe/y1$a;->zza:LRe/y1$a;

    .line 190
    .line 191
    invoke-virtual {v10, v11}, LRe/y1;->i(LRe/y1$a;)Z

    .line 192
    .line 193
    .line 194
    move-result v10

    .line 195
    if-eqz v10, :cond_2

    .line 196
    .line 197
    const/4 v10, 0x2

    .line 198
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v10

    .line 202
    invoke-virtual {v5, v10}, LRe/P;->G(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :cond_2
    const/4 v10, 0x3

    .line 206
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 207
    .line 208
    .line 209
    move-result-wide v10

    .line 210
    invoke-virtual {v5, v10, v11}, LRe/P;->Q(J)V

    .line 211
    .line 212
    .line 213
    const/4 v10, 0x4

    .line 214
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 215
    .line 216
    .line 217
    move-result-wide v10

    .line 218
    invoke-virtual {v5, v10, v11}, LRe/P;->R(J)V

    .line 219
    .line 220
    .line 221
    const/4 v10, 0x5

    .line 222
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 223
    .line 224
    .line 225
    move-result-wide v10

    .line 226
    invoke-virtual {v5, v10, v11}, LRe/P;->P(J)V

    .line 227
    .line 228
    .line 229
    const/4 v10, 0x6

    .line 230
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v10

    .line 234
    invoke-virtual {v5, v10}, LRe/P;->x(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    const/4 v10, 0x7

    .line 238
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v10

    .line 242
    invoke-virtual {v5, v10}, LRe/P;->u(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    const/16 v10, 0x8

    .line 246
    .line 247
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 248
    .line 249
    .line 250
    move-result-wide v10

    .line 251
    invoke-virtual {v5, v10, v11}, LRe/P;->M(J)V

    .line 252
    .line 253
    .line 254
    const/16 v10, 0x9

    .line 255
    .line 256
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 257
    .line 258
    .line 259
    move-result-wide v10

    .line 260
    invoke-virtual {v5, v10, v11}, LRe/P;->J(J)V

    .line 261
    .line 262
    .line 263
    const/16 v10, 0xa

    .line 264
    .line 265
    invoke-interface {v4, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 266
    .line 267
    .line 268
    move-result v11

    .line 269
    if-nez v11, :cond_4

    .line 270
    .line 271
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 272
    .line 273
    .line 274
    move-result v10

    .line 275
    if-eqz v10, :cond_3

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :cond_3
    move v10, v9

    .line 279
    goto :goto_2

    .line 280
    :cond_4
    :goto_1
    move v10, v7

    .line 281
    :goto_2
    invoke-virtual {v5, v10}, LRe/P;->r(Z)V

    .line 282
    .line 283
    .line 284
    const/16 v10, 0xb

    .line 285
    .line 286
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 287
    .line 288
    .line 289
    move-result-wide v10

    .line 290
    invoke-virtual {v5, v10, v11}, LRe/P;->I(J)V

    .line 291
    .line 292
    .line 293
    const/16 v10, 0xc

    .line 294
    .line 295
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 296
    .line 297
    .line 298
    move-result-wide v10

    .line 299
    invoke-virtual {v5, v10, v11}, LRe/P;->F(J)V

    .line 300
    .line 301
    .line 302
    const/16 v10, 0xd

    .line 303
    .line 304
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 305
    .line 306
    .line 307
    move-result-wide v10

    .line 308
    invoke-virtual {v5, v10, v11}, LRe/P;->D(J)V

    .line 309
    .line 310
    .line 311
    const/16 v10, 0xe

    .line 312
    .line 313
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 314
    .line 315
    .line 316
    move-result-wide v10

    .line 317
    invoke-virtual {v5, v10, v11}, LRe/P;->z(J)V

    .line 318
    .line 319
    .line 320
    const/16 v10, 0xf

    .line 321
    .line 322
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 323
    .line 324
    .line 325
    move-result-wide v10

    .line 326
    invoke-virtual {v5, v10, v11}, LRe/P;->w(J)V

    .line 327
    .line 328
    .line 329
    const/16 v10, 0x10

    .line 330
    .line 331
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 332
    .line 333
    .line 334
    move-result-wide v10

    .line 335
    invoke-virtual {v5, v10, v11}, LRe/P;->L(J)V

    .line 336
    .line 337
    .line 338
    const/16 v10, 0x11

    .line 339
    .line 340
    invoke-interface {v4, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 341
    .line 342
    .line 343
    move-result v11

    .line 344
    if-eqz v11, :cond_5

    .line 345
    .line 346
    const-wide/32 v10, -0x80000000

    .line 347
    .line 348
    .line 349
    goto :goto_3

    .line 350
    :cond_5
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 351
    .line 352
    .line 353
    move-result v10

    .line 354
    int-to-long v10, v10

    .line 355
    :goto_3
    invoke-virtual {v5, v10, v11}, LRe/P;->p(J)V

    .line 356
    .line 357
    .line 358
    const/16 v10, 0x12

    .line 359
    .line 360
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v10

    .line 364
    invoke-virtual {v5, v10}, LRe/P;->A(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    const/16 v10, 0x13

    .line 368
    .line 369
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 370
    .line 371
    .line 372
    move-result-wide v10

    .line 373
    invoke-virtual {v5, v10, v11}, LRe/P;->B(J)V

    .line 374
    .line 375
    .line 376
    const/16 v10, 0x14

    .line 377
    .line 378
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 379
    .line 380
    .line 381
    move-result-wide v10

    .line 382
    invoke-virtual {v5, v10, v11}, LRe/P;->H(J)V

    .line 383
    .line 384
    .line 385
    const/16 v10, 0x15

    .line 386
    .line 387
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v10

    .line 391
    invoke-virtual {v5, v10}, LRe/P;->E(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    const/16 v10, 0x17

    .line 395
    .line 396
    invoke-interface {v4, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 397
    .line 398
    .line 399
    move-result v11

    .line 400
    if-nez v11, :cond_7

    .line 401
    .line 402
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 403
    .line 404
    .line 405
    move-result v10

    .line 406
    if-eqz v10, :cond_6

    .line 407
    .line 408
    goto :goto_4

    .line 409
    :cond_6
    move v10, v9

    .line 410
    goto :goto_5

    .line 411
    :cond_7
    :goto_4
    move v10, v7

    .line 412
    :goto_5
    iget-object v11, v6, LRe/R0;->k:LRe/O0;

    .line 413
    .line 414
    invoke-static {v11}, LRe/R0;->h(LRe/x1;)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v11}, LRe/O0;->g()V

    .line 418
    .line 419
    .line 420
    iget-boolean v11, v5, LRe/P;->R:Z

    .line 421
    .line 422
    iget-boolean v12, v5, LRe/P;->p:Z

    .line 423
    .line 424
    if-eq v12, v10, :cond_8

    .line 425
    .line 426
    move v12, v7

    .line 427
    goto :goto_6

    .line 428
    :cond_8
    move v12, v9

    .line 429
    :goto_6
    or-int/2addr v11, v12

    .line 430
    iput-boolean v11, v5, LRe/P;->R:Z

    .line 431
    .line 432
    iput-boolean v10, v5, LRe/P;->p:Z

    .line 433
    .line 434
    const/16 v10, 0x18

    .line 435
    .line 436
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v10

    .line 440
    invoke-virtual {v5, v10}, LRe/P;->b(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    const/16 v10, 0x19

    .line 444
    .line 445
    invoke-interface {v4, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 446
    .line 447
    .line 448
    move-result v11

    .line 449
    if-eqz v11, :cond_9

    .line 450
    .line 451
    const-wide/16 v10, 0x0

    .line 452
    .line 453
    goto :goto_7

    .line 454
    :cond_9
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 455
    .line 456
    .line 457
    move-result-wide v10

    .line 458
    :goto_7
    invoke-virtual {v5, v10, v11}, LRe/P;->K(J)V

    .line 459
    .line 460
    .line 461
    const/16 v10, 0x1a

    .line 462
    .line 463
    invoke-interface {v4, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 464
    .line 465
    .line 466
    move-result v11

    .line 467
    if-nez v11, :cond_a

    .line 468
    .line 469
    invoke-interface {v4, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v10

    .line 473
    const-string v11, ","

    .line 474
    .line 475
    const/4 v12, -0x1

    .line 476
    invoke-virtual {v10, v11, v12}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v10

    .line 480
    invoke-static {v10}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 481
    .line 482
    .line 483
    move-result-object v10

    .line 484
    invoke-virtual {v5, v10}, LRe/P;->c(Ljava/util/List;)V

    .line 485
    .line 486
    .line 487
    :cond_a
    invoke-virtual {v0, v2}, LRe/c4;->M(Ljava/lang/String;)LRe/y1;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-virtual {v0, v8}, LRe/y1;->i(LRe/y1$a;)Z

    .line 492
    .line 493
    .line 494
    move-result v0

    .line 495
    if-eqz v0, :cond_b

    .line 496
    .line 497
    const/16 v0, 0x1c

    .line 498
    .line 499
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    iget-object v8, v6, LRe/R0;->k:LRe/O0;

    .line 504
    .line 505
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 509
    .line 510
    .line 511
    iget-boolean v8, v5, LRe/P;->R:Z

    .line 512
    .line 513
    iget-object v10, v5, LRe/P;->u:Ljava/lang/String;

    .line 514
    .line 515
    invoke-static {v10, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    move-result v10

    .line 519
    xor-int/2addr v10, v7

    .line 520
    or-int/2addr v8, v10

    .line 521
    iput-boolean v8, v5, LRe/P;->R:Z

    .line 522
    .line 523
    iput-object v0, v5, LRe/P;->u:Ljava/lang/String;

    .line 524
    .line 525
    :cond_b
    const/16 v0, 0x1d

    .line 526
    .line 527
    invoke-interface {v4, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 528
    .line 529
    .line 530
    move-result v8

    .line 531
    if-nez v8, :cond_c

    .line 532
    .line 533
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 534
    .line 535
    .line 536
    move-result v0

    .line 537
    if-eqz v0, :cond_c

    .line 538
    .line 539
    move v0, v7

    .line 540
    goto :goto_8

    .line 541
    :cond_c
    move v0, v9

    .line 542
    :goto_8
    iget-object v8, v6, LRe/R0;->k:LRe/O0;

    .line 543
    .line 544
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 548
    .line 549
    .line 550
    iget-boolean v8, v5, LRe/P;->R:Z

    .line 551
    .line 552
    iget-boolean v10, v5, LRe/P;->v:Z

    .line 553
    .line 554
    if-eq v10, v0, :cond_d

    .line 555
    .line 556
    move v10, v7

    .line 557
    goto :goto_9

    .line 558
    :cond_d
    move v10, v9

    .line 559
    :goto_9
    or-int/2addr v8, v10

    .line 560
    iput-boolean v8, v5, LRe/P;->R:Z

    .line 561
    .line 562
    iput-boolean v0, v5, LRe/P;->v:Z

    .line 563
    .line 564
    const/16 v0, 0x27

    .line 565
    .line 566
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 567
    .line 568
    .line 569
    move-result-wide v10

    .line 570
    invoke-virtual {v5, v10, v11}, LRe/P;->O(J)V

    .line 571
    .line 572
    .line 573
    const/16 v0, 0x24

    .line 574
    .line 575
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    iget-object v8, v6, LRe/R0;->k:LRe/O0;

    .line 580
    .line 581
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 585
    .line 586
    .line 587
    iget-boolean v8, v5, LRe/P;->R:Z

    .line 588
    .line 589
    iget-object v10, v5, LRe/P;->D:Ljava/lang/String;

    .line 590
    .line 591
    if-eq v10, v0, :cond_e

    .line 592
    .line 593
    move v10, v7

    .line 594
    goto :goto_a

    .line 595
    :cond_e
    move v10, v9

    .line 596
    :goto_a
    or-int/2addr v8, v10

    .line 597
    iput-boolean v8, v5, LRe/P;->R:Z

    .line 598
    .line 599
    iput-object v0, v5, LRe/P;->D:Ljava/lang/String;

    .line 600
    .line 601
    const/16 v0, 0x1e

    .line 602
    .line 603
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 604
    .line 605
    .line 606
    move-result-wide v10

    .line 607
    invoke-virtual {v5, v10, v11}, LRe/P;->T(J)V

    .line 608
    .line 609
    .line 610
    const/16 v0, 0x1f

    .line 611
    .line 612
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 613
    .line 614
    .line 615
    move-result-wide v10

    .line 616
    invoke-virtual {v5, v10, v11}, LRe/P;->S(J)V

    .line 617
    .line 618
    .line 619
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 620
    .line 621
    .line 622
    iget-object v0, v1, LRe/u1;->a:LRe/R0;

    .line 623
    .line 624
    :try_start_3
    iget-object v8, v0, LRe/R0;->g:LRe/j;

    .line 625
    .line 626
    sget-object v10, LRe/I;->U0:LRe/S;

    .line 627
    .line 628
    invoke-virtual {v8, v2, v10}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 629
    .line 630
    .line 631
    move-result v8

    .line 632
    if-eqz v8, :cond_10

    .line 633
    .line 634
    const/16 v8, 0x20

    .line 635
    .line 636
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 637
    .line 638
    .line 639
    move-result v8

    .line 640
    iget-object v10, v6, LRe/R0;->k:LRe/O0;

    .line 641
    .line 642
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 646
    .line 647
    .line 648
    iget-boolean v10, v5, LRe/P;->R:Z

    .line 649
    .line 650
    iget v11, v5, LRe/P;->y:I

    .line 651
    .line 652
    if-eq v11, v8, :cond_f

    .line 653
    .line 654
    move v11, v7

    .line 655
    goto :goto_b

    .line 656
    :cond_f
    move v11, v9

    .line 657
    :goto_b
    or-int/2addr v10, v11

    .line 658
    iput-boolean v10, v5, LRe/P;->R:Z

    .line 659
    .line 660
    iput v8, v5, LRe/P;->y:I

    .line 661
    .line 662
    const/16 v8, 0x23

    .line 663
    .line 664
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 665
    .line 666
    .line 667
    move-result-wide v10

    .line 668
    invoke-virtual {v5, v10, v11}, LRe/P;->t(J)V

    .line 669
    .line 670
    .line 671
    :cond_10
    const/16 v8, 0x21

    .line 672
    .line 673
    invoke-interface {v4, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 674
    .line 675
    .line 676
    move-result v10

    .line 677
    if-nez v10, :cond_11

    .line 678
    .line 679
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 680
    .line 681
    .line 682
    move-result v8

    .line 683
    if-eqz v8, :cond_11

    .line 684
    .line 685
    move v8, v7

    .line 686
    goto :goto_c

    .line 687
    :cond_11
    move v8, v9

    .line 688
    :goto_c
    iget-object v10, v6, LRe/R0;->k:LRe/O0;

    .line 689
    .line 690
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 694
    .line 695
    .line 696
    iget-boolean v10, v5, LRe/P;->R:Z

    .line 697
    .line 698
    iget-boolean v11, v5, LRe/P;->z:Z

    .line 699
    .line 700
    if-eq v11, v8, :cond_12

    .line 701
    .line 702
    move v11, v7

    .line 703
    goto :goto_d

    .line 704
    :cond_12
    move v11, v9

    .line 705
    :goto_d
    or-int/2addr v10, v11

    .line 706
    iput-boolean v10, v5, LRe/P;->R:Z

    .line 707
    .line 708
    iput-boolean v8, v5, LRe/P;->z:Z

    .line 709
    .line 710
    const/16 v8, 0x22

    .line 711
    .line 712
    invoke-interface {v4, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 713
    .line 714
    .line 715
    move-result v10

    .line 716
    if-eqz v10, :cond_13

    .line 717
    .line 718
    move-object v8, v3

    .line 719
    goto :goto_f

    .line 720
    :cond_13
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 721
    .line 722
    .line 723
    move-result v8

    .line 724
    if-eqz v8, :cond_14

    .line 725
    .line 726
    move v8, v7

    .line 727
    goto :goto_e

    .line 728
    :cond_14
    move v8, v9

    .line 729
    :goto_e
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 730
    .line 731
    .line 732
    move-result-object v8

    .line 733
    :goto_f
    iget-object v10, v6, LRe/R0;->k:LRe/O0;

    .line 734
    .line 735
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 736
    .line 737
    .line 738
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 739
    .line 740
    .line 741
    iget-boolean v10, v5, LRe/P;->R:Z

    .line 742
    .line 743
    iget-object v11, v5, LRe/P;->r:Ljava/lang/Boolean;

    .line 744
    .line 745
    invoke-static {v11, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    move-result v11

    .line 749
    xor-int/2addr v11, v7

    .line 750
    or-int/2addr v10, v11

    .line 751
    iput-boolean v10, v5, LRe/P;->R:Z

    .line 752
    .line 753
    iput-object v8, v5, LRe/P;->r:Ljava/lang/Boolean;

    .line 754
    .line 755
    const/16 v8, 0x25

    .line 756
    .line 757
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 758
    .line 759
    .line 760
    move-result v8

    .line 761
    invoke-virtual {v5, v8}, LRe/P;->v(I)V

    .line 762
    .line 763
    .line 764
    const/16 v8, 0x26

    .line 765
    .line 766
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 767
    .line 768
    .line 769
    move-result v8

    .line 770
    invoke-virtual {v5, v8}, LRe/P;->s(I)V

    .line 771
    .line 772
    .line 773
    const/16 v8, 0x28

    .line 774
    .line 775
    invoke-interface {v4, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 776
    .line 777
    .line 778
    move-result v10

    .line 779
    if-eqz v10, :cond_15

    .line 780
    .line 781
    const-string v8, ""

    .line 782
    .line 783
    goto :goto_10

    .line 784
    :cond_15
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object v8

    .line 788
    invoke-static {v8}, Lne/m;->h(Ljava/lang/Object;)V

    .line 789
    .line 790
    .line 791
    :goto_10
    iget-object v10, v6, LRe/R0;->k:LRe/O0;

    .line 792
    .line 793
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 797
    .line 798
    .line 799
    iget-boolean v10, v5, LRe/P;->R:Z

    .line 800
    .line 801
    iget-object v11, v5, LRe/P;->H:Ljava/lang/String;

    .line 802
    .line 803
    if-eq v11, v8, :cond_16

    .line 804
    .line 805
    move v11, v7

    .line 806
    goto :goto_11

    .line 807
    :cond_16
    move v11, v9

    .line 808
    :goto_11
    or-int/2addr v10, v11

    .line 809
    iput-boolean v10, v5, LRe/P;->R:Z

    .line 810
    .line 811
    iput-object v8, v5, LRe/P;->H:Ljava/lang/String;

    .line 812
    .line 813
    const/16 v8, 0x29

    .line 814
    .line 815
    invoke-interface {v4, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 816
    .line 817
    .line 818
    move-result v10

    .line 819
    if-nez v10, :cond_17

    .line 820
    .line 821
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 822
    .line 823
    .line 824
    move-result-wide v10

    .line 825
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 826
    .line 827
    .line 828
    move-result-object v8

    .line 829
    iget-object v10, v6, LRe/R0;->k:LRe/O0;

    .line 830
    .line 831
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 832
    .line 833
    .line 834
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 835
    .line 836
    .line 837
    iget-boolean v10, v5, LRe/P;->R:Z

    .line 838
    .line 839
    iget-object v11, v5, LRe/P;->A:Ljava/lang/Long;

    .line 840
    .line 841
    invoke-static {v11, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    move-result v11

    .line 845
    xor-int/2addr v11, v7

    .line 846
    or-int/2addr v10, v11

    .line 847
    iput-boolean v10, v5, LRe/P;->R:Z

    .line 848
    .line 849
    iput-object v8, v5, LRe/P;->A:Ljava/lang/Long;

    .line 850
    .line 851
    :cond_17
    const/16 v8, 0x2a

    .line 852
    .line 853
    invoke-interface {v4, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 854
    .line 855
    .line 856
    move-result v10

    .line 857
    if-nez v10, :cond_18

    .line 858
    .line 859
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 860
    .line 861
    .line 862
    move-result-wide v10

    .line 863
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 864
    .line 865
    .line 866
    move-result-object v8

    .line 867
    iget-object v10, v6, LRe/R0;->k:LRe/O0;

    .line 868
    .line 869
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 870
    .line 871
    .line 872
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 873
    .line 874
    .line 875
    iget-boolean v10, v5, LRe/P;->R:Z

    .line 876
    .line 877
    iget-object v11, v5, LRe/P;->B:Ljava/lang/Long;

    .line 878
    .line 879
    invoke-static {v11, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 880
    .line 881
    .line 882
    move-result v11

    .line 883
    xor-int/2addr v11, v7

    .line 884
    or-int/2addr v10, v11

    .line 885
    iput-boolean v10, v5, LRe/P;->R:Z

    .line 886
    .line 887
    iput-object v8, v5, LRe/P;->B:Ljava/lang/Long;

    .line 888
    .line 889
    :cond_18
    const/16 v8, 0x2b

    .line 890
    .line 891
    invoke-interface {v4, v8}, Landroid/database/Cursor;->getBlob(I)[B

    .line 892
    .line 893
    .line 894
    move-result-object v8

    .line 895
    iget-object v10, v6, LRe/R0;->k:LRe/O0;

    .line 896
    .line 897
    invoke-static {v10}, LRe/R0;->h(LRe/x1;)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v10}, LRe/O0;->g()V

    .line 901
    .line 902
    .line 903
    iget-boolean v10, v5, LRe/P;->R:Z

    .line 904
    .line 905
    iget-object v11, v5, LRe/P;->I:[B

    .line 906
    .line 907
    if-eq v11, v8, :cond_19

    .line 908
    .line 909
    move v11, v7

    .line 910
    goto :goto_12

    .line 911
    :cond_19
    move v11, v9

    .line 912
    :goto_12
    or-int/2addr v10, v11

    .line 913
    iput-boolean v10, v5, LRe/P;->R:Z

    .line 914
    .line 915
    iput-object v8, v5, LRe/P;->I:[B

    .line 916
    .line 917
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 918
    .line 919
    sget-object v8, LRe/I;->O0:LRe/S;

    .line 920
    .line 921
    invoke-virtual {v0, v2, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 922
    .line 923
    .line 924
    move-result v0

    .line 925
    if-eqz v0, :cond_1b

    .line 926
    .line 927
    const/16 v0, 0x2c

    .line 928
    .line 929
    invoke-interface {v4, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 930
    .line 931
    .line 932
    move-result v8

    .line 933
    if-nez v8, :cond_1b

    .line 934
    .line 935
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 936
    .line 937
    .line 938
    move-result v0

    .line 939
    iget-object v8, v6, LRe/R0;->k:LRe/O0;

    .line 940
    .line 941
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 942
    .line 943
    .line 944
    invoke-virtual {v8}, LRe/O0;->g()V

    .line 945
    .line 946
    .line 947
    iget-boolean v8, v5, LRe/P;->R:Z

    .line 948
    .line 949
    iget v10, v5, LRe/P;->J:I

    .line 950
    .line 951
    if-eq v10, v0, :cond_1a

    .line 952
    .line 953
    goto :goto_13

    .line 954
    :cond_1a
    move v7, v9

    .line 955
    :goto_13
    or-int/2addr v7, v8

    .line 956
    iput-boolean v7, v5, LRe/P;->R:Z

    .line 957
    .line 958
    iput v0, v5, LRe/P;->J:I

    .line 959
    .line 960
    :cond_1b
    iget-object v0, v6, LRe/R0;->k:LRe/O0;

    .line 961
    .line 962
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 963
    .line 964
    .line 965
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 966
    .line 967
    .line 968
    iput-boolean v9, v5, LRe/P;->R:Z

    .line 969
    .line 970
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 971
    .line 972
    .line 973
    move-result v0

    .line 974
    if-eqz v0, :cond_1c

    .line 975
    .line 976
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 981
    .line 982
    const-string v6, "Got multiple records for app, expected one. appId"

    .line 983
    .line 984
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 985
    .line 986
    .line 987
    move-result-object v7

    .line 988
    invoke-virtual {v0, v7, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 989
    .line 990
    .line 991
    :cond_1c
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 992
    .line 993
    .line 994
    return-object v5

    .line 995
    :catchall_1
    move-exception v0

    .line 996
    goto :goto_15

    .line 997
    :catch_1
    move-exception v0

    .line 998
    move-object v4, v3

    .line 999
    :goto_14
    :try_start_4
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v1

    .line 1003
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 1004
    .line 1005
    const-string v5, "Error querying app. appId"

    .line 1006
    .line 1007
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v2

    .line 1011
    invoke-virtual {v1, v5, v2, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 1012
    .line 1013
    .line 1014
    if-eqz v4, :cond_1d

    .line 1015
    .line 1016
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 1017
    .line 1018
    .line 1019
    :cond_1d
    return-object v3

    .line 1020
    :goto_15
    if-eqz v3, :cond_1e

    .line 1021
    .line 1022
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 1023
    .line 1024
    .line 1025
    :cond_1e
    throw v0
.end method

.method public final i0(Ljava/lang/String;)LRe/q;
    .locals 10

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "apps"

    .line 16
    .line 17
    const-string v0, "remote_config"

    .line 18
    .line 19
    const-string v4, "config_last_modified_time"

    .line 20
    .line 21
    const-string v5, "e_tag"

    .line 22
    .line 23
    filled-new-array {v0, v4, v5}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const-string v5, "app_id=?"

    .line 28
    .line 29
    filled-new-array {p1}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 37
    .line 38
    .line 39
    move-result-object v2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 41
    .line 42
    .line 43
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    :try_start_2
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v3, 0x1

    .line 56
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const/4 v4, 0x2

    .line 61
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_1

    .line 70
    .line 71
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 76
    .line 77
    const-string v6, "Got multiple records for app config, expected one. appId"

    .line 78
    .line 79
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-virtual {v5, v7, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :catchall_0
    move-exception v0

    .line 88
    move-object p0, v0

    .line 89
    move-object v1, v2

    .line 90
    goto :goto_2

    .line 91
    :catch_0
    move-exception v0

    .line 92
    goto :goto_1

    .line 93
    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 94
    .line 95
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 96
    .line 97
    .line 98
    return-object v1

    .line 99
    :cond_2
    :try_start_3
    new-instance v5, LRe/q;

    .line 100
    .line 101
    invoke-direct {v5, v0, v3, v4}, LRe/q;-><init>([BLjava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 102
    .line 103
    .line 104
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 105
    .line 106
    .line 107
    return-object v5

    .line 108
    :catchall_1
    move-exception v0

    .line 109
    move-object p0, v0

    .line 110
    goto :goto_2

    .line 111
    :catch_1
    move-exception v0

    .line 112
    move-object v2, v1

    .line 113
    :goto_1
    :try_start_4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 118
    .line 119
    const-string v3, "Error querying remote config. appId"

    .line 120
    .line 121
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p0, v3, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 126
    .line 127
    .line 128
    if-eqz v2, :cond_3

    .line 129
    .line 130
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 131
    .line 132
    .line 133
    :cond_3
    return-object v1

    .line 134
    :goto_2
    if-eqz v1, :cond_4

    .line 135
    .line 136
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 137
    .line 138
    .line 139
    :cond_4
    throw p0
.end method

.method public final j0(Ljava/lang/String;Ljava/lang/String;)LRe/l4;
    .locals 10

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v3, "user_attributes"

    .line 19
    .line 20
    const-string v0, "set_timestamp"

    .line 21
    .line 22
    const-string v4, "value"

    .line 23
    .line 24
    const-string v5, "origin"

    .line 25
    .line 26
    filled-new-array {v0, v4, v5}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const-string v5, "app_id=? and name=?"

    .line 31
    .line 32
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 40
    .line 41
    .line 42
    move-result-object v2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 43
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 44
    .line 45
    .line 46
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 50
    .line 51
    .line 52
    return-object v1

    .line 53
    :cond_0
    const/4 v0, 0x0

    .line 54
    :try_start_2
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 55
    .line 56
    .line 57
    move-result-wide v7

    .line 58
    const/4 v0, 0x1

    .line 59
    invoke-virtual {p0, v2, v0}, LRe/o;->y(Landroid/database/Cursor;I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v9
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 63
    if-nez v9, :cond_1

    .line 64
    .line 65
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 66
    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_1
    const/4 v0, 0x2

    .line 70
    :try_start_3
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    new-instance v3, LRe/l4;
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 75
    .line 76
    move-object v4, p1

    .line 77
    move-object v6, p2

    .line 78
    :try_start_4
    invoke-direct/range {v3 .. v9}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 92
    .line 93
    const-string p2, "Got multiple records for user property, expected one. appId"

    .line 94
    .line 95
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1, v0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catchall_0
    move-exception v0

    .line 104
    move-object p0, v0

    .line 105
    move-object v1, v2

    .line 106
    goto :goto_3

    .line 107
    :catch_0
    move-exception v0

    .line 108
    :goto_0
    move-object p1, v0

    .line 109
    goto :goto_2

    .line 110
    :cond_2
    :goto_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 111
    .line 112
    .line 113
    return-object v3

    .line 114
    :catch_1
    move-exception v0

    .line 115
    move-object v4, p1

    .line 116
    move-object v6, p2

    .line 117
    goto :goto_0

    .line 118
    :catchall_1
    move-exception v0

    .line 119
    move-object p0, v0

    .line 120
    goto :goto_3

    .line 121
    :catch_2
    move-exception v0

    .line 122
    move-object v4, p1

    .line 123
    move-object v6, p2

    .line 124
    move-object p1, v0

    .line 125
    move-object v2, v1

    .line 126
    :goto_2
    :try_start_5
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 131
    .line 132
    const-string v0, "Error querying user property. appId"

    .line 133
    .line 134
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 139
    .line 140
    iget-object p0, p0, LRe/R0;->y:LRe/f0;

    .line 141
    .line 142
    invoke-virtual {p0, v6}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-virtual {p2, v0, v3, p0, p1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 147
    .line 148
    .line 149
    if-eqz v2, :cond_3

    .line 150
    .line 151
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 152
    .line 153
    .line 154
    :cond_3
    return-object v1

    .line 155
    :goto_3
    if-eqz v1, :cond_4

    .line 156
    .line 157
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 158
    .line 159
    .line 160
    :cond_4
    throw p0
.end method

.method public final k0(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/google/android/gms/internal/measurement/j1;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LF/a;

    .line 14
    .line 15
    invoke-direct {v1}, LF/a;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v10, 0x0

    .line 23
    :try_start_0
    const-string v3, "event_filters"

    .line 24
    .line 25
    const-string v0, "audience_id"

    .line 26
    .line 27
    const-string v4, "data"

    .line 28
    .line 29
    filled-new-array {v0, v4}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const-string v5, "app_id=? AND event_name=?"

    .line 34
    .line 35
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const/4 v9, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x0

    .line 42
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 43
    .line 44
    .line 45
    move-result-object v10

    .line 46
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-nez p2, :cond_0

    .line 51
    .line 52
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 55
    .line 56
    .line 57
    return-object p0

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    move-object p0, v0

    .line 60
    goto :goto_2

    .line 61
    :catch_0
    move-exception v0

    .line 62
    move-object p2, v0

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const/4 p2, 0x1

    .line 65
    :try_start_1
    invoke-interface {v10, p2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 66
    .line 67
    .line 68
    move-result-object p2
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    :try_start_2
    invoke-static {}, Lcom/google/android/gms/internal/measurement/j1;->y()Lcom/google/android/gms/internal/measurement/j1$a;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0, p2}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    check-cast p2, Lcom/google/android/gms/internal/measurement/j1$a;

    .line 78
    .line 79
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Lcom/google/android/gms/internal/measurement/j1;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    :try_start_3
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v1, v2}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, Ljava/util/List;

    .line 99
    .line 100
    if-nez v2, :cond_1

    .line 101
    .line 102
    new-instance v2, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v1, v0, v2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_1
    invoke-interface {v2, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catch_1
    move-exception v0

    .line 119
    move-object p2, v0

    .line 120
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 125
    .line 126
    const-string v2, "Failed to merge filter. appId"

    .line 127
    .line 128
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v0, v2, v3, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :goto_0
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 136
    .line 137
    .line 138
    move-result p2
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 139
    if-nez p2, :cond_0

    .line 140
    .line 141
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 142
    .line 143
    .line 144
    return-object v1

    .line 145
    :goto_1
    :try_start_4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 150
    .line 151
    const-string v0, "Database error querying filters. appId"

    .line 152
    .line 153
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 161
    .line 162
    if-eqz v10, :cond_2

    .line 163
    .line 164
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 165
    .line 166
    .line 167
    :cond_2
    return-object p0

    .line 168
    :goto_2
    if-eqz v10, :cond_3

    .line 169
    .line 170
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 171
    .line 172
    .line 173
    :cond_3
    throw p0
.end method

.method public final l0(Ljava/lang/String;)LRe/y1;
    .locals 1

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    filled-new-array {p1}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "select storage_consent_at_bundling from consent_settings where app_id=? limit 1;"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, LRe/o;->z(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/16 p1, 0x64

    .line 21
    .line 22
    invoke-static {p1, p0}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final m0(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/google/android/gms/internal/measurement/m1;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LF/a;

    .line 14
    .line 15
    invoke-direct {v1}, LF/a;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v10, 0x0

    .line 23
    :try_start_0
    const-string v3, "property_filters"

    .line 24
    .line 25
    const-string v0, "audience_id"

    .line 26
    .line 27
    const-string v4, "data"

    .line 28
    .line 29
    filled-new-array {v0, v4}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const-string v5, "app_id=? AND property_name=?"

    .line 34
    .line 35
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const/4 v9, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x0

    .line 42
    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 43
    .line 44
    .line 45
    move-result-object v10

    .line 46
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-nez p2, :cond_0

    .line 51
    .line 52
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 55
    .line 56
    .line 57
    return-object p0

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    move-object p0, v0

    .line 60
    goto :goto_2

    .line 61
    :catch_0
    move-exception v0

    .line 62
    move-object p2, v0

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const/4 p2, 0x1

    .line 65
    :try_start_1
    invoke-interface {v10, p2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 66
    .line 67
    .line 68
    move-result-object p2
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    :try_start_2
    invoke-static {}, Lcom/google/android/gms/internal/measurement/m1;->w()Lcom/google/android/gms/internal/measurement/m1$a;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0, p2}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    check-cast p2, Lcom/google/android/gms/internal/measurement/m1$a;

    .line 78
    .line 79
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Lcom/google/android/gms/internal/measurement/m1;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    :try_start_3
    invoke-interface {v10, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v1, v2}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, Ljava/util/List;

    .line 99
    .line 100
    if-nez v2, :cond_1

    .line 101
    .line 102
    new-instance v2, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v1, v0, v2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_1
    invoke-interface {v2, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catch_1
    move-exception v0

    .line 119
    move-object p2, v0

    .line 120
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 125
    .line 126
    const-string v2, "Failed to merge filter"

    .line 127
    .line 128
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v0, v2, v3, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :goto_0
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 136
    .line 137
    .line 138
    move-result p2
    :try_end_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 139
    if-nez p2, :cond_0

    .line 140
    .line 141
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 142
    .line 143
    .line 144
    return-object v1

    .line 145
    :goto_1
    :try_start_4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 150
    .line 151
    const-string v0, "Database error querying filters. appId"

    .line 152
    .line 153
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 161
    .line 162
    if-eqz v10, :cond_2

    .line 163
    .line 164
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 165
    .line 166
    .line 167
    :cond_2
    return-object p0

    .line 168
    :goto_2
    if-eqz v10, :cond_3

    .line 169
    .line 170
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 171
    .line 172
    .line 173
    :cond_3
    throw p0
.end method

.method public final n0(Ljava/lang/String;)LRe/y1;
    .locals 3

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    const-string v0, "select consent_state, consent_source from consent_settings where app_id=? limit 1;"

    .line 11
    .line 12
    filled-new-array {p1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 v1, 0x0

    .line 17
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2, v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 22
    .line 23
    .line 24
    move-result-object p1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 25
    :try_start_1
    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 36
    .line 37
    const-string v2, "No data found"

    .line 38
    .line 39
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    .line 41
    .line 42
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    move-object v1, p1

    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception v0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 v0, 0x0

    .line 52
    :try_start_2
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-static {v2, v0}, LRe/y1;->c(ILjava/lang/String;)LRe/y1;

    .line 62
    .line 63
    .line 64
    move-result-object v1
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catchall_1
    move-exception p0

    .line 70
    goto :goto_2

    .line 71
    :catch_1
    move-exception v0

    .line 72
    move-object p1, v1

    .line 73
    :goto_0
    :try_start_3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 78
    .line 79
    const-string v2, "Error querying database."

    .line 80
    .line 81
    invoke-virtual {p0, v0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 82
    .line 83
    .line 84
    if-eqz p1, :cond_1

    .line 85
    .line 86
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 87
    .line 88
    .line 89
    :cond_1
    :goto_1
    if-nez v1, :cond_2

    .line 90
    .line 91
    sget-object p0, LRe/y1;->c:LRe/y1;

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_2
    return-object v1

    .line 95
    :goto_2
    if-eqz v1, :cond_3

    .line 96
    .line 97
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 98
    .line 99
    .line 100
    :cond_3
    throw p0
.end method

.method public final o()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final o0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "user_attributes"

    .line 18
    .line 19
    const-string v2, "app_id=? and name=?"

    .line 20
    .line 21
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v0, v1, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    move-exception v0

    .line 30
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 39
    .line 40
    iget-object p0, p0, LRe/R0;->y:LRe/f0;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object p2, v1, LRe/m0;->f:LRe/o0;

    .line 47
    .line 48
    const-string v1, "Error deleting user property. appId"

    .line 49
    .line 50
    invoke-virtual {p2, v1, p1, p0, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final p()Landroid/database/sqlite/SQLiteDatabase;
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, LRe/o;->d:LRe/u;

    .line 5
    .line 6
    invoke-virtual {v0}, LRe/u;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 7
    .line 8
    .line 9
    move-result-object p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception v0

    .line 12
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v1, "Error opening database"

    .line 17
    .line 18
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 19
    .line 20
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public final p0(Ljava/lang/String;)LRe/h4;
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v1, LRe/u1;->a:LRe/R0;

    .line 15
    .line 16
    iget-object v3, v0, LRe/R0;->g:LRe/j;

    .line 17
    .line 18
    sget-object v4, LRe/I;->L0:LRe/S;

    .line 19
    .line 20
    const/4 v14, 0x0

    .line 21
    invoke-virtual {v3, v14, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_0
    sget-object v3, LRe/I;->O0:LRe/S;

    .line 30
    .line 31
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 32
    .line 33
    invoke-virtual {v0, v14, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v3, 0x0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    sget-object v0, LRe/B2;->zzb:LRe/B2;

    .line 41
    .line 42
    filled-new-array {v0}, [LRe/B2;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, LRe/U3;->a0([LRe/B2;)LRe/U3;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v4, 0x1

    .line 51
    invoke-virtual {v1, v2, v0, v4}, LRe/o;->A(Ljava/lang/String;LRe/U3;I)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    goto/16 :goto_1

    .line 62
    .line 63
    :cond_1
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, LRe/h4;

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_2
    :try_start_0
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const-string v5, "upload_queue"

    .line 75
    .line 76
    const-string v15, "rowId"

    .line 77
    .line 78
    const-string v16, "app_id"

    .line 79
    .line 80
    const-string v17, "measurement_batch"

    .line 81
    .line 82
    const-string v18, "upload_uri"

    .line 83
    .line 84
    const-string v19, "upload_headers"

    .line 85
    .line 86
    const-string v20, "upload_type"

    .line 87
    .line 88
    const-string v21, "retry_count"

    .line 89
    .line 90
    const-string v22, "creation_timestamp"

    .line 91
    .line 92
    const-string v23, "associated_row_id"

    .line 93
    .line 94
    const-string v24, "last_upload_timestamp"

    .line 95
    .line 96
    filled-new-array/range {v15 .. v24}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v1}, LRe/o;->V()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v7, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v8, "app_id=? AND NOT "

    .line 107
    .line 108
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    filled-new-array {v2}, [Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    const-string v11, "creation_timestamp ASC"

    .line 123
    .line 124
    const-string v12, "1"

    .line 125
    .line 126
    const/4 v9, 0x0

    .line 127
    const/4 v10, 0x0

    .line 128
    invoke-virtual/range {v4 .. v12}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 129
    .line 130
    .line 131
    move-result-object v15
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 132
    :try_start_1
    invoke-interface {v15}, Landroid/database/Cursor;->moveToFirst()Z

    .line 133
    .line 134
    .line 135
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 136
    if-nez v0, :cond_3

    .line 137
    .line 138
    invoke-interface {v15}, Landroid/database/Cursor;->close()V

    .line 139
    .line 140
    .line 141
    return-object v14

    .line 142
    :cond_3
    :try_start_2
    invoke-interface {v15, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 143
    .line 144
    .line 145
    move-result-wide v3

    .line 146
    const/4 v0, 0x2

    .line 147
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    const/4 v0, 0x3

    .line 152
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    const/4 v0, 0x4

    .line 157
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    const/4 v0, 0x5

    .line 162
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    const/4 v0, 0x6

    .line 167
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 168
    .line 169
    .line 170
    move-result v9

    .line 171
    const/4 v0, 0x7

    .line 172
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 173
    .line 174
    .line 175
    const/16 v0, 0x8

    .line 176
    .line 177
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 178
    .line 179
    .line 180
    move-result-wide v10

    .line 181
    const/16 v0, 0x9

    .line 182
    .line 183
    invoke-interface {v15, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 184
    .line 185
    .line 186
    move-result-wide v12

    .line 187
    invoke-virtual/range {v1 .. v13}, LRe/o;->x(Ljava/lang/String;J[BLjava/lang/String;Ljava/lang/String;IIJJ)LRe/h4;

    .line 188
    .line 189
    .line 190
    move-result-object v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 191
    invoke-interface {v15}, Landroid/database/Cursor;->close()V

    .line 192
    .line 193
    .line 194
    return-object v0

    .line 195
    :catchall_0
    move-exception v0

    .line 196
    move-object v14, v15

    .line 197
    goto :goto_2

    .line 198
    :catch_0
    move-exception v0

    .line 199
    goto :goto_0

    .line 200
    :catchall_1
    move-exception v0

    .line 201
    goto :goto_2

    .line 202
    :catch_1
    move-exception v0

    .line 203
    move-object v15, v14

    .line 204
    :goto_0
    :try_start_3
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 209
    .line 210
    const-string v3, "Error to querying MeasurementBatch from upload_queue. appId"

    .line 211
    .line 212
    invoke-virtual {v1, v3, v2, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 213
    .line 214
    .line 215
    if-eqz v15, :cond_4

    .line 216
    .line 217
    invoke-interface {v15}, Landroid/database/Cursor;->close()V

    .line 218
    .line 219
    .line 220
    :cond_4
    :goto_1
    return-object v14

    .line 221
    :goto_2
    if-eqz v14, :cond_5

    .line 222
    .line 223
    invoke-interface {v14}, Landroid/database/Cursor;->close()V

    .line 224
    .line 225
    .line 226
    :cond_5
    throw v0
.end method

.method public final q()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    const-string v2, "select app_id from queue order by has_realtime desc, rowid asc limit 1;"

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 9
    .line 10
    .line 11
    move-result-object v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    :try_start_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    move-object v1, v0

    .line 29
    goto :goto_1

    .line 30
    :catch_0
    move-exception v2

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :catchall_1
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :catch_1
    move-exception v2

    .line 39
    move-object v0, v1

    .line 40
    :goto_0
    :try_start_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 45
    .line 46
    const-string v3, "Database error getting next bundle app id"

    .line 47
    .line 48
    invoke-virtual {p0, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-object v1

    .line 57
    :goto_1
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 60
    .line 61
    .line 62
    :cond_2
    throw p0
.end method

.method public final q0(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string v0, "select count(1) from raw_events where app_id = ? and name = ?"

    .line 2
    .line 3
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, v0, p1}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    cmp-long p0, p0, v0

    .line 14
    .line 15
    if-lez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final r(JLjava/lang/String;[Ljava/lang/String;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {v0, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 11
    .line 12
    .line 13
    move-result p4

    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-interface {v1, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 22
    .line 23
    .line 24
    return-wide p0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    move-exception p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 30
    .line 31
    .line 32
    return-wide p1

    .line 33
    :goto_0
    :try_start_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 38
    .line 39
    const-string p2, "Database error"

    .line 40
    .line 41
    invoke-virtual {p0, p2, p3, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    :goto_1
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 48
    .line 49
    .line 50
    :cond_1
    throw p0
.end method

.method public final r0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "app_id=?"

    .line 15
    .line 16
    filled-new-array {p2}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, p1, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p1

    .line 25
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 34
    .line 35
    const-string v0, "Error deleting snapshot. appId"

    .line 36
    .line 37
    invoke-virtual {p0, v0, p2, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final s(Lcom/google/android/gms/internal/measurement/O1;)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, LRe/T3;->h()LRe/j4;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, v0}, LRe/j4;->q([B)J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    new-instance v3, Landroid/content/ContentValues;

    .line 27
    .line 28
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "app_id"

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-virtual {v3, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const-string v5, "metadata_fingerprint"

    .line 45
    .line 46
    invoke-virtual {v3, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 47
    .line 48
    .line 49
    const-string v4, "metadata"

    .line 50
    .line 51
    invoke-virtual {v3, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v4, "raw_events_metadata"

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    const/4 v6, 0x4

    .line 62
    invoke-virtual {v0, v4, v5, v3, v6}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    return-wide v1

    .line 66
    :catch_0
    move-exception v0

    .line 67
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/O1;->J()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 80
    .line 81
    const-string v1, "Error storing raw event metadata. appId"

    .line 82
    .line 83
    invoke-virtual {p0, v1, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    throw v0
.end method

.method public final s0(Ljava/lang/String;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LRe/l4;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "user_attributes"

    .line 21
    .line 22
    const-string v4, "name"

    .line 23
    .line 24
    const-string v5, "origin"

    .line 25
    .line 26
    const-string v6, "set_timestamp"

    .line 27
    .line 28
    const-string v7, "value"

    .line 29
    .line 30
    filled-new-array {v4, v5, v6, v7}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const-string v5, "app_id=?"

    .line 35
    .line 36
    filled-new-array {p1}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const-string v9, "rowid"

    .line 41
    .line 42
    const-string v10, "1000"

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    const/4 v8, 0x0

    .line 46
    invoke-virtual/range {v2 .. v10}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 51
    .line 52
    .line 53
    move-result v2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    if-nez v2, :cond_0

    .line 55
    .line 56
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_0
    :goto_0
    const/4 v2, 0x0

    .line 61
    :try_start_1
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    const/4 v2, 0x1

    .line 66
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v2, :cond_1

    .line 71
    .line 72
    const-string v2, ""

    .line 73
    .line 74
    :cond_1
    move-object v5, v2

    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    move-object p0, v0

    .line 78
    goto :goto_4

    .line 79
    :catch_0
    move-exception v0

    .line 80
    move-object v4, p1

    .line 81
    goto :goto_3

    .line 82
    :goto_1
    const/4 v2, 0x2

    .line 83
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 84
    .line 85
    .line 86
    move-result-wide v7

    .line 87
    const/4 v2, 0x3

    .line 88
    invoke-virtual {p0, v1, v2}, LRe/o;->y(Landroid/database/Cursor;I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    if-nez v9, :cond_2

    .line 93
    .line 94
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 99
    .line 100
    const-string v3, "Read invalid user property value, ignoring it. appId"

    .line 101
    .line 102
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v2, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    move-object v4, p1

    .line 110
    goto :goto_2

    .line 111
    :cond_2
    new-instance v3, LRe/l4;
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    move-object v4, p1

    .line 114
    :try_start_2
    invoke-direct/range {v3 .. v9}, LRe/l4;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    :goto_2
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 121
    .line 122
    .line 123
    move-result p1
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 124
    if-nez p1, :cond_3

    .line 125
    .line 126
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 127
    .line 128
    .line 129
    return-object v0

    .line 130
    :cond_3
    move-object p1, v4

    .line 131
    goto :goto_0

    .line 132
    :catch_1
    move-exception v0

    .line 133
    :goto_3
    :try_start_3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 138
    .line 139
    const-string p1, "Error querying user properties. appId"

    .line 140
    .line 141
    invoke-static {v4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {p0, p1, v2, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 149
    .line 150
    if-eqz v1, :cond_4

    .line 151
    .line 152
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 153
    .line 154
    .line 155
    :cond_4
    return-object p0

    .line 156
    :goto_4
    if-eqz v1, :cond_5

    .line 157
    .line 158
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 159
    .line 160
    .line 161
    :cond_5
    throw p0
.end method

.method public final t(Ljava/lang/String;)J
    .locals 4

    .line 1
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 15
    .line 16
    iget-object v1, v1, LRe/R0;->g:LRe/j;

    .line 17
    .line 18
    sget-object v2, LRe/I;->q:LRe/S;

    .line 19
    .line 20
    invoke-virtual {v1, p1, v2}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const v2, 0xf4240

    .line 25
    .line 26
    .line 27
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "raw_events"

    .line 41
    .line 42
    const-string v3, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)"

    .line 43
    .line 44
    filled-new-array {p1, v1}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v2, v3, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    int-to-long p0, p0

    .line 53
    return-wide p0

    .line 54
    :catch_0
    move-exception v0

    .line 55
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 64
    .line 65
    const-string v1, "Error deleting over the limit events. appId"

    .line 66
    .line 67
    invoke-virtual {p0, v1, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const-wide/16 p0, 0x0

    .line 71
    .line 72
    return-wide p0
.end method

.method public final t0(Ljava/lang/String;)V
    .locals 12

    .line 1
    const-string v0, "events_snapshot"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LRe/o;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "name"

    .line 7
    .line 8
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    const-string v4, "events"

    .line 18
    .line 19
    const/4 v11, 0x0

    .line 20
    new-array v5, v11, [Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {v1, v5}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v5, v1

    .line 27
    check-cast v5, [Ljava/lang/String;

    .line 28
    .line 29
    const-string v6, "app_id=?"

    .line 30
    .line 31
    filled-new-array {p1}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    const/4 v10, 0x0

    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v9, 0x0

    .line 38
    invoke-virtual/range {v3 .. v10}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 43
    .line 44
    .line 45
    move-result v1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    :try_start_1
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    const-string v3, "events"

    .line 59
    .line 60
    invoke-virtual {p0, v3, p1, v1}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0, v0, v1}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    move-object p0, v0

    .line 72
    goto :goto_2

    .line 73
    :catch_0
    move-exception v0

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 76
    .line 77
    .line 78
    move-result v1
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    if-nez v1, :cond_0

    .line 80
    .line 81
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :goto_1
    :try_start_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 90
    .line 91
    const-string v1, "Error creating snapshot. appId"

    .line 92
    .line 93
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p0, v1, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 98
    .line 99
    .line 100
    if-eqz v2, :cond_2

    .line 101
    .line 102
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 103
    .line 104
    .line 105
    :cond_2
    return-void

    .line 106
    :goto_2
    if-eqz v2, :cond_3

    .line 107
    .line 108
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 109
    .line 110
    .line 111
    :cond_3
    throw p0
.end method

.method public final u(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/N1;Ljava/lang/String;Ljava/util/Map;LRe/B2;Ljava/lang/Long;)J
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/google/android/gms/internal/measurement/N1;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LRe/B2;",
            "Ljava/lang/Long;",
            ")J"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p6

    .line 6
    .line 7
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 11
    .line 12
    .line 13
    invoke-static/range {p2 .. p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v1, LRe/u1;->a:LRe/R0;

    .line 20
    .line 21
    iget-object v4, v0, LRe/R0;->g:LRe/j;

    .line 22
    .line 23
    sget-object v5, LRe/I;->L0:LRe/S;

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    invoke-virtual {v4, v6, v5}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    const-wide/16 v7, -0x1

    .line 31
    .line 32
    if-nez v4, :cond_0

    .line 33
    .line 34
    return-wide v7

    .line 35
    :cond_0
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, LRe/o;->U()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    iget-object v5, v0, LRe/R0;->H:Lse/a;

    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v10, "upload_queue"

    .line 49
    .line 50
    if-eqz v4, :cond_3

    .line 51
    .line 52
    iget-object v4, v1, LRe/T3;->b:LRe/c4;

    .line 53
    .line 54
    iget-object v11, v4, LRe/c4;->j:LRe/t3;

    .line 55
    .line 56
    iget-object v11, v11, LRe/t3;->f:LRe/y0;

    .line 57
    .line 58
    invoke-virtual {v11}, LRe/y0;->a()J

    .line 59
    .line 60
    .line 61
    move-result-wide v11

    .line 62
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 66
    .line 67
    .line 68
    move-result-wide v13

    .line 69
    sub-long v11, v13, v11

    .line 70
    .line 71
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(J)J

    .line 72
    .line 73
    .line 74
    move-result-wide v11

    .line 75
    sget-object v15, LRe/I;->L:LRe/S;

    .line 76
    .line 77
    invoke-virtual {v15, v6}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v15

    .line 81
    check-cast v15, Ljava/lang/Long;

    .line 82
    .line 83
    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v15

    .line 87
    cmp-long v11, v11, v15

    .line 88
    .line 89
    if-lez v11, :cond_3

    .line 90
    .line 91
    iget-object v4, v4, LRe/c4;->j:LRe/t3;

    .line 92
    .line 93
    iget-object v4, v4, LRe/t3;->f:LRe/y0;

    .line 94
    .line 95
    invoke-virtual {v4, v13, v14}, LRe/y0;->b(J)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, LRe/o;->U()Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_1

    .line 109
    .line 110
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-virtual {v1}, LRe/o;->V()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v11

    .line 118
    new-array v12, v9, [Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v4, v10, v11, v12}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-lez v4, :cond_1

    .line 125
    .line 126
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    iget-object v11, v11, LRe/m0;->H:LRe/o0;

    .line 135
    .line 136
    const-string v12, "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted"

    .line 137
    .line 138
    invoke-virtual {v11, v4, v12}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :cond_1
    sget-object v4, LRe/I;->O0:LRe/S;

    .line 142
    .line 143
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 144
    .line 145
    invoke-virtual {v0, v6, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-eqz v4, :cond_3

    .line 150
    .line 151
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 158
    .line 159
    .line 160
    :try_start_0
    sget-object v4, LRe/I;->A:LRe/S;

    .line 161
    .line 162
    invoke-virtual {v0, v2, v4}, LRe/j;->m(Ljava/lang/String;LRe/S;)I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-gtz v0, :cond_2

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_2
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    const-string v11, "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)"

    .line 174
    .line 175
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v4, v10, v11, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 184
    .line 185
    .line 186
    goto :goto_0

    .line 187
    :catch_0
    move-exception v0

    .line 188
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 193
    .line 194
    .line 195
    move-result-object v11

    .line 196
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 197
    .line 198
    const-string v12, "Error deleting over the limit queued batches. appId"

    .line 199
    .line 200
    invoke-virtual {v4, v12, v11, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_3
    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-interface/range {p4 .. p4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 217
    .line 218
    .line 219
    move-result v11

    .line 220
    if-eqz v11, :cond_4

    .line 221
    .line 222
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    check-cast v11, Ljava/util/Map$Entry;

    .line 227
    .line 228
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    check-cast v12, Ljava/lang/String;

    .line 233
    .line 234
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    check-cast v11, Ljava/lang/String;

    .line 239
    .line 240
    new-instance v13, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string v12, "="

    .line 249
    .line 250
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v11

    .line 260
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    goto :goto_1

    .line 264
    :cond_4
    invoke-virtual/range {p2 .. p2}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    new-instance v11, Landroid/content/ContentValues;

    .line 269
    .line 270
    invoke-direct {v11}, Landroid/content/ContentValues;-><init>()V

    .line 271
    .line 272
    .line 273
    const-string v12, "app_id"

    .line 274
    .line 275
    invoke-virtual {v11, v12, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    const-string v12, "measurement_batch"

    .line 279
    .line 280
    invoke-virtual {v11, v12, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 281
    .line 282
    .line 283
    const-string v4, "upload_uri"

    .line 284
    .line 285
    move-object/from16 v12, p3

    .line 286
    .line 287
    invoke-virtual {v11, v4, v12}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    new-instance v4, Ljava/lang/StringBuilder;

    .line 291
    .line 292
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 296
    .line 297
    .line 298
    move-result v12

    .line 299
    if-lez v12, :cond_5

    .line 300
    .line 301
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v13

    .line 305
    check-cast v13, Ljava/lang/CharSequence;

    .line 306
    .line 307
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    const/4 v13, 0x1

    .line 311
    :goto_2
    if-ge v13, v12, :cond_5

    .line 312
    .line 313
    const-string v14, "\r\n"

    .line 314
    .line 315
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v14

    .line 322
    add-int/lit8 v13, v13, 0x1

    .line 323
    .line 324
    check-cast v14, Ljava/lang/CharSequence;

    .line 325
    .line 326
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    goto :goto_2

    .line 330
    :cond_5
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    const-string v4, "upload_headers"

    .line 335
    .line 336
    invoke-virtual {v11, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual/range {p5 .. p5}, LRe/B2;->a()I

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    const-string v4, "upload_type"

    .line 348
    .line 349
    invoke-virtual {v11, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 353
    .line 354
    .line 355
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 356
    .line 357
    .line 358
    move-result-wide v4

    .line 359
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    const-string v4, "creation_timestamp"

    .line 364
    .line 365
    invoke-virtual {v11, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 366
    .line 367
    .line 368
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    const-string v4, "retry_count"

    .line 373
    .line 374
    invoke-virtual {v11, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 375
    .line 376
    .line 377
    if-eqz v3, :cond_6

    .line 378
    .line 379
    const-string v0, "associated_row_id"

    .line 380
    .line 381
    invoke-virtual {v11, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 382
    .line 383
    .line 384
    :cond_6
    :try_start_1
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-virtual {v0, v10, v6, v11}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 389
    .line 390
    .line 391
    move-result-wide v3

    .line 392
    cmp-long v0, v3, v7

    .line 393
    .line 394
    if-nez v0, :cond_7

    .line 395
    .line 396
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 401
    .line 402
    const-string v5, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId"

    .line 403
    .line 404
    invoke-virtual {v0, v2, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 405
    .line 406
    .line 407
    goto :goto_3

    .line 408
    :catch_1
    move-exception v0

    .line 409
    goto :goto_4

    .line 410
    :cond_7
    :goto_3
    return-wide v3

    .line 411
    :goto_4
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    const-string v3, "Error storing MeasurementBatch to upload_queue. appId"

    .line 416
    .line 417
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 418
    .line 419
    invoke-virtual {v1, v3, v2, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    return-wide v7
.end method

.method public final u0(Ljava/lang/String;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v3, "events_snapshot"

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    const-string v4, "name"

    .line 10
    .line 11
    const-string v5, "lifetime_count"

    .line 12
    .line 13
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    .line 23
    .line 24
    const-string v4, "events"

    .line 25
    .line 26
    const-string v5, "_f"

    .line 27
    .line 28
    invoke-virtual {v1, v4, v2, v5}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    const-string v7, "_v"

    .line 33
    .line 34
    invoke-virtual {v1, v4, v2, v7}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    invoke-virtual {v1, v4, v2}, LRe/o;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 v9, 0x0

    .line 42
    const/4 v10, 0x0

    .line 43
    :try_start_0
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    const-string v12, "events_snapshot"

    .line 48
    .line 49
    new-array v13, v9, [Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object v13, v0

    .line 56
    check-cast v13, [Ljava/lang/String;

    .line 57
    .line 58
    const-string v14, "app_id=?"

    .line 59
    .line 60
    filled-new-array {v2}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v15

    .line 64
    const/16 v18, 0x0

    .line 65
    .line 66
    const/16 v16, 0x0

    .line 67
    .line 68
    const/16 v17, 0x0

    .line 69
    .line 70
    invoke-virtual/range {v11 .. v18}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    invoke-interface {v10}, Landroid/database/Cursor;->moveToFirst()Z

    .line 75
    .line 76
    .line 77
    move-result v0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 78
    if-nez v0, :cond_2

    .line 79
    .line 80
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 81
    .line 82
    .line 83
    if-eqz v6, :cond_0

    .line 84
    .line 85
    invoke-virtual {v1, v4, v6}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_0
    if-eqz v8, :cond_1

    .line 90
    .line 91
    invoke-virtual {v1, v4, v8}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    :goto_0
    invoke-virtual {v1, v3, v2}, LRe/o;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_2
    move v11, v9

    .line 99
    move v12, v11

    .line 100
    :cond_3
    :try_start_1
    invoke-interface {v10, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const/4 v13, 0x1

    .line 105
    invoke-interface {v10, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 106
    .line 107
    .line 108
    move-result-wide v14

    .line 109
    const-wide/16 v16, 0x1

    .line 110
    .line 111
    cmp-long v14, v14, v16

    .line 112
    .line 113
    if-ltz v14, :cond_5

    .line 114
    .line 115
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v14

    .line 119
    if-eqz v14, :cond_4

    .line 120
    .line 121
    move v11, v13

    .line 122
    goto :goto_1

    .line 123
    :cond_4
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v14

    .line 127
    if-eqz v14, :cond_5

    .line 128
    .line 129
    move v12, v13

    .line 130
    goto :goto_1

    .line 131
    :catchall_0
    move-exception v0

    .line 132
    move v9, v11

    .line 133
    goto :goto_5

    .line 134
    :catch_0
    move-exception v0

    .line 135
    move v9, v11

    .line 136
    goto :goto_3

    .line 137
    :cond_5
    :goto_1
    if-eqz v0, :cond_6

    .line 138
    .line 139
    invoke-virtual {v1, v3, v2, v0}, LRe/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LRe/C;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v0, :cond_6

    .line 144
    .line 145
    invoke-virtual {v1, v4, v0}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 146
    .line 147
    .line 148
    :cond_6
    invoke-interface {v10}, Landroid/database/Cursor;->moveToNext()Z

    .line 149
    .line 150
    .line 151
    move-result v0
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 152
    if-nez v0, :cond_3

    .line 153
    .line 154
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 155
    .line 156
    .line 157
    if-nez v11, :cond_7

    .line 158
    .line 159
    if-eqz v6, :cond_7

    .line 160
    .line 161
    invoke-virtual {v1, v4, v6}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_7
    if-nez v12, :cond_8

    .line 166
    .line 167
    if-eqz v8, :cond_8

    .line 168
    .line 169
    invoke-virtual {v1, v4, v8}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 170
    .line 171
    .line 172
    :cond_8
    :goto_2
    invoke-virtual {v1, v3, v2}, LRe/o;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :catchall_1
    move-exception v0

    .line 177
    move v12, v9

    .line 178
    goto :goto_5

    .line 179
    :catch_1
    move-exception v0

    .line 180
    move v12, v9

    .line 181
    :goto_3
    :try_start_2
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 186
    .line 187
    const-string v7, "Error querying snapshot. appId"

    .line 188
    .line 189
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    invoke-virtual {v5, v7, v11, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 194
    .line 195
    .line 196
    if-eqz v10, :cond_9

    .line 197
    .line 198
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 199
    .line 200
    .line 201
    :cond_9
    if-nez v9, :cond_a

    .line 202
    .line 203
    if-eqz v6, :cond_a

    .line 204
    .line 205
    invoke-virtual {v1, v4, v6}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_a
    if-nez v12, :cond_b

    .line 210
    .line 211
    if-eqz v8, :cond_b

    .line 212
    .line 213
    invoke-virtual {v1, v4, v8}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 214
    .line 215
    .line 216
    :cond_b
    :goto_4
    invoke-virtual {v1, v3, v2}, LRe/o;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :catchall_2
    move-exception v0

    .line 221
    :goto_5
    if-eqz v10, :cond_c

    .line 222
    .line 223
    invoke-interface {v10}, Landroid/database/Cursor;->close()V

    .line 224
    .line 225
    .line 226
    :cond_c
    if-nez v9, :cond_e

    .line 227
    .line 228
    if-nez v6, :cond_d

    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_d
    invoke-virtual {v1, v4, v6}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 232
    .line 233
    .line 234
    goto :goto_7

    .line 235
    :cond_e
    :goto_6
    if-nez v12, :cond_f

    .line 236
    .line 237
    if-eqz v8, :cond_f

    .line 238
    .line 239
    invoke-virtual {v1, v4, v8}, LRe/o;->I(Ljava/lang/String;LRe/C;)V

    .line 240
    .line 241
    .line 242
    :cond_f
    :goto_7
    invoke-virtual {v1, v3, v2}, LRe/o;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw v0
.end method

.method public final v(JLjava/lang/String;JZZZZZZZ)LRe/s;
    .locals 13

    .line 1
    invoke-static/range {p3 .. p3}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 8
    .line 9
    .line 10
    filled-new-array/range {p3 .. p3}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LRe/s;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "apps"

    .line 25
    .line 26
    const-string v5, "day"

    .line 27
    .line 28
    const-string v6, "daily_events_count"

    .line 29
    .line 30
    const-string v7, "daily_public_events_count"

    .line 31
    .line 32
    const-string v8, "daily_conversions_count"

    .line 33
    .line 34
    const-string v9, "daily_error_events_count"

    .line 35
    .line 36
    const-string v10, "daily_realtime_events_count"

    .line 37
    .line 38
    const-string v11, "daily_realtime_dcu_count"

    .line 39
    .line 40
    const-string v12, "daily_registered_triggers_count"

    .line 41
    .line 42
    filled-new-array/range {v5 .. v12}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    const-string v6, "app_id=?"

    .line 47
    .line 48
    filled-new-array/range {p3 .. p3}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    const/4 v9, 0x0

    .line 55
    invoke-virtual/range {v3 .. v10}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_0

    .line 64
    .line 65
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object p1, p1, LRe/m0;->j:LRe/o0;

    .line 70
    .line 71
    const-string p2, "Not updating daily counts, app is not known. appId"

    .line 72
    .line 73
    invoke-static/range {p3 .. p3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p1, v0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 81
    .line 82
    .line 83
    return-object v1

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    move-object p0, v0

    .line 86
    goto/16 :goto_1

    .line 87
    .line 88
    :catch_0
    move-exception v0

    .line 89
    move-object p1, v0

    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_0
    const/4 v4, 0x0

    .line 93
    :try_start_1
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 94
    .line 95
    .line 96
    move-result-wide v4

    .line 97
    cmp-long v4, v4, p1

    .line 98
    .line 99
    if-nez v4, :cond_1

    .line 100
    .line 101
    const/4 v4, 0x1

    .line 102
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 103
    .line 104
    .line 105
    move-result-wide v4

    .line 106
    iput-wide v4, v1, LRe/s;->b:J

    .line 107
    .line 108
    const/4 v4, 0x2

    .line 109
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 110
    .line 111
    .line 112
    move-result-wide v4

    .line 113
    iput-wide v4, v1, LRe/s;->a:J

    .line 114
    .line 115
    const/4 v4, 0x3

    .line 116
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 117
    .line 118
    .line 119
    move-result-wide v4

    .line 120
    iput-wide v4, v1, LRe/s;->c:J

    .line 121
    .line 122
    const/4 v4, 0x4

    .line 123
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 124
    .line 125
    .line 126
    move-result-wide v4

    .line 127
    iput-wide v4, v1, LRe/s;->d:J

    .line 128
    .line 129
    const/4 v4, 0x5

    .line 130
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    iput-wide v4, v1, LRe/s;->e:J

    .line 135
    .line 136
    const/4 v4, 0x6

    .line 137
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 138
    .line 139
    .line 140
    move-result-wide v4

    .line 141
    iput-wide v4, v1, LRe/s;->f:J

    .line 142
    .line 143
    const/4 v4, 0x7

    .line 144
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 145
    .line 146
    .line 147
    move-result-wide v4

    .line 148
    iput-wide v4, v1, LRe/s;->g:J

    .line 149
    .line 150
    :cond_1
    if-eqz p6, :cond_2

    .line 151
    .line 152
    iget-wide v4, v1, LRe/s;->b:J

    .line 153
    .line 154
    add-long v4, v4, p4

    .line 155
    .line 156
    iput-wide v4, v1, LRe/s;->b:J

    .line 157
    .line 158
    :cond_2
    if-eqz p7, :cond_3

    .line 159
    .line 160
    iget-wide v4, v1, LRe/s;->a:J

    .line 161
    .line 162
    add-long v4, v4, p4

    .line 163
    .line 164
    iput-wide v4, v1, LRe/s;->a:J

    .line 165
    .line 166
    :cond_3
    if-eqz p8, :cond_4

    .line 167
    .line 168
    iget-wide v4, v1, LRe/s;->c:J

    .line 169
    .line 170
    add-long v4, v4, p4

    .line 171
    .line 172
    iput-wide v4, v1, LRe/s;->c:J

    .line 173
    .line 174
    :cond_4
    if-eqz p9, :cond_5

    .line 175
    .line 176
    iget-wide v4, v1, LRe/s;->d:J

    .line 177
    .line 178
    add-long v4, v4, p4

    .line 179
    .line 180
    iput-wide v4, v1, LRe/s;->d:J

    .line 181
    .line 182
    :cond_5
    if-eqz p10, :cond_6

    .line 183
    .line 184
    iget-wide v4, v1, LRe/s;->e:J

    .line 185
    .line 186
    add-long v4, v4, p4

    .line 187
    .line 188
    iput-wide v4, v1, LRe/s;->e:J

    .line 189
    .line 190
    :cond_6
    if-eqz p11, :cond_7

    .line 191
    .line 192
    iget-wide v4, v1, LRe/s;->f:J

    .line 193
    .line 194
    add-long v4, v4, p4

    .line 195
    .line 196
    iput-wide v4, v1, LRe/s;->f:J

    .line 197
    .line 198
    :cond_7
    if-eqz p12, :cond_8

    .line 199
    .line 200
    iget-wide v4, v1, LRe/s;->g:J

    .line 201
    .line 202
    add-long v4, v4, p4

    .line 203
    .line 204
    iput-wide v4, v1, LRe/s;->g:J

    .line 205
    .line 206
    :cond_8
    new-instance v4, Landroid/content/ContentValues;

    .line 207
    .line 208
    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    .line 209
    .line 210
    .line 211
    const-string v5, "day"

    .line 212
    .line 213
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-virtual {v4, v5, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 218
    .line 219
    .line 220
    const-string p1, "daily_public_events_count"

    .line 221
    .line 222
    iget-wide v5, v1, LRe/s;->a:J

    .line 223
    .line 224
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    invoke-virtual {v4, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 229
    .line 230
    .line 231
    const-string p1, "daily_events_count"

    .line 232
    .line 233
    iget-wide v5, v1, LRe/s;->b:J

    .line 234
    .line 235
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    invoke-virtual {v4, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 240
    .line 241
    .line 242
    const-string p1, "daily_conversions_count"

    .line 243
    .line 244
    iget-wide v5, v1, LRe/s;->c:J

    .line 245
    .line 246
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    invoke-virtual {v4, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 251
    .line 252
    .line 253
    const-string p1, "daily_error_events_count"

    .line 254
    .line 255
    iget-wide v5, v1, LRe/s;->d:J

    .line 256
    .line 257
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    invoke-virtual {v4, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 262
    .line 263
    .line 264
    const-string p1, "daily_realtime_events_count"

    .line 265
    .line 266
    iget-wide v5, v1, LRe/s;->e:J

    .line 267
    .line 268
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    invoke-virtual {v4, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 273
    .line 274
    .line 275
    const-string p1, "daily_realtime_dcu_count"

    .line 276
    .line 277
    iget-wide v5, v1, LRe/s;->f:J

    .line 278
    .line 279
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    invoke-virtual {v4, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 284
    .line 285
    .line 286
    const-string p1, "daily_registered_triggers_count"

    .line 287
    .line 288
    iget-wide v5, v1, LRe/s;->g:J

    .line 289
    .line 290
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 291
    .line 292
    .line 293
    move-result-object p2

    .line 294
    invoke-virtual {v4, p1, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 295
    .line 296
    .line 297
    const-string p1, "apps"

    .line 298
    .line 299
    const-string p2, "app_id=?"

    .line 300
    .line 301
    invoke-virtual {v3, p1, v4, p2, v0}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 302
    .line 303
    .line 304
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 305
    .line 306
    .line 307
    return-object v1

    .line 308
    :goto_0
    :try_start_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 309
    .line 310
    .line 311
    move-result-object p0

    .line 312
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 313
    .line 314
    const-string p2, "Error updating daily counts. appId"

    .line 315
    .line 316
    invoke-static/range {p3 .. p3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {p0, p2, v0, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 321
    .line 322
    .line 323
    if-eqz v2, :cond_9

    .line 324
    .line 325
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 326
    .line 327
    .line 328
    :cond_9
    return-object v1

    .line 329
    :goto_1
    if-eqz v2, :cond_a

    .line 330
    .line 331
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 332
    .line 333
    .line 334
    :cond_a
    throw p0
.end method

.method public final v0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final w(JLjava/lang/String;ZZZZ)LRe/s;
    .locals 13

    .line 1
    const-wide/16 v4, 0x1

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v7, 0x0

    .line 5
    const/4 v9, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object/from16 v3, p3

    .line 9
    .line 10
    move/from16 v8, p4

    .line 11
    .line 12
    move/from16 v10, p5

    .line 13
    .line 14
    move/from16 v11, p6

    .line 15
    .line 16
    move/from16 v12, p7

    .line 17
    .line 18
    invoke-virtual/range {v0 .. v12}, LRe/o;->v(JLjava/lang/String;JZZZZZZZ)LRe/s;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final w0(Ljava/lang/String;)Z
    .locals 8

    .line 1
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/R0;->g:LRe/j;

    .line 4
    .line 5
    sget-object v2, LRe/I;->L0:LRe/S;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-virtual {v1, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    sget-object v1, LRe/I;->O0:LRe/S;

    .line 17
    .line 18
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 19
    .line 20
    invoke-virtual {v0, v3, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x1

    .line 25
    const-wide/16 v3, 0x0

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    sget-object v0, LRe/B2;->zzb:LRe/B2;

    .line 30
    .line 31
    filled-new-array {v0}, [LRe/B2;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v5, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    move v6, v2

    .line 41
    :goto_0
    if-gtz v6, :cond_1

    .line 42
    .line 43
    aget-object v7, v0, v2

    .line 44
    .line 45
    invoke-virtual {v7}, LRe/B2;->a()I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    add-int/lit8 v6, v6, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-static {v5}, LRe/o;->Z(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0}, LRe/o;->V()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    const-string v6, "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?"

    .line 68
    .line 69
    const-string v7, " AND NOT "

    .line 70
    .line 71
    invoke-static {v6, v0, v7, v5}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    filled-new-array {p1}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p0, v0, p1}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 80
    .line 81
    .line 82
    move-result-wide p0

    .line 83
    cmp-long p0, p0, v3

    .line 84
    .line 85
    if-eqz p0, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-virtual {p0}, LRe/o;->V()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v5, "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT "

    .line 93
    .line 94
    invoke-static {v5, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    filled-new-array {p1}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p0, v0, p1}, LRe/o;->X(Ljava/lang/String;[Ljava/lang/String;)J

    .line 103
    .line 104
    .line 105
    move-result-wide p0

    .line 106
    cmp-long p0, p0, v3

    .line 107
    .line 108
    if-eqz p0, :cond_3

    .line 109
    .line 110
    :goto_1
    return v1

    .line 111
    :cond_3
    :goto_2
    return v2
.end method

.method public final x(Ljava/lang/String;J[BLjava/lang/String;Ljava/lang/String;IIJJ)LRe/h4;
    .locals 13

    .line 1
    move-object/from16 v0, p6

    .line 2
    .line 3
    move/from16 v1, p8

    .line 4
    .line 5
    invoke-static/range {p5 .. p5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string p1, "Upload uri is null or empty. Destination is unknown. Dropping batch. "

    .line 17
    .line 18
    iget-object p0, p0, LRe/m0;->y:LRe/o0;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object v3

    .line 24
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/measurement/N1;->C()Lcom/google/android/gms/internal/measurement/N1$a;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    move-object/from16 v4, p4

    .line 29
    .line 30
    invoke-static {v2, v4}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/google/android/gms/internal/measurement/N1$a;

    .line 35
    .line 36
    invoke-static {}, LRe/B2;->values()[LRe/B2;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    array-length v5, v4

    .line 41
    const/4 v6, 0x0

    .line 42
    move v7, v6

    .line 43
    :goto_0
    if-ge v7, v5, :cond_2

    .line 44
    .line 45
    aget-object v8, v4, v7

    .line 46
    .line 47
    invoke-virtual {v8}, LRe/B2;->a()I

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    move/from16 v10, p7

    .line 52
    .line 53
    if-ne v9, v10, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catch_0
    move-exception v0

    .line 60
    goto/16 :goto_5

    .line 61
    .line 62
    :cond_2
    sget-object v8, LRe/B2;->zzf:LRe/B2;

    .line 63
    .line 64
    :goto_1
    sget-object v4, LRe/B2;->zzb:LRe/B2;

    .line 65
    .line 66
    if-eq v8, v4, :cond_4

    .line 67
    .line 68
    sget-object v4, LRe/B2;->zze:LRe/B2;

    .line 69
    .line 70
    if-eq v8, v4, :cond_4

    .line 71
    .line 72
    if-lez v1, :cond_4

    .line 73
    .line 74
    new-instance v4, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object v5, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 80
    .line 81
    check-cast v5, Lcom/google/android/gms/internal/measurement/N1;

    .line 82
    .line 83
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/N1;->G()Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-static {v5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_3

    .line 100
    .line 101
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 106
    .line 107
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1$a;

    .line 112
    .line 113
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 114
    .line 115
    .line 116
    iget-object v9, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 117
    .line 118
    check-cast v9, Lcom/google/android/gms/internal/measurement/O1;

    .line 119
    .line 120
    invoke-static {v9, v1}, Lcom/google/android/gms/internal/measurement/O1;->z1(Lcom/google/android/gms/internal/measurement/O1;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    check-cast v7, Lcom/google/android/gms/internal/measurement/O1;

    .line 128
    .line 129
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_3
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 134
    .line 135
    .line 136
    iget-object v5, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 137
    .line 138
    check-cast v5, Lcom/google/android/gms/internal/measurement/N1;

    .line 139
    .line 140
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/N1;->A(Lcom/google/android/gms/internal/measurement/N1;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 144
    .line 145
    .line 146
    iget-object v5, v2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 147
    .line 148
    check-cast v5, Lcom/google/android/gms/internal/measurement/N1;

    .line 149
    .line 150
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/measurement/N1;->z(Lcom/google/android/gms/internal/measurement/N1;Ljava/util/ArrayList;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    new-instance v4, Ljava/util/HashMap;

    .line 154
    .line 155
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 156
    .line 157
    .line 158
    if-eqz v0, :cond_6

    .line 159
    .line 160
    const-string v5, "\r\n"

    .line 161
    .line 162
    invoke-virtual {v0, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    array-length v5, v0

    .line 167
    move v7, v6

    .line 168
    :goto_3
    if-ge v7, v5, :cond_6

    .line 169
    .line 170
    aget-object v9, v0, v7

    .line 171
    .line 172
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    if-nez v10, :cond_6

    .line 177
    .line 178
    const-string v10, "="

    .line 179
    .line 180
    const/4 v11, 0x2

    .line 181
    invoke-virtual {v9, v10, v11}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    array-length v12, v10

    .line 186
    if-eq v12, v11, :cond_5

    .line 187
    .line 188
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 193
    .line 194
    const-string v5, "Invalid upload header: "

    .line 195
    .line 196
    invoke-virtual {v0, v9, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_5
    aget-object v9, v10, v6

    .line 201
    .line 202
    const/4 v11, 0x1

    .line 203
    aget-object v10, v10, v11

    .line 204
    .line 205
    invoke-virtual {v4, v9, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    add-int/lit8 v7, v7, 0x1

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_6
    :goto_4
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    check-cast v0, Lcom/google/android/gms/internal/measurement/N1;

    .line 216
    .line 217
    new-instance v2, LRe/h4;

    .line 218
    .line 219
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 220
    .line 221
    .line 222
    move-wide v5, p2

    .line 223
    iput-wide v5, v2, LRe/h4;->a:J

    .line 224
    .line 225
    iput-object v0, v2, LRe/h4;->b:Lcom/google/android/gms/internal/measurement/N1;

    .line 226
    .line 227
    move-object/from16 v0, p5

    .line 228
    .line 229
    iput-object v0, v2, LRe/h4;->c:Ljava/lang/String;

    .line 230
    .line 231
    iput-object v4, v2, LRe/h4;->d:Ljava/util/HashMap;

    .line 232
    .line 233
    iput-object v8, v2, LRe/h4;->e:LRe/B2;

    .line 234
    .line 235
    move-wide/from16 v4, p9

    .line 236
    .line 237
    iput-wide v4, v2, LRe/h4;->f:J

    .line 238
    .line 239
    move-wide/from16 v4, p11

    .line 240
    .line 241
    iput-wide v4, v2, LRe/h4;->g:J

    .line 242
    .line 243
    iput v1, v2, LRe/h4;->h:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 244
    .line 245
    return-object v2

    .line 246
    :goto_5
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    const-string v1, "Failed to queued MeasurementBatch from upload_queue. appId"

    .line 251
    .line 252
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 253
    .line 254
    invoke-virtual {p0, v1, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    return-object v3
.end method

.method public final x0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final y(Landroid/database/Cursor;I)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_3

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    if-eq v0, v2, :cond_2

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x4

    .line 18
    if-eq v0, p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 29
    .line 30
    const-string p2, "Loaded invalid unknown value type, ignoring it"

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string p1, "Loaded invalid blob type value, ignoring it"

    .line 41
    .line 42
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 43
    .line 44
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object v1

    .line 48
    :cond_1
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_2
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getDouble(I)D

    .line 54
    .line 55
    .line 56
    move-result-wide p0

    .line 57
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_3
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 63
    .line 64
    .line 65
    move-result-wide p0

    .line 66
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string p1, "Loaded invalid null value from database"

    .line 76
    .line 77
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 78
    .line 79
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-object v1
.end method

.method public final y0()V
    .locals 10

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/o;->U()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, LRe/T3;->b:LRe/c4;

    .line 16
    .line 17
    iget-object v1, v0, LRe/c4;->j:LRe/t3;

    .line 18
    .line 19
    iget-object v1, v1, LRe/t3;->e:LRe/y0;

    .line 20
    .line 21
    invoke-virtual {v1}, LRe/y0;->a()J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    iget-object v3, p0, LRe/u1;->a:LRe/R0;

    .line 26
    .line 27
    iget-object v4, v3, LRe/R0;->H:Lse/a;

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    sub-long v1, v4, v1

    .line 37
    .line 38
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide v1

    .line 42
    sget-object v6, LRe/I;->L:LRe/S;

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-virtual {v6, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    check-cast v6, Ljava/lang/Long;

    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 52
    .line 53
    .line 54
    move-result-wide v8

    .line 55
    cmp-long v1, v1, v8

    .line 56
    .line 57
    if-lez v1, :cond_1

    .line 58
    .line 59
    iget-object v0, v0, LRe/c4;->j:LRe/t3;

    .line 60
    .line 61
    iget-object v0, v0, LRe/t3;->e:LRe/y0;

    .line 62
    .line 63
    invoke-virtual {v0, v4, v5}, LRe/y0;->b(J)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, LRe/o;->U()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v1, v3, LRe/R0;->H:Lse/a;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 88
    .line 89
    .line 90
    move-result-wide v1

    .line 91
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    sget-object v2, LRe/I;->Q:LRe/S;

    .line 96
    .line 97
    invoke-virtual {v2, v7}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Ljava/lang/Long;

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide v2

    .line 107
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    const-string v2, "queue"

    .line 116
    .line 117
    const-string v3, "abs(bundle_end_timestamp - ?) > cast(? as integer)"

    .line 118
    .line 119
    invoke-virtual {v0, v2, v3, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-lez v0, :cond_1

    .line 124
    .line 125
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 134
    .line 135
    const-string v1, "Deleted stale rows. rowsDeleted"

    .line 136
    .line 137
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :cond_1
    :goto_0
    return-void
.end method

.method public final z(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {v0, p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-interface {v1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 22
    .line 23
    .line 24
    return-object p0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    move-exception p2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 30
    .line 31
    .line 32
    const-string p0, ""

    .line 33
    .line 34
    return-object p0

    .line 35
    :goto_0
    :try_start_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 40
    .line 41
    const-string v0, "Database error"

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    :goto_1
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 50
    .line 51
    .line 52
    :cond_1
    throw p0
.end method

.method public final z0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
