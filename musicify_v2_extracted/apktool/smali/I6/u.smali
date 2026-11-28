.class public final LI6/u;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        ">;"
    }
.end annotation


# instance fields
.field public final f:Landroid/content/Context;

.field public g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public final h:Lcom/apple/android/music/download/b;

.field public final i:Z

.field public j:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

.field public final k:LXh/c;

.field public final l:LXh/c;

.field public final m:Lcom/apple/android/medialibrary/library/a$b;

.field public n:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

.field public o:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

.field public p:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;

.field public final q:Z

.field public final r:Lcom/apple/android/medialibrary/library/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLXh/c;LXh/c;Lcom/apple/android/medialibrary/library/a$b;Lcom/apple/android/medialibrary/library/a;ILcom/apple/android/medialibrary/library/a;Z)V
    .locals 1

    .line 1
    const-string v0, "u"

    .line 2
    .line 3
    invoke-direct {p0, p8, v0, p7}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LI6/u;->f:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p2, p0, LI6/u;->h:Lcom/apple/android/music/download/b;

    .line 9
    .line 10
    iput-boolean p3, p0, LI6/u;->i:Z

    .line 11
    .line 12
    iput-object p4, p0, LI6/u;->k:LXh/c;

    .line 13
    .line 14
    iput-object p5, p0, LI6/u;->l:LXh/c;

    .line 15
    .line 16
    iput-object p6, p0, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 17
    .line 18
    iput-boolean p10, p0, LI6/u;->q:Z

    .line 19
    .line 20
    iput-object p9, p0, LI6/u;->r:Lcom/apple/android/medialibrary/library/a;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final t()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final u(Lzh/o;)V
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    iget-object v0, v1, LI6/V;->c:LG6/g;

    .line 7
    .line 8
    invoke-interface {v0}, LG6/g;->state()Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    sget-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 13
    .line 14
    if-eq v5, v6, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, LG6/g;->E()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object v0, v1, LI6/V;->d:LAh/b;

    .line 26
    .line 27
    if-eqz v0, :cond_13

    .line 28
    .line 29
    invoke-interface {v0}, LAh/b;->e()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_13

    .line 34
    .line 35
    new-instance v0, LA6/b;

    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v3, "ERROR Not Ready to Initialize because it is in state: "

    .line 40
    .line 41
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-direct {v0, v1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2, v0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    if-ne v5, v0, :cond_1

    .line 62
    .line 63
    new-instance v0, Lcom/apple/android/medialibrary/results/h;

    .line 64
    .line 65
    sget-object v7, Lcom/apple/android/medialibrary/results/h$a;->NoReason:Lcom/apple/android/medialibrary/results/h$a;

    .line 66
    .line 67
    invoke-direct {v0, v7}, Lcom/apple/android/medialibrary/results/h;-><init>(Lcom/apple/android/medialibrary/results/h$a;)V

    .line 68
    .line 69
    .line 70
    iget-object v7, v1, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 71
    .line 72
    monitor-enter v7

    .line 73
    :try_start_0
    iget-object v8, v7, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 74
    .line 75
    iput-object v0, v8, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    monitor-exit v7

    .line 78
    invoke-virtual {v7, v6}, Lcom/apple/android/medialibrary/library/a$b;->a(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    :try_start_1
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw v0

    .line 85
    :cond_1
    :goto_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->VALIDATING:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 88
    .line 89
    .line 90
    iget-object v7, v1, LI6/u;->r:Lcom/apple/android/medialibrary/library/a;

    .line 91
    .line 92
    iget-object v8, v7, Lcom/apple/android/medialibrary/library/a;->c:Landroid/content/Context;

    .line 93
    .line 94
    :try_start_2
    new-instance v9, Lu6/a;

    .line 95
    .line 96
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v10, "MediaLibrary.sqlitedb"

    .line 101
    .line 102
    invoke-direct {v9, v0, v10, v6, v3}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 103
    .line 104
    .line 105
    iput-object v0, v9, Lu6/a;->a:Landroid/content/Context;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 106
    .line 107
    :try_start_3
    new-instance v10, Ljava/io/File;

    .line 108
    .line 109
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-string v11, "MediaLibraryCore"

    .line 114
    .line 115
    invoke-direct {v10, v0, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v10}, Ljava/io/File;->exists()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_2

    .line 123
    .line 124
    invoke-virtual {v10}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_2

    .line 129
    .line 130
    invoke-virtual {v10}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    array-length v0, v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 135
    int-to-long v10, v0

    .line 136
    const-wide/16 v12, 0x0

    .line 137
    .line 138
    cmp-long v0, v10, v12

    .line 139
    .line 140
    if-lez v0, :cond_2

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catch_0
    move-exception v0

    .line 144
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    :cond_2
    invoke-virtual {v9}, Lu6/a;->a()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 148
    .line 149
    .line 150
    :goto_1
    :try_start_5
    invoke-virtual {v9}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 151
    .line 152
    .line 153
    iget-object v0, v7, Lcom/apple/android/medialibrary/library/a;->D:Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 154
    .line 155
    if-eqz v0, :cond_5

    .line 156
    .line 157
    iget-object v0, v7, Lcom/apple/android/medialibrary/library/a;->o:Lcom/apple/android/music/download/b;

    .line 158
    .line 159
    if-eqz v0, :cond_3

    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/download/b;->d()Ljava/io/File;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    goto :goto_2

    .line 166
    :cond_3
    move-object v0, v6

    .line 167
    :goto_2
    invoke-static {v8}, LQ6/a;->a(Landroid/content/Context;)Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    if-eqz v0, :cond_4

    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    :goto_3
    move-object v11, v0

    .line 178
    goto :goto_4

    .line 179
    :cond_4
    const-string v0, ""

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :goto_4
    iget-object v0, v7, Lcom/apple/android/medialibrary/library/a;->A:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;

    .line 183
    .line 184
    iget-object v8, v7, Lcom/apple/android/medialibrary/library/a;->B:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;

    .line 185
    .line 186
    iget-object v10, v7, Lcom/apple/android/medialibrary/library/a;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;

    .line 187
    .line 188
    iget-boolean v12, v7, Lcom/apple/android/medialibrary/library/a;->n:Z

    .line 189
    .line 190
    iget-object v13, v7, Lcom/apple/android/medialibrary/library/a;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;

    .line 191
    .line 192
    iget-object v14, v7, Lcom/apple/android/medialibrary/library/a;->D:Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 193
    .line 194
    iget-object v15, v7, Lcom/apple/android/medialibrary/library/a;->w:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;

    .line 195
    .line 196
    iget-object v3, v7, Lcom/apple/android/medialibrary/library/a;->x:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;

    .line 197
    .line 198
    iget-object v4, v7, Lcom/apple/android/medialibrary/library/a;->y:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;

    .line 199
    .line 200
    iget-object v6, v7, Lcom/apple/android/medialibrary/library/a;->z:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;

    .line 201
    .line 202
    move-object/from16 v19, v0

    .line 203
    .line 204
    move-object/from16 v16, v3

    .line 205
    .line 206
    move-object/from16 v17, v4

    .line 207
    .line 208
    move-object/from16 v18, v6

    .line 209
    .line 210
    move-object/from16 v20, v8

    .line 211
    .line 212
    invoke-static/range {v9 .. v20}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->createLibrary(Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;Ljava/lang/String;ZLcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;)Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    iput-object v0, v7, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_5
    invoke-static {v8}, LQ6/a;->a(Landroid/content/Context;)Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    iget-object v15, v7, Lcom/apple/android/medialibrary/library/a;->A:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;

    .line 224
    .line 225
    iget-object v0, v7, Lcom/apple/android/medialibrary/library/a;->B:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;

    .line 226
    .line 227
    iget-object v9, v7, Lcom/apple/android/medialibrary/library/a;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;

    .line 228
    .line 229
    iget-object v10, v7, Lcom/apple/android/medialibrary/library/a;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;

    .line 230
    .line 231
    iget-object v11, v7, Lcom/apple/android/medialibrary/library/a;->w:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;

    .line 232
    .line 233
    iget-object v12, v7, Lcom/apple/android/medialibrary/library/a;->x:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;

    .line 234
    .line 235
    iget-object v13, v7, Lcom/apple/android/medialibrary/library/a;->y:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;

    .line 236
    .line 237
    iget-object v14, v7, Lcom/apple/android/medialibrary/library/a;->z:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;

    .line 238
    .line 239
    move-object/from16 v16, v0

    .line 240
    .line 241
    invoke-static/range {v8 .. v16}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->createLibrary(Lcom/apple/android/mediaservices/javanative/content/ContentBundle$ContentBundlePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;)Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    iput-object v0, v7, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 246
    .line 247
    :goto_5
    iget-object v0, v7, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 248
    .line 249
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    iget-object v0, v7, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 253
    .line 254
    if-eqz v0, :cond_6

    .line 255
    .line 256
    const/4 v0, 0x1

    .line 257
    goto :goto_8

    .line 258
    :catch_1
    move-exception v0

    .line 259
    goto :goto_7

    .line 260
    :catchall_1
    move-exception v0

    .line 261
    move-object v3, v0

    .line 262
    :try_start_6
    invoke-virtual {v9}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 263
    .line 264
    .line 265
    goto :goto_6

    .line 266
    :catchall_2
    move-exception v0

    .line 267
    :try_start_7
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 268
    .line 269
    .line 270
    :goto_6
    throw v3
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 271
    :goto_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    :cond_6
    const/4 v0, 0x0

    .line 275
    :goto_8
    iget-object v3, v7, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 276
    .line 277
    iput-object v3, v1, LI6/u;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 278
    .line 279
    if-nez v0, :cond_7

    .line 280
    .line 281
    new-instance v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 282
    .line 283
    new-instance v3, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 284
    .line 285
    sget-object v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidResources:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 286
    .line 287
    invoke-direct {v3, v4}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 288
    .line 289
    .line 290
    new-instance v4, Lcom/apple/android/medialibrary/results/h;

    .line 291
    .line 292
    sget-object v6, Lcom/apple/android/medialibrary/results/h$a;->ResourcesFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 293
    .line 294
    invoke-direct {v4, v6}, Lcom/apple/android/medialibrary/results/h;-><init>(Lcom/apple/android/medialibrary/results/h$a;)V

    .line 295
    .line 296
    .line 297
    const/16 v6, 0x33

    .line 298
    .line 299
    invoke-direct {v0, v6, v3, v4}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(ILcom/apple/android/medialibrary/results/SVMediaError;Lcom/apple/android/medialibrary/results/h;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v1, v0}, LI6/u;->v(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 303
    .line 304
    .line 305
    iget-object v0, v1, LI6/V;->d:LAh/b;

    .line 306
    .line 307
    if-eqz v0, :cond_13

    .line 308
    .line 309
    invoke-interface {v0}, LAh/b;->e()Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-nez v0, :cond_13

    .line 314
    .line 315
    new-instance v0, LA6/b;

    .line 316
    .line 317
    new-instance v1, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    const-string v3, "ERROR Library resources - Validation Error: "

    .line 320
    .line 321
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    invoke-direct {v0, v1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    invoke-interface {v2, v0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 335
    .line 336
    .line 337
    goto/16 :goto_f

    .line 338
    .line 339
    :cond_7
    iget-object v0, v1, LI6/u;->f:Landroid/content/Context;

    .line 340
    .line 341
    invoke-static {v0}, LQ6/c$a;->a(Landroid/content/Context;)V

    .line 342
    .line 343
    .line 344
    const-string v3, "getInstance(...)"

    .line 345
    .line 346
    iget-boolean v4, v1, LI6/u;->i:Z

    .line 347
    .line 348
    const-string v5, "DeorphaningWorker"

    .line 349
    .line 350
    if-eqz v4, :cond_8

    .line 351
    .line 352
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 353
    .line 354
    .line 355
    move-result-object v6

    .line 356
    invoke-static {v6, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v6, v5}, LN5/Z;->c(Ljava/lang/String;)LM5/w;

    .line 360
    .line 361
    .line 362
    :cond_8
    new-instance v6, Landroidx/work/impl/utils/h;

    .line 363
    .line 364
    sget-object v6, LM5/s;->NOT_REQUIRED:LM5/s;

    .line 365
    .line 366
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 367
    .line 368
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 369
    .line 370
    .line 371
    sget-object v9, LM5/s;->UNMETERED:LM5/s;

    .line 372
    .line 373
    const-string v7, "networkType"

    .line 374
    .line 375
    invoke-static {v9, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    new-instance v8, Landroidx/work/impl/utils/h;

    .line 379
    .line 380
    const/4 v7, 0x0

    .line 381
    invoke-direct {v8, v7}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 382
    .line 383
    .line 384
    invoke-static {v6}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 385
    .line 386
    .line 387
    move-result-object v18

    .line 388
    new-instance v7, LM5/e;

    .line 389
    .line 390
    const/4 v12, 0x0

    .line 391
    const/4 v13, 0x0

    .line 392
    const/4 v10, 0x1

    .line 393
    const/4 v11, 0x1

    .line 394
    const-wide/16 v14, -0x1

    .line 395
    .line 396
    move-wide/from16 v16, v14

    .line 397
    .line 398
    invoke-direct/range {v7 .. v18}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 399
    .line 400
    .line 401
    sget-object v6, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 402
    .line 403
    new-instance v8, LM5/B$a;

    .line 404
    .line 405
    const-class v10, Lcom/apple/android/medialibrary/operations/work/DeorphaningWorker;

    .line 406
    .line 407
    const-wide/16 v11, 0x1

    .line 408
    .line 409
    invoke-direct {v8, v10, v11, v12, v6}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 410
    .line 411
    .line 412
    iget-object v10, v8, LM5/E$a;->b:LU5/z;

    .line 413
    .line 414
    iput-object v7, v10, LU5/z;->j:LM5/e;

    .line 415
    .line 416
    iget-object v7, v8, LM5/E$a;->c:Ljava/util/Set;

    .line 417
    .line 418
    invoke-interface {v7, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    invoke-virtual {v8}, LM5/E$a;->a()LM5/E;

    .line 422
    .line 423
    .line 424
    move-result-object v7

    .line 425
    check-cast v7, LM5/B;

    .line 426
    .line 427
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 428
    .line 429
    .line 430
    move-result-object v8

    .line 431
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    sget-object v10, LM5/i;->KEEP:LM5/i;

    .line 435
    .line 436
    invoke-virtual {v8, v5, v10, v7}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 437
    .line 438
    .line 439
    if-nez v4, :cond_a

    .line 440
    .line 441
    :cond_9
    move/from16 v22, v4

    .line 442
    .line 443
    move-wide v4, v11

    .line 444
    goto :goto_9

    .line 445
    :cond_a
    const-string v5, "refresh_metadata_prefs"

    .line 446
    .line 447
    const/4 v7, 0x0

    .line 448
    invoke-virtual {v0, v5, v7}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 449
    .line 450
    .line 451
    move-result-object v5

    .line 452
    const-string v8, "getSharedPreferences(...)"

    .line 453
    .line 454
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    const-string v8, "lastExecutedForRevision"

    .line 458
    .line 459
    invoke-interface {v5, v8, v7}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 460
    .line 461
    .line 462
    move-result v5

    .line 463
    const/4 v7, 0x2

    .line 464
    if-eq v5, v7, :cond_9

    .line 465
    .line 466
    new-instance v5, Landroidx/work/impl/utils/h;

    .line 467
    .line 468
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 469
    .line 470
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 471
    .line 472
    .line 473
    new-instance v8, Landroidx/work/impl/utils/h;

    .line 474
    .line 475
    const/4 v7, 0x0

    .line 476
    invoke-direct {v8, v7}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 477
    .line 478
    .line 479
    invoke-static {v5}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 480
    .line 481
    .line 482
    move-result-object v18

    .line 483
    new-instance v7, LM5/e;

    .line 484
    .line 485
    move-wide v10, v11

    .line 486
    const/4 v12, 0x0

    .line 487
    const/4 v13, 0x0

    .line 488
    move-wide v14, v10

    .line 489
    const/4 v10, 0x1

    .line 490
    const/4 v11, 0x1

    .line 491
    move-wide/from16 v16, v14

    .line 492
    .line 493
    const-wide/16 v14, -0x1

    .line 494
    .line 495
    move-wide/from16 v19, v16

    .line 496
    .line 497
    move-wide/from16 v16, v14

    .line 498
    .line 499
    move/from16 v22, v4

    .line 500
    .line 501
    move-wide/from16 v4, v19

    .line 502
    .line 503
    invoke-direct/range {v7 .. v18}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 504
    .line 505
    .line 506
    new-instance v8, LM5/u$a;

    .line 507
    .line 508
    const-class v10, Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;

    .line 509
    .line 510
    invoke-direct {v8, v10}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 511
    .line 512
    .line 513
    iget-object v10, v8, LM5/E$a;->b:LU5/z;

    .line 514
    .line 515
    iput-object v7, v10, LU5/z;->j:LM5/e;

    .line 516
    .line 517
    const-string v7, "RefreshMetadataWorker"

    .line 518
    .line 519
    iget-object v10, v8, LM5/E$a;->c:Ljava/util/Set;

    .line 520
    .line 521
    invoke-interface {v10, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    invoke-virtual {v8}, LM5/E$a;->a()LM5/E;

    .line 525
    .line 526
    .line 527
    move-result-object v8

    .line 528
    check-cast v8, LM5/u;

    .line 529
    .line 530
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 531
    .line 532
    .line 533
    move-result-object v10

    .line 534
    invoke-static {v10, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    sget-object v11, LM5/j;->REPLACE:LM5/j;

    .line 538
    .line 539
    invoke-virtual {v10, v7, v11, v8}, LM5/D;->a(Ljava/lang/String;LM5/j;LM5/u;)LM5/v;

    .line 540
    .line 541
    .line 542
    :goto_9
    new-instance v7, Landroidx/work/impl/utils/h;

    .line 543
    .line 544
    new-instance v7, Ljava/util/LinkedHashSet;

    .line 545
    .line 546
    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    .line 547
    .line 548
    .line 549
    new-instance v8, Landroidx/work/impl/utils/h;

    .line 550
    .line 551
    const/4 v10, 0x0

    .line 552
    invoke-direct {v8, v10}, Landroidx/work/impl/utils/h;-><init>(Landroid/net/NetworkRequest;)V

    .line 553
    .line 554
    .line 555
    new-instance v11, LM5/B$a;

    .line 556
    .line 557
    const-class v12, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;

    .line 558
    .line 559
    invoke-direct {v11, v12, v4, v5, v6}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 560
    .line 561
    .line 562
    invoke-static {v7}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 563
    .line 564
    .line 565
    move-result-object v18

    .line 566
    new-instance v7, LM5/e;

    .line 567
    .line 568
    const/4 v12, 0x0

    .line 569
    const/4 v13, 0x0

    .line 570
    move-object/from16 v21, v10

    .line 571
    .line 572
    const/4 v10, 0x0

    .line 573
    move-object v4, v11

    .line 574
    const/4 v11, 0x1

    .line 575
    const-wide/16 v14, -0x1

    .line 576
    .line 577
    move-wide/from16 v16, v14

    .line 578
    .line 579
    invoke-direct/range {v7 .. v18}, LM5/e;-><init>(Landroidx/work/impl/utils/h;LM5/s;ZZZZJJLjava/util/Set;)V

    .line 580
    .line 581
    .line 582
    iget-object v5, v4, LM5/E$a;->b:LU5/z;

    .line 583
    .line 584
    iput-object v7, v5, LU5/z;->j:LM5/e;

    .line 585
    .line 586
    const-string v5, "UpdateSubsPlaylistsWrk"

    .line 587
    .line 588
    iget-object v6, v4, LM5/E$a;->c:Ljava/util/Set;

    .line 589
    .line 590
    invoke-interface {v6, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 591
    .line 592
    .line 593
    invoke-virtual {v4}, LM5/E$a;->a()LM5/E;

    .line 594
    .line 595
    .line 596
    move-result-object v4

    .line 597
    check-cast v4, LM5/B;

    .line 598
    .line 599
    invoke-static {v0}, LN5/Z;->f(Landroid/content/Context;)LN5/Z;

    .line 600
    .line 601
    .line 602
    move-result-object v6

    .line 603
    invoke-static {v6, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    sget-object v3, LM5/i;->REPLACE:LM5/i;

    .line 607
    .line 608
    invoke-virtual {v6, v5, v3, v4}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 609
    .line 610
    .line 611
    new-instance v3, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 612
    .line 613
    new-instance v4, LH6/b;

    .line 614
    .line 615
    const/4 v7, 0x1

    .line 616
    invoke-direct {v4, v1, v7, v2}, LH6/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 617
    .line 618
    .line 619
    invoke-direct {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;-><init>(LG6/k;)V

    .line 620
    .line 621
    .line 622
    iput-object v3, v1, LI6/u;->n:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 623
    .line 624
    new-instance v4, LG8/t;

    .line 625
    .line 626
    const/4 v5, 0x3

    .line 627
    invoke-direct {v4, v1, v5}, LG8/t;-><init>(Ljava/lang/Object;I)V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->setInitialLibraryRevisionStepsStatus(LG6/c;)V

    .line 631
    .line 632
    .line 633
    new-instance v3, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

    .line 634
    .line 635
    new-instance v4, LI6/t;

    .line 636
    .line 637
    const/4 v5, 0x0

    .line 638
    invoke-direct {v4, v1, v5}, LI6/t;-><init>(Ljava/lang/Object;I)V

    .line 639
    .line 640
    .line 641
    invoke-direct {v3, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;-><init>(LG6/k;)V

    .line 642
    .line 643
    .line 644
    iput-object v3, v1, LI6/u;->o:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

    .line 645
    .line 646
    new-instance v3, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;

    .line 647
    .line 648
    invoke-direct {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;-><init>()V

    .line 649
    .line 650
    .line 651
    iput-object v3, v1, LI6/u;->p:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;

    .line 652
    .line 653
    :try_start_8
    const-string v9, ""

    .line 654
    .line 655
    iget-object v3, v1, LI6/u;->h:Lcom/apple/android/music/download/b;

    .line 656
    .line 657
    if-eqz v3, :cond_b

    .line 658
    .line 659
    invoke-virtual {v3}, Lcom/apple/android/music/download/b;->d()Ljava/io/File;

    .line 660
    .line 661
    .line 662
    move-result-object v6

    .line 663
    goto :goto_a

    .line 664
    :cond_b
    move-object/from16 v6, v21

    .line 665
    .line 666
    :goto_a
    if-eqz v6, :cond_c

    .line 667
    .line 668
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    :cond_c
    invoke-static {v0}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 672
    .line 673
    .line 674
    move-result-object v3

    .line 675
    invoke-virtual {v3}, LL6/a;->a()LB6/h;

    .line 676
    .line 677
    .line 678
    move-result-object v3

    .line 679
    new-instance v13, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;

    .line 680
    .line 681
    invoke-direct {v13, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;-><init>(LB6/h;)V

    .line 682
    .line 683
    .line 684
    new-instance v3, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 685
    .line 686
    invoke-direct {v3}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 687
    .line 688
    .line 689
    invoke-static {v3}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 690
    .line 691
    .line 692
    iget v3, v3, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 693
    .line 694
    const/16 v4, 0x64

    .line 695
    .line 696
    if-eq v3, v4, :cond_e

    .line 697
    .line 698
    const/16 v4, 0xc8

    .line 699
    .line 700
    if-ne v3, v4, :cond_d

    .line 701
    .line 702
    goto :goto_b

    .line 703
    :cond_d
    move v3, v5

    .line 704
    goto :goto_c

    .line 705
    :cond_e
    :goto_b
    move v3, v7

    .line 706
    :goto_c
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 707
    .line 708
    const/16 v6, 0x23

    .line 709
    .line 710
    if-lt v4, v6, :cond_f

    .line 711
    .line 712
    move v4, v7

    .line 713
    goto :goto_d

    .line 714
    :cond_f
    move v4, v5

    .line 715
    :goto_d
    if-nez v3, :cond_10

    .line 716
    .line 717
    if-eqz v4, :cond_10

    .line 718
    .line 719
    move v15, v7

    .line 720
    goto :goto_e

    .line 721
    :cond_10
    move v15, v5

    .line 722
    :goto_e
    iget-object v3, v1, LI6/u;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 723
    .line 724
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 725
    .line 726
    .line 727
    move-result-object v8

    .line 728
    iget-object v10, v1, LI6/u;->n:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 729
    .line 730
    iget-object v11, v1, LI6/u;->o:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

    .line 731
    .line 732
    iget-object v12, v1, LI6/u;->p:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;

    .line 733
    .line 734
    iget-boolean v14, v1, LI6/u;->q:Z

    .line 735
    .line 736
    invoke-virtual/range {v8 .. v15}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->initialize(Ljava/lang/String;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/InitializeLibraryErrorCallback;Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVInitialLibraryRevisionStepsStatusNative;ZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 737
    .line 738
    .line 739
    move-result-object v3

    .line 740
    new-instance v4, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 741
    .line 742
    invoke-direct {v4, v3}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;)V

    .line 743
    .line 744
    .line 745
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 746
    .line 747
    .line 748
    move-result-object v3

    .line 749
    sget-object v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 750
    .line 751
    if-ne v3, v4, :cond_11

    .line 752
    .line 753
    sget-object v3, LG6/f;->INSTANCE:LG6/f;

    .line 754
    .line 755
    invoke-virtual {v3, v0}, LG6/f;->a(Landroid/content/Context;)V

    .line 756
    .line 757
    .line 758
    :cond_11
    if-eqz v22, :cond_12

    .line 759
    .line 760
    iget-object v0, v1, LI6/u;->j:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 761
    .line 762
    invoke-virtual {v1, v0}, LI6/u;->v(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 763
    .line 764
    .line 765
    iget-object v0, v1, LI6/V;->d:LAh/b;

    .line 766
    .line 767
    invoke-interface {v0}, LAh/b;->e()Z

    .line 768
    .line 769
    .line 770
    move-result v0

    .line 771
    if-nez v0, :cond_12

    .line 772
    .line 773
    iget-object v0, v1, LI6/u;->j:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 774
    .line 775
    iget-object v0, v0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 776
    .line 777
    invoke-interface {v2, v0}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 778
    .line 779
    .line 780
    :cond_12
    iget-object v0, v1, LI6/u;->n:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;

    .line 781
    .line 782
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 783
    .line 784
    .line 785
    iget-object v0, v1, LI6/u;->o:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;

    .line 786
    .line 787
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    .line 788
    .line 789
    .line 790
    goto :goto_f

    .line 791
    :catch_2
    move-exception v0

    .line 792
    new-instance v1, Ljava/lang/StringBuilder;

    .line 793
    .line 794
    const-string v2, "ERROR Initializing library "

    .line 795
    .line 796
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 797
    .line 798
    .line 799
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v0

    .line 803
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 804
    .line 805
    .line 806
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    if-eqz v0, :cond_13

    .line 811
    .line 812
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 813
    .line 814
    .line 815
    move-result-object v1

    .line 816
    if-eqz v1, :cond_13

    .line 817
    .line 818
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 819
    .line 820
    .line 821
    move-result-object v1

    .line 822
    invoke-virtual {v1, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->log(Ljava/lang/String;)V

    .line 823
    .line 824
    .line 825
    :cond_13
    :goto_f
    return-void
.end method

.method public final v(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 5
    .line 6
    iget-object v1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x33

    .line 16
    .line 17
    if-ne v0, v1, :cond_2

    .line 18
    .line 19
    new-instance v0, LA6/a;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v2, "LIBRARY_VALIDATION_ERROR failedReason: "

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v2, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->c:Lcom/apple/android/medialibrary/results/h;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 62
    .line 63
    iget-object v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->c:Lcom/apple/android/medialibrary/results/h;

    .line 64
    .line 65
    monitor-enter v1

    .line 66
    :try_start_0
    iget-object v2, v1, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 67
    .line 68
    iput-object v0, v2, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    monitor-exit v1

    .line 71
    iget-object v0, p0, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 72
    .line 73
    iget-object v1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/library/a$b;->a(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->c:Lcom/apple/android/medialibrary/results/h;

    .line 79
    .line 80
    iget-object v0, v0, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 81
    .line 82
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :catchall_0
    move-exception p0

    .line 88
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    throw p0

    .line 90
    :cond_2
    const/16 v1, 0x32

    .line 91
    .line 92
    if-ne v0, v1, :cond_7

    .line 93
    .line 94
    iget-object v0, p0, LI6/u;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->libraryRevisionNumber()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-gez v0, :cond_3

    .line 105
    .line 106
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-object v2, p0, LI6/u;->f:Landroid/content/Context;

    .line 111
    .line 112
    check-cast v1, Lmb/b;

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Lmb/b;->g(Landroid/content/Context;)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-nez v1, :cond_3

    .line 119
    .line 120
    const/4 v1, 0x1

    .line 121
    goto :goto_0

    .line 122
    :cond_3
    const/4 v1, 0x0

    .line 123
    :goto_0
    if-gtz v0, :cond_6

    .line 124
    .line 125
    if-eqz v1, :cond_4

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_4
    iget-object v0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 129
    .line 130
    iget-object v1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->c:Lcom/apple/android/medialibrary/results/h;

    .line 131
    .line 132
    iget-object v2, p0, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 133
    .line 134
    invoke-virtual {v2, v0}, Lcom/apple/android/medialibrary/library/a$b;->a(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 138
    .line 139
    monitor-enter v2

    .line 140
    :try_start_2
    iget-object v3, v2, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 141
    .line 142
    iput-object v1, v3, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 143
    .line 144
    monitor-exit v2

    .line 145
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    iget-object v2, v1, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 153
    .line 154
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    new-instance v2, LA6/a;

    .line 158
    .line 159
    new-instance v3, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    const-string v4, "LIBRARY_UPDATE_ERROR errorCode: "

    .line 162
    .line 163
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v0, " reason: "

    .line 174
    .line 175
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    iget-object v0, v1, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 179
    .line 180
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v2}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    if-eqz v0, :cond_5

    .line 198
    .line 199
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {v0, v2}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 204
    .line 205
    .line 206
    :cond_5
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 207
    .line 208
    invoke-virtual {p0, v0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :catchall_1
    move-exception p0

    .line 213
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 214
    throw p0

    .line 215
    :cond_6
    :goto_1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 216
    .line 217
    invoke-virtual {p0, v0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 218
    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_7
    const/16 v1, 0x1f

    .line 222
    .line 223
    const/16 v2, 0x1e

    .line 224
    .line 225
    if-eq v0, v2, :cond_8

    .line 226
    .line 227
    if-ne v0, v1, :cond_a

    .line 228
    .line 229
    :cond_8
    iget-object v3, p0, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 230
    .line 231
    monitor-enter v3

    .line 232
    :try_start_4
    iget-object v4, v3, Lcom/apple/android/medialibrary/library/a$b;->a:Lcom/apple/android/medialibrary/library/a;

    .line 233
    .line 234
    iget-object v4, v4, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 235
    .line 236
    monitor-exit v3

    .line 237
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIAL_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 238
    .line 239
    if-ne v4, v3, :cond_9

    .line 240
    .line 241
    if-ne v0, v1, :cond_9

    .line 242
    .line 243
    new-instance p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 244
    .line 245
    invoke-direct {p1, v2}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 246
    .line 247
    .line 248
    :cond_9
    iget-object v0, p0, LI6/u;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 249
    .line 250
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->libraryRevisionNumber()I

    .line 255
    .line 256
    .line 257
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 258
    .line 259
    invoke-virtual {p0, v0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 260
    .line 261
    .line 262
    iget-object v0, p0, LI6/u;->f:Landroid/content/Context;

    .line 263
    .line 264
    invoke-static {v0}, LQ6/c$a;->a(Landroid/content/Context;)V

    .line 265
    .line 266
    .line 267
    :cond_a
    :goto_2
    invoke-virtual {p0, p1}, LI6/u;->x(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :catchall_2
    move-exception p0

    .line 272
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 273
    throw p0
.end method

.method public final w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI6/u;->m:Lcom/apple/android/medialibrary/library/a$b;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/library/a$b;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LI6/u;->k:LXh/c;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LXh/c;->c(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final x(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    iget-object p0, p0, LI6/u;->l:LXh/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LXh/c;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/16 v0, 0x32

    .line 13
    .line 14
    iget p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 15
    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    new-instance p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, LXh/c;->c(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
