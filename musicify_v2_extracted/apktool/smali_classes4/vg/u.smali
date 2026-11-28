.class public final Lvg/u;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final s:Lvg/m;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lvg/E;

.field public final c:Lvg/A;

.field public final d:Lxg/o;

.field public final e:Lwg/i;

.field public final f:Lvg/K;

.field public final g:LBg/g;

.field public final h:Lvg/a;

.field public final i:Lxg/f;

.field public final j:Lsg/c;

.field public final k:LJ4/P0;

.field public final l:Lvg/l;

.field public final m:Lvg/S;

.field public n:Lvg/D;

.field public final o:LVe/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LVe/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final p:LVe/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LVe/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final q:LVe/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LVe/l<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field public final r:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lvg/m;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvg/u;->s:Lvg/m;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvg/K;Lvg/E;LBg/g;Lvg/A;Lvg/a;Lxg/o;Lxg/f;Lvg/S;Lsg/c;LJ4/P0;Lvg/l;Lwg/i;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LVe/l;

    .line 5
    .line 6
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lvg/u;->o:LVe/l;

    .line 10
    .line 11
    new-instance v0, LVe/l;

    .line 12
    .line 13
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lvg/u;->p:LVe/l;

    .line 17
    .line 18
    new-instance v0, LVe/l;

    .line 19
    .line 20
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lvg/u;->q:LVe/l;

    .line 24
    .line 25
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lvg/u;->r:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 32
    .line 33
    iput-object p1, p0, Lvg/u;->a:Landroid/content/Context;

    .line 34
    .line 35
    iput-object p2, p0, Lvg/u;->f:Lvg/K;

    .line 36
    .line 37
    iput-object p3, p0, Lvg/u;->b:Lvg/E;

    .line 38
    .line 39
    iput-object p4, p0, Lvg/u;->g:LBg/g;

    .line 40
    .line 41
    iput-object p5, p0, Lvg/u;->c:Lvg/A;

    .line 42
    .line 43
    iput-object p6, p0, Lvg/u;->h:Lvg/a;

    .line 44
    .line 45
    iput-object p7, p0, Lvg/u;->d:Lxg/o;

    .line 46
    .line 47
    iput-object p8, p0, Lvg/u;->i:Lxg/f;

    .line 48
    .line 49
    iput-object p10, p0, Lvg/u;->j:Lsg/c;

    .line 50
    .line 51
    iput-object p11, p0, Lvg/u;->k:LJ4/P0;

    .line 52
    .line 53
    iput-object p12, p0, Lvg/u;->l:Lvg/l;

    .line 54
    .line 55
    iput-object p9, p0, Lvg/u;->m:Lvg/S;

    .line 56
    .line 57
    iput-object p13, p0, Lvg/u;->e:Lwg/i;

    .line 58
    .line 59
    return-void
.end method

.method public static a(Lvg/u;)LVe/F;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lvg/u;->s:Lvg/m;

    .line 10
    .line 11
    iget-object v2, p0, Lvg/u;->g:LBg/g;

    .line 12
    .line 13
    iget-object v2, v2, LBg/g;->c:Ljava/io/File;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/io/File;

    .line 38
    .line 39
    :try_start_0
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v4, 0x3

    .line 44
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v5
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1

    .line 52
    :try_start_1
    const-string v3, "com.google.firebase.crash.FirebaseCrash"

    .line 53
    .line 54
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 55
    .line 56
    .line 57
    const/4 v3, 0x0

    .line 58
    :try_start_2
    invoke-static {v3}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    goto :goto_1

    .line 63
    :catch_0
    const-string v3, "FirebaseCrashlytics"

    .line 64
    .line 65
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 66
    .line 67
    .line 68
    new-instance v3, Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    .line 69
    .line 70
    const/4 v4, 0x1

    .line 71
    invoke-direct {v3, v4}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;-><init>(I)V

    .line 72
    .line 73
    .line 74
    new-instance v4, Lvg/t;

    .line 75
    .line 76
    invoke-direct {v4, p0, v5, v6}, Lvg/t;-><init>(Lvg/u;J)V

    .line 77
    .line 78
    .line 79
    invoke-static {v3, v4}, LVe/n;->c(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)LVe/F;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    :goto_1
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :catch_1
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    :goto_2
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    invoke-static {v0}, LVe/n;->f(Ljava/util/List;)LVe/F;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method


# virtual methods
.method public final b(ZLDg/h;Z)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    invoke-static {}, Lwg/i;->a()V

    .line 8
    .line 9
    .line 10
    new-instance v5, Ljava/util/ArrayList;

    .line 11
    .line 12
    iget-object v0, v1, Lvg/u;->m:Lvg/S;

    .line 13
    .line 14
    iget-object v0, v0, Lvg/S;->b:LBg/e;

    .line 15
    .line 16
    invoke-virtual {v0}, LBg/e;->c()Ljava/util/NavigableSet;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v6, 0x2

    .line 28
    if-gt v0, v2, :cond_0

    .line 29
    .line 30
    const-string v0, "FirebaseCrashlytics"

    .line 31
    .line 32
    invoke-static {v0, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    move-object v7, v0

    .line 41
    check-cast v7, Ljava/lang/String;

    .line 42
    .line 43
    const/4 v10, 0x3

    .line 44
    const/4 v11, 0x0

    .line 45
    if-eqz p3, :cond_18

    .line 46
    .line 47
    invoke-virtual/range {p2 .. p2}, LDg/h;->b()LDg/d;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v0, v0, LDg/d;->b:LDg/d$a;

    .line 52
    .line 53
    iget-boolean v0, v0, LDg/d$a;->b:Z

    .line 54
    .line 55
    if-eqz v0, :cond_18

    .line 56
    .line 57
    iget-object v0, v1, Lvg/u;->a:Landroid/content/Context;

    .line 58
    .line 59
    const-string v12, "activity"

    .line 60
    .line 61
    invoke-virtual {v0, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/app/ActivityManager;

    .line 66
    .line 67
    invoke-virtual {v0, v11, v3, v3}, Landroid/app/ActivityManager;->getHistoricalProcessExitReasons(Ljava/lang/String;II)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v12

    .line 75
    if-eqz v12, :cond_17

    .line 76
    .line 77
    new-instance v12, Lxg/f;

    .line 78
    .line 79
    iget-object v13, v1, Lvg/u;->g:LBg/g;

    .line 80
    .line 81
    invoke-direct {v12, v13}, Lxg/f;-><init>(LBg/g;)V

    .line 82
    .line 83
    .line 84
    sget-object v14, Lxg/f;->c:Lxg/f$a;

    .line 85
    .line 86
    invoke-interface {v14}, Lxg/d;->a()V

    .line 87
    .line 88
    .line 89
    iput-object v14, v12, Lxg/f;->b:Lxg/d;

    .line 90
    .line 91
    if-nez v7, :cond_1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    const-string v14, "userlog"

    .line 95
    .line 96
    invoke-virtual {v13, v7, v14}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 97
    .line 98
    .line 99
    move-result-object v13

    .line 100
    new-instance v14, Lxg/k;

    .line 101
    .line 102
    invoke-direct {v14, v13}, Lxg/k;-><init>(Ljava/io/File;)V

    .line 103
    .line 104
    .line 105
    iput-object v14, v12, Lxg/f;->b:Lxg/d;

    .line 106
    .line 107
    :goto_0
    iget-object v13, v1, Lvg/u;->g:LBg/g;

    .line 108
    .line 109
    iget-object v14, v1, Lvg/u;->e:Lwg/i;

    .line 110
    .line 111
    new-instance v15, Lxg/h;

    .line 112
    .line 113
    invoke-direct {v15, v13}, Lxg/h;-><init>(LBg/g;)V

    .line 114
    .line 115
    .line 116
    const/16 v16, 0x4

    .line 117
    .line 118
    new-instance v8, Lxg/o;

    .line 119
    .line 120
    invoke-direct {v8, v7, v13, v14}, Lxg/o;-><init>(Ljava/lang/String;LBg/g;Lwg/i;)V

    .line 121
    .line 122
    .line 123
    iget-object v14, v8, Lxg/o;->d:Lxg/o$a;

    .line 124
    .line 125
    iget-object v14, v14, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 126
    .line 127
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v14

    .line 131
    check-cast v14, Lxg/e;

    .line 132
    .line 133
    invoke-virtual {v15, v7, v3}, Lxg/h;->c(Ljava/lang/String;Z)Ljava/util/Map;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    invoke-virtual {v14, v11}, Lxg/e;->c(Ljava/util/Map;)V

    .line 138
    .line 139
    .line 140
    iget-object v11, v8, Lxg/o;->e:Lxg/o$a;

    .line 141
    .line 142
    iget-object v11, v11, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 143
    .line 144
    invoke-virtual {v11}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    check-cast v11, Lxg/e;

    .line 149
    .line 150
    invoke-virtual {v15, v7, v4}, Lxg/h;->c(Ljava/lang/String;Z)Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v14

    .line 154
    invoke-virtual {v11, v14}, Lxg/e;->c(Ljava/util/Map;)V

    .line 155
    .line 156
    .line 157
    iget-object v11, v8, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 158
    .line 159
    invoke-virtual {v15, v7}, Lxg/h;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v14

    .line 163
    invoke-virtual {v11, v14, v3}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->set(Ljava/lang/Object;Z)V

    .line 164
    .line 165
    .line 166
    iget-object v11, v8, Lxg/o;->f:Lxg/m;

    .line 167
    .line 168
    const-string v14, "rollouts-state"

    .line 169
    .line 170
    invoke-virtual {v13, v7, v14}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 171
    .line 172
    .line 173
    move-result-object v13

    .line 174
    invoke-virtual {v13}, Ljava/io/File;->exists()Z

    .line 175
    .line 176
    .line 177
    move-result v14

    .line 178
    if-eqz v14, :cond_2

    .line 179
    .line 180
    invoke-virtual {v13}, Ljava/io/File;->length()J

    .line 181
    .line 182
    .line 183
    move-result-wide v14

    .line 184
    const-wide/16 v17, 0x0

    .line 185
    .line 186
    cmp-long v14, v14, v17

    .line 187
    .line 188
    if-nez v14, :cond_3

    .line 189
    .line 190
    :cond_2
    move/from16 v17, v4

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_3
    :try_start_0
    new-instance v14, Ljava/io/FileInputStream;

    .line 194
    .line 195
    invoke-direct {v14, v13}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 196
    .line 197
    .line 198
    :try_start_1
    invoke-static {v14}, Lvg/h;->j(Ljava/io/FileInputStream;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v15

    .line 202
    invoke-static {v15}, Lxg/h;->b(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 203
    .line 204
    .line 205
    move-result-object v15

    .line 206
    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 207
    .line 208
    .line 209
    move/from16 v17, v4

    .line 210
    .line 211
    :try_start_2
    const-string v4, "FirebaseCrashlytics"

    .line 212
    .line 213
    invoke-static {v4, v10}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 214
    .line 215
    .line 216
    invoke-static {v14}, Lvg/h;->b(Ljava/io/Closeable;)V

    .line 217
    .line 218
    .line 219
    goto :goto_5

    .line 220
    :goto_1
    move-object v11, v14

    .line 221
    goto :goto_3

    .line 222
    :catchall_0
    move-exception v0

    .line 223
    goto :goto_1

    .line 224
    :catch_0
    move/from16 v17, v4

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :catchall_1
    move-exception v0

    .line 228
    const/4 v11, 0x0

    .line 229
    goto :goto_3

    .line 230
    :catch_1
    move/from16 v17, v4

    .line 231
    .line 232
    const/4 v14, 0x0

    .line 233
    :catch_2
    :goto_2
    :try_start_3
    invoke-static {v13}, Lxg/h;->f(Ljava/io/File;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 234
    .line 235
    .line 236
    invoke-static {v14}, Lvg/h;->b(Ljava/io/Closeable;)V

    .line 237
    .line 238
    .line 239
    sget-object v15, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 240
    .line 241
    goto :goto_5

    .line 242
    :goto_3
    invoke-static {v11}, Lvg/h;->b(Ljava/io/Closeable;)V

    .line 243
    .line 244
    .line 245
    throw v0

    .line 246
    :goto_4
    invoke-virtual {v13}, Ljava/io/File;->exists()Z

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    if-eqz v4, :cond_4

    .line 251
    .line 252
    invoke-virtual {v13}, Ljava/io/File;->delete()Z

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    if-eqz v4, :cond_4

    .line 257
    .line 258
    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    :cond_4
    sget-object v15, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 262
    .line 263
    :goto_5
    monitor-enter v11

    .line 264
    :try_start_4
    iget-object v4, v11, Lxg/m;->a:Ljava/util/ArrayList;

    .line 265
    .line 266
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 267
    .line 268
    .line 269
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    iget v13, v11, Lxg/m;->b:I

    .line 274
    .line 275
    if-le v4, v13, :cond_5

    .line 276
    .line 277
    invoke-interface {v15, v3, v13}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    iget-object v13, v11, Lxg/m;->a:Ljava/util/ArrayList;

    .line 282
    .line 283
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 284
    .line 285
    .line 286
    monitor-exit v11

    .line 287
    goto :goto_6

    .line 288
    :catchall_2
    move-exception v0

    .line 289
    goto/16 :goto_11

    .line 290
    .line 291
    :cond_5
    :try_start_5
    iget-object v4, v11, Lxg/m;->a:Ljava/util/ArrayList;

    .line 292
    .line 293
    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 294
    .line 295
    .line 296
    monitor-exit v11

    .line 297
    :goto_6
    iget-object v4, v1, Lvg/u;->m:Lvg/S;

    .line 298
    .line 299
    iget-object v11, v4, Lvg/S;->b:LBg/e;

    .line 300
    .line 301
    iget-object v13, v11, LBg/e;->b:LBg/g;

    .line 302
    .line 303
    const-string v14, "start-time"

    .line 304
    .line 305
    invoke-virtual {v13, v7, v14}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 306
    .line 307
    .line 308
    move-result-object v13

    .line 309
    invoke-virtual {v13}, Ljava/io/File;->lastModified()J

    .line 310
    .line 311
    .line 312
    move-result-wide v13

    .line 313
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 318
    .line 319
    .line 320
    move-result v15

    .line 321
    if-eqz v15, :cond_7

    .line 322
    .line 323
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v15

    .line 327
    check-cast v15, Landroid/app/ApplicationExitInfo;

    .line 328
    .line 329
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getTimestamp()J

    .line 330
    .line 331
    .line 332
    move-result-wide v18

    .line 333
    cmp-long v18, v18, v13

    .line 334
    .line 335
    if-gez v18, :cond_6

    .line 336
    .line 337
    const/4 v15, 0x0

    .line 338
    const/16 v19, 0x8

    .line 339
    .line 340
    goto :goto_8

    .line 341
    :cond_6
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getReason()I

    .line 342
    .line 343
    .line 344
    move-result v10

    .line 345
    const/16 v19, 0x8

    .line 346
    .line 347
    const/4 v9, 0x6

    .line 348
    if-eq v10, v9, :cond_8

    .line 349
    .line 350
    const/4 v10, 0x3

    .line 351
    goto :goto_7

    .line 352
    :cond_7
    const/16 v19, 0x8

    .line 353
    .line 354
    const/4 v15, 0x0

    .line 355
    :cond_8
    :goto_8
    const-string v9, "FirebaseCrashlytics"

    .line 356
    .line 357
    if-nez v15, :cond_9

    .line 358
    .line 359
    invoke-static {v9, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 360
    .line 361
    .line 362
    move/from16 v29, v3

    .line 363
    .line 364
    move/from16 v20, v6

    .line 365
    .line 366
    goto/16 :goto_10

    .line 367
    .line 368
    :cond_9
    :try_start_6
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getTraceInputStream()Ljava/io/InputStream;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    if-eqz v0, :cond_b

    .line 373
    .line 374
    new-instance v10, Ljava/io/ByteArrayOutputStream;

    .line 375
    .line 376
    invoke-direct {v10}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 377
    .line 378
    .line 379
    const/16 v13, 0x2000

    .line 380
    .line 381
    new-array v13, v13, [B

    .line 382
    .line 383
    :goto_9
    invoke-virtual {v0, v13}, Ljava/io/InputStream;->read([B)I

    .line 384
    .line 385
    .line 386
    move-result v14
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 387
    move/from16 v20, v6

    .line 388
    .line 389
    const/4 v6, -0x1

    .line 390
    if-eq v14, v6, :cond_a

    .line 391
    .line 392
    :try_start_7
    invoke-virtual {v10, v13, v3, v14}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 393
    .line 394
    .line 395
    move/from16 v6, v20

    .line 396
    .line 397
    goto :goto_9

    .line 398
    :cond_a
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 399
    .line 400
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-virtual {v10, v0}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v0
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_3

    .line 408
    goto :goto_c

    .line 409
    :catch_3
    move-exception v0

    .line 410
    goto :goto_a

    .line 411
    :cond_b
    move/from16 v20, v6

    .line 412
    .line 413
    goto :goto_b

    .line 414
    :catch_4
    move-exception v0

    .line 415
    move/from16 v20, v6

    .line 416
    .line 417
    :goto_a
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    :goto_b
    const/4 v0, 0x0

    .line 424
    :goto_c
    new-instance v6, Lyg/c$a;

    .line 425
    .line 426
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getImportance()I

    .line 430
    .line 431
    .line 432
    move-result v10

    .line 433
    iput v10, v6, Lyg/c$a;->d:I

    .line 434
    .line 435
    iget-byte v10, v6, Lyg/c$a;->j:B

    .line 436
    .line 437
    or-int/lit8 v10, v10, 0x4

    .line 438
    .line 439
    int-to-byte v10, v10

    .line 440
    iput-byte v10, v6, Lyg/c$a;->j:B

    .line 441
    .line 442
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getProcessName()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v10

    .line 446
    if-eqz v10, :cond_16

    .line 447
    .line 448
    iput-object v10, v6, Lyg/c$a;->b:Ljava/lang/String;

    .line 449
    .line 450
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getReason()I

    .line 451
    .line 452
    .line 453
    move-result v10

    .line 454
    iput v10, v6, Lyg/c$a;->c:I

    .line 455
    .line 456
    iget-byte v10, v6, Lyg/c$a;->j:B

    .line 457
    .line 458
    or-int/lit8 v10, v10, 0x2

    .line 459
    .line 460
    int-to-byte v10, v10

    .line 461
    iput-byte v10, v6, Lyg/c$a;->j:B

    .line 462
    .line 463
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getTimestamp()J

    .line 464
    .line 465
    .line 466
    move-result-wide v13

    .line 467
    iput-wide v13, v6, Lyg/c$a;->g:J

    .line 468
    .line 469
    iget-byte v10, v6, Lyg/c$a;->j:B

    .line 470
    .line 471
    or-int/lit8 v10, v10, 0x20

    .line 472
    .line 473
    int-to-byte v10, v10

    .line 474
    iput-byte v10, v6, Lyg/c$a;->j:B

    .line 475
    .line 476
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getPid()I

    .line 477
    .line 478
    .line 479
    move-result v10

    .line 480
    iput v10, v6, Lyg/c$a;->a:I

    .line 481
    .line 482
    iget-byte v10, v6, Lyg/c$a;->j:B

    .line 483
    .line 484
    or-int/lit8 v10, v10, 0x1

    .line 485
    .line 486
    int-to-byte v10, v10

    .line 487
    iput-byte v10, v6, Lyg/c$a;->j:B

    .line 488
    .line 489
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getPss()J

    .line 490
    .line 491
    .line 492
    move-result-wide v13

    .line 493
    iput-wide v13, v6, Lyg/c$a;->e:J

    .line 494
    .line 495
    iget-byte v10, v6, Lyg/c$a;->j:B

    .line 496
    .line 497
    or-int/lit8 v10, v10, 0x8

    .line 498
    .line 499
    int-to-byte v10, v10

    .line 500
    iput-byte v10, v6, Lyg/c$a;->j:B

    .line 501
    .line 502
    invoke-virtual {v15}, Landroid/app/ApplicationExitInfo;->getRss()J

    .line 503
    .line 504
    .line 505
    move-result-wide v13

    .line 506
    iput-wide v13, v6, Lyg/c$a;->f:J

    .line 507
    .line 508
    iget-byte v10, v6, Lyg/c$a;->j:B

    .line 509
    .line 510
    or-int/lit8 v10, v10, 0x10

    .line 511
    .line 512
    int-to-byte v10, v10

    .line 513
    iput-byte v10, v6, Lyg/c$a;->j:B

    .line 514
    .line 515
    iput-object v0, v6, Lyg/c$a;->h:Ljava/lang/String;

    .line 516
    .line 517
    invoke-virtual {v6}, Lyg/c$a;->a()Lyg/c;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    iget-object v4, v4, Lvg/S;->a:Lvg/B;

    .line 522
    .line 523
    iget-object v6, v4, Lvg/B;->a:Landroid/content/Context;

    .line 524
    .line 525
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 526
    .line 527
    .line 528
    move-result-object v6

    .line 529
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 530
    .line 531
    .line 532
    move-result-object v6

    .line 533
    iget v6, v6, Landroid/content/res/Configuration;->orientation:I

    .line 534
    .line 535
    new-instance v10, Lyg/l$a;

    .line 536
    .line 537
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 538
    .line 539
    .line 540
    const-string v13, "anr"

    .line 541
    .line 542
    iput-object v13, v10, Lyg/l$a;->b:Ljava/lang/String;

    .line 543
    .line 544
    iget-wide v13, v0, Lyg/c;->g:J

    .line 545
    .line 546
    iput-wide v13, v10, Lyg/l$a;->a:J

    .line 547
    .line 548
    iget-byte v13, v10, Lyg/l$a;->g:B

    .line 549
    .line 550
    or-int/lit8 v13, v13, 0x1

    .line 551
    .line 552
    int-to-byte v13, v13

    .line 553
    iput-byte v13, v10, Lyg/l$a;->g:B

    .line 554
    .line 555
    iget-object v13, v4, Lvg/B;->e:LDg/h;

    .line 556
    .line 557
    invoke-virtual {v13}, LDg/h;->b()LDg/d;

    .line 558
    .line 559
    .line 560
    move-result-object v13

    .line 561
    iget-object v13, v13, LDg/d;->b:LDg/d$a;

    .line 562
    .line 563
    iget-boolean v13, v13, LDg/d$a;->c:Z

    .line 564
    .line 565
    if-eqz v13, :cond_10

    .line 566
    .line 567
    iget-object v13, v4, Lvg/B;->c:Lvg/a;

    .line 568
    .line 569
    iget-object v14, v13, Lvg/a;->c:Ljava/util/ArrayList;

    .line 570
    .line 571
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 572
    .line 573
    .line 574
    move-result v14

    .line 575
    if-lez v14, :cond_10

    .line 576
    .line 577
    new-instance v14, Ljava/util/ArrayList;

    .line 578
    .line 579
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 580
    .line 581
    .line 582
    iget-object v13, v13, Lvg/a;->c:Ljava/util/ArrayList;

    .line 583
    .line 584
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 585
    .line 586
    .line 587
    move-result-object v13

    .line 588
    :goto_d
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 589
    .line 590
    .line 591
    move-result v15

    .line 592
    if-eqz v15, :cond_f

    .line 593
    .line 594
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object v15

    .line 598
    check-cast v15, Lvg/e;

    .line 599
    .line 600
    move/from16 v29, v3

    .line 601
    .line 602
    iget-object v3, v15, Lvg/e;->a:Ljava/lang/String;

    .line 603
    .line 604
    if-eqz v3, :cond_e

    .line 605
    .line 606
    iget-object v2, v15, Lvg/e;->b:Ljava/lang/String;

    .line 607
    .line 608
    if-eqz v2, :cond_d

    .line 609
    .line 610
    iget-object v15, v15, Lvg/e;->c:Ljava/lang/String;

    .line 611
    .line 612
    if-eqz v15, :cond_c

    .line 613
    .line 614
    move/from16 v28, v6

    .line 615
    .line 616
    new-instance v6, Lyg/d;

    .line 617
    .line 618
    invoke-direct {v6, v2, v3, v15}, Lyg/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 622
    .line 623
    .line 624
    move/from16 v2, p1

    .line 625
    .line 626
    move/from16 v6, v28

    .line 627
    .line 628
    move/from16 v3, v29

    .line 629
    .line 630
    goto :goto_d

    .line 631
    :cond_c
    new-instance v0, Ljava/lang/NullPointerException;

    .line 632
    .line 633
    const-string v1, "Null buildId"

    .line 634
    .line 635
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    throw v0

    .line 639
    :cond_d
    new-instance v0, Ljava/lang/NullPointerException;

    .line 640
    .line 641
    const-string v1, "Null arch"

    .line 642
    .line 643
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    throw v0

    .line 647
    :cond_e
    new-instance v0, Ljava/lang/NullPointerException;

    .line 648
    .line 649
    const-string v1, "Null libraryName"

    .line 650
    .line 651
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    throw v0

    .line 655
    :cond_f
    move/from16 v29, v3

    .line 656
    .line 657
    move/from16 v28, v6

    .line 658
    .line 659
    invoke-static {v14}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 660
    .line 661
    .line 662
    move-result-object v2

    .line 663
    goto :goto_e

    .line 664
    :cond_10
    move/from16 v29, v3

    .line 665
    .line 666
    move/from16 v28, v6

    .line 667
    .line 668
    const/4 v2, 0x0

    .line 669
    :goto_e
    new-instance v3, Lyg/c$a;

    .line 670
    .line 671
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 672
    .line 673
    .line 674
    iget v6, v0, Lyg/c;->d:I

    .line 675
    .line 676
    iput v6, v3, Lyg/c$a;->d:I

    .line 677
    .line 678
    iget-byte v6, v3, Lyg/c$a;->j:B

    .line 679
    .line 680
    or-int/lit8 v6, v6, 0x4

    .line 681
    .line 682
    int-to-byte v6, v6

    .line 683
    iput-byte v6, v3, Lyg/c$a;->j:B

    .line 684
    .line 685
    iget-object v13, v0, Lyg/c;->b:Ljava/lang/String;

    .line 686
    .line 687
    if-eqz v13, :cond_15

    .line 688
    .line 689
    iput-object v13, v3, Lyg/c$a;->b:Ljava/lang/String;

    .line 690
    .line 691
    iget v13, v0, Lyg/c;->c:I

    .line 692
    .line 693
    iput v13, v3, Lyg/c$a;->c:I

    .line 694
    .line 695
    or-int/lit8 v6, v6, 0x2

    .line 696
    .line 697
    int-to-byte v6, v6

    .line 698
    iget-wide v13, v0, Lyg/c;->g:J

    .line 699
    .line 700
    iput-wide v13, v3, Lyg/c$a;->g:J

    .line 701
    .line 702
    or-int/lit8 v6, v6, 0x20

    .line 703
    .line 704
    int-to-byte v6, v6

    .line 705
    iget v13, v0, Lyg/c;->a:I

    .line 706
    .line 707
    iput v13, v3, Lyg/c$a;->a:I

    .line 708
    .line 709
    or-int/lit8 v6, v6, 0x1

    .line 710
    .line 711
    int-to-byte v6, v6

    .line 712
    iget-wide v13, v0, Lyg/c;->e:J

    .line 713
    .line 714
    iput-wide v13, v3, Lyg/c$a;->e:J

    .line 715
    .line 716
    or-int/lit8 v6, v6, 0x8

    .line 717
    .line 718
    int-to-byte v6, v6

    .line 719
    iget-wide v13, v0, Lyg/c;->f:J

    .line 720
    .line 721
    iput-wide v13, v3, Lyg/c$a;->f:J

    .line 722
    .line 723
    or-int/lit8 v6, v6, 0x10

    .line 724
    .line 725
    int-to-byte v6, v6

    .line 726
    iput-byte v6, v3, Lyg/c$a;->j:B

    .line 727
    .line 728
    iget-object v0, v0, Lyg/c;->h:Ljava/lang/String;

    .line 729
    .line 730
    iput-object v0, v3, Lyg/c$a;->h:Ljava/lang/String;

    .line 731
    .line 732
    iput-object v2, v3, Lyg/c$a;->i:Ljava/util/List;

    .line 733
    .line 734
    invoke-virtual {v3}, Lyg/c$a;->a()Lyg/c;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    iget v2, v0, Lyg/c;->d:I

    .line 739
    .line 740
    const/16 v3, 0x64

    .line 741
    .line 742
    if-eq v2, v3, :cond_11

    .line 743
    .line 744
    move/from16 v2, v17

    .line 745
    .line 746
    goto :goto_f

    .line 747
    :cond_11
    move/from16 v2, v29

    .line 748
    .line 749
    :goto_f
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 750
    .line 751
    .line 752
    move-result-object v2

    .line 753
    sget-object v3, Lsg/g;->a:Lsg/g;

    .line 754
    .line 755
    iget-object v6, v0, Lyg/c;->b:Ljava/lang/String;

    .line 756
    .line 757
    iget v13, v0, Lyg/c;->a:I

    .line 758
    .line 759
    iget v14, v0, Lyg/c;->d:I

    .line 760
    .line 761
    const-string v15, "processName"

    .line 762
    .line 763
    invoke-static {v6, v15}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 764
    .line 765
    .line 766
    move/from16 v15, v19

    .line 767
    .line 768
    invoke-static {v3, v6, v13, v14, v15}, Lsg/g;->a(Lsg/g;Ljava/lang/String;III)Lyg/t;

    .line 769
    .line 770
    .line 771
    move-result-object v3

    .line 772
    move/from16 v6, v17

    .line 773
    .line 774
    int-to-byte v13, v6

    .line 775
    invoke-static {}, Lvg/B;->e()Lyg/q;

    .line 776
    .line 777
    .line 778
    move-result-object v25

    .line 779
    invoke-virtual {v4}, Lvg/B;->a()Ljava/util/List;

    .line 780
    .line 781
    .line 782
    move-result-object v26

    .line 783
    if-eqz v26, :cond_14

    .line 784
    .line 785
    new-instance v21, Lyg/n;

    .line 786
    .line 787
    const/16 v23, 0x0

    .line 788
    .line 789
    const/16 v22, 0x0

    .line 790
    .line 791
    move-object/from16 v24, v0

    .line 792
    .line 793
    invoke-direct/range {v21 .. v26}, Lyg/n;-><init>(Ljava/util/List;Lyg/p;Lyg/F$a;Lyg/q;Ljava/util/List;)V

    .line 794
    .line 795
    .line 796
    const/4 v6, 0x1

    .line 797
    if-ne v13, v6, :cond_12

    .line 798
    .line 799
    move-object/from16 v22, v21

    .line 800
    .line 801
    new-instance v21, Lyg/m;

    .line 802
    .line 803
    const/16 v24, 0x0

    .line 804
    .line 805
    const/16 v27, 0x0

    .line 806
    .line 807
    const/16 v23, 0x0

    .line 808
    .line 809
    move-object/from16 v25, v2

    .line 810
    .line 811
    move-object/from16 v26, v3

    .line 812
    .line 813
    invoke-direct/range {v21 .. v28}, Lyg/m;-><init>(Lyg/F$e$d$a$b;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lyg/F$e$d$a$c;Ljava/util/List;I)V

    .line 814
    .line 815
    .line 816
    move-object/from16 v2, v21

    .line 817
    .line 818
    move/from16 v0, v28

    .line 819
    .line 820
    iput-object v2, v10, Lyg/l$a;->c:Lyg/F$e$d$a;

    .line 821
    .line 822
    invoke-virtual {v4, v0}, Lvg/B;->b(I)Lyg/u;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    iput-object v0, v10, Lyg/l$a;->d:Lyg/F$e$d$c;

    .line 827
    .line 828
    invoke-virtual {v10}, Lyg/l$a;->a()Lyg/l;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    const/4 v2, 0x3

    .line 833
    invoke-static {v9, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 834
    .line 835
    .line 836
    sget-object v2, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 837
    .line 838
    invoke-static {v0, v12, v8, v2}, Lvg/S;->a(Lyg/l;Lxg/f;Lxg/o;Ljava/util/Map;)Lyg/l;

    .line 839
    .line 840
    .line 841
    move-result-object v0

    .line 842
    invoke-static {v0, v8}, Lvg/S;->b(Lyg/l;Lxg/o;)Lyg/F$e$d;

    .line 843
    .line 844
    .line 845
    move-result-object v0

    .line 846
    const/4 v6, 0x1

    .line 847
    invoke-virtual {v11, v0, v7, v6}, LBg/e;->d(Lyg/F$e$d;Ljava/lang/String;Z)V

    .line 848
    .line 849
    .line 850
    :goto_10
    move/from16 v2, v20

    .line 851
    .line 852
    goto :goto_12

    .line 853
    :cond_12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 854
    .line 855
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 856
    .line 857
    .line 858
    if-nez v13, :cond_13

    .line 859
    .line 860
    const-string v1, " uiOrientation"

    .line 861
    .line 862
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 863
    .line 864
    .line 865
    :cond_13
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 866
    .line 867
    const-string v2, "Missing required properties:"

    .line 868
    .line 869
    invoke-static {v2, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 870
    .line 871
    .line 872
    move-result-object v0

    .line 873
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 874
    .line 875
    .line 876
    throw v1

    .line 877
    :cond_14
    new-instance v0, Ljava/lang/NullPointerException;

    .line 878
    .line 879
    const-string v1, "Null binaries"

    .line 880
    .line 881
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 882
    .line 883
    .line 884
    throw v0

    .line 885
    :cond_15
    new-instance v0, Ljava/lang/NullPointerException;

    .line 886
    .line 887
    const-string v1, "Null processName"

    .line 888
    .line 889
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    throw v0

    .line 893
    :cond_16
    new-instance v0, Ljava/lang/NullPointerException;

    .line 894
    .line 895
    const-string v1, "Null processName"

    .line 896
    .line 897
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    throw v0

    .line 901
    :goto_11
    :try_start_8
    monitor-exit v11
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 902
    throw v0

    .line 903
    :cond_17
    move/from16 v29, v3

    .line 904
    .line 905
    move/from16 v20, v6

    .line 906
    .line 907
    const/16 v16, 0x4

    .line 908
    .line 909
    const-string v0, "FirebaseCrashlytics"

    .line 910
    .line 911
    move/from16 v2, v20

    .line 912
    .line 913
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 914
    .line 915
    .line 916
    goto :goto_12

    .line 917
    :cond_18
    move/from16 v29, v3

    .line 918
    .line 919
    move v2, v6

    .line 920
    const/16 v16, 0x4

    .line 921
    .line 922
    const-string v0, "FirebaseCrashlytics"

    .line 923
    .line 924
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 925
    .line 926
    .line 927
    :goto_12
    if-eqz p3, :cond_26

    .line 928
    .line 929
    iget-object v0, v1, Lvg/u;->j:Lsg/c;

    .line 930
    .line 931
    invoke-virtual {v0, v7}, Lsg/c;->d(Ljava/lang/String;)Z

    .line 932
    .line 933
    .line 934
    move-result v0

    .line 935
    if-eqz v0, :cond_26

    .line 936
    .line 937
    const-string v0, "FirebaseCrashlytics"

    .line 938
    .line 939
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 940
    .line 941
    .line 942
    iget-object v2, v1, Lvg/u;->j:Lsg/c;

    .line 943
    .line 944
    invoke-virtual {v2, v7}, Lsg/c;->a(Ljava/lang/String;)Lsg/e;

    .line 945
    .line 946
    .line 947
    move-result-object v2

    .line 948
    invoke-interface {v2}, Lsg/e;->c()Ljava/io/File;

    .line 949
    .line 950
    .line 951
    move-result-object v3

    .line 952
    invoke-interface {v2}, Lsg/e;->b()Lyg/F$a;

    .line 953
    .line 954
    .line 955
    move-result-object v4

    .line 956
    if-eqz v3, :cond_19

    .line 957
    .line 958
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 959
    .line 960
    .line 961
    move-result v6

    .line 962
    :cond_19
    if-eqz v3, :cond_1a

    .line 963
    .line 964
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 965
    .line 966
    .line 967
    move-result v6

    .line 968
    if-nez v6, :cond_1b

    .line 969
    .line 970
    :cond_1a
    if-nez v4, :cond_1b

    .line 971
    .line 972
    goto/16 :goto_1c

    .line 973
    .line 974
    :cond_1b
    invoke-virtual {v3}, Ljava/io/File;->lastModified()J

    .line 975
    .line 976
    .line 977
    move-result-wide v8

    .line 978
    iget-object v3, v1, Lvg/u;->g:LBg/g;

    .line 979
    .line 980
    sget-object v6, Lxg/f;->c:Lxg/f$a;

    .line 981
    .line 982
    if-nez v7, :cond_1c

    .line 983
    .line 984
    goto :goto_13

    .line 985
    :cond_1c
    const-string v6, "userlog"

    .line 986
    .line 987
    invoke-virtual {v3, v7, v6}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 988
    .line 989
    .line 990
    move-result-object v6

    .line 991
    new-instance v10, Lxg/k;

    .line 992
    .line 993
    invoke-direct {v10, v6}, Lxg/k;-><init>(Ljava/io/File;)V

    .line 994
    .line 995
    .line 996
    move-object v6, v10

    .line 997
    :goto_13
    invoke-virtual {v3, v7}, LBg/g;->b(Ljava/lang/String;)Ljava/io/File;

    .line 998
    .line 999
    .line 1000
    move-result-object v10

    .line 1001
    invoke-virtual {v10}, Ljava/io/File;->isDirectory()Z

    .line 1002
    .line 1003
    .line 1004
    move-result v11

    .line 1005
    if-nez v11, :cond_1d

    .line 1006
    .line 1007
    goto/16 :goto_1c

    .line 1008
    .line 1009
    :cond_1d
    invoke-virtual {v1, v8, v9}, Lvg/u;->d(J)V

    .line 1010
    .line 1011
    .line 1012
    invoke-interface {v6}, Lxg/d;->c()[B

    .line 1013
    .line 1014
    .line 1015
    move-result-object v8

    .line 1016
    const-string v9, "user-data"

    .line 1017
    .line 1018
    invoke-virtual {v3, v7, v9}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v9

    .line 1022
    const-string v11, "keys"

    .line 1023
    .line 1024
    invoke-virtual {v3, v7, v11}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v12

    .line 1028
    const-string v13, "rollouts-state"

    .line 1029
    .line 1030
    invoke-virtual {v3, v7, v13}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v3

    .line 1034
    new-instance v13, Ljava/util/ArrayList;

    .line 1035
    .line 1036
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1037
    .line 1038
    .line 1039
    new-instance v14, Lvg/f;

    .line 1040
    .line 1041
    const-string v15, "logs_file"

    .line 1042
    .line 1043
    move-object/from16 p2, v2

    .line 1044
    .line 1045
    const-string v2, "logs"

    .line 1046
    .line 1047
    invoke-direct {v14, v8, v15, v2}, Lvg/f;-><init>([BLjava/lang/String;Ljava/lang/String;)V

    .line 1048
    .line 1049
    .line 1050
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1051
    .line 1052
    .line 1053
    new-instance v2, Lvg/I;

    .line 1054
    .line 1055
    invoke-interface/range {p2 .. p2}, Lsg/e;->d()Ljava/io/File;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v8

    .line 1059
    const-string v14, "crash_meta_file"

    .line 1060
    .line 1061
    const-string v15, "metadata"

    .line 1062
    .line 1063
    invoke-direct {v2, v8, v14, v15}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1067
    .line 1068
    .line 1069
    new-instance v2, Lvg/I;

    .line 1070
    .line 1071
    invoke-interface/range {p2 .. p2}, Lsg/e;->g()Ljava/io/File;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v8

    .line 1075
    const-string v14, "session_meta_file"

    .line 1076
    .line 1077
    const-string v15, "session"

    .line 1078
    .line 1079
    invoke-direct {v2, v8, v14, v15}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1080
    .line 1081
    .line 1082
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1083
    .line 1084
    .line 1085
    new-instance v2, Lvg/I;

    .line 1086
    .line 1087
    invoke-interface/range {p2 .. p2}, Lsg/e;->e()Ljava/io/File;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v8

    .line 1091
    const-string v14, "app_meta_file"

    .line 1092
    .line 1093
    const-string v15, "app"

    .line 1094
    .line 1095
    invoke-direct {v2, v8, v14, v15}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1096
    .line 1097
    .line 1098
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1099
    .line 1100
    .line 1101
    new-instance v2, Lvg/I;

    .line 1102
    .line 1103
    invoke-interface/range {p2 .. p2}, Lsg/e;->a()Ljava/io/File;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v8

    .line 1107
    const-string v14, "device_meta_file"

    .line 1108
    .line 1109
    const-string v15, "device"

    .line 1110
    .line 1111
    invoke-direct {v2, v8, v14, v15}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1115
    .line 1116
    .line 1117
    new-instance v2, Lvg/I;

    .line 1118
    .line 1119
    invoke-interface/range {p2 .. p2}, Lsg/e;->f()Ljava/io/File;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v8

    .line 1123
    const-string v14, "os_meta_file"

    .line 1124
    .line 1125
    const-string v15, "os"

    .line 1126
    .line 1127
    invoke-direct {v2, v8, v14, v15}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1131
    .line 1132
    .line 1133
    invoke-interface/range {p2 .. p2}, Lsg/e;->c()Ljava/io/File;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v2

    .line 1137
    const-string v8, "minidump"

    .line 1138
    .line 1139
    const-string v14, "minidump_file"

    .line 1140
    .line 1141
    if-eqz v2, :cond_1f

    .line 1142
    .line 1143
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 1144
    .line 1145
    .line 1146
    move-result v15

    .line 1147
    if-nez v15, :cond_1e

    .line 1148
    .line 1149
    goto :goto_14

    .line 1150
    :cond_1e
    new-instance v15, Lvg/I;

    .line 1151
    .line 1152
    invoke-direct {v15, v2, v14, v8}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1153
    .line 1154
    .line 1155
    move-object/from16 p2, v6

    .line 1156
    .line 1157
    goto :goto_15

    .line 1158
    :cond_1f
    :goto_14
    new-instance v15, Lvg/f;

    .line 1159
    .line 1160
    move-object/from16 p2, v6

    .line 1161
    .line 1162
    const/4 v2, 0x1

    .line 1163
    new-array v6, v2, [B

    .line 1164
    .line 1165
    aput-byte v29, v6, v29

    .line 1166
    .line 1167
    invoke-direct {v15, v6, v14, v8}, Lvg/f;-><init>([BLjava/lang/String;Ljava/lang/String;)V

    .line 1168
    .line 1169
    .line 1170
    :goto_15
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1171
    .line 1172
    .line 1173
    new-instance v2, Lvg/I;

    .line 1174
    .line 1175
    const-string v6, "user_meta_file"

    .line 1176
    .line 1177
    const-string v8, "user"

    .line 1178
    .line 1179
    invoke-direct {v2, v9, v6, v8}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1180
    .line 1181
    .line 1182
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1183
    .line 1184
    .line 1185
    new-instance v2, Lvg/I;

    .line 1186
    .line 1187
    const-string v6, "keys_file"

    .line 1188
    .line 1189
    invoke-direct {v2, v12, v6, v11}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1190
    .line 1191
    .line 1192
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1193
    .line 1194
    .line 1195
    new-instance v2, Lvg/I;

    .line 1196
    .line 1197
    const-string v6, "rollouts_file"

    .line 1198
    .line 1199
    const-string v8, "rollouts"

    .line 1200
    .line 1201
    invoke-direct {v2, v3, v6, v8}, Lvg/I;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V

    .line 1202
    .line 1203
    .line 1204
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1205
    .line 1206
    .line 1207
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v2

    .line 1211
    :goto_16
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1212
    .line 1213
    .line 1214
    move-result v3

    .line 1215
    if-eqz v3, :cond_21

    .line 1216
    .line 1217
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1218
    .line 1219
    .line 1220
    move-result-object v3

    .line 1221
    check-cast v3, Lvg/N;

    .line 1222
    .line 1223
    :try_start_9
    invoke-interface {v3}, Lvg/N;->getStream()Ljava/io/InputStream;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v6
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 1227
    if-nez v6, :cond_20

    .line 1228
    .line 1229
    :catch_5
    :goto_17
    invoke-static {v6}, Lvg/h;->c(Ljava/io/Closeable;)V

    .line 1230
    .line 1231
    .line 1232
    goto :goto_16

    .line 1233
    :cond_20
    :try_start_a
    new-instance v8, Ljava/io/File;

    .line 1234
    .line 1235
    invoke-interface {v3}, Lvg/N;->b()Ljava/lang/String;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v3

    .line 1239
    invoke-direct {v8, v10, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1240
    .line 1241
    .line 1242
    invoke-static {v6, v8}, Lvg/O;->a(Ljava/io/InputStream;Ljava/io/File;)V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 1243
    .line 1244
    .line 1245
    goto :goto_17

    .line 1246
    :catchall_3
    move-exception v0

    .line 1247
    move-object v11, v6

    .line 1248
    goto :goto_18

    .line 1249
    :catchall_4
    move-exception v0

    .line 1250
    const/4 v11, 0x0

    .line 1251
    :goto_18
    invoke-static {v11}, Lvg/h;->c(Ljava/io/Closeable;)V

    .line 1252
    .line 1253
    .line 1254
    throw v0

    .line 1255
    :catch_6
    const/4 v6, 0x0

    .line 1256
    goto :goto_17

    .line 1257
    :cond_21
    const/4 v3, 0x3

    .line 1258
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1259
    .line 1260
    .line 1261
    iget-object v2, v1, Lvg/u;->m:Lvg/S;

    .line 1262
    .line 1263
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1264
    .line 1265
    .line 1266
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1267
    .line 1268
    .line 1269
    new-instance v3, Ljava/util/ArrayList;

    .line 1270
    .line 1271
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 1272
    .line 1273
    .line 1274
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v6

    .line 1278
    :cond_22
    :goto_19
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 1279
    .line 1280
    .line 1281
    move-result v8

    .line 1282
    if-eqz v8, :cond_23

    .line 1283
    .line 1284
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v8

    .line 1288
    check-cast v8, Lvg/N;

    .line 1289
    .line 1290
    invoke-interface {v8}, Lvg/N;->a()Lyg/g;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v8

    .line 1294
    if-eqz v8, :cond_22

    .line 1295
    .line 1296
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1297
    .line 1298
    .line 1299
    goto :goto_19

    .line 1300
    :cond_23
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v3

    .line 1304
    if-eqz v3, :cond_25

    .line 1305
    .line 1306
    new-instance v6, Lyg/f;

    .line 1307
    .line 1308
    const/4 v8, 0x0

    .line 1309
    invoke-direct {v6, v3, v8}, Lyg/f;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 1310
    .line 1311
    .line 1312
    iget-object v2, v2, Lvg/S;->b:LBg/e;

    .line 1313
    .line 1314
    iget-object v3, v2, LBg/e;->b:LBg/g;

    .line 1315
    .line 1316
    const-string v8, "report"

    .line 1317
    .line 1318
    invoke-virtual {v3, v7, v8}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v8

    .line 1322
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1323
    .line 1324
    .line 1325
    const/4 v9, 0x3

    .line 1326
    invoke-static {v0, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1327
    .line 1328
    .line 1329
    iget-object v0, v2, LBg/e;->d:Lvg/l;

    .line 1330
    .line 1331
    invoke-virtual {v0, v7}, Lvg/l;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v0

    .line 1335
    :try_start_b
    sget-object v2, LBg/e;->g:Lzg/a;

    .line 1336
    .line 1337
    invoke-static {v8}, LBg/e;->e(Ljava/io/File;)Ljava/lang/String;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v9

    .line 1341
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1342
    .line 1343
    .line 1344
    invoke-static {v9}, Lzg/a;->i(Ljava/lang/String;)Lyg/b;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v2

    .line 1348
    invoke-virtual {v2}, Lyg/b;->m()Lyg/b$a;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v2

    .line 1352
    const/4 v9, 0x0

    .line 1353
    iput-object v9, v2, Lyg/b$a;->j:Lyg/F$e;

    .line 1354
    .line 1355
    iput-object v6, v2, Lyg/b$a;->k:Lyg/F$d;

    .line 1356
    .line 1357
    invoke-virtual {v2}, Lyg/b$a;->a()Lyg/b;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v2

    .line 1361
    if-nez v4, :cond_24

    .line 1362
    .line 1363
    goto :goto_1a

    .line 1364
    :cond_24
    invoke-virtual {v2}, Lyg/b;->m()Lyg/b$a;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v2

    .line 1368
    iput-object v4, v2, Lyg/b$a;->l:Lyg/F$a;

    .line 1369
    .line 1370
    invoke-virtual {v2}, Lyg/b$a;->a()Lyg/b;

    .line 1371
    .line 1372
    .line 1373
    move-result-object v2

    .line 1374
    :goto_1a
    invoke-virtual {v2, v0}, Lyg/F;->n(Ljava/lang/String;)Lyg/b;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v0

    .line 1378
    new-instance v2, Ljava/io/File;

    .line 1379
    .line 1380
    iget-object v3, v3, LBg/g;->g:Ljava/io/File;

    .line 1381
    .line 1382
    invoke-direct {v2, v3, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1383
    .line 1384
    .line 1385
    sget-object v3, Lzg/a;->a:LCk/q0;

    .line 1386
    .line 1387
    invoke-virtual {v3, v0}, LCk/q0;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v0

    .line 1391
    invoke-static {v2, v0}, LBg/e;->f(Ljava/io/File;Ljava/lang/String;)V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_7

    .line 1392
    .line 1393
    .line 1394
    goto :goto_1b

    .line 1395
    :catch_7
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1396
    .line 1397
    .line 1398
    :goto_1b
    invoke-interface/range {p2 .. p2}, Lxg/d;->d()V

    .line 1399
    .line 1400
    .line 1401
    goto :goto_1c

    .line 1402
    :cond_25
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1403
    .line 1404
    const-string v1, "Null files"

    .line 1405
    .line 1406
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1407
    .line 1408
    .line 1409
    throw v0

    .line 1410
    :cond_26
    :goto_1c
    if-eqz p1, :cond_27

    .line 1411
    .line 1412
    move/from16 v6, v29

    .line 1413
    .line 1414
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v0

    .line 1418
    move-object v11, v0

    .line 1419
    check-cast v11, Ljava/lang/String;

    .line 1420
    .line 1421
    goto :goto_1d

    .line 1422
    :cond_27
    move/from16 v6, v29

    .line 1423
    .line 1424
    iget-object v0, v1, Lvg/u;->l:Lvg/l;

    .line 1425
    .line 1426
    const/4 v8, 0x0

    .line 1427
    invoke-virtual {v0, v8}, Lvg/l;->e(Ljava/lang/String;)V

    .line 1428
    .line 1429
    .line 1430
    move-object v11, v8

    .line 1431
    :goto_1d
    iget-object v0, v1, Lvg/u;->m:Lvg/S;

    .line 1432
    .line 1433
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1434
    .line 1435
    .line 1436
    move-result-wide v1

    .line 1437
    const-wide/16 v3, 0x3e8

    .line 1438
    .line 1439
    div-long/2addr v1, v3

    .line 1440
    iget-object v3, v0, Lvg/S;->b:LBg/e;

    .line 1441
    .line 1442
    iget-object v4, v3, LBg/e;->b:LBg/g;

    .line 1443
    .line 1444
    const-string v0, ".com.google.firebase.crashlytics"

    .line 1445
    .line 1446
    invoke-virtual {v4, v0}, LBg/g;->a(Ljava/lang/String;)V

    .line 1447
    .line 1448
    .line 1449
    const-string v0, ".com.google.firebase.crashlytics-ndk"

    .line 1450
    .line 1451
    invoke-virtual {v4, v0}, LBg/g;->a(Ljava/lang/String;)V

    .line 1452
    .line 1453
    .line 1454
    iget-object v0, v4, LBg/g;->a:Ljava/lang/String;

    .line 1455
    .line 1456
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 1457
    .line 1458
    .line 1459
    move-result v0

    .line 1460
    if-nez v0, :cond_28

    .line 1461
    .line 1462
    const-string v0, ".com.google.firebase.crashlytics.files.v1"

    .line 1463
    .line 1464
    invoke-virtual {v4, v0}, LBg/g;->a(Ljava/lang/String;)V

    .line 1465
    .line 1466
    .line 1467
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1468
    .line 1469
    const-string v5, ".com.google.firebase.crashlytics.files.v2"

    .line 1470
    .line 1471
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1472
    .line 1473
    .line 1474
    sget-object v5, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 1475
    .line 1476
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1477
    .line 1478
    .line 1479
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v0

    .line 1483
    iget-object v5, v4, LBg/g;->b:Ljava/io/File;

    .line 1484
    .line 1485
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 1486
    .line 1487
    .line 1488
    move-result v7

    .line 1489
    if-eqz v7, :cond_28

    .line 1490
    .line 1491
    new-instance v7, LBg/f;

    .line 1492
    .line 1493
    invoke-direct {v7, v0}, LBg/f;-><init>(Ljava/lang/String;)V

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v5, v7}, Ljava/io/File;->list(Ljava/io/FilenameFilter;)[Ljava/lang/String;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v0

    .line 1500
    if-eqz v0, :cond_28

    .line 1501
    .line 1502
    array-length v5, v0

    .line 1503
    move v7, v6

    .line 1504
    :goto_1e
    if-ge v7, v5, :cond_28

    .line 1505
    .line 1506
    aget-object v8, v0, v7

    .line 1507
    .line 1508
    invoke-virtual {v4, v8}, LBg/g;->a(Ljava/lang/String;)V

    .line 1509
    .line 1510
    .line 1511
    const/16 v17, 0x1

    .line 1512
    .line 1513
    add-int/lit8 v7, v7, 0x1

    .line 1514
    .line 1515
    goto :goto_1e

    .line 1516
    :cond_28
    const/16 v17, 0x1

    .line 1517
    .line 1518
    invoke-virtual {v3}, LBg/e;->c()Ljava/util/NavigableSet;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v0

    .line 1522
    if-eqz v11, :cond_29

    .line 1523
    .line 1524
    invoke-interface {v0, v11}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 1525
    .line 1526
    .line 1527
    :cond_29
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 1528
    .line 1529
    .line 1530
    move-result v5

    .line 1531
    const-string v7, "FirebaseCrashlytics"

    .line 1532
    .line 1533
    const/16 v15, 0x8

    .line 1534
    .line 1535
    if-gt v5, v15, :cond_2a

    .line 1536
    .line 1537
    goto :goto_20

    .line 1538
    :cond_2a
    :goto_1f
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 1539
    .line 1540
    .line 1541
    move-result v5

    .line 1542
    if-le v5, v15, :cond_2b

    .line 1543
    .line 1544
    invoke-interface {v0}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v5

    .line 1548
    check-cast v5, Ljava/lang/String;

    .line 1549
    .line 1550
    const/4 v9, 0x3

    .line 1551
    invoke-static {v7, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1552
    .line 1553
    .line 1554
    new-instance v8, Ljava/io/File;

    .line 1555
    .line 1556
    iget-object v9, v4, LBg/g;->d:Ljava/io/File;

    .line 1557
    .line 1558
    invoke-direct {v8, v9, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1559
    .line 1560
    .line 1561
    invoke-static {v8}, LBg/g;->e(Ljava/io/File;)Z

    .line 1562
    .line 1563
    .line 1564
    invoke-interface {v0, v5}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 1565
    .line 1566
    .line 1567
    goto :goto_1f

    .line 1568
    :cond_2b
    :goto_20
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v5

    .line 1572
    :goto_21
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1573
    .line 1574
    .line 1575
    move-result v0

    .line 1576
    if-eqz v0, :cond_34

    .line 1577
    .line 1578
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v0

    .line 1582
    move-object v8, v0

    .line 1583
    check-cast v8, Ljava/lang/String;

    .line 1584
    .line 1585
    const/4 v9, 0x2

    .line 1586
    invoke-static {v7, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1587
    .line 1588
    .line 1589
    sget-object v0, LBg/e;->i:LBg/b;

    .line 1590
    .line 1591
    new-instance v9, Ljava/io/File;

    .line 1592
    .line 1593
    iget-object v10, v4, LBg/g;->d:Ljava/io/File;

    .line 1594
    .line 1595
    invoke-direct {v9, v10, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1596
    .line 1597
    .line 1598
    invoke-virtual {v9}, Ljava/io/File;->mkdirs()Z

    .line 1599
    .line 1600
    .line 1601
    invoke-virtual {v9, v0}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 1602
    .line 1603
    .line 1604
    move-result-object v0

    .line 1605
    invoke-static {v0}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v0

    .line 1609
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1610
    .line 1611
    .line 1612
    move-result v9

    .line 1613
    if-eqz v9, :cond_2c

    .line 1614
    .line 1615
    const/4 v9, 0x2

    .line 1616
    invoke-static {v7, v9}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1617
    .line 1618
    .line 1619
    :goto_22
    const/4 v11, 0x3

    .line 1620
    goto/16 :goto_2a

    .line 1621
    .line 1622
    :cond_2c
    const/4 v9, 0x2

    .line 1623
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 1624
    .line 1625
    .line 1626
    new-instance v10, Ljava/util/ArrayList;

    .line 1627
    .line 1628
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1629
    .line 1630
    .line 1631
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1632
    .line 1633
    .line 1634
    move-result-object v11

    .line 1635
    move v12, v6

    .line 1636
    :goto_23
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 1637
    .line 1638
    .line 1639
    move-result v0

    .line 1640
    sget-object v13, LBg/e;->g:Lzg/a;

    .line 1641
    .line 1642
    if-eqz v0, :cond_2f

    .line 1643
    .line 1644
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1645
    .line 1646
    .line 1647
    move-result-object v0

    .line 1648
    move-object v14, v0

    .line 1649
    check-cast v14, Ljava/io/File;

    .line 1650
    .line 1651
    :try_start_c
    invoke-static {v14}, LBg/e;->e(Ljava/io/File;)Ljava/lang/String;

    .line 1652
    .line 1653
    .line 1654
    move-result-object v0

    .line 1655
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_9

    .line 1656
    .line 1657
    .line 1658
    :try_start_d
    new-instance v13, Landroid/util/JsonReader;

    .line 1659
    .line 1660
    new-instance v15, Ljava/io/StringReader;

    .line 1661
    .line 1662
    invoke-direct {v15, v0}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 1663
    .line 1664
    .line 1665
    invoke-direct {v13, v15}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V
    :try_end_d
    .catch Ljava/lang/IllegalStateException; {:try_start_d .. :try_end_d} :catch_8
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_9

    .line 1666
    .line 1667
    .line 1668
    :try_start_e
    invoke-static {v13}, Lzg/a;->e(Landroid/util/JsonReader;)Lyg/l;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 1672
    :try_start_f
    invoke-virtual {v13}, Landroid/util/JsonReader;->close()V
    :try_end_f
    .catch Ljava/lang/IllegalStateException; {:try_start_f .. :try_end_f} :catch_8
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_9

    .line 1673
    .line 1674
    .line 1675
    :try_start_10
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1676
    .line 1677
    .line 1678
    if-nez v12, :cond_2e

    .line 1679
    .line 1680
    invoke-virtual {v14}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v0

    .line 1684
    const-string v13, "event"

    .line 1685
    .line 1686
    invoke-virtual {v0, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1687
    .line 1688
    .line 1689
    move-result v13

    .line 1690
    if-eqz v13, :cond_2d

    .line 1691
    .line 1692
    const-string v13, "_"

    .line 1693
    .line 1694
    invoke-virtual {v0, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1695
    .line 1696
    .line 1697
    move-result v0
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_9

    .line 1698
    if-eqz v0, :cond_2d

    .line 1699
    .line 1700
    goto :goto_24

    .line 1701
    :cond_2d
    move v0, v6

    .line 1702
    goto :goto_25

    .line 1703
    :cond_2e
    :goto_24
    move/from16 v0, v17

    .line 1704
    .line 1705
    :goto_25
    move v12, v0

    .line 1706
    goto :goto_23

    .line 1707
    :catch_8
    move-exception v0

    .line 1708
    goto :goto_27

    .line 1709
    :catchall_5
    move-exception v0

    .line 1710
    move-object v15, v0

    .line 1711
    :try_start_11
    invoke-virtual {v13}, Landroid/util/JsonReader;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    .line 1712
    .line 1713
    .line 1714
    goto :goto_26

    .line 1715
    :catchall_6
    move-exception v0

    .line 1716
    :try_start_12
    invoke-virtual {v15, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1717
    .line 1718
    .line 1719
    :goto_26
    throw v15
    :try_end_12
    .catch Ljava/lang/IllegalStateException; {:try_start_12 .. :try_end_12} :catch_8
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_9

    .line 1720
    :goto_27
    :try_start_13
    new-instance v13, Ljava/io/IOException;

    .line 1721
    .line 1722
    invoke-direct {v13, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 1723
    .line 1724
    .line 1725
    throw v13
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_9

    .line 1726
    :catch_9
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1727
    .line 1728
    .line 1729
    goto :goto_23

    .line 1730
    :cond_2f
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1731
    .line 1732
    .line 1733
    move-result v0

    .line 1734
    if-eqz v0, :cond_30

    .line 1735
    .line 1736
    goto :goto_22

    .line 1737
    :cond_30
    new-instance v0, Lxg/h;

    .line 1738
    .line 1739
    invoke-direct {v0, v4}, Lxg/h;-><init>(LBg/g;)V

    .line 1740
    .line 1741
    .line 1742
    invoke-virtual {v0, v8}, Lxg/h;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1743
    .line 1744
    .line 1745
    move-result-object v0

    .line 1746
    iget-object v11, v3, LBg/e;->d:Lvg/l;

    .line 1747
    .line 1748
    invoke-virtual {v11, v8}, Lvg/l;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1749
    .line 1750
    .line 1751
    move-result-object v11

    .line 1752
    const-string v14, "report"

    .line 1753
    .line 1754
    invoke-virtual {v4, v8, v14}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 1755
    .line 1756
    .line 1757
    move-result-object v14

    .line 1758
    :try_start_14
    invoke-static {v14}, LBg/e;->e(Ljava/io/File;)Ljava/lang/String;

    .line 1759
    .line 1760
    .line 1761
    move-result-object v15

    .line 1762
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1763
    .line 1764
    .line 1765
    invoke-static {v15}, Lzg/a;->i(Ljava/lang/String;)Lyg/b;

    .line 1766
    .line 1767
    .line 1768
    move-result-object v13

    .line 1769
    invoke-virtual {v13, v12, v0, v1, v2}, Lyg/F;->o(ZLjava/lang/String;J)Lyg/b;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v0

    .line 1773
    invoke-virtual {v0, v11}, Lyg/F;->n(Ljava/lang/String;)Lyg/b;

    .line 1774
    .line 1775
    .line 1776
    move-result-object v0

    .line 1777
    iget-object v11, v0, Lyg/b;->k:Lyg/F$e;

    .line 1778
    .line 1779
    if-eqz v11, :cond_33

    .line 1780
    .line 1781
    invoke-virtual {v0}, Lyg/b;->m()Lyg/b$a;

    .line 1782
    .line 1783
    .line 1784
    move-result-object v11

    .line 1785
    iget-object v0, v0, Lyg/b;->k:Lyg/F$e;

    .line 1786
    .line 1787
    invoke-virtual {v0}, Lyg/F$e;->m()Lyg/h$a;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v0

    .line 1791
    iput-object v10, v0, Lyg/h$a;->k:Ljava/util/List;

    .line 1792
    .line 1793
    invoke-virtual {v0}, Lyg/h$a;->a()Lyg/h;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v0

    .line 1797
    iput-object v0, v11, Lyg/b$a;->j:Lyg/F$e;

    .line 1798
    .line 1799
    invoke-virtual {v11}, Lyg/b$a;->a()Lyg/b;

    .line 1800
    .line 1801
    .line 1802
    move-result-object v0

    .line 1803
    iget-object v10, v0, Lyg/b;->k:Lyg/F$e;
    :try_end_14
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_a

    .line 1804
    .line 1805
    if-nez v10, :cond_31

    .line 1806
    .line 1807
    goto/16 :goto_22

    .line 1808
    .line 1809
    :cond_31
    const/4 v11, 0x3

    .line 1810
    :try_start_15
    invoke-static {v7, v11}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 1811
    .line 1812
    .line 1813
    if-eqz v12, :cond_32

    .line 1814
    .line 1815
    invoke-virtual {v10}, Lyg/F$e;->h()Ljava/lang/String;

    .line 1816
    .line 1817
    .line 1818
    move-result-object v10

    .line 1819
    new-instance v12, Ljava/io/File;

    .line 1820
    .line 1821
    iget-object v13, v4, LBg/g;->f:Ljava/io/File;

    .line 1822
    .line 1823
    invoke-direct {v12, v13, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1824
    .line 1825
    .line 1826
    goto :goto_28

    .line 1827
    :cond_32
    invoke-virtual {v10}, Lyg/F$e;->h()Ljava/lang/String;

    .line 1828
    .line 1829
    .line 1830
    move-result-object v10

    .line 1831
    new-instance v12, Ljava/io/File;

    .line 1832
    .line 1833
    iget-object v13, v4, LBg/g;->e:Ljava/io/File;

    .line 1834
    .line 1835
    invoke-direct {v12, v13, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1836
    .line 1837
    .line 1838
    :goto_28
    sget-object v10, Lzg/a;->a:LCk/q0;

    .line 1839
    .line 1840
    invoke-virtual {v10, v0}, LCk/q0;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 1841
    .line 1842
    .line 1843
    move-result-object v0

    .line 1844
    invoke-static {v12, v0}, LBg/e;->f(Ljava/io/File;Ljava/lang/String;)V

    .line 1845
    .line 1846
    .line 1847
    goto :goto_2a

    .line 1848
    :catch_a
    const/4 v11, 0x3

    .line 1849
    goto :goto_29

    .line 1850
    :cond_33
    const/4 v11, 0x3

    .line 1851
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1852
    .line 1853
    const-string v10, "Reports without sessions cannot have events added to them."

    .line 1854
    .line 1855
    invoke-direct {v0, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1856
    .line 1857
    .line 1858
    throw v0
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_b

    .line 1859
    :catch_b
    :goto_29
    invoke-static {v14}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1860
    .line 1861
    .line 1862
    :goto_2a
    new-instance v0, Ljava/io/File;

    .line 1863
    .line 1864
    iget-object v10, v4, LBg/g;->d:Ljava/io/File;

    .line 1865
    .line 1866
    invoke-direct {v0, v10, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1867
    .line 1868
    .line 1869
    invoke-static {v0}, LBg/g;->e(Ljava/io/File;)Z

    .line 1870
    .line 1871
    .line 1872
    goto/16 :goto_21

    .line 1873
    .line 1874
    :cond_34
    iget-object v0, v3, LBg/e;->c:LDg/h;

    .line 1875
    .line 1876
    invoke-virtual {v0}, LDg/h;->b()LDg/d;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v0

    .line 1880
    iget-object v0, v0, LDg/d;->a:LDg/d$b;

    .line 1881
    .line 1882
    invoke-virtual {v3}, LBg/e;->b()Ljava/util/ArrayList;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v0

    .line 1886
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 1887
    .line 1888
    .line 1889
    move-result v1

    .line 1890
    move/from16 v2, v16

    .line 1891
    .line 1892
    if-gt v1, v2, :cond_35

    .line 1893
    .line 1894
    goto :goto_2c

    .line 1895
    :cond_35
    invoke-virtual {v0, v2, v1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 1896
    .line 1897
    .line 1898
    move-result-object v0

    .line 1899
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1900
    .line 1901
    .line 1902
    move-result-object v0

    .line 1903
    :goto_2b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1904
    .line 1905
    .line 1906
    move-result v1

    .line 1907
    if-eqz v1, :cond_36

    .line 1908
    .line 1909
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1910
    .line 1911
    .line 1912
    move-result-object v1

    .line 1913
    check-cast v1, Ljava/io/File;

    .line 1914
    .line 1915
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 1916
    .line 1917
    .line 1918
    goto :goto_2b

    .line 1919
    :cond_36
    :goto_2c
    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    const-wide/16 v4, 0x3e8

    .line 10
    .line 11
    div-long/2addr v2, v4

    .line 12
    const-string v6, "FirebaseCrashlytics"

    .line 13
    .line 14
    const/4 v7, 0x3

    .line 15
    invoke-static {v6, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 16
    .line 17
    .line 18
    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 19
    .line 20
    iget-object v8, v0, Lvg/u;->f:Lvg/K;

    .line 21
    .line 22
    iget-object v9, v0, Lvg/u;->h:Lvg/a;

    .line 23
    .line 24
    iget-object v11, v8, Lvg/K;->c:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v12, v9, Lvg/a;->f:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v8}, Lvg/K;->c()Lvg/L;

    .line 29
    .line 30
    .line 31
    move-result-object v8

    .line 32
    check-cast v8, Lvg/c;

    .line 33
    .line 34
    iget-object v14, v8, Lvg/c;->a:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v8, v9, Lvg/a;->d:Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v8, :cond_0

    .line 39
    .line 40
    sget-object v8, Lvg/F;->APP_STORE:Lvg/F;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object v8, Lvg/F;->DEVELOPER:Lvg/F;

    .line 44
    .line 45
    :goto_0
    invoke-virtual {v8}, Lvg/F;->getId()I

    .line 46
    .line 47
    .line 48
    move-result v15

    .line 49
    new-instance v10, Lyg/C;

    .line 50
    .line 51
    iget-object v13, v9, Lvg/a;->g:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v8, v9, Lvg/a;->h:Lsg/d;

    .line 54
    .line 55
    move-object/from16 v16, v8

    .line 56
    .line 57
    invoke-direct/range {v10 .. v16}, Lyg/C;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILsg/d;)V

    .line 58
    .line 59
    .line 60
    sget-object v8, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 61
    .line 62
    sget-object v9, Landroid/os/Build$VERSION;->CODENAME:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {}, Lvg/h;->h()Z

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    new-instance v12, Lyg/E;

    .line 69
    .line 70
    invoke-direct {v12, v11}, Lyg/E;-><init>(Z)V

    .line 71
    .line 72
    .line 73
    iget-object v11, v0, Lvg/u;->a:Landroid/content/Context;

    .line 74
    .line 75
    new-instance v13, Landroid/os/StatFs;

    .line 76
    .line 77
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    .line 78
    .line 79
    .line 80
    move-result-object v14

    .line 81
    invoke-virtual {v14}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v14

    .line 85
    invoke-direct {v13, v14}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v13}, Landroid/os/StatFs;->getBlockCount()I

    .line 89
    .line 90
    .line 91
    move-result v14

    .line 92
    int-to-long v14, v14

    .line 93
    invoke-virtual {v13}, Landroid/os/StatFs;->getBlockSize()I

    .line 94
    .line 95
    .line 96
    move-result v13

    .line 97
    move-wide/from16 v16, v4

    .line 98
    .line 99
    int-to-long v4, v13

    .line 100
    mul-long v23, v14, v4

    .line 101
    .line 102
    invoke-static {}, Lvg/h$a;->a()Lvg/h$a;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 107
    .line 108
    .line 109
    move-result v19

    .line 110
    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v5}, Ljava/lang/Runtime;->availableProcessors()I

    .line 117
    .line 118
    .line 119
    move-result v20

    .line 120
    invoke-static {v11}, Lvg/h;->a(Landroid/content/Context;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v21

    .line 124
    invoke-static {}, Lvg/h;->g()Z

    .line 125
    .line 126
    .line 127
    move-result v25

    .line 128
    invoke-static {}, Lvg/h;->d()I

    .line 129
    .line 130
    .line 131
    move-result v26

    .line 132
    sget-object v5, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 133
    .line 134
    sget-object v11, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 135
    .line 136
    new-instance v18, Lyg/D;

    .line 137
    .line 138
    invoke-direct/range {v18 .. v26}, Lyg/D;-><init>(IIJJZI)V

    .line 139
    .line 140
    .line 141
    move-object/from16 v13, v18

    .line 142
    .line 143
    iget-object v14, v0, Lvg/u;->j:Lsg/c;

    .line 144
    .line 145
    new-instance v15, Lyg/B;

    .line 146
    .line 147
    invoke-direct {v15, v10, v12, v13}, Lyg/B;-><init>(Lyg/C;Lyg/E;Lyg/D;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v14, v1, v2, v3, v15}, Lsg/c;->c(Ljava/lang/String;JLyg/B;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-eqz v10, :cond_1

    .line 158
    .line 159
    if-eqz v1, :cond_1

    .line 160
    .line 161
    iget-object v10, v0, Lvg/u;->d:Lxg/o;

    .line 162
    .line 163
    iget-object v12, v10, Lxg/o;->c:Ljava/lang/String;

    .line 164
    .line 165
    monitor-enter v12

    .line 166
    :try_start_0
    iput-object v1, v10, Lxg/o;->c:Ljava/lang/String;

    .line 167
    .line 168
    iget-object v13, v10, Lxg/o;->d:Lxg/o$a;

    .line 169
    .line 170
    iget-object v13, v13, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 171
    .line 172
    invoke-virtual {v13}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    check-cast v13, Lxg/e;

    .line 177
    .line 178
    monitor-enter v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 179
    :try_start_1
    new-instance v14, Ljava/util/HashMap;

    .line 180
    .line 181
    iget-object v15, v13, Lxg/e;->a:Ljava/util/HashMap;

    .line 182
    .line 183
    invoke-direct {v14, v15}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v14}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 187
    .line 188
    .line 189
    move-result-object v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 190
    :try_start_2
    monitor-exit v13

    .line 191
    iget-object v13, v10, Lxg/o;->f:Lxg/m;

    .line 192
    .line 193
    monitor-enter v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 194
    :try_start_3
    new-instance v15, Ljava/util/ArrayList;

    .line 195
    .line 196
    iget-object v7, v13, Lxg/m;->a:Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-direct {v15, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 199
    .line 200
    .line 201
    invoke-static {v15}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 205
    :try_start_4
    monitor-exit v13

    .line 206
    iget-object v13, v10, Lxg/o;->b:Lwg/i;

    .line 207
    .line 208
    iget-object v13, v13, Lwg/i;->b:Lwg/b;

    .line 209
    .line 210
    new-instance v15, Lxg/n;

    .line 211
    .line 212
    invoke-direct {v15, v10, v1, v14, v7}, Lxg/n;-><init>(Lxg/o;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v13, v15}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 216
    .line 217
    .line 218
    monitor-exit v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 219
    goto :goto_2

    .line 220
    :catchall_0
    move-exception v0

    .line 221
    goto :goto_1

    .line 222
    :catchall_1
    move-exception v0

    .line 223
    :try_start_5
    monitor-exit v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 224
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 225
    :catchall_2
    move-exception v0

    .line 226
    :try_start_7
    monitor-exit v13
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 227
    :try_start_8
    throw v0

    .line 228
    :goto_1
    monitor-exit v12
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 229
    throw v0

    .line 230
    :cond_1
    :goto_2
    iget-object v7, v0, Lvg/u;->i:Lxg/f;

    .line 231
    .line 232
    iget-object v10, v7, Lxg/f;->b:Lxg/d;

    .line 233
    .line 234
    invoke-interface {v10}, Lxg/d;->a()V

    .line 235
    .line 236
    .line 237
    sget-object v10, Lxg/f;->c:Lxg/f$a;

    .line 238
    .line 239
    iput-object v10, v7, Lxg/f;->b:Lxg/d;

    .line 240
    .line 241
    if-nez v1, :cond_2

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_2
    iget-object v10, v7, Lxg/f;->a:LBg/g;

    .line 245
    .line 246
    const-string v12, "userlog"

    .line 247
    .line 248
    invoke-virtual {v10, v1, v12}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    new-instance v12, Lxg/k;

    .line 253
    .line 254
    invoke-direct {v12, v10}, Lxg/k;-><init>(Ljava/io/File;)V

    .line 255
    .line 256
    .line 257
    iput-object v12, v7, Lxg/f;->b:Lxg/d;

    .line 258
    .line 259
    :goto_3
    iget-object v7, v0, Lvg/u;->l:Lvg/l;

    .line 260
    .line 261
    invoke-virtual {v7, v1}, Lvg/l;->e(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    iget-object v0, v0, Lvg/u;->m:Lvg/S;

    .line 265
    .line 266
    iget-object v7, v0, Lvg/S;->a:Lvg/B;

    .line 267
    .line 268
    sget-object v10, Lyg/F;->a:Ljava/nio/charset/Charset;

    .line 269
    .line 270
    new-instance v10, Lyg/b$a;

    .line 271
    .line 272
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 273
    .line 274
    .line 275
    const-string v12, "19.4.1"

    .line 276
    .line 277
    iput-object v12, v10, Lyg/b$a;->a:Ljava/lang/String;

    .line 278
    .line 279
    iget-object v12, v7, Lvg/B;->c:Lvg/a;

    .line 280
    .line 281
    iget-object v13, v12, Lvg/a;->a:Ljava/lang/String;

    .line 282
    .line 283
    if-eqz v13, :cond_11

    .line 284
    .line 285
    iput-object v13, v10, Lyg/b$a;->b:Ljava/lang/String;

    .line 286
    .line 287
    iget-object v13, v7, Lvg/B;->b:Lvg/K;

    .line 288
    .line 289
    invoke-virtual {v13}, Lvg/K;->c()Lvg/L;

    .line 290
    .line 291
    .line 292
    move-result-object v14

    .line 293
    check-cast v14, Lvg/c;

    .line 294
    .line 295
    iget-object v14, v14, Lvg/c;->a:Ljava/lang/String;

    .line 296
    .line 297
    if-eqz v14, :cond_10

    .line 298
    .line 299
    iput-object v14, v10, Lyg/b$a;->d:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v13}, Lvg/K;->c()Lvg/L;

    .line 302
    .line 303
    .line 304
    move-result-object v14

    .line 305
    check-cast v14, Lvg/c;

    .line 306
    .line 307
    iget-object v14, v14, Lvg/c;->b:Ljava/lang/String;

    .line 308
    .line 309
    iput-object v14, v10, Lyg/b$a;->e:Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {v13}, Lvg/K;->c()Lvg/L;

    .line 312
    .line 313
    .line 314
    move-result-object v14

    .line 315
    check-cast v14, Lvg/c;

    .line 316
    .line 317
    iget-object v14, v14, Lvg/c;->c:Ljava/lang/String;

    .line 318
    .line 319
    iput-object v14, v10, Lyg/b$a;->f:Ljava/lang/String;

    .line 320
    .line 321
    iget-object v14, v12, Lvg/a;->f:Ljava/lang/String;

    .line 322
    .line 323
    if-eqz v14, :cond_f

    .line 324
    .line 325
    iput-object v14, v10, Lyg/b$a;->h:Ljava/lang/String;

    .line 326
    .line 327
    iget-object v15, v12, Lvg/a;->g:Ljava/lang/String;

    .line 328
    .line 329
    if-eqz v15, :cond_e

    .line 330
    .line 331
    iput-object v15, v10, Lyg/b$a;->i:Ljava/lang/String;

    .line 332
    .line 333
    move-object/from16 v21, v14

    .line 334
    .line 335
    const/4 v14, 0x4

    .line 336
    iput v14, v10, Lyg/b$a;->c:I

    .line 337
    .line 338
    move/from16 p0, v14

    .line 339
    .line 340
    iget-byte v14, v10, Lyg/b$a;->m:B

    .line 341
    .line 342
    or-int/lit8 v14, v14, 0x1

    .line 343
    .line 344
    int-to-byte v14, v14

    .line 345
    iput-byte v14, v10, Lyg/b$a;->m:B

    .line 346
    .line 347
    new-instance v14, Lyg/h$a;

    .line 348
    .line 349
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 350
    .line 351
    .line 352
    move-object/from16 v22, v15

    .line 353
    .line 354
    const/4 v15, 0x0

    .line 355
    iput-boolean v15, v14, Lyg/h$a;->f:Z

    .line 356
    .line 357
    iget-byte v15, v14, Lyg/h$a;->m:B

    .line 358
    .line 359
    or-int/lit8 v15, v15, 0x2

    .line 360
    .line 361
    int-to-byte v15, v15

    .line 362
    iput-wide v2, v14, Lyg/h$a;->d:J

    .line 363
    .line 364
    or-int/lit8 v2, v15, 0x1

    .line 365
    .line 366
    int-to-byte v2, v2

    .line 367
    iput-byte v2, v14, Lyg/h$a;->m:B

    .line 368
    .line 369
    if-eqz v1, :cond_d

    .line 370
    .line 371
    iput-object v1, v14, Lyg/h$a;->b:Ljava/lang/String;

    .line 372
    .line 373
    sget-object v1, Lvg/B;->g:Ljava/lang/String;

    .line 374
    .line 375
    if-eqz v1, :cond_c

    .line 376
    .line 377
    iput-object v1, v14, Lyg/h$a;->a:Ljava/lang/String;

    .line 378
    .line 379
    iget-object v1, v13, Lvg/K;->c:Ljava/lang/String;

    .line 380
    .line 381
    if-eqz v1, :cond_b

    .line 382
    .line 383
    invoke-virtual {v13}, Lvg/K;->c()Lvg/L;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    check-cast v2, Lvg/c;

    .line 388
    .line 389
    iget-object v2, v2, Lvg/c;->a:Ljava/lang/String;

    .line 390
    .line 391
    iget-object v3, v12, Lvg/a;->h:Lsg/d;

    .line 392
    .line 393
    invoke-virtual {v3}, Lsg/d;->a()Lsg/d$a;

    .line 394
    .line 395
    .line 396
    move-result-object v12

    .line 397
    iget-object v12, v12, Lsg/d$a;->a:Ljava/lang/String;

    .line 398
    .line 399
    invoke-virtual {v3}, Lsg/d;->a()Lsg/d$a;

    .line 400
    .line 401
    .line 402
    move-result-object v3

    .line 403
    iget-object v3, v3, Lsg/d$a;->b:Ljava/lang/String;

    .line 404
    .line 405
    new-instance v19, Lyg/i;

    .line 406
    .line 407
    move-object/from16 v20, v1

    .line 408
    .line 409
    move-object/from16 v23, v2

    .line 410
    .line 411
    move-object/from16 v25, v3

    .line 412
    .line 413
    move-object/from16 v24, v12

    .line 414
    .line 415
    invoke-direct/range {v19 .. v25}, Lyg/i;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    move-object/from16 v1, v19

    .line 419
    .line 420
    iput-object v1, v14, Lyg/h$a;->g:Lyg/F$e$a;

    .line 421
    .line 422
    new-instance v1, Lyg/z$a;

    .line 423
    .line 424
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 425
    .line 426
    .line 427
    const/4 v2, 0x3

    .line 428
    iput v2, v1, Lyg/z$a;->a:I

    .line 429
    .line 430
    iget-byte v2, v1, Lyg/z$a;->e:B

    .line 431
    .line 432
    or-int/lit8 v2, v2, 0x1

    .line 433
    .line 434
    int-to-byte v2, v2

    .line 435
    iput-byte v2, v1, Lyg/z$a;->e:B

    .line 436
    .line 437
    if-eqz v8, :cond_a

    .line 438
    .line 439
    iput-object v8, v1, Lyg/z$a;->b:Ljava/lang/String;

    .line 440
    .line 441
    if-eqz v9, :cond_9

    .line 442
    .line 443
    iput-object v9, v1, Lyg/z$a;->c:Ljava/lang/String;

    .line 444
    .line 445
    invoke-static {}, Lvg/h;->h()Z

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    iput-boolean v2, v1, Lyg/z$a;->d:Z

    .line 450
    .line 451
    iget-byte v2, v1, Lyg/z$a;->e:B

    .line 452
    .line 453
    or-int/lit8 v2, v2, 0x2

    .line 454
    .line 455
    int-to-byte v2, v2

    .line 456
    iput-byte v2, v1, Lyg/z$a;->e:B

    .line 457
    .line 458
    invoke-virtual {v1}, Lyg/z$a;->a()Lyg/z;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    iput-object v1, v14, Lyg/h$a;->i:Lyg/F$e$e;

    .line 463
    .line 464
    new-instance v1, Landroid/os/StatFs;

    .line 465
    .line 466
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v2

    .line 474
    invoke-direct {v1, v2}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    sget-object v2, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 478
    .line 479
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 480
    .line 481
    .line 482
    move-result v3

    .line 483
    const/4 v8, 0x7

    .line 484
    if-eqz v3, :cond_3

    .line 485
    .line 486
    goto :goto_4

    .line 487
    :cond_3
    sget-object v3, Lvg/B;->f:Ljava/util/HashMap;

    .line 488
    .line 489
    invoke-virtual {v2, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    check-cast v2, Ljava/lang/Integer;

    .line 498
    .line 499
    if-nez v2, :cond_4

    .line 500
    .line 501
    goto :goto_4

    .line 502
    :cond_4
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 503
    .line 504
    .line 505
    move-result v8

    .line 506
    :goto_4
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 507
    .line 508
    .line 509
    move-result-object v2

    .line 510
    invoke-virtual {v2}, Ljava/lang/Runtime;->availableProcessors()I

    .line 511
    .line 512
    .line 513
    move-result v2

    .line 514
    iget-object v3, v7, Lvg/B;->a:Landroid/content/Context;

    .line 515
    .line 516
    invoke-static {v3}, Lvg/h;->a(Landroid/content/Context;)J

    .line 517
    .line 518
    .line 519
    move-result-wide v6

    .line 520
    invoke-virtual {v1}, Landroid/os/StatFs;->getBlockCount()I

    .line 521
    .line 522
    .line 523
    move-result v3

    .line 524
    int-to-long v12, v3

    .line 525
    invoke-virtual {v1}, Landroid/os/StatFs;->getBlockSize()I

    .line 526
    .line 527
    .line 528
    move-result v1

    .line 529
    move-wide/from16 v19, v12

    .line 530
    .line 531
    int-to-long v12, v1

    .line 532
    mul-long v12, v12, v19

    .line 533
    .line 534
    invoke-static {}, Lvg/h;->g()Z

    .line 535
    .line 536
    .line 537
    move-result v1

    .line 538
    invoke-static {}, Lvg/h;->d()I

    .line 539
    .line 540
    .line 541
    move-result v3

    .line 542
    new-instance v9, Lyg/k$a;

    .line 543
    .line 544
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 545
    .line 546
    .line 547
    iput v8, v9, Lyg/k$a;->a:I

    .line 548
    .line 549
    iget-byte v8, v9, Lyg/k$a;->j:B

    .line 550
    .line 551
    or-int/lit8 v8, v8, 0x1

    .line 552
    .line 553
    int-to-byte v8, v8

    .line 554
    iput-byte v8, v9, Lyg/k$a;->j:B

    .line 555
    .line 556
    if-eqz v4, :cond_8

    .line 557
    .line 558
    iput-object v4, v9, Lyg/k$a;->b:Ljava/lang/String;

    .line 559
    .line 560
    iput v2, v9, Lyg/k$a;->c:I

    .line 561
    .line 562
    or-int/lit8 v2, v8, 0x2

    .line 563
    .line 564
    int-to-byte v2, v2

    .line 565
    iput-wide v6, v9, Lyg/k$a;->d:J

    .line 566
    .line 567
    or-int/lit8 v2, v2, 0x4

    .line 568
    .line 569
    int-to-byte v2, v2

    .line 570
    iput-wide v12, v9, Lyg/k$a;->e:J

    .line 571
    .line 572
    or-int/lit8 v2, v2, 0x8

    .line 573
    .line 574
    int-to-byte v2, v2

    .line 575
    iput-boolean v1, v9, Lyg/k$a;->f:Z

    .line 576
    .line 577
    or-int/lit8 v1, v2, 0x10

    .line 578
    .line 579
    int-to-byte v1, v1

    .line 580
    iput v3, v9, Lyg/k$a;->g:I

    .line 581
    .line 582
    or-int/lit8 v1, v1, 0x20

    .line 583
    .line 584
    int-to-byte v1, v1

    .line 585
    iput-byte v1, v9, Lyg/k$a;->j:B

    .line 586
    .line 587
    if-eqz v5, :cond_7

    .line 588
    .line 589
    iput-object v5, v9, Lyg/k$a;->h:Ljava/lang/String;

    .line 590
    .line 591
    if-eqz v11, :cond_6

    .line 592
    .line 593
    iput-object v11, v9, Lyg/k$a;->i:Ljava/lang/String;

    .line 594
    .line 595
    invoke-virtual {v9}, Lyg/k$a;->a()Lyg/k;

    .line 596
    .line 597
    .line 598
    move-result-object v1

    .line 599
    iput-object v1, v14, Lyg/h$a;->j:Lyg/F$e$c;

    .line 600
    .line 601
    const/4 v2, 0x3

    .line 602
    iput v2, v14, Lyg/h$a;->l:I

    .line 603
    .line 604
    iget-byte v1, v14, Lyg/h$a;->m:B

    .line 605
    .line 606
    or-int/lit8 v1, v1, 0x4

    .line 607
    .line 608
    int-to-byte v1, v1

    .line 609
    iput-byte v1, v14, Lyg/h$a;->m:B

    .line 610
    .line 611
    invoke-virtual {v14}, Lyg/h$a;->a()Lyg/h;

    .line 612
    .line 613
    .line 614
    move-result-object v1

    .line 615
    iput-object v1, v10, Lyg/b$a;->j:Lyg/F$e;

    .line 616
    .line 617
    invoke-virtual {v10}, Lyg/b$a;->a()Lyg/b;

    .line 618
    .line 619
    .line 620
    move-result-object v1

    .line 621
    iget-object v0, v0, Lvg/S;->b:LBg/e;

    .line 622
    .line 623
    iget-object v0, v0, LBg/e;->b:LBg/g;

    .line 624
    .line 625
    iget-object v2, v1, Lyg/b;->k:Lyg/F$e;

    .line 626
    .line 627
    const-string v3, "FirebaseCrashlytics"

    .line 628
    .line 629
    if-nez v2, :cond_5

    .line 630
    .line 631
    const/4 v4, 0x3

    .line 632
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 633
    .line 634
    .line 635
    return-void

    .line 636
    :cond_5
    invoke-virtual {v2}, Lyg/F$e;->h()Ljava/lang/String;

    .line 637
    .line 638
    .line 639
    move-result-object v4

    .line 640
    :try_start_9
    sget-object v5, LBg/e;->g:Lzg/a;

    .line 641
    .line 642
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 643
    .line 644
    .line 645
    sget-object v5, Lzg/a;->a:LCk/q0;

    .line 646
    .line 647
    invoke-virtual {v5, v1}, LCk/q0;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    const-string v5, "report"

    .line 652
    .line 653
    invoke-virtual {v0, v4, v5}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 654
    .line 655
    .line 656
    move-result-object v5

    .line 657
    invoke-static {v5, v1}, LBg/e;->f(Ljava/io/File;Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    const-string v1, "start-time"

    .line 661
    .line 662
    invoke-virtual {v0, v4, v1}, LBg/g;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    const-string v1, ""

    .line 667
    .line 668
    invoke-virtual {v2}, Lyg/F$e;->j()J

    .line 669
    .line 670
    .line 671
    move-result-wide v4

    .line 672
    new-instance v2, Ljava/io/OutputStreamWriter;

    .line 673
    .line 674
    new-instance v6, Ljava/io/FileOutputStream;

    .line 675
    .line 676
    invoke-direct {v6, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 677
    .line 678
    .line 679
    sget-object v7, LBg/e;->e:Ljava/nio/charset/Charset;

    .line 680
    .line 681
    invoke-direct {v2, v6, v7}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0

    .line 682
    .line 683
    .line 684
    :try_start_a
    invoke-virtual {v2, v1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 685
    .line 686
    .line 687
    mul-long v4, v4, v16

    .line 688
    .line 689
    invoke-virtual {v0, v4, v5}, Ljava/io/File;->setLastModified(J)Z
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 690
    .line 691
    .line 692
    :try_start_b
    invoke-virtual {v2}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_0

    .line 693
    .line 694
    .line 695
    return-void

    .line 696
    :catchall_3
    move-exception v0

    .line 697
    move-object v1, v0

    .line 698
    :try_start_c
    invoke-virtual {v2}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 699
    .line 700
    .line 701
    goto :goto_5

    .line 702
    :catchall_4
    move-exception v0

    .line 703
    :try_start_d
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 704
    .line 705
    .line 706
    :goto_5
    throw v1
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_0

    .line 707
    :catch_0
    const/4 v2, 0x3

    .line 708
    invoke-static {v3, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 709
    .line 710
    .line 711
    return-void

    .line 712
    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    .line 713
    .line 714
    const-string v1, "Null modelClass"

    .line 715
    .line 716
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    throw v0

    .line 720
    :cond_7
    new-instance v0, Ljava/lang/NullPointerException;

    .line 721
    .line 722
    const-string v1, "Null manufacturer"

    .line 723
    .line 724
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    throw v0

    .line 728
    :cond_8
    new-instance v0, Ljava/lang/NullPointerException;

    .line 729
    .line 730
    const-string v1, "Null model"

    .line 731
    .line 732
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 733
    .line 734
    .line 735
    throw v0

    .line 736
    :cond_9
    new-instance v0, Ljava/lang/NullPointerException;

    .line 737
    .line 738
    const-string v1, "Null buildVersion"

    .line 739
    .line 740
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    throw v0

    .line 744
    :cond_a
    new-instance v0, Ljava/lang/NullPointerException;

    .line 745
    .line 746
    const-string v1, "Null version"

    .line 747
    .line 748
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 749
    .line 750
    .line 751
    throw v0

    .line 752
    :cond_b
    new-instance v0, Ljava/lang/NullPointerException;

    .line 753
    .line 754
    const-string v1, "Null identifier"

    .line 755
    .line 756
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 757
    .line 758
    .line 759
    throw v0

    .line 760
    :cond_c
    new-instance v0, Ljava/lang/NullPointerException;

    .line 761
    .line 762
    const-string v1, "Null generator"

    .line 763
    .line 764
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 765
    .line 766
    .line 767
    throw v0

    .line 768
    :cond_d
    new-instance v0, Ljava/lang/NullPointerException;

    .line 769
    .line 770
    const-string v1, "Null identifier"

    .line 771
    .line 772
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    throw v0

    .line 776
    :cond_e
    new-instance v0, Ljava/lang/NullPointerException;

    .line 777
    .line 778
    const-string v1, "Null displayVersion"

    .line 779
    .line 780
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    throw v0

    .line 784
    :cond_f
    new-instance v0, Ljava/lang/NullPointerException;

    .line 785
    .line 786
    const-string v1, "Null buildVersion"

    .line 787
    .line 788
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 789
    .line 790
    .line 791
    throw v0

    .line 792
    :cond_10
    new-instance v0, Ljava/lang/NullPointerException;

    .line 793
    .line 794
    const-string v1, "Null installationUuid"

    .line 795
    .line 796
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 797
    .line 798
    .line 799
    throw v0

    .line 800
    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 801
    .line 802
    const-string v1, "Null gmpAppId"

    .line 803
    .line 804
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    throw v0
.end method

.method public final d(J)V
    .locals 2

    .line 1
    const-string v0, ".ae"

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, Lvg/u;->g:LBg/g;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    new-instance p2, Ljava/io/File;

    .line 21
    .line 22
    iget-object p0, p0, LBg/g;->c:Ljava/io/File;

    .line 23
    .line 24
    invoke-direct {p2, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/io/File;->createNewFile()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 35
    .line 36
    const-string p1, "Create new file failed."

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    :catch_0
    :goto_0
    return-void
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lvg/u;->m:Lvg/S;

    .line 2
    .line 3
    iget-object p0, p0, Lvg/S;->b:LBg/e;

    .line 4
    .line 5
    invoke-virtual {p0}, LBg/e;->c()Ljava/util/NavigableSet;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final f()V
    .locals 6

    .line 1
    :try_start_0
    const-class v0, Lvg/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    :goto_0
    move-object v0, v1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const-string v2, "META-INF/version-control-info.textproto"

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/ClassLoader;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :goto_1
    const/4 v2, 0x0

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    goto :goto_3

    .line 25
    :cond_2
    const-string v1, "FirebaseCrashlytics"

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    invoke-static {v1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 29
    .line 30
    .line 31
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 34
    .line 35
    .line 36
    const/16 v3, 0x400

    .line 37
    .line 38
    new-array v3, v3, [B

    .line 39
    .line 40
    :goto_2
    invoke-virtual {v0, v3}, Ljava/io/InputStream;->read([B)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    const/4 v5, -0x1

    .line 45
    if-eq v4, v5, :cond_3

    .line 46
    .line 47
    invoke-virtual {v1, v3, v2, v4}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_3
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :goto_3
    if-eqz v1, :cond_6

    .line 60
    .line 61
    const-string v0, "com.crashlytics.version-control-info"
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 62
    .line 63
    :try_start_1
    iget-object v3, p0, Lvg/u;->d:Lxg/o;

    .line 64
    .line 65
    iget-object v3, v3, Lxg/o;->e:Lxg/o$a;

    .line 66
    .line 67
    invoke-virtual {v3, v0, v1}, Lxg/o$a;->b(Ljava/lang/String;Ljava/lang/String;)Z
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 68
    .line 69
    .line 70
    goto :goto_4

    .line 71
    :catch_0
    move-exception v0

    .line 72
    :try_start_2
    iget-object p0, p0, Lvg/u;->a:Landroid/content/Context;

    .line 73
    .line 74
    if-eqz p0, :cond_6

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    iget p0, p0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 81
    .line 82
    and-int/lit8 p0, p0, 0x2

    .line 83
    .line 84
    if-eqz p0, :cond_4

    .line 85
    .line 86
    const/4 v2, 0x1

    .line 87
    :cond_4
    if-nez v2, :cond_5

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_5
    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 91
    :catch_1
    :cond_6
    :goto_4
    return-void
.end method

.method public final g(LVe/F;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lvg/u;->m:Lvg/S;

    .line 2
    .line 3
    iget-object v0, v0, Lvg/S;->b:LBg/e;

    .line 4
    .line 5
    iget-object v0, v0, LBg/e;->b:LBg/g;

    .line 6
    .line 7
    iget-object v1, v0, LBg/g;->e:Ljava/io/File;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lvg/u;->o:LVe/l;

    .line 22
    .line 23
    const-string v3, "FirebaseCrashlytics"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v1, v0, LBg/g;->f:Ljava/io/File;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    iget-object v0, v0, LBg/g;->g:Ljava/io/File;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 62
    .line 63
    .line 64
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {v2, p0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    :goto_0
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lvg/u;->b:Lvg/E;

    .line 74
    .line 75
    invoke-virtual {v0}, Lvg/E;->b()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    const/4 v5, 0x3

    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 83
    .line 84
    .line 85
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 86
    .line 87
    invoke-virtual {v2, v0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 91
    .line 92
    invoke-static {v0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 98
    .line 99
    .line 100
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 101
    .line 102
    .line 103
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-virtual {v2, v1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, v0, Lvg/E;->c:Ljava/lang/Object;

    .line 109
    .line 110
    monitor-enter v1

    .line 111
    :try_start_0
    iget-object v0, v0, Lvg/E;->d:LVe/l;

    .line 112
    .line 113
    iget-object v0, v0, LVe/l;->a:LVe/F;

    .line 114
    .line 115
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    new-instance v1, Lvg/q;

    .line 117
    .line 118
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v1}, LVe/F;->p(LVe/j;)LVe/k;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lvg/u;->p:LVe/l;

    .line 129
    .line 130
    iget-object v1, v1, LVe/l;->a:LVe/F;

    .line 131
    .line 132
    invoke-static {v0, v1}, Lwg/a;->a(LVe/k;LVe/k;)LVe/F;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    :goto_1
    iget-object v1, p0, Lvg/u;->e:Lwg/i;

    .line 137
    .line 138
    iget-object v1, v1, Lwg/i;->a:Lwg/b;

    .line 139
    .line 140
    new-instance v2, Lvg/s;

    .line 141
    .line 142
    invoke-direct {v2, p0, p1}, Lvg/s;-><init>(Lvg/u;LVe/F;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v1, v2}, LVe/F;->q(Ljava/util/concurrent/Executor;LVe/j;)LVe/k;

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :catchall_0
    move-exception p0

    .line 150
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 151
    throw p0
.end method
