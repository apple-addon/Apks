.class public final Lcom/bumptech/glide/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# static fields
.field public static volatile h:Lcom/bumptech/glide/c;

.field public static volatile j:Z


# instance fields
.field public final a:LLc/b;

.field public final b:LMc/d;

.field public final c:Lcom/bumptech/glide/e;

.field public final d:LLc/g;

.field public final e:LXc/i;

.field public final f:LXc/c;

.field public final g:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;LKc/m;LMc/d;LLc/b;LLc/g;LXc/i;LXc/c;ILcom/bumptech/glide/d$a;LF/a;Ljava/util/List;Ljava/util/List;LYc/a;Lcom/bumptech/glide/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
    iput-object v0, p0, Lcom/bumptech/glide/c;->g:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/bumptech/glide/c;->a:LLc/b;

    .line 12
    .line 13
    iput-object p5, p0, Lcom/bumptech/glide/c;->d:LLc/g;

    .line 14
    .line 15
    iput-object p3, p0, Lcom/bumptech/glide/c;->b:LMc/d;

    .line 16
    .line 17
    iput-object p6, p0, Lcom/bumptech/glide/c;->e:LXc/i;

    .line 18
    .line 19
    iput-object p7, p0, Lcom/bumptech/glide/c;->f:LXc/c;

    .line 20
    .line 21
    new-instance p4, Lcom/bumptech/glide/i;

    .line 22
    .line 23
    invoke-direct {p4, p0, p12, p13}, Lcom/bumptech/glide/i;-><init>(Lcom/bumptech/glide/c;Ljava/util/List;LYc/a;)V

    .line 24
    .line 25
    .line 26
    move-object p3, p5

    .line 27
    new-instance p5, LE1/s;

    .line 28
    .line 29
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    move-object p6, p9

    .line 33
    move-object p9, p2

    .line 34
    move-object p2, p1

    .line 35
    new-instance p1, Lcom/bumptech/glide/e;

    .line 36
    .line 37
    move-object p7, p11

    .line 38
    move p11, p8

    .line 39
    move-object p8, p7

    .line 40
    move-object p7, p10

    .line 41
    move-object p10, p14

    .line 42
    invoke-direct/range {p1 .. p11}, Lcom/bumptech/glide/e;-><init>(Landroid/content/Context;LLc/g;Lcom/bumptech/glide/i;LE1/s;Lcom/bumptech/glide/d$a;LF/a;Ljava/util/List;LKc/m;Lcom/bumptech/glide/f;I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/e;

    .line 46
    .line 47
    return-void
.end method

.method public static a(Landroid/content/Context;)Lcom/bumptech/glide/c;
    .locals 3

    .line 1
    sget-object v0, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/c;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    const-class v1, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;

    .line 10
    .line 11
    const-class v2, Landroid/content/Context;

    .line 12
    .line 13
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/bumptech/glide/GeneratedAppGlideModule;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p0

    .line 37
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 40
    .line 41
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :catch_1
    move-exception p0

    .line 46
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 49
    .line 50
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :catch_2
    move-exception p0

    .line 55
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 58
    .line 59
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :catch_3
    move-exception p0

    .line 64
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    .line 67
    .line 68
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    throw v0

    .line 72
    :catch_4
    const-string v0, "Glide"

    .line 73
    .line 74
    const/4 v1, 0x5

    .line 75
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 76
    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    :goto_0
    const-class v1, Lcom/bumptech/glide/c;

    .line 80
    .line 81
    monitor-enter v1

    .line 82
    :try_start_1
    sget-object v2, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/c;

    .line 83
    .line 84
    if-nez v2, :cond_1

    .line 85
    .line 86
    sget-boolean v2, Lcom/bumptech/glide/c;->j:Z

    .line 87
    .line 88
    if-nez v2, :cond_0

    .line 89
    .line 90
    const/4 v2, 0x1

    .line 91
    sput-boolean v2, Lcom/bumptech/glide/c;->j:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    :try_start_2
    invoke-static {p0, v0}, Lcom/bumptech/glide/c;->c(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 95
    .line 96
    .line 97
    :try_start_3
    sput-boolean v2, Lcom/bumptech/glide/c;->j:Z

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception p0

    .line 101
    sput-boolean v2, Lcom/bumptech/glide/c;->j:Z

    .line 102
    .line 103
    throw p0

    .line 104
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    const-string v0, "Glide has been called recursively, this is probably an internal library error!"

    .line 107
    .line 108
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_1
    :goto_1
    monitor-exit v1

    .line 113
    goto :goto_2

    .line 114
    :catchall_1
    move-exception p0

    .line 115
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 116
    throw p0

    .line 117
    :cond_2
    :goto_2
    sget-object p0, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/c;

    .line 118
    .line 119
    return-object p0
.end method

.method public static b(Landroid/content/Context;)LXc/i;
    .locals 1

    .line 1
    const-string v0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

    .line 2
    .line 3
    invoke-static {p0, v0}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p0, p0, Lcom/bumptech/glide/c;->e:LXc/i;

    .line 11
    .line 12
    return-object p0
.end method

.method public static c(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 23

    .line 1
    move-object/from16 v13, p1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-instance v1, Lcom/bumptech/glide/d;

    .line 5
    .line 6
    invoke-direct {v1}, Lcom/bumptech/glide/d;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 14
    .line 15
    const/4 v4, 0x2

    .line 16
    const/4 v5, 0x3

    .line 17
    if-eqz v13, :cond_1

    .line 18
    .line 19
    invoke-virtual {v13}, LYc/a;->c()Z

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    if-eqz v6, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v12, v3

    .line 27
    goto :goto_4

    .line 28
    :cond_1
    :goto_0
    const-string v3, "ManifestParser"

    .line 29
    .line 30
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 31
    .line 32
    .line 33
    new-instance v6, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    const/16 v9, 0x80

    .line 47
    .line 48
    invoke-virtual {v7, v8, v9}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    if-eqz v7, :cond_6

    .line 53
    .line 54
    iget-object v8, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 55
    .line 56
    if-nez v8, :cond_2

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-eqz v8, :cond_3

    .line 64
    .line 65
    iget-object v8, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object v8, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 71
    .line 72
    invoke-virtual {v8}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    :cond_4
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v9

    .line 84
    if-eqz v9, :cond_5

    .line 85
    .line 86
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    check-cast v9, Ljava/lang/String;

    .line 91
    .line 92
    const-string v10, "GlideModule"

    .line 93
    .line 94
    iget-object v11, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 95
    .line 96
    invoke-virtual {v11, v9}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-eqz v10, :cond_4

    .line 105
    .line 106
    invoke-static {v9}, LYc/d;->a(Ljava/lang/String;)LYc/b;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_6
    :goto_2
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :catch_0
    const/4 v7, 0x6

    .line 126
    invoke-static {v3, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 127
    .line 128
    .line 129
    :goto_3
    move-object v12, v6

    .line 130
    :goto_4
    const-string v3, "Glide"

    .line 131
    .line 132
    if-eqz v13, :cond_9

    .line 133
    .line 134
    invoke-virtual {v13}, Lcom/bumptech/glide/GeneratedAppGlideModule;->d()Ljava/util/Set;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-interface {v6}, Ljava/util/Set;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-nez v6, :cond_9

    .line 143
    .line 144
    invoke-virtual {v13}, Lcom/bumptech/glide/GeneratedAppGlideModule;->d()Ljava/util/Set;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-eqz v8, :cond_9

    .line 157
    .line 158
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    check-cast v8, LYc/b;

    .line 163
    .line 164
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    move-result-object v9

    .line 168
    invoke-interface {v6, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    if-nez v9, :cond_7

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_7
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    if-eqz v9, :cond_8

    .line 180
    .line 181
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    :cond_8
    invoke-interface {v7}, Ljava/util/Iterator;->remove()V

    .line 185
    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_9
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-eqz v3, :cond_a

    .line 193
    .line 194
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    if-eqz v5, :cond_a

    .line 203
    .line 204
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    check-cast v5, LYc/b;

    .line 209
    .line 210
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_a
    if-eqz v13, :cond_b

    .line 219
    .line 220
    invoke-virtual {v13}, Lcom/bumptech/glide/GeneratedAppGlideModule;->e()LXc/i$b;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    goto :goto_7

    .line 225
    :cond_b
    const/4 v3, 0x0

    .line 226
    :goto_7
    iput-object v3, v1, Lcom/bumptech/glide/d;->n:LXc/i$b;

    .line 227
    .line 228
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    :goto_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    if-eqz v5, :cond_c

    .line 237
    .line 238
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    check-cast v5, LYc/b;

    .line 243
    .line 244
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    goto :goto_8

    .line 248
    :cond_c
    if-eqz v13, :cond_d

    .line 249
    .line 250
    invoke-virtual {v13, v2, v1}, LYc/a;->b(Landroid/content/Context;Lcom/bumptech/glide/d;)V

    .line 251
    .line 252
    .line 253
    :cond_d
    iget-object v3, v1, Lcom/bumptech/glide/d;->g:LNc/a;

    .line 254
    .line 255
    const/4 v5, 0x4

    .line 256
    if-nez v3, :cond_10

    .line 257
    .line 258
    new-instance v3, LNc/a$a;

    .line 259
    .line 260
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 261
    .line 262
    .line 263
    sget v6, LNc/a;->c:I

    .line 264
    .line 265
    if-nez v6, :cond_e

    .line 266
    .line 267
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    invoke-virtual {v6}, Ljava/lang/Runtime;->availableProcessors()I

    .line 272
    .line 273
    .line 274
    move-result v6

    .line 275
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    sput v6, LNc/a;->c:I

    .line 280
    .line 281
    :cond_e
    sget v15, LNc/a;->c:I

    .line 282
    .line 283
    const-string v6, "source"

    .line 284
    .line 285
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    if-nez v7, :cond_f

    .line 290
    .line 291
    new-instance v14, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 292
    .line 293
    sget-object v19, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 294
    .line 295
    new-instance v20, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 296
    .line 297
    invoke-direct/range {v20 .. v20}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 298
    .line 299
    .line 300
    new-instance v7, LNc/a$b;

    .line 301
    .line 302
    const/4 v8, 0x0

    .line 303
    invoke-direct {v7, v3, v6, v8}, LNc/a$b;-><init>(LNc/a$a;Ljava/lang/String;Z)V

    .line 304
    .line 305
    .line 306
    const-wide/16 v17, 0x0

    .line 307
    .line 308
    move/from16 v16, v15

    .line 309
    .line 310
    move-object/from16 v21, v7

    .line 311
    .line 312
    invoke-direct/range {v14 .. v21}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 313
    .line 314
    .line 315
    new-instance v3, LNc/a;

    .line 316
    .line 317
    invoke-direct {v3, v14}, LNc/a;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 318
    .line 319
    .line 320
    iput-object v3, v1, Lcom/bumptech/glide/d;->g:LNc/a;

    .line 321
    .line 322
    goto :goto_9

    .line 323
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 324
    .line 325
    const-string v1, "Name must be non-null and non-empty, but given: source"

    .line 326
    .line 327
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    throw v0

    .line 331
    :cond_10
    :goto_9
    iget-object v3, v1, Lcom/bumptech/glide/d;->h:LNc/a;

    .line 332
    .line 333
    if-nez v3, :cond_12

    .line 334
    .line 335
    sget v3, LNc/a;->c:I

    .line 336
    .line 337
    new-instance v3, LNc/a$a;

    .line 338
    .line 339
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 340
    .line 341
    .line 342
    const-string v6, "disk-cache"

    .line 343
    .line 344
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 345
    .line 346
    .line 347
    move-result v7

    .line 348
    if-nez v7, :cond_11

    .line 349
    .line 350
    new-instance v14, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 351
    .line 352
    sget-object v19, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 353
    .line 354
    new-instance v20, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 355
    .line 356
    invoke-direct/range {v20 .. v20}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 357
    .line 358
    .line 359
    new-instance v7, LNc/a$b;

    .line 360
    .line 361
    const/4 v15, 0x1

    .line 362
    invoke-direct {v7, v3, v6, v15}, LNc/a$b;-><init>(LNc/a$a;Ljava/lang/String;Z)V

    .line 363
    .line 364
    .line 365
    const-wide/16 v17, 0x0

    .line 366
    .line 367
    move/from16 v16, v15

    .line 368
    .line 369
    move-object/from16 v21, v7

    .line 370
    .line 371
    invoke-direct/range {v14 .. v21}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 372
    .line 373
    .line 374
    new-instance v3, LNc/a;

    .line 375
    .line 376
    invoke-direct {v3, v14}, LNc/a;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 377
    .line 378
    .line 379
    iput-object v3, v1, Lcom/bumptech/glide/d;->h:LNc/a;

    .line 380
    .line 381
    goto :goto_a

    .line 382
    :cond_11
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 383
    .line 384
    const-string v1, "Name must be non-null and non-empty, but given: disk-cache"

    .line 385
    .line 386
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    throw v0

    .line 390
    :cond_12
    :goto_a
    iget-object v3, v1, Lcom/bumptech/glide/d;->o:LNc/a;

    .line 391
    .line 392
    if-nez v3, :cond_16

    .line 393
    .line 394
    sget v3, LNc/a;->c:I

    .line 395
    .line 396
    if-nez v3, :cond_13

    .line 397
    .line 398
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    invoke-virtual {v3}, Ljava/lang/Runtime;->availableProcessors()I

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 407
    .line 408
    .line 409
    move-result v3

    .line 410
    sput v3, LNc/a;->c:I

    .line 411
    .line 412
    :cond_13
    sget v3, LNc/a;->c:I

    .line 413
    .line 414
    if-lt v3, v5, :cond_14

    .line 415
    .line 416
    move v15, v4

    .line 417
    goto :goto_b

    .line 418
    :cond_14
    move v15, v0

    .line 419
    :goto_b
    new-instance v3, LNc/a$a;

    .line 420
    .line 421
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 422
    .line 423
    .line 424
    const-string v4, "animation"

    .line 425
    .line 426
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 427
    .line 428
    .line 429
    move-result v5

    .line 430
    if-nez v5, :cond_15

    .line 431
    .line 432
    new-instance v14, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 433
    .line 434
    sget-object v19, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 435
    .line 436
    new-instance v20, Ljava/util/concurrent/PriorityBlockingQueue;

    .line 437
    .line 438
    invoke-direct/range {v20 .. v20}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    .line 439
    .line 440
    .line 441
    new-instance v5, LNc/a$b;

    .line 442
    .line 443
    invoke-direct {v5, v3, v4, v0}, LNc/a$b;-><init>(LNc/a$a;Ljava/lang/String;Z)V

    .line 444
    .line 445
    .line 446
    const-wide/16 v17, 0x0

    .line 447
    .line 448
    move/from16 v16, v15

    .line 449
    .line 450
    move-object/from16 v21, v5

    .line 451
    .line 452
    invoke-direct/range {v14 .. v21}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 453
    .line 454
    .line 455
    new-instance v3, LNc/a;

    .line 456
    .line 457
    invoke-direct {v3, v14}, LNc/a;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 458
    .line 459
    .line 460
    iput-object v3, v1, Lcom/bumptech/glide/d;->o:LNc/a;

    .line 461
    .line 462
    goto :goto_c

    .line 463
    :cond_15
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 464
    .line 465
    const-string v1, "Name must be non-null and non-empty, but given: animation"

    .line 466
    .line 467
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    throw v0

    .line 471
    :cond_16
    :goto_c
    iget-object v3, v1, Lcom/bumptech/glide/d;->j:LMc/e;

    .line 472
    .line 473
    if-nez v3, :cond_17

    .line 474
    .line 475
    new-instance v3, LMc/e$a;

    .line 476
    .line 477
    invoke-direct {v3, v2}, LMc/e$a;-><init>(Landroid/content/Context;)V

    .line 478
    .line 479
    .line 480
    new-instance v4, LMc/e;

    .line 481
    .line 482
    invoke-direct {v4, v3}, LMc/e;-><init>(LMc/e$a;)V

    .line 483
    .line 484
    .line 485
    iput-object v4, v1, Lcom/bumptech/glide/d;->j:LMc/e;

    .line 486
    .line 487
    :cond_17
    iget-object v3, v1, Lcom/bumptech/glide/d;->k:LXc/c;

    .line 488
    .line 489
    if-nez v3, :cond_18

    .line 490
    .line 491
    new-instance v3, LXc/c;

    .line 492
    .line 493
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 494
    .line 495
    .line 496
    iput-object v3, v1, Lcom/bumptech/glide/d;->k:LXc/c;

    .line 497
    .line 498
    :cond_18
    iget-object v3, v1, Lcom/bumptech/glide/d;->d:LLc/b;

    .line 499
    .line 500
    if-nez v3, :cond_1a

    .line 501
    .line 502
    iget-object v3, v1, Lcom/bumptech/glide/d;->j:LMc/e;

    .line 503
    .line 504
    iget v3, v3, LMc/e;->a:I

    .line 505
    .line 506
    if-lez v3, :cond_19

    .line 507
    .line 508
    new-instance v4, LLc/h;

    .line 509
    .line 510
    int-to-long v5, v3

    .line 511
    invoke-direct {v4, v5, v6}, LLc/h;-><init>(J)V

    .line 512
    .line 513
    .line 514
    iput-object v4, v1, Lcom/bumptech/glide/d;->d:LLc/b;

    .line 515
    .line 516
    goto :goto_d

    .line 517
    :cond_19
    new-instance v3, LLc/c;

    .line 518
    .line 519
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 520
    .line 521
    .line 522
    iput-object v3, v1, Lcom/bumptech/glide/d;->d:LLc/b;

    .line 523
    .line 524
    :cond_1a
    :goto_d
    iget-object v3, v1, Lcom/bumptech/glide/d;->e:LLc/g;

    .line 525
    .line 526
    if-nez v3, :cond_1b

    .line 527
    .line 528
    new-instance v3, LLc/g;

    .line 529
    .line 530
    iget-object v4, v1, Lcom/bumptech/glide/d;->j:LMc/e;

    .line 531
    .line 532
    iget v4, v4, LMc/e;->c:I

    .line 533
    .line 534
    invoke-direct {v3, v4}, LLc/g;-><init>(I)V

    .line 535
    .line 536
    .line 537
    iput-object v3, v1, Lcom/bumptech/glide/d;->e:LLc/g;

    .line 538
    .line 539
    :cond_1b
    iget-object v3, v1, Lcom/bumptech/glide/d;->f:LMc/d;

    .line 540
    .line 541
    if-nez v3, :cond_1c

    .line 542
    .line 543
    new-instance v3, LMc/d;

    .line 544
    .line 545
    iget-object v4, v1, Lcom/bumptech/glide/d;->j:LMc/e;

    .line 546
    .line 547
    iget v4, v4, LMc/e;->b:I

    .line 548
    .line 549
    int-to-long v4, v4

    .line 550
    invoke-direct {v3, v4, v5}, Led/i;-><init>(J)V

    .line 551
    .line 552
    .line 553
    iput-object v3, v1, Lcom/bumptech/glide/d;->f:LMc/d;

    .line 554
    .line 555
    :cond_1c
    iget-object v3, v1, Lcom/bumptech/glide/d;->i:LD5/j;

    .line 556
    .line 557
    if-nez v3, :cond_1d

    .line 558
    .line 559
    new-instance v3, LD5/j;

    .line 560
    .line 561
    new-instance v4, LEi/C;

    .line 562
    .line 563
    invoke-direct {v4, v2, v0}, LEi/C;-><init>(Ljava/lang/Object;I)V

    .line 564
    .line 565
    .line 566
    invoke-direct {v3, v4}, LD5/j;-><init>(Ljava/lang/Object;)V

    .line 567
    .line 568
    .line 569
    iput-object v3, v1, Lcom/bumptech/glide/d;->i:LD5/j;

    .line 570
    .line 571
    :cond_1d
    iget-object v0, v1, Lcom/bumptech/glide/d;->c:LKc/m;

    .line 572
    .line 573
    if-nez v0, :cond_1e

    .line 574
    .line 575
    new-instance v3, LKc/m;

    .line 576
    .line 577
    iget-object v4, v1, Lcom/bumptech/glide/d;->f:LMc/d;

    .line 578
    .line 579
    iget-object v5, v1, Lcom/bumptech/glide/d;->i:LD5/j;

    .line 580
    .line 581
    iget-object v6, v1, Lcom/bumptech/glide/d;->h:LNc/a;

    .line 582
    .line 583
    iget-object v7, v1, Lcom/bumptech/glide/d;->g:LNc/a;

    .line 584
    .line 585
    invoke-static {}, LNc/a;->a()LNc/a;

    .line 586
    .line 587
    .line 588
    move-result-object v8

    .line 589
    iget-object v9, v1, Lcom/bumptech/glide/d;->o:LNc/a;

    .line 590
    .line 591
    invoke-direct/range {v3 .. v9}, LKc/m;-><init>(LMc/d;LD5/j;LNc/a;LNc/a;LNc/a;LNc/a;)V

    .line 592
    .line 593
    .line 594
    iput-object v3, v1, Lcom/bumptech/glide/d;->c:LKc/m;

    .line 595
    .line 596
    :cond_1e
    iget-object v0, v1, Lcom/bumptech/glide/d;->p:Ljava/util/List;

    .line 597
    .line 598
    if-nez v0, :cond_1f

    .line 599
    .line 600
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 601
    .line 602
    iput-object v0, v1, Lcom/bumptech/glide/d;->p:Ljava/util/List;

    .line 603
    .line 604
    goto :goto_e

    .line 605
    :cond_1f
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    iput-object v0, v1, Lcom/bumptech/glide/d;->p:Ljava/util/List;

    .line 610
    .line 611
    :goto_e
    iget-object v0, v1, Lcom/bumptech/glide/d;->b:Lcom/bumptech/glide/f$a;

    .line 612
    .line 613
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 614
    .line 615
    .line 616
    new-instance v14, Lcom/bumptech/glide/f;

    .line 617
    .line 618
    invoke-direct {v14, v0}, Lcom/bumptech/glide/f;-><init>(Lcom/bumptech/glide/f$a;)V

    .line 619
    .line 620
    .line 621
    new-instance v6, LXc/i;

    .line 622
    .line 623
    iget-object v0, v1, Lcom/bumptech/glide/d;->n:LXc/i$b;

    .line 624
    .line 625
    invoke-direct {v6, v0}, LXc/i;-><init>(LXc/i$b;)V

    .line 626
    .line 627
    .line 628
    new-instance v0, Lcom/bumptech/glide/c;

    .line 629
    .line 630
    move-object v3, v2

    .line 631
    iget-object v2, v1, Lcom/bumptech/glide/d;->c:LKc/m;

    .line 632
    .line 633
    move-object v4, v3

    .line 634
    iget-object v3, v1, Lcom/bumptech/glide/d;->f:LMc/d;

    .line 635
    .line 636
    move-object v5, v4

    .line 637
    iget-object v4, v1, Lcom/bumptech/glide/d;->d:LLc/b;

    .line 638
    .line 639
    move-object v7, v5

    .line 640
    iget-object v5, v1, Lcom/bumptech/glide/d;->e:LLc/g;

    .line 641
    .line 642
    move-object v8, v7

    .line 643
    iget-object v7, v1, Lcom/bumptech/glide/d;->k:LXc/c;

    .line 644
    .line 645
    iget-object v9, v1, Lcom/bumptech/glide/d;->m:Lcom/bumptech/glide/d$a;

    .line 646
    .line 647
    iget-object v10, v1, Lcom/bumptech/glide/d;->a:LF/a;

    .line 648
    .line 649
    iget-object v11, v1, Lcom/bumptech/glide/d;->p:Ljava/util/List;

    .line 650
    .line 651
    iget v1, v1, Lcom/bumptech/glide/d;->l:I

    .line 652
    .line 653
    move-object/from16 v22, v8

    .line 654
    .line 655
    move v8, v1

    .line 656
    move-object/from16 v1, v22

    .line 657
    .line 658
    invoke-direct/range {v0 .. v14}, Lcom/bumptech/glide/c;-><init>(Landroid/content/Context;LKc/m;LMc/d;LLc/b;LLc/g;LXc/i;LXc/c;ILcom/bumptech/glide/d$a;LF/a;Ljava/util/List;Ljava/util/List;LYc/a;Lcom/bumptech/glide/f;)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v1, v0}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 662
    .line 663
    .line 664
    sput-object v0, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/c;

    .line 665
    .line 666
    return-void
.end method

.method public static d(Landroid/content/Context;)Lcom/bumptech/glide/l;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)LXc/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static e(Landroid/view/View;)Lcom/bumptech/glide/l;
    .locals 13

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)LXc/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Led/l;->a:[C

    .line 13
    .line 14
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    move v1, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v1, v3

    .line 29
    :goto_0
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "Unable to obtain a request manager for a view without a Context"

    .line 49
    .line 50
    invoke-static {v1, v2}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, LXc/i;->a(Landroid/content/Context;)Landroid/app/Activity;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-nez v1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {v0, p0}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :cond_2
    instance-of v2, v1, Landroidx/fragment/app/t;

    .line 77
    .line 78
    if-eqz v2, :cond_9

    .line 79
    .line 80
    check-cast v1, Landroidx/fragment/app/t;

    .line 81
    .line 82
    iget-object v2, v0, LXc/i;->c:LF/a;

    .line 83
    .line 84
    invoke-virtual {v2}, LF/b0;->clear()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iget-object v5, v5, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 92
    .line 93
    invoke-virtual {v5}, Landroidx/fragment/app/Q;->f()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    check-cast v5, Ljava/util/List;

    .line 98
    .line 99
    invoke-static {v5, v2}, LXc/i;->b(Ljava/util/List;LF/a;)V

    .line 100
    .line 101
    .line 102
    const v5, 0x1020002

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    const/4 v6, 0x0

    .line 110
    :goto_1
    invoke-virtual {p0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-nez v7, :cond_4

    .line 115
    .line 116
    invoke-virtual {v2, p0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    check-cast v6, Landroidx/fragment/app/o;

    .line 121
    .line 122
    if-eqz v6, :cond_3

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    instance-of v7, v7, Landroid/view/View;

    .line 130
    .line 131
    if-eqz v7, :cond_4

    .line 132
    .line 133
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, Landroid/view/View;

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    :goto_2
    invoke-virtual {v2}, LF/b0;->clear()V

    .line 141
    .line 142
    .line 143
    if-eqz v6, :cond_8

    .line 144
    .line 145
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const-string v1, "You cannot start a load on a fragment before it is attached or after it is destroyed"

    .line 150
    .line 151
    invoke-static {p0, v1}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    if-ne p0, v1, :cond_5

    .line 163
    .line 164
    move v3, v4

    .line 165
    :cond_5
    if-nez v3, :cond_6

    .line 166
    .line 167
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-virtual {v0, p0}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    return-object p0

    .line 180
    :cond_6
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    if-eqz p0, :cond_7

    .line 185
    .line 186
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 187
    .line 188
    .line 189
    iget-object p0, v0, LXc/i;->d:Lcom/apple/android/music/library3/W;

    .line 190
    .line 191
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    :cond_7
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 195
    .line 196
    .line 197
    move-result-object v11

    .line 198
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-static {p0}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    invoke-virtual {v6}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 211
    .line 212
    .line 213
    move-result-object v10

    .line 214
    invoke-virtual {v6}, Landroidx/fragment/app/o;->isVisible()Z

    .line 215
    .line 216
    .line 217
    move-result v12

    .line 218
    iget-object v7, v0, LXc/i;->e:LXc/g;

    .line 219
    .line 220
    invoke-virtual/range {v7 .. v12}, LXc/g;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Landroidx/lifecycle/u;Landroidx/fragment/app/G;Z)Lcom/bumptech/glide/l;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    return-object p0

    .line 225
    :cond_8
    invoke-virtual {v0, v1}, LXc/i;->d(Landroidx/fragment/app/t;)Lcom/bumptech/glide/l;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    return-object p0

    .line 230
    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    invoke-virtual {v0, p0}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    return-object p0
.end method


# virtual methods
.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onLowMemory()V
    .locals 3

    .line 1
    invoke-static {}, Led/l;->a()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iget-object v2, p0, Lcom/bumptech/glide/c;->b:LMc/d;

    .line 7
    .line 8
    invoke-virtual {v2, v0, v1}, Led/i;->e(J)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/bumptech/glide/c;->a:LLc/b;

    .line 12
    .line 13
    invoke-interface {v0}, LLc/b;->d()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/bumptech/glide/c;->d:LLc/g;

    .line 17
    .line 18
    invoke-virtual {p0}, LLc/g;->a()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 8

    .line 1
    invoke-static {}, Led/l;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/c;->g:Ljava/util/ArrayList;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/c;->g:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/bumptech/glide/l;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    goto :goto_4

    .line 31
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    iget-object v1, p0, Lcom/bumptech/glide/c;->b:LMc/d;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    const/16 v0, 0xf

    .line 38
    .line 39
    const/16 v2, 0x14

    .line 40
    .line 41
    const/16 v3, 0x28

    .line 42
    .line 43
    if-lt p1, v3, :cond_1

    .line 44
    .line 45
    const-wide/16 v4, 0x0

    .line 46
    .line 47
    invoke-virtual {v1, v4, v5}, Led/i;->e(J)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    if-ge p1, v2, :cond_2

    .line 52
    .line 53
    if-ne p1, v0, :cond_3

    .line 54
    .line 55
    :cond_2
    monitor-enter v1

    .line 56
    :try_start_1
    iget-wide v4, v1, Led/i;->b:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 57
    .line 58
    monitor-exit v1

    .line 59
    const-wide/16 v6, 0x2

    .line 60
    .line 61
    div-long/2addr v4, v6

    .line 62
    invoke-virtual {v1, v4, v5}, Led/i;->e(J)V

    .line 63
    .line 64
    .line 65
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/bumptech/glide/c;->a:LLc/b;

    .line 66
    .line 67
    invoke-interface {v1, p1}, LLc/b;->a(I)V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Lcom/bumptech/glide/c;->d:LLc/g;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    if-lt p1, v3, :cond_4

    .line 74
    .line 75
    :try_start_2
    invoke-virtual {p0}, LLc/g;->a()V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :catchall_1
    move-exception p1

    .line 80
    goto :goto_3

    .line 81
    :cond_4
    if-ge p1, v2, :cond_5

    .line 82
    .line 83
    if-ne p1, v0, :cond_6

    .line 84
    .line 85
    :cond_5
    iget p1, p0, LLc/g;->e:I

    .line 86
    .line 87
    div-int/lit8 p1, p1, 0x2

    .line 88
    .line 89
    invoke-virtual {p0, p1}, LLc/g;->c(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 90
    .line 91
    .line 92
    :cond_6
    :goto_2
    monitor-exit p0

    .line 93
    return-void

    .line 94
    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 95
    throw p1

    .line 96
    :catchall_2
    move-exception p0

    .line 97
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 98
    throw p0

    .line 99
    :goto_4
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 100
    throw p0
.end method
