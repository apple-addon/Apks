.class public final Lׅ/fh;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;
.implements Lׅ/dh;


# static fields
.field public static X:I

.field public static x:Landroid/content/ComponentName;


# instance fields
.field public final A:Landroid/content/Context;

.field public B:Landroid/os/IBinder;

.field public А:Z

.field public final В:Landroid/content/ServiceConnection;

.field public Х:Z

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lׅ/fh;->A:Landroid/content/Context;

    .line 16
    .line 17
    iput-object p2, p0, Lׅ/fh;->В:Landroid/content/ServiceConnection;

    .line 18
    .line 19
    return-void
.end method

.method public static X(Landroid/content/Intent;Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p0, v0}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz p1, :cond_4

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-ge v0, v2, :cond_4

    .line 28
    .line 29
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroid/content/pm/ResolveInfo;

    .line 34
    .line 35
    iget-object v3, v2, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 36
    .line 37
    iget-object v3, v3, Landroid/content/pm/ServiceInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 38
    .line 39
    iget v3, v3, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 40
    .line 41
    and-int/lit8 v3, v3, 0x1

    .line 42
    .line 43
    if-nez v3, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    new-instance v3, Landroid/content/ComponentName;

    .line 47
    .line 48
    iget-object v2, v2, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 49
    .line 50
    iget-object v4, v2, Landroid/content/pm/ServiceInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 51
    .line 52
    iget-object v4, v4, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v2, v2, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 55
    .line 56
    invoke-direct {v3, v4, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    if-nez v1, :cond_3

    .line 60
    .line 61
    move-object v1, v3

    .line 62
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    new-instance v0, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v2, "Multiple system services handle "

    .line 70
    .line 71
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string p0, ": "

    .line 78
    .line 79
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string p0, ", "

    .line 86
    .line 87
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_4
    :goto_2
    return-object v1
.end method


# virtual methods
.method public final A()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/fh;->Х:Z

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public final B()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/fh;->B:Landroid/os/IBinder;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    monitor-exit v0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw v1
.end method

.method public final destroy()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/fh;->B:Landroid/os/IBinder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    :try_start_1
    iget-object v1, p0, Lׅ/fh;->A:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v1, p0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-object v1, p0, Lׅ/fh;->B:Landroid/os/IBinder;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Lׅ/fh;->Х:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    :try_start_2
    const-string v2, "BluetoothA2dpDirect"

    .line 22
    .line 23
    const-string v3, ""

    .line 24
    .line 25
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_1
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 34
    throw v1
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p2, p0, Lׅ/fh;->B:Landroid/os/IBinder;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, p0, Lׅ/fh;->Х:Z

    .line 8
    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object v0, p0, Lׅ/fh;->В:Landroid/content/ServiceConnection;

    .line 11
    .line 12
    invoke-interface {v0, p1, p2}, Landroid/content/ServiceConnection;->onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw p1
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iput-object v1, p0, Lׅ/fh;->B:Landroid/os/IBinder;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lׅ/fh;->Х:Z

    .line 9
    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, p0, Lׅ/fh;->В:Landroid/content/ServiceConnection;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Landroid/content/ServiceConnection;->onServiceDisconnected(Landroid/content/ComponentName;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p1
.end method

.method public final А()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lׅ/fh;->Х:Z

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/fh;->B:Landroid/os/IBinder;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    goto :goto_1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_2

    .line 17
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 18
    :goto_1
    monitor-exit v0

    .line 19
    return v1

    .line 20
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/fh;->А:Z

    .line 2
    .line 3
    return v0
.end method

.method public final Х()Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v2

    .line 9
    :try_start_0
    iget-object v3, p0, Lׅ/fh;->B:Landroid/os/IBinder;

    .line 10
    .line 11
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 12
    if-eqz v3, :cond_1a

    .line 13
    .line 14
    sget v2, Lׅ/fh;->X:I

    .line 15
    .line 16
    const/16 v4, 0x1f

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    if-nez v2, :cond_14

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    :try_start_1
    const-string v6, "android.bluetooth.IBluetoothA2dp$Stub"

    .line 23
    .line 24
    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    :try_start_2
    const-string v7, "TRANSACTION_isAvrcpAbsoluteVolumeSupported"

    .line 29
    .line 30
    invoke-virtual {v6, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {v7, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v7, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    if-nez v7, :cond_0

    .line 42
    .line 43
    move-object v7, v1

    .line 44
    :cond_0
    check-cast v7, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    sput v7, Lׅ/fh;->X:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    nop

    .line 54
    goto :goto_0

    .line 55
    :catchall_1
    nop

    .line 56
    move-object v6, v2

    .line 57
    :goto_0
    sget v7, Lׅ/fh;->X:I

    .line 58
    .line 59
    if-nez v7, :cond_3

    .line 60
    .line 61
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 62
    .line 63
    const/16 v8, 0x18

    .line 64
    .line 65
    if-eq v7, v8, :cond_1

    .line 66
    .line 67
    const/16 v8, 0x19

    .line 68
    .line 69
    if-ne v7, v8, :cond_3

    .line 70
    .line 71
    :cond_1
    if-eqz v6, :cond_3

    .line 72
    .line 73
    :try_start_3
    const-string v6, "android.bluetooth.IBluetoothA2dp$Stub"

    .line 74
    .line 75
    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    const-string v7, "TRANSACTION_isAvrcpAbsoluteVolumeSupported_7"

    .line 80
    .line 81
    invoke-virtual {v6, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v6, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-nez v2, :cond_2

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    move-object v1, v2

    .line 96
    :goto_1
    check-cast v1, Ljava/lang/Integer;

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    sput v1, Lׅ/fh;->X:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :catchall_2
    nop

    .line 106
    :cond_3
    :goto_2
    sget v1, Lׅ/fh;->X:I

    .line 107
    .line 108
    if-nez v1, :cond_14

    .line 109
    .line 110
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 111
    .line 112
    const/16 v2, 0x17

    .line 113
    .line 114
    if-lt v1, v2, :cond_4

    .line 115
    .line 116
    invoke-static {}, Lׅ/ug;->A()I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-lez v2, :cond_4

    .line 121
    .line 122
    const/4 v2, 0x1

    .line 123
    goto :goto_3

    .line 124
    :cond_4
    const/4 v2, 0x0

    .line 125
    :goto_3
    if-ne v1, v4, :cond_5

    .line 126
    .line 127
    const/16 v1, 0xf

    .line 128
    .line 129
    sput v1, Lׅ/fh;->X:I

    .line 130
    .line 131
    goto/16 :goto_4

    .line 132
    .line 133
    :cond_5
    const/16 v6, 0x11

    .line 134
    .line 135
    const/16 v7, 0x1c

    .line 136
    .line 137
    const/16 v8, 0xa

    .line 138
    .line 139
    if-ne v1, v7, :cond_f

    .line 140
    .line 141
    if-nez v2, :cond_f

    .line 142
    .line 143
    sget-boolean v1, Lׅ/s41;->у:Z

    .line 144
    .line 145
    if-eqz v1, :cond_6

    .line 146
    .line 147
    sput v8, Lׅ/fh;->X:I

    .line 148
    .line 149
    goto/16 :goto_4

    .line 150
    .line 151
    :cond_6
    sget-boolean v1, Lׅ/s41;->В:Z

    .line 152
    .line 153
    if-eqz v1, :cond_7

    .line 154
    .line 155
    sput v6, Lׅ/fh;->X:I

    .line 156
    .line 157
    goto/16 :goto_4

    .line 158
    .line 159
    :cond_7
    sget-boolean v1, Lׅ/s41;->X:Z

    .line 160
    .line 161
    if-eqz v1, :cond_8

    .line 162
    .line 163
    sput v8, Lׅ/fh;->X:I

    .line 164
    .line 165
    goto/16 :goto_4

    .line 166
    .line 167
    :cond_8
    sget-boolean v1, Lׅ/s41;->Х:Z

    .line 168
    .line 169
    if-eqz v1, :cond_9

    .line 170
    .line 171
    sput v8, Lׅ/fh;->X:I

    .line 172
    .line 173
    goto/16 :goto_4

    .line 174
    .line 175
    :cond_9
    const-string v1, "asus"

    .line 176
    .line 177
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_a

    .line 184
    .line 185
    sput v8, Lׅ/fh;->X:I

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_a
    sget-boolean v1, Lׅ/s41;->B:Z

    .line 189
    .line 190
    if-eqz v1, :cond_b

    .line 191
    .line 192
    sput v8, Lׅ/fh;->X:I

    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_b
    const-string v1, "nokia"

    .line 196
    .line 197
    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-eqz v1, :cond_c

    .line 204
    .line 205
    sput v8, Lׅ/fh;->X:I

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_c
    sget-boolean v1, Lׅ/s41;->A:Z

    .line 209
    .line 210
    if-eqz v1, :cond_d

    .line 211
    .line 212
    sput v8, Lׅ/fh;->X:I

    .line 213
    .line 214
    goto :goto_4

    .line 215
    :cond_d
    sget-boolean v1, Lׅ/s41;->А:Z

    .line 216
    .line 217
    if-eqz v1, :cond_e

    .line 218
    .line 219
    sput v8, Lׅ/fh;->X:I

    .line 220
    .line 221
    goto :goto_4

    .line 222
    :cond_e
    sget-boolean v1, Lׅ/s41;->К:Z

    .line 223
    .line 224
    if-eqz v1, :cond_14

    .line 225
    .line 226
    sput v8, Lׅ/fh;->X:I

    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_f
    const/16 v9, 0x1e

    .line 230
    .line 231
    if-ne v1, v9, :cond_10

    .line 232
    .line 233
    if-nez v2, :cond_10

    .line 234
    .line 235
    sput v8, Lׅ/fh;->X:I

    .line 236
    .line 237
    goto :goto_4

    .line 238
    :cond_10
    const/16 v9, 0x1d

    .line 239
    .line 240
    if-ge v1, v9, :cond_11

    .line 241
    .line 242
    if-ne v1, v7, :cond_14

    .line 243
    .line 244
    if-eqz v2, :cond_14

    .line 245
    .line 246
    :cond_11
    sget-boolean v1, Lׅ/s41;->у:Z

    .line 247
    .line 248
    if-eqz v1, :cond_12

    .line 249
    .line 250
    invoke-static {}, Lׅ/o0;->B()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_14

    .line 255
    .line 256
    sput v8, Lׅ/fh;->X:I

    .line 257
    .line 258
    goto :goto_4

    .line 259
    :cond_12
    sget-boolean v1, Lׅ/s41;->В:Z

    .line 260
    .line 261
    if-eqz v1, :cond_13

    .line 262
    .line 263
    sput v6, Lׅ/fh;->X:I

    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_13
    new-instance v0, Lׅ/eh;

    .line 267
    .line 268
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 269
    .line 270
    .line 271
    throw v0

    .line 272
    :cond_14
    :goto_4
    sget v1, Lׅ/fh;->X:I

    .line 273
    .line 274
    if-eqz v1, :cond_19

    .line 275
    .line 276
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    :try_start_4
    invoke-interface {v3}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    invoke-virtual {v1, v6}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 292
    .line 293
    if-ne v6, v4, :cond_17

    .line 294
    .line 295
    sget v4, Lׅ/fh;->X:I

    .line 296
    .line 297
    invoke-interface {v3, v4, v1, v2, v0}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    if-eqz v3, :cond_16

    .line 302
    .line 303
    invoke-virtual {v2}, Landroid/os/Parcel;->readException()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 307
    .line 308
    .line 309
    move-result v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 310
    if-eqz v3, :cond_15

    .line 311
    .line 312
    :goto_5
    const/4 v0, 0x1

    .line 313
    :cond_15
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 317
    .line 318
    .line 319
    return v0

    .line 320
    :catchall_3
    move-exception v0

    .line 321
    goto :goto_6

    .line 322
    :cond_16
    :try_start_5
    const-string v0, "BluetoothA2dpDirect"

    .line 323
    .line 324
    const-string v3, "isAvrcpAbsoluteVolumeSupported call failed"

    .line 325
    .line 326
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 327
    .line 328
    .line 329
    new-instance v0, Lׅ/eh;

    .line 330
    .line 331
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 332
    .line 333
    .line 334
    throw v0

    .line 335
    :cond_17
    sget v4, Lׅ/fh;->X:I

    .line 336
    .line 337
    invoke-interface {v3, v4, v1, v2, v0}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    if-eqz v3, :cond_18

    .line 342
    .line 343
    invoke-virtual {v2}, Landroid/os/Parcel;->readException()V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    if-eqz v3, :cond_15

    .line 351
    .line 352
    goto :goto_5

    .line 353
    :cond_18
    const-string v0, "BluetoothA2dpDirect"

    .line 354
    .line 355
    const-string v3, "isAvrcpAbsoluteVolumeSupported call failed"

    .line 356
    .line 357
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 358
    .line 359
    .line 360
    new-instance v0, Lׅ/eh;

    .line 361
    .line 362
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 363
    .line 364
    .line 365
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 366
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 370
    .line 371
    .line 372
    throw v0

    .line 373
    :cond_19
    new-instance v0, Lׅ/eh;

    .line 374
    .line 375
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 376
    .line 377
    .line 378
    throw v0

    .line 379
    :cond_1a
    new-instance v0, Ljava/lang/RuntimeException;

    .line 380
    .line 381
    const-string v1, "!service"

    .line 382
    .line 383
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    throw v0

    .line 387
    :catchall_4
    move-exception v0

    .line 388
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 389
    throw v0
.end method

.method public final х()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/fh;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lׅ/fh;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    :try_start_1
    new-instance v3, Landroid/content/Intent;

    .line 9
    .line 10
    const-string v4, "android.bluetooth.IBluetoothA2dp"

    .line 11
    .line 12
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v4, Lׅ/fh;->x:Landroid/content/ComponentName;

    .line 16
    .line 17
    if-nez v4, :cond_0

    .line 18
    .line 19
    iget-object v4, p0, Lׅ/fh;->A:Landroid/content/Context;

    .line 20
    .line 21
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {v3, v4}, Lׅ/fh;->X(Landroid/content/Intent;Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    sput-object v4, Lׅ/fh;->x:Landroid/content/ComponentName;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v3

    .line 33
    goto :goto_2

    .line 34
    :cond_0
    :goto_0
    invoke-virtual {v3, v4}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    iget-object v4, p0, Lׅ/fh;->A:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {v4, v3, p0, v1}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-nez v3, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iput-boolean v2, p0, Lׅ/fh;->Х:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    :try_start_2
    monitor-exit v0

    .line 51
    return v2

    .line 52
    :catchall_1
    move-exception v1

    .line 53
    goto :goto_3

    .line 54
    :cond_2
    :goto_1
    monitor-exit v0

    .line 55
    return v1

    .line 56
    :goto_2
    const-string v4, "BluetoothA2dpDirect"

    .line 57
    .line 58
    const-string v5, ""

    .line 59
    .line 60
    invoke-static {v4, v5, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 61
    .line 62
    .line 63
    iput-boolean v2, p0, Lׅ/fh;->А:Z

    .line 64
    .line 65
    monitor-exit v0

    .line 66
    return v1

    .line 67
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    throw v1
.end method
