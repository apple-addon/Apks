.class public final Lׅ/ap0;
.super Lׅ/vp0;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final c0(Landroid/database/sqlite/SQLiteDatabase;Landroid/content/Context;I)V
    .locals 8

    .line 1
    const-string p2, "folder_files_cue_folder_id"

    .line 2
    .line 3
    const-string p3, " on folder_files(cue_folder_id)"

    .line 4
    .line 5
    const-string v0, "CREATE INDEX IF NOT EXISTS "

    .line 6
    .line 7
    filled-new-array {v0, p2, p3}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {p1, p2}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p2, "ALTER TABLE "

    .line 15
    .line 16
    const-string p3, "folders"

    .line 17
    .line 18
    const-string v0, " ADD COLUMN "

    .line 19
    .line 20
    const-string v1, "duration"

    .line 21
    .line 22
    const-string v2, " INTEGER NOT NULL DEFAULT 0"

    .line 23
    .line 24
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {p1, v3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v3, "duration_all"

    .line 32
    .line 33
    filled-new-array {p2, p3, v0, v3, v2}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {p1, v4}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v4, "hier_duration"

    .line 41
    .line 42
    filled-new-array {p2, p3, v0, v4, v2}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {p1, v4}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v4, "hier_duration_all"

    .line 50
    .line 51
    filled-new-array {p2, p3, v0, v4, v2}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {p1, v4}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v4, "dur_meta"

    .line 59
    .line 60
    const-string v5, " STRING"

    .line 61
    .line 62
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-static {p1, v6}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v6, "dur_all_meta"

    .line 70
    .line 71
    filled-new-array {p2, p3, v0, v6, v5}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v7, "hier_dur_meta"

    .line 79
    .line 80
    filled-new-array {p2, p3, v0, v7, v5}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-string v7, "hier_dur_all_meta"

    .line 88
    .line 89
    filled-new-array {p2, p3, v0, v7, v5}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string v7, "hier_num_files"

    .line 97
    .line 98
    filled-new-array {p2, p3, v0, v7, v2}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string v7, "hier_num_all_files"

    .line 106
    .line 107
    filled-new-array {p2, p3, v0, v7, v2}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    invoke-static {p1, p3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    const-string p3, "albums"

    .line 115
    .line 116
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    filled-new-array {p2, p3, v0, v3, v2}, [Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    filled-new-array {p2, p3, v0, v6, v5}, [Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p3

    .line 141
    invoke-static {p1, p3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const-string p3, "artists"

    .line 145
    .line 146
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    filled-new-array {p2, p3, v0, v3, v2}, [Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    filled-new-array {p2, p3, v0, v6, v5}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p3

    .line 171
    invoke-static {p1, p3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string p3, "album_artists"

    .line 175
    .line 176
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    const-string v7, "_all INTEGER NOT NULL DEFAULT 0"

    .line 184
    .line 185
    filled-new-array {p2, p3, v0, v1, v7}, [Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v7

    .line 189
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    filled-new-array {p2, p3, v0, v6, v5}, [Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p3

    .line 203
    invoke-static {p1, p3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    const-string p3, "artist_albums"

    .line 207
    .line 208
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    filled-new-array {p2, p3, v0, v3, v2}, [Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    filled-new-array {p2, p3, v0, v6, v5}, [Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p3

    .line 233
    invoke-static {p1, p3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const-string p3, "composers"

    .line 237
    .line 238
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    filled-new-array {p2, p3, v0, v3, v2}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    invoke-static {p1, v7}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    filled-new-array {p2, p3, v0, v6, v5}, [Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p3

    .line 263
    invoke-static {p1, p3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    const-string p3, "genres"

    .line 267
    .line 268
    filled-new-array {p2, p3, v0, v1, v2}, [Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    invoke-static {p1, v1}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    filled-new-array {p2, p3, v0, v3, v2}, [Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-static {p1, v1}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-static {p1, v1}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    filled-new-array {p2, p3, v0, v6, v5}, [Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p3

    .line 293
    invoke-static {p1, p3}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    const-string p3, "playlists"

    .line 297
    .line 298
    filled-new-array {p2, p3, v0, v4, v5}, [Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object p2

    .line 302
    invoke-static {p1, p2}, Lׅ/vp0;->T(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    return-void
.end method
