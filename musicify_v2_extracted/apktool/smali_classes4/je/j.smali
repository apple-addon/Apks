.class public final Lje/j;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static c:Lje/j;


# instance fields
.field public final a:Landroid/content/Context;

.field public volatile b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lje/j;->a:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method

.method public static a(Landroid/content/Context;)Lje/j;
    .locals 3

    .line 1
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const-class v0, Lje/j;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    sget-object v1, Lje/j;->c:Lje/j;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    sget-object v1, Lje/z;->a:Lje/s;

    .line 12
    .line 13
    const-class v1, Lje/z;

    .line 14
    .line 15
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    :try_start_1
    sget-object v2, Lje/z;->e:Landroid/content/Context;

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sput-object v2, Lje/z;->e:Landroid/content/Context;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    :try_start_2
    monitor-exit v1

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    monitor-exit v1

    .line 31
    :goto_0
    new-instance v1, Lje/j;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lje/j;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    sput-object v1, Lje/j;->c:Lje/j;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :catchall_1
    move-exception p0

    .line 40
    goto :goto_3

    .line 41
    :goto_1
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 42
    :try_start_4
    throw p0

    .line 43
    :cond_1
    :goto_2
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 44
    sget-object p0, Lje/j;->c:Lje/j;

    .line 45
    .line 46
    return-object p0

    .line 47
    :goto_3
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 48
    throw p0
.end method

.method public static final c(Landroid/content/pm/PackageInfo;Z)Z
    .locals 12
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_a

    .line 6
    .line 7
    :cond_0
    if-eqz p1, :cond_4

    .line 8
    .line 9
    iget-object v2, p0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 10
    .line 11
    const-string v3, "com.android.vending"

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 20
    .line 21
    const-string v3, "com.google.android.gms"

    .line 22
    .line 23
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_4

    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 30
    .line 31
    if-nez p1, :cond_3

    .line 32
    .line 33
    :cond_2
    move p1, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_3
    iget p1, p1, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 36
    .line 37
    and-int/lit16 p1, p1, 0x81

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    move p1, v0

    .line 42
    :cond_4
    :goto_0
    if-eqz p1, :cond_5

    .line 43
    .line 44
    :try_start_0
    sget-object v2, Lje/y;->c:LIe/h;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_5
    sget-object v2, Lje/y;->b:LIe/h;

    .line 48
    .line 49
    :goto_1
    iget-object v3, p0, Landroid/content/pm/PackageInfo;->signingInfo:Landroid/content/pm/SigningInfo;

    .line 50
    .line 51
    if-eqz v3, :cond_e

    .line 52
    .line 53
    invoke-virtual {v3}, Landroid/content/pm/SigningInfo;->hasMultipleSigners()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_e

    .line 58
    .line 59
    invoke-virtual {v3}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-nez v4, :cond_6

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_6
    sget-object v4, LIe/f;->b:LIe/c;

    .line 67
    .line 68
    const/4 v4, 0x4

    .line 69
    new-array v4, v4, [Ljava/lang/Object;

    .line 70
    .line 71
    invoke-virtual {v3}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    array-length v5, v3

    .line 76
    move v6, v1

    .line 77
    move v7, v6

    .line 78
    :goto_2
    if-ge v6, v5, :cond_c

    .line 79
    .line 80
    aget-object v8, v3, v6

    .line 81
    .line 82
    invoke-virtual {v8}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    array-length v9, v4

    .line 90
    add-int/lit8 v10, v7, 0x1

    .line 91
    .line 92
    if-ltz v10, :cond_b

    .line 93
    .line 94
    if-gt v10, v9, :cond_7

    .line 95
    .line 96
    move v11, v9

    .line 97
    goto :goto_3

    .line 98
    :cond_7
    shr-int/lit8 v11, v9, 0x1

    .line 99
    .line 100
    add-int/2addr v11, v9

    .line 101
    add-int/2addr v11, v0

    .line 102
    if-ge v11, v10, :cond_8

    .line 103
    .line 104
    invoke-static {v7}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    add-int/2addr v11, v11

    .line 109
    :cond_8
    if-gez v11, :cond_9

    .line 110
    .line 111
    const v11, 0x7fffffff

    .line 112
    .line 113
    .line 114
    :cond_9
    :goto_3
    if-gt v11, v9, :cond_a

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_a
    invoke-static {v4, v11}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    :goto_4
    aput-object v8, v4, v7

    .line 122
    .line 123
    add-int/2addr v6, v0

    .line 124
    move v7, v10

    .line 125
    goto :goto_2

    .line 126
    :cond_b
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 127
    .line 128
    const-string v3, "cannot store more than Integer.MAX_VALUE elements"

    .line 129
    .line 130
    invoke-direct {v2, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v2

    .line 134
    :cond_c
    if-nez v7, :cond_d

    .line 135
    .line 136
    sget-object v3, LIe/h;->e:LIe/h;

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_d
    new-instance v3, LIe/h;

    .line 140
    .line 141
    invoke-direct {v3, v7, v4}, LIe/h;-><init>(I[Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_e
    :goto_5
    sget-object v3, LIe/f;->b:LIe/c;

    .line 146
    .line 147
    sget-object v3, LIe/h;->e:LIe/h;

    .line 148
    .line 149
    :goto_6
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    if-nez v4, :cond_11

    .line 154
    .line 155
    invoke-virtual {v3}, LIe/f;->n()LIe/f;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    move v5, v1

    .line 164
    :goto_7
    if-ge v5, v4, :cond_13

    .line 165
    .line 166
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    check-cast v6, [B

    .line 171
    .line 172
    invoke-virtual {v2, v1}, LIe/f;->r(I)LIe/c;

    .line 173
    .line 174
    .line 175
    move-result-object v7

    .line 176
    :cond_f
    invoke-virtual {v7}, LIe/c;->hasNext()Z

    .line 177
    .line 178
    .line 179
    move-result v8

    .line 180
    add-int/lit8 v9, v5, 0x1

    .line 181
    .line 182
    if-eqz v8, :cond_10

    .line 183
    .line 184
    invoke-virtual {v7}, LIe/c;->next()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    check-cast v8, [B

    .line 189
    .line 190
    invoke-static {v6, v8}, Ljava/util/Arrays;->equals([B[B)Z

    .line 191
    .line 192
    .line 193
    move-result v8

    .line 194
    if-eqz v8, :cond_f

    .line 195
    .line 196
    goto :goto_9

    .line 197
    :cond_10
    move v5, v9

    .line 198
    goto :goto_7

    .line 199
    :cond_11
    const-string v2, "Unable to obtain package certificate history."

    .line 200
    .line 201
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 202
    .line 203
    invoke-direct {v3, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 207
    :catch_0
    if-eqz p1, :cond_12

    .line 208
    .line 209
    sget-object p1, Lje/y;->a:[Lje/u;

    .line 210
    .line 211
    invoke-static {p0, p1}, Lje/j;->d(Landroid/content/pm/PackageInfo;[Lje/u;)Lje/u;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    goto :goto_8

    .line 216
    :cond_12
    sget-object p1, Lje/y;->a:[Lje/u;

    .line 217
    .line 218
    aget-object p1, p1, v1

    .line 219
    .line 220
    filled-new-array {p1}, [Lje/u;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-static {p0, p1}, Lje/j;->d(Landroid/content/pm/PackageInfo;[Lje/u;)Lje/u;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    :goto_8
    if-eqz p0, :cond_13

    .line 229
    .line 230
    :goto_9
    return v0

    .line 231
    :cond_13
    :goto_a
    return v1
.end method

.method public static varargs d(Landroid/content/pm/PackageInfo;[Lje/u;)Lje/u;
    .locals 3

    .line 1
    iget-object v0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    array-length v0, v0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_1
    new-instance v0, Lje/v;

    .line 13
    .line 14
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    aget-object p0, p0, v2

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-direct {v0, p0}, Lje/v;-><init>([B)V

    .line 24
    .line 25
    .line 26
    :goto_0
    array-length p0, p1

    .line 27
    if-ge v2, p0, :cond_3

    .line 28
    .line 29
    aget-object p0, p1, v2

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lje/u;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    aget-object p0, p1, v2

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    :goto_1
    return-object v1
.end method


# virtual methods
.method public final b(I)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v0, v1, Lje/j;->a:Landroid/content/Context;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    move/from16 v3, p1

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Landroid/content/pm/PackageManager;->getPackagesForUid(I)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_e

    .line 17
    .line 18
    array-length v4, v3

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    goto/16 :goto_7

    .line 22
    .line 23
    :cond_0
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move v7, v5

    .line 26
    move-object v0, v6

    .line 27
    :goto_0
    if-ge v7, v4, :cond_d

    .line 28
    .line 29
    aget-object v9, v3, v7

    .line 30
    .line 31
    const-string v0, "null pkg"

    .line 32
    .line 33
    if-nez v9, :cond_1

    .line 34
    .line 35
    invoke-static {v0}, Lje/H;->b(Ljava/lang/String;)Lje/H;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto/16 :goto_6

    .line 40
    .line 41
    :cond_1
    iget-object v8, v1, Lje/j;->b:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    if-nez v8, :cond_a

    .line 48
    .line 49
    sget-object v8, Lje/z;->a:Lje/s;

    .line 50
    .line 51
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    :try_start_0
    invoke-static {}, Lje/z;->a()V

    .line 56
    .line 57
    .line 58
    sget-object v10, Lje/z;->c:Lne/L;

    .line 59
    .line 60
    invoke-interface {v10}, Lne/L;->h()Z

    .line 61
    .line 62
    .line 63
    move-result v10
    :try_end_0
    .catch Lcom/google/android/gms/dynamite/DynamiteModule$a; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 64
    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 65
    .line 66
    .line 67
    if-eqz v10, :cond_5

    .line 68
    .line 69
    iget-object v0, v1, Lje/j;->a:Landroid/content/Context;

    .line 70
    .line 71
    invoke-static {v0}, Lje/i;->a(Landroid/content/Context;)Z

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    .line 76
    .line 77
    .line 78
    move-result-object v16

    .line 79
    :try_start_1
    const-string v8, "module init: "

    .line 80
    .line 81
    sget-object v0, Lje/z;->e:Landroid/content/Context;

    .line 82
    .line 83
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    .line 85
    .line 86
    :try_start_2
    invoke-static {}, Lje/z;->a()V
    :try_end_2
    .catch Lcom/google/android/gms/dynamite/DynamiteModule$a; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    .line 88
    .line 89
    :try_start_3
    sget-object v0, Lje/z;->e:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    sget-object v0, Lje/z;->e:Landroid/content/Context;

    .line 95
    .line 96
    new-instance v8, Lje/A;

    .line 97
    .line 98
    new-instance v12, Lve/b;

    .line 99
    .line 100
    invoke-direct {v12, v0}, Lve/b;-><init>(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    const/4 v14, 0x1

    .line 104
    const/4 v15, 0x0

    .line 105
    const/4 v11, 0x0

    .line 106
    const/4 v13, 0x0

    .line 107
    invoke-direct/range {v8 .. v15}, Lje/A;-><init>(Ljava/lang/String;ZZLandroid/os/IBinder;ZZZ)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 108
    .line 109
    .line 110
    :try_start_4
    sget-object v0, Lje/z;->c:Lne/L;

    .line 111
    .line 112
    invoke-interface {v0, v8}, Lne/L;->F0(Lje/A;)Lje/C;

    .line 113
    .line 114
    .line 115
    move-result-object v0
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 116
    :try_start_5
    iget-boolean v8, v0, Lje/C;->a:Z

    .line 117
    .line 118
    if-eqz v8, :cond_2

    .line 119
    .line 120
    iget v0, v0, Lje/C;->d:I

    .line 121
    .line 122
    invoke-static {v0}, LD1/c;->z(I)I

    .line 123
    .line 124
    .line 125
    new-instance v0, Lje/H;

    .line 126
    .line 127
    invoke-direct {v0, v2, v6, v6}, Lje/H;-><init>(ZLjava/lang/String;Ljava/lang/Exception;)V

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_2
    iget-object v8, v0, Lje/C;->b:Ljava/lang/String;

    .line 132
    .line 133
    iget v10, v0, Lje/C;->c:I

    .line 134
    .line 135
    invoke-static {v10}, LRe/e;->f(I)I

    .line 136
    .line 137
    .line 138
    move-result v10

    .line 139
    const/4 v11, 0x4

    .line 140
    if-ne v10, v11, :cond_3

    .line 141
    .line 142
    new-instance v10, Landroid/content/pm/PackageManager$NameNotFoundException;

    .line 143
    .line 144
    invoke-direct {v10}, Landroid/content/pm/PackageManager$NameNotFoundException;-><init>()V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :catchall_0
    move-exception v0

    .line 149
    goto :goto_3

    .line 150
    :cond_3
    move-object v10, v6

    .line 151
    :goto_1
    const-string v11, "error checking package certificate"

    .line 152
    .line 153
    if-nez v8, :cond_4

    .line 154
    .line 155
    move-object v8, v11

    .line 156
    :cond_4
    iget v11, v0, Lje/C;->d:I

    .line 157
    .line 158
    invoke-static {v11}, LD1/c;->z(I)I

    .line 159
    .line 160
    .line 161
    iget v0, v0, Lje/C;->c:I

    .line 162
    .line 163
    invoke-static {v0}, LRe/e;->f(I)I

    .line 164
    .line 165
    .line 166
    new-instance v0, Lje/H;

    .line 167
    .line 168
    invoke-direct {v0, v5, v8, v10}, Lje/H;-><init>(ZLjava/lang/String;Ljava/lang/Exception;)V

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :catch_0
    move-exception v0

    .line 173
    const-string v8, "module call"

    .line 174
    .line 175
    invoke-static {v8, v0}, Lje/H;->c(Ljava/lang/String;Ljava/lang/Exception;)Lje/H;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    goto :goto_2

    .line 180
    :catch_1
    move-exception v0

    .line 181
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    invoke-virtual {v8, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    invoke-static {v8, v0}, Lje/H;->c(Ljava/lang/String;Ljava/lang/Exception;)Lje/H;

    .line 194
    .line 195
    .line 196
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 197
    :goto_2
    invoke-static/range {v16 .. v16}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 198
    .line 199
    .line 200
    goto/16 :goto_5

    .line 201
    .line 202
    :goto_3
    invoke-static/range {v16 .. v16}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 203
    .line 204
    .line 205
    throw v0

    .line 206
    :catchall_1
    move-exception v0

    .line 207
    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 208
    .line 209
    .line 210
    throw v0

    .line 211
    :catch_2
    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 212
    .line 213
    .line 214
    :cond_5
    :try_start_6
    iget-object v8, v1, Lje/j;->a:Landroid/content/Context;

    .line 215
    .line 216
    invoke-virtual {v8}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 217
    .line 218
    .line 219
    move-result-object v8

    .line 220
    const v10, 0x8000040

    .line 221
    .line 222
    .line 223
    invoke-virtual {v8, v9, v10}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 224
    .line 225
    .line 226
    move-result-object v8
    :try_end_6
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_6 .. :try_end_6} :catch_3

    .line 227
    iget-object v10, v1, Lje/j;->a:Landroid/content/Context;

    .line 228
    .line 229
    invoke-static {v10}, Lje/i;->a(Landroid/content/Context;)Z

    .line 230
    .line 231
    .line 232
    move-result v10

    .line 233
    if-nez v8, :cond_6

    .line 234
    .line 235
    invoke-static {v0}, Lje/H;->b(Ljava/lang/String;)Lje/H;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    goto :goto_5

    .line 240
    :cond_6
    iget-object v0, v8, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 241
    .line 242
    if-eqz v0, :cond_9

    .line 243
    .line 244
    array-length v0, v0

    .line 245
    if-eq v0, v2, :cond_7

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_7
    new-instance v0, Lje/v;

    .line 249
    .line 250
    iget-object v11, v8, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 251
    .line 252
    aget-object v11, v11, v5

    .line 253
    .line 254
    invoke-virtual {v11}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    invoke-direct {v0, v11}, Lje/v;-><init>([B)V

    .line 259
    .line 260
    .line 261
    iget-object v11, v8, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 262
    .line 263
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    .line 264
    .line 265
    .line 266
    move-result-object v12

    .line 267
    :try_start_7
    invoke-static {v11, v0, v10, v5}, Lje/z;->b(Ljava/lang/String;Lje/v;ZZ)Lje/H;

    .line 268
    .line 269
    .line 270
    move-result-object v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 271
    invoke-static {v12}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 272
    .line 273
    .line 274
    iget-boolean v12, v10, Lje/H;->a:Z

    .line 275
    .line 276
    if-eqz v12, :cond_8

    .line 277
    .line 278
    iget-object v8, v8, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 279
    .line 280
    if-eqz v8, :cond_8

    .line 281
    .line 282
    iget v8, v8, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 283
    .line 284
    and-int/lit8 v8, v8, 0x2

    .line 285
    .line 286
    if-eqz v8, :cond_8

    .line 287
    .line 288
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    :try_start_8
    invoke-static {v11, v0, v5, v2}, Lje/z;->b(Ljava/lang/String;Lje/v;ZZ)Lje/H;

    .line 293
    .line 294
    .line 295
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 296
    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 297
    .line 298
    .line 299
    iget-boolean v0, v0, Lje/H;->a:Z

    .line 300
    .line 301
    if-eqz v0, :cond_8

    .line 302
    .line 303
    const-string v0, "debuggable release cert app rejected"

    .line 304
    .line 305
    invoke-static {v0}, Lje/H;->b(Ljava/lang/String;)Lje/H;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    goto :goto_5

    .line 310
    :catchall_2
    move-exception v0

    .line 311
    invoke-static {v8}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 312
    .line 313
    .line 314
    throw v0

    .line 315
    :cond_8
    move-object v0, v10

    .line 316
    goto :goto_5

    .line 317
    :catchall_3
    move-exception v0

    .line 318
    invoke-static {v12}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 319
    .line 320
    .line 321
    throw v0

    .line 322
    :cond_9
    :goto_4
    const-string v0, "single cert required"

    .line 323
    .line 324
    invoke-static {v0}, Lje/H;->b(Ljava/lang/String;)Lje/H;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    :goto_5
    iget-boolean v8, v0, Lje/H;->a:Z

    .line 329
    .line 330
    if-eqz v8, :cond_b

    .line 331
    .line 332
    iput-object v9, v1, Lje/j;->b:Ljava/lang/String;

    .line 333
    .line 334
    goto :goto_6

    .line 335
    :catch_3
    move-exception v0

    .line 336
    const-string v8, "no pkg "

    .line 337
    .line 338
    invoke-virtual {v8, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    invoke-static {v8, v0}, Lje/H;->c(Ljava/lang/String;Ljava/lang/Exception;)Lje/H;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    goto :goto_6

    .line 347
    :cond_a
    sget-object v0, Lje/H;->c:Lje/H;

    .line 348
    .line 349
    :cond_b
    :goto_6
    iget-boolean v8, v0, Lje/H;->a:Z

    .line 350
    .line 351
    if-eqz v8, :cond_c

    .line 352
    .line 353
    goto :goto_8

    .line 354
    :cond_c
    add-int/2addr v7, v2

    .line 355
    goto/16 :goto_0

    .line 356
    .line 357
    :cond_d
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    goto :goto_8

    .line 361
    :cond_e
    :goto_7
    const-string v0, "no pkgs"

    .line 362
    .line 363
    invoke-static {v0}, Lje/H;->b(Ljava/lang/String;)Lje/H;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    :goto_8
    iget-boolean v1, v0, Lje/H;->a:Z

    .line 368
    .line 369
    if-nez v1, :cond_10

    .line 370
    .line 371
    const-string v1, "GoogleCertificatesRslt"

    .line 372
    .line 373
    const/4 v2, 0x3

    .line 374
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    if-eqz v1, :cond_10

    .line 379
    .line 380
    iget-object v1, v0, Lje/H;->b:Ljava/lang/Exception;

    .line 381
    .line 382
    if-eqz v1, :cond_f

    .line 383
    .line 384
    invoke-virtual {v0}, Lje/H;->a()V

    .line 385
    .line 386
    .line 387
    goto :goto_9

    .line 388
    :cond_f
    invoke-virtual {v0}, Lje/H;->a()V

    .line 389
    .line 390
    .line 391
    :cond_10
    :goto_9
    iget-boolean v0, v0, Lje/H;->a:Z

    .line 392
    .line 393
    return v0
.end method
