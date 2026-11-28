.class public abstract Lׅ/w9;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:I

.field public static B:Ljava/lang/reflect/Method;

.field public static А:Landroid/os/IBinder;

.field public static В:Ljava/lang/Class;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x5

    .line 10
    :goto_0
    sput v0, Lׅ/w9;->A:I

    .line 11
    .line 12
    return-void
.end method

.method public static B(IZ)I
    .locals 7

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "AudioFlinger"

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    :try_start_0
    invoke-static {}, Lׅ/w9;->А()Landroid/os/IBinder;

    .line 15
    .line 16
    .line 17
    move-result-object v5
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-nez v5, :cond_1

    .line 19
    .line 20
    :cond_0
    :goto_0
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 24
    .line 25
    .line 26
    return v4

    .line 27
    :cond_1
    :try_start_1
    invoke-interface {v5}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-virtual {v2, v6}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 35
    .line 36
    .line 37
    const/4 v6, 0x3

    .line 38
    invoke-interface {v5, v6, v2, v3, v4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_2

    .line 43
    .line 44
    const-string v5, "getSampleRateForOutput"

    .line 45
    .line 46
    invoke-static {v3, v5}, Lׅ/tg;->В(Landroid/os/Parcel;Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    invoke-virtual {v3}, Landroid/os/Parcel;->readInt()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-exception v5

    .line 60
    goto :goto_3

    .line 61
    :cond_2
    const-string v5, "getSampleRateForOutput audioFinger call failed"

    .line 62
    .line 63
    invoke-static {v1, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :goto_1
    :try_start_2
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    .line 69
    .line 70
    :goto_2
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 74
    .line 75
    .line 76
    goto :goto_4

    .line 77
    :catchall_1
    move-exception p0

    .line 78
    goto :goto_5

    .line 79
    :goto_3
    if-eqz p1, :cond_3

    .line 80
    .line 81
    :try_start_3
    const-class p1, Lׅ/w9;

    .line 82
    .line 83
    monitor-enter p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 84
    const/4 v0, 0x0

    .line 85
    :try_start_4
    sput-object v0, Lׅ/w9;->А:Landroid/os/IBinder;

    .line 86
    .line 87
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 88
    :try_start_5
    invoke-static {p0, v4}, Lׅ/w9;->B(IZ)I

    .line 89
    .line 90
    .line 91
    move-result p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 92
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 96
    .line 97
    .line 98
    return p0

    .line 99
    :catchall_2
    move-exception p0

    .line 100
    :try_start_6
    monitor-exit p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 101
    :try_start_7
    throw p0

    .line 102
    :cond_3
    invoke-static {v1, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :goto_4
    return v4

    .line 107
    :goto_5
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 111
    .line 112
    .line 113
    throw p0
.end method

.method public static А()Landroid/os/IBinder;
    .locals 8

    .line 1
    const-class v0, Lׅ/w9;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/w9;->А:Landroid/os/IBinder;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v1}, Landroid/os/IBinder;->isBinderAlive()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const-string v1, "AudioFlinger"

    .line 16
    .line 17
    const-string v3, "obtainService dropping dead binder"

    .line 18
    .line 19
    invoke-static {v1, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    sput-object v2, Lׅ/w9;->А:Landroid/os/IBinder;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    sget-object v1, Lׅ/w9;->А:Landroid/os/IBinder;

    .line 28
    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    sget-object v1, Lׅ/w9;->В:Ljava/lang/Class;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    const-string v1, "android.os.ServiceManager"

    .line 38
    .line 39
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sput-object v1, Lׅ/w9;->В:Ljava/lang/Class;

    .line 44
    .line 45
    const-string v5, "getService"

    .line 46
    .line 47
    new-array v6, v4, [Ljava/lang/Class;

    .line 48
    .line 49
    const-class v7, Ljava/lang/String;

    .line 50
    .line 51
    aput-object v7, v6, v3

    .line 52
    .line 53
    invoke-virtual {v1, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sput-object v1, Lׅ/w9;->B:Ljava/lang/reflect/Method;

    .line 58
    .line 59
    :cond_1
    sget-object v1, Lׅ/w9;->B:Ljava/lang/reflect/Method;

    .line 60
    .line 61
    new-array v4, v4, [Ljava/lang/Object;

    .line 62
    .line 63
    const-string v5, "media.audio_flinger"

    .line 64
    .line 65
    aput-object v5, v4, v3

    .line 66
    .line 67
    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Landroid/os/IBinder;

    .line 72
    .line 73
    sput-object v1, Lׅ/w9;->А:Landroid/os/IBinder;

    .line 74
    .line 75
    :cond_2
    sget-object v1, Lׅ/w9;->А:Landroid/os/IBinder;

    .line 76
    .line 77
    monitor-exit v0

    .line 78
    return-object v1

    .line 79
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    throw v1
.end method

.method public static В(IZ)I
    .locals 8

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "AudioFlinger"

    .line 4
    .line 5
    const-string v2, "getFormatForOutput FAIL type="

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/4 v5, 0x0

    .line 16
    :try_start_0
    invoke-static {}, Lׅ/w9;->А()Landroid/os/IBinder;

    .line 17
    .line 18
    .line 19
    move-result-object v6
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-nez v6, :cond_1

    .line 21
    .line 22
    :cond_0
    :goto_0
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 26
    .line 27
    .line 28
    return v5

    .line 29
    :cond_1
    :try_start_1
    invoke-interface {v6}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-virtual {v3, v7}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 37
    .line 38
    .line 39
    sget v7, Lׅ/w9;->A:I

    .line 40
    .line 41
    invoke-interface {v6, v7, v3, v4, v5}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_7

    .line 46
    .line 47
    const-string v6, "getFormatForOutput"

    .line 48
    .line 49
    invoke-static {v4, v6}, Lׅ/tg;->В(Landroid/os/Parcel;Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_0

    .line 54
    .line 55
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 56
    .line 57
    const/16 v7, 0x21

    .line 58
    .line 59
    if-lt v6, v7, :cond_6

    .line 60
    .line 61
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    const/4 v7, 0x1

    .line 72
    if-eq v6, v7, :cond_2

    .line 73
    .line 74
    if-eqz v6, :cond_2

    .line 75
    .line 76
    new-instance v7, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catchall_0
    move-exception p0

    .line 93
    goto :goto_1

    .line 94
    :catch_0
    move-exception v2

    .line 95
    goto :goto_3

    .line 96
    :cond_2
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 97
    .line 98
    .line 99
    move-result p0
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    const/4 p1, 0x2

    .line 101
    const/4 v0, 0x3

    .line 102
    if-eq p0, p1, :cond_4

    .line 103
    .line 104
    const/4 p1, 0x4

    .line 105
    if-eq p0, v0, :cond_5

    .line 106
    .line 107
    const/4 v0, 0x5

    .line 108
    if-eq p0, p1, :cond_4

    .line 109
    .line 110
    if-eq p0, v0, :cond_3

    .line 111
    .line 112
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 116
    .line 117
    .line 118
    return v7

    .line 119
    :cond_3
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 123
    .line 124
    .line 125
    const/4 p0, 0x6

    .line 126
    return p0

    .line 127
    :cond_4
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 131
    .line 132
    .line 133
    return v0

    .line 134
    :cond_5
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 138
    .line 139
    .line 140
    return p1

    .line 141
    :cond_6
    :try_start_2
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    goto :goto_0

    .line 146
    :cond_7
    const-string v2, "getFormatForOutput audioFinger call failed"

    .line 147
    .line 148
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 149
    .line 150
    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :goto_1
    :try_start_3
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 154
    .line 155
    .line 156
    :goto_2
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :catchall_1
    move-exception p0

    .line 164
    goto :goto_5

    .line 165
    :goto_3
    if-eqz p1, :cond_8

    .line 166
    .line 167
    :try_start_4
    const-class p1, Lׅ/w9;

    .line 168
    .line 169
    monitor-enter p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 170
    const/4 v0, 0x0

    .line 171
    :try_start_5
    sput-object v0, Lׅ/w9;->А:Landroid/os/IBinder;

    .line 172
    .line 173
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 174
    :try_start_6
    invoke-static {p0, v5}, Lׅ/w9;->В(IZ)I

    .line 175
    .line 176
    .line 177
    move-result p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 178
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 182
    .line 183
    .line 184
    return p0

    .line 185
    :catchall_2
    move-exception p0

    .line 186
    :try_start_7
    monitor-exit p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 187
    :try_start_8
    throw p0

    .line 188
    :cond_8
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :goto_4
    return v5

    .line 193
    :goto_5
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 197
    .line 198
    .line 199
    throw p0
.end method
