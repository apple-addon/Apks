.class public final Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;
.super Landroid/app/IntentService;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static volatile A:Z

.field public static H:Landroid/content/ComponentName;

.field public static final K:Ljava/security/SecureRandom;

.field public static volatile X:Z

.field public static x:I

.field public static final y:Lj$/util/concurrent/ConcurrentHashMap$KeySetView;


# instance fields
.field public final B:Lׅ/ml1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lj$/util/concurrent/ConcurrentHashMap;->newKeySet()Lj$/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->y:Lj$/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 6
    .line 7
    new-instance v0, Ljava/security/SecureRandom;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->K:Ljava/security/SecureRandom;

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "ScanDispatcherService"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Landroid/app/IntentService;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/ml1;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/os/Binder;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->B:Lׅ/ml1;

    .line 12
    .line 13
    return-void
.end method

.method public static final B(Landroid/content/Context;Ljava/lang/String;ZZZI)V
    .locals 2

    .line 1
    sget v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "com.maxmpz.audioplayer.ACTION_SCAN_TAGS"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lׅ/gb0;->х(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    const-string p3, "fastScan"

    .line 24
    .line 25
    invoke-virtual {v0, p3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    :cond_0
    if-eqz p2, :cond_1

    .line 29
    .line 30
    const-string p2, "eraseTags"

    .line 31
    .line 32
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    :cond_1
    if-eqz p4, :cond_2

    .line 36
    .line 37
    const-string p2, "rescanLyricsTags"

    .line 38
    .line 39
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    :cond_2
    const-string p2, "cause"

    .line 43
    .line 44
    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    if-eqz p5, :cond_3

    .line 48
    .line 49
    const-string p1, "data_changed_flags"

    .line 50
    .line 51
    invoke-virtual {v0, p1, p5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    :cond_3
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catchall_0
    move-exception p0

    .line 59
    const-string p1, "ScanDispatcherService"

    .line 60
    .line 61
    const-string p2, ""

    .line 62
    .line 63
    invoke-static {p1, p2, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    :cond_4
    return-void
.end method

.method public static final В(Landroid/content/Context;Ljava/lang/String;ZZZZZZZ)V
    .locals 10

    .line 1
    const/4 v2, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v3, p2

    .line 5
    move v4, p3

    .line 6
    move v5, p4

    .line 7
    move v6, p5

    .line 8
    move/from16 v7, p6

    .line 9
    .line 10
    move/from16 v8, p7

    .line 11
    .line 12
    move/from16 v9, p8

    .line 13
    .line 14
    invoke-static/range {v0 .. v9}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->B:Lׅ/ml1;

    .line 2
    .line 3
    return-object p1
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d03c4

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    sput-boolean p1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 8
    .line 9
    sget-object p2, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->o:Lׅ/ka1;

    .line 10
    .line 11
    iget-object p3, p2, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter p3

    .line 14
    :try_start_0
    sput-boolean p1, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->о:Z

    .line 15
    .line 16
    iget-object p1, p2, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Ljava/util/HashSet;

    .line 19
    .line 20
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    monitor-exit p3

    .line 25
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    check-cast p2, Lׅ/ab2;

    .line 40
    .line 41
    sget-object p3, Lׅ/kl1;->A:Lׅ/kl1;

    .line 42
    .line 43
    invoke-virtual {p2, p3}, Lׅ/ab2;->B(Lׅ/kl1;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    monitor-exit p3

    .line 49
    throw p1

    .line 50
    :cond_0
    return-void
.end method

.method public final onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/IntentService;->onCreate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d015b

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    const v0, 0x7f0d015b

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Landroid/app/IntentService;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onHandleIntent(Landroid/content/Intent;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "onlyIfEmpty"

    .line 6
    .line 7
    const-string v3, "dbWasEmpty"

    .line 8
    .line 9
    const-string v4, "com.maxmpz.audioplayer.ACTION_SCAN_TAGS"

    .line 10
    .line 11
    const-string v5, "path"

    .line 12
    .line 13
    const-string v6, "Invalid targeted scan intent="

    .line 14
    .line 15
    const-string v7, "Targeted folder scan stopped status="

    .line 16
    .line 17
    const-string v8, "Scan requested: "

    .line 18
    .line 19
    const-string v9, "Ignoring unsupported direct targeted tags scan path="

    .line 20
    .line 21
    const-string v10, "Media not mounted, storageState="

    .line 22
    .line 23
    sget-boolean v11, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 24
    .line 25
    if-eqz v11, :cond_0

    .line 26
    .line 27
    goto/16 :goto_a

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v1}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    .line 30
    .line 31
    .line 32
    move-result-object v11

    .line 33
    const-string v12, "null cannot be cast to non-null type com.maxmpz.widget.StateBusHost"

    .line 34
    .line 35
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    check-cast v11, Lׅ/bx1;

    .line 39
    .line 40
    const v12, 0x7f0d015b

    .line 41
    .line 42
    .line 43
    invoke-interface {v11, v12}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    const v12, 0x7f0d03f8

    .line 48
    .line 49
    .line 50
    invoke-interface {v11, v12}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    const-string v12, "ScanDispatcherService"

    .line 55
    .line 56
    if-eqz v11, :cond_1

    .line 57
    .line 58
    const-string v0, "skipping scan, device is shutting down"

    .line 59
    .line 60
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    if-nez v0, :cond_2

    .line 65
    .line 66
    const-string v0, "null intent"

    .line 67
    .line 68
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 73
    .line 74
    const/16 v13, 0x17

    .line 75
    .line 76
    if-lt v11, v13, :cond_5

    .line 77
    .line 78
    invoke-static {v1}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 79
    .line 80
    .line 81
    move-result v13

    .line 82
    if-nez v13, :cond_5

    .line 83
    .line 84
    const/16 v13, 0x21

    .line 85
    .line 86
    if-lt v11, v13, :cond_3

    .line 87
    .line 88
    invoke-static {v1}, Lׅ/ip0;->А(Landroid/content/Context;)Z

    .line 89
    .line 90
    .line 91
    move-result v13

    .line 92
    if-eqz v13, :cond_5

    .line 93
    .line 94
    :cond_3
    const-string v13, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 95
    .line 96
    invoke-virtual {v1, v13}, Landroid/app/IntentService;->checkSelfPermission(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    if-nez v13, :cond_4

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_4
    const-string v0, "skipping scan, no storage permission(s)"

    .line 104
    .line 105
    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_5
    :goto_0
    const/16 v13, 0x1a

    .line 110
    .line 111
    const/4 v14, 0x0

    .line 112
    if-ge v11, v13, :cond_6

    .line 113
    .line 114
    :try_start_0
    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v11

    .line 118
    const-string v13, "mounted"

    .line 119
    .line 120
    invoke-static {v11, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    if-nez v13, :cond_6

    .line 125
    .line 126
    const-string v13, "mounted_ro"

    .line 127
    .line 128
    invoke-static {v11, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    if-nez v13, :cond_6

    .line 133
    .line 134
    new-instance v0, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    .line 148
    .line 149
    sput v14, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 150
    .line 151
    return-void

    .line 152
    :catchall_0
    move-exception v0

    .line 153
    goto/16 :goto_7

    .line 154
    .line 155
    :catch_0
    move-exception v0

    .line 156
    goto/16 :goto_9

    .line 157
    .line 158
    :cond_6
    :try_start_1
    const-string v10, "provider"

    .line 159
    .line 160
    invoke-virtual {v0, v10}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    invoke-virtual {v0, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v11

    .line 168
    invoke-static {v10, v11}, Lׅ/s21;->w(Ljava/lang/String;Ljava/lang/String;)Lׅ/wl1;

    .line 169
    .line 170
    .line 171
    move-result-object v10

    .line 172
    iget-object v11, v10, Lׅ/wl1;->В:Lׅ/xl1;

    .line 173
    .line 174
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 175
    .line 176
    .line 177
    move-result v11

    .line 178
    const/4 v13, 0x2

    .line 179
    const/4 v15, 0x1

    .line 180
    if-eqz v11, :cond_a

    .line 181
    .line 182
    if-eq v11, v15, :cond_8

    .line 183
    .line 184
    if-ne v11, v13, :cond_7

    .line 185
    .line 186
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->K(Landroid/content/Intent;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    new-instance v2, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 203
    .line 204
    .line 205
    sput v14, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 206
    .line 207
    return-void

    .line 208
    :cond_7
    :try_start_2
    new-instance v0, Lׅ/zm;

    .line 209
    .line 210
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 211
    .line 212
    .line 213
    throw v0

    .line 214
    :cond_8
    iget-object v6, v10, Lׅ/wl1;->B:Lׅ/vl1;
    :try_end_2
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 215
    .line 216
    if-nez v6, :cond_9

    .line 217
    .line 218
    sput v14, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 219
    .line 220
    return-void

    .line 221
    :cond_9
    :try_start_3
    invoke-static {v0, v6}, Lׅ/gb0;->A(Landroid/content/Intent;Lׅ/vl1;)V

    .line 222
    .line 223
    .line 224
    const/4 v6, 0x1

    .line 225
    goto :goto_1

    .line 226
    :cond_a
    const/4 v6, 0x0

    .line 227
    :goto_1
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v16
    :try_end_3
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 235
    const/16 v17, 0x2

    .line 236
    .line 237
    const-string v13, "internal_targeted_tag_followup"

    .line 238
    .line 239
    const/16 v18, 0x0

    .line 240
    .line 241
    const/16 v19, 0x1

    .line 242
    .line 243
    const-wide/16 v14, 0x0

    .line 244
    .line 245
    if-eqz v16, :cond_c

    .line 246
    .line 247
    if-eqz v6, :cond_c

    .line 248
    .line 249
    :try_start_4
    invoke-virtual {v0, v13, v14, v15}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 250
    .line 251
    .line 252
    move-result-wide v20

    .line 253
    cmp-long v16, v20, v14

    .line 254
    .line 255
    if-eqz v16, :cond_b

    .line 256
    .line 257
    move-wide/from16 v22, v14

    .line 258
    .line 259
    sget-object v14, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->y:Lj$/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 260
    .line 261
    invoke-static/range {v20 .. v21}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 262
    .line 263
    .line 264
    move-result-object v15

    .line 265
    invoke-virtual {v14, v15}, Lj$/util/concurrent/ConcurrentHashMap$KeySetView;->remove(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v14

    .line 269
    if-eqz v14, :cond_b

    .line 270
    .line 271
    goto :goto_2

    .line 272
    :cond_b
    invoke-virtual {v0, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    new-instance v2, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 289
    .line 290
    .line 291
    sput v18, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 292
    .line 293
    return-void

    .line 294
    :cond_c
    move-wide/from16 v22, v14

    .line 295
    .line 296
    :goto_2
    :try_start_5
    const-string v9, "cause"

    .line 297
    .line 298
    invoke-virtual {v0, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v9

    .line 302
    iget-object v10, v10, Lׅ/wl1;->B:Lׅ/vl1;

    .line 303
    .line 304
    new-instance v14, Ljava/lang/StringBuilder;

    .line 305
    .line 306
    invoke-direct {v14, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    const-string v8, " "

    .line 313
    .line 314
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    const-string v8, " target="

    .line 321
    .line 322
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v8

    .line 332
    invoke-static {v12, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 333
    .line 334
    .line 335
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 336
    .line 337
    .line 338
    move-result v8

    .line 339
    if-nez v8, :cond_d

    .line 340
    .line 341
    const-string v0, "libs not loaded, skipping scan"

    .line 342
    .line 343
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 344
    .line 345
    .line 346
    sput v18, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 347
    .line 348
    return-void

    .line 349
    :cond_d
    :try_start_6
    invoke-virtual {v0, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 350
    .line 351
    .line 352
    move-result v8

    .line 353
    if-eqz v8, :cond_e

    .line 354
    .line 355
    const/4 v8, 0x0

    .line 356
    invoke-virtual {v0, v3, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    goto :goto_3

    .line 361
    :cond_e
    invoke-static {v1}, Lׅ/gb0;->А(Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;)Z

    .line 362
    .line 363
    .line 364
    move-result v8

    .line 365
    invoke-virtual {v0, v3, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 366
    .line 367
    .line 368
    move v3, v8

    .line 369
    :goto_3
    const-string v8, "com.maxmpz.audioplayer.ACTION_SCAN_DIRS"

    .line 370
    .line 371
    invoke-static {v11, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v8

    .line 375
    if-eqz v8, :cond_16

    .line 376
    .line 377
    const/4 v8, 0x0

    .line 378
    invoke-virtual {v0, v2, v8}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 379
    .line 380
    .line 381
    move-result v9

    .line 382
    if-eqz v9, :cond_f

    .line 383
    .line 384
    if-nez v3, :cond_f

    .line 385
    .line 386
    const-string v0, "db is not empty, skipping scan"

    .line 387
    .line 388
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_6
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 389
    .line 390
    .line 391
    sput v8, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 392
    .line 393
    return-void

    .line 394
    :cond_f
    :try_start_7
    sput v19, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 395
    .line 396
    invoke-static {}, Lׅ/ty1;->А()V

    .line 397
    .line 398
    .line 399
    new-instance v3, Lׅ/q40;

    .line 400
    .line 401
    invoke-direct {v3, v1}, Lׅ/q40;-><init>(Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v3, v0}, Lׅ/q40;->А(Landroid/content/Intent;)Lׅ/n40;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    iget-object v8, v3, Lׅ/n40;->А:Lׅ/z4;

    .line 409
    .line 410
    if-eqz v6, :cond_10

    .line 411
    .line 412
    iget-object v9, v3, Lׅ/n40;->В:Lׅ/o40;

    .line 413
    .line 414
    sget-object v10, Lׅ/o40;->B:Lׅ/o40;

    .line 415
    .line 416
    if-eq v9, v10, :cond_10

    .line 417
    .line 418
    new-instance v0, Ljava/lang/StringBuilder;

    .line 419
    .line 420
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 431
    .line 432
    .line 433
    const/16 v18, 0x0

    .line 434
    .line 435
    sput v18, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 436
    .line 437
    return-void

    .line 438
    :cond_10
    :try_start_8
    new-instance v7, Landroid/os/Bundle;

    .line 439
    .line 440
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    if-nez v0, :cond_11

    .line 445
    .line 446
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 447
    .line 448
    :cond_11
    invoke-direct {v7, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v7, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    if-eqz v6, :cond_13

    .line 455
    .line 456
    iget-object v0, v3, Lׅ/n40;->B:Ljava/lang/String;

    .line 457
    .line 458
    invoke-virtual {v7, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    :cond_12
    sget-object v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->K:Ljava/security/SecureRandom;

    .line 462
    .line 463
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 464
    .line 465
    .line 466
    move-result-wide v2

    .line 467
    cmp-long v0, v2, v22

    .line 468
    .line 469
    if-eqz v0, :cond_12

    .line 470
    .line 471
    sget-object v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->y:Lj$/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 472
    .line 473
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 474
    .line 475
    .line 476
    move-result-object v5

    .line 477
    invoke-virtual {v0, v5}, Lj$/util/concurrent/ConcurrentHashMap$KeySetView;->add(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    if-eqz v0, :cond_12

    .line 482
    .line 483
    invoke-virtual {v7, v13, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 484
    .line 485
    .line 486
    :cond_13
    new-instance v0, Landroid/content/Intent;

    .line 487
    .line 488
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 489
    .line 490
    .line 491
    invoke-static {v1}, Lׅ/gb0;->х(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    invoke-virtual {v0, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-virtual {v0, v7}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    const-string v2, "pre_scan_stats"

    .line 508
    .line 509
    if-eqz v8, :cond_14

    .line 510
    .line 511
    iget-object v3, v8, Lׅ/z4;->A:Ljava/lang/Object;

    .line 512
    .line 513
    check-cast v3, [J

    .line 514
    .line 515
    goto :goto_4

    .line 516
    :cond_14
    const/4 v3, 0x0

    .line 517
    :goto_4
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[J)Landroid/content/Intent;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    invoke-virtual {v1, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 522
    .line 523
    .line 524
    :cond_15
    :goto_5
    const/16 v18, 0x0

    .line 525
    .line 526
    goto :goto_6

    .line 527
    :cond_16
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    move-result v2

    .line 531
    if-eqz v2, :cond_15

    .line 532
    .line 533
    sput v17, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 534
    .line 535
    new-instance v2, Lׅ/mj0;

    .line 536
    .line 537
    invoke-direct {v2, v1}, Lׅ/mj0;-><init>(Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v2, v0}, Lׅ/mj0;->А(Landroid/content/Intent;)V
    :try_end_8
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 541
    .line 542
    .line 543
    goto :goto_5

    .line 544
    :goto_6
    sput v18, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 545
    .line 546
    return-void

    .line 547
    :goto_7
    :try_start_9
    const-string v2, "failed to scan"

    .line 548
    .line 549
    invoke-static {v12, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 550
    .line 551
    .line 552
    const/16 v18, 0x0

    .line 553
    .line 554
    :goto_8
    sput v18, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 555
    .line 556
    goto :goto_a

    .line 557
    :catchall_1
    move-exception v0

    .line 558
    const/16 v18, 0x0

    .line 559
    .line 560
    goto :goto_b

    .line 561
    :goto_9
    :try_start_a
    const-string v2, ""

    .line 562
    .line 563
    invoke-static {v12, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 564
    .line 565
    .line 566
    const/16 v18, 0x0

    .line 567
    .line 568
    goto :goto_8

    .line 569
    :goto_a
    return-void

    .line 570
    :goto_b
    sput v18, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 571
    .line 572
    throw v0
.end method
