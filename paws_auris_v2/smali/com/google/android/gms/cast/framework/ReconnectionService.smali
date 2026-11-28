.class public Lcom/google/android/gms/cast/framework/ReconnectionService;
.super Landroid/app/Service;
.source "_"


# static fields
.field public static final A:Lׅ/zm0;


# instance fields
.field public B:Lׅ/gg2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "ReconnectionService"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/cast/framework/ReconnectionService;->A:Lׅ/zm0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->B:Lׅ/gg2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    :try_start_0
    check-cast v0, Lׅ/zf2;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v2, p1}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x3

    .line 16
    invoke-virtual {v0, p1, v2}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    :catch_0
    move-exception p1

    .line 29
    const-class v0, Lׅ/gg2;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v2, 0x2

    .line 36
    new-array v2, v2, [Ljava/lang/Object;

    .line 37
    .line 38
    const-string v3, "onBind"

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    aput-object v3, v2, v4

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    aput-object v0, v2, v3

    .line 45
    .line 46
    const-string v0, "Unable to call %s on %s."

    .line 47
    .line 48
    sget-object v3, Lcom/google/android/gms/cast/framework/ReconnectionService;->A:Lׅ/zm0;

    .line 49
    .line 50
    invoke-virtual {v3, p1, v0, v2}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-object v1
.end method

.method public final onCreate()V
    .locals 11

    .line 1
    const-string v0, "getWrappedThis"

    .line 2
    .line 3
    const-string v1, "Unable to call %s on %s."

    .line 4
    .line 5
    invoke-static {p0}, Lׅ/qj;->B(Landroid/content/Context;)Lׅ/qj;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lׅ/vp0;->x()V

    .line 13
    .line 14
    .line 15
    iget-object v3, v2, Lׅ/qj;->А:Lׅ/ao1;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x2

    .line 22
    const/4 v6, 0x1

    .line 23
    const/4 v7, 0x0

    .line 24
    :try_start_0
    iget-object v3, v3, Lׅ/ao1;->В:Lׅ/ug2;

    .line 25
    .line 26
    invoke-virtual {v3}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    const/4 v9, 0x7

    .line 31
    invoke-virtual {v3, v9, v8}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-static {v8}, Lׅ/ey0;->l0(Landroid/os/IBinder;)Lׅ/td0;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v3

    .line 48
    sget-object v8, Lׅ/ao1;->А:Lׅ/zm0;

    .line 49
    .line 50
    const-class v9, Lׅ/ug2;

    .line 51
    .line 52
    invoke-virtual {v9}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    new-array v10, v5, [Ljava/lang/Object;

    .line 57
    .line 58
    aput-object v0, v10, v4

    .line 59
    .line 60
    aput-object v9, v10, v6

    .line 61
    .line 62
    invoke-virtual {v8, v3, v1, v10}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v8, v7

    .line 66
    :goto_0
    invoke-static {}, Lׅ/vp0;->x()V

    .line 67
    .line 68
    .line 69
    iget-object v2, v2, Lׅ/qj;->A:Lׅ/be2;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    :try_start_1
    iget-object v2, v2, Lׅ/be2;->В:Lׅ/vf2;

    .line 75
    .line 76
    invoke-virtual {v2}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    const/4 v9, 0x5

    .line 81
    invoke-virtual {v2, v9, v3}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-static {v3}, Lׅ/ey0;->l0(Landroid/os/IBinder;)Lׅ/td0;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :catch_1
    move-exception v2

    .line 98
    sget-object v3, Lׅ/be2;->B:Lׅ/zm0;

    .line 99
    .line 100
    const-class v9, Lׅ/vf2;

    .line 101
    .line 102
    invoke-virtual {v9}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    new-array v10, v5, [Ljava/lang/Object;

    .line 107
    .line 108
    aput-object v0, v10, v4

    .line 109
    .line 110
    aput-object v9, v10, v6

    .line 111
    .line 112
    invoke-virtual {v3, v2, v1, v10}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    move-object v3, v7

    .line 116
    :goto_1
    sget-object v0, Lׅ/ke2;->В:Lׅ/zm0;

    .line 117
    .line 118
    if-eqz v8, :cond_1

    .line 119
    .line 120
    if-nez v3, :cond_0

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_0
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-static {v0}, Lׅ/ke2;->B(Landroid/content/Context;)Lׅ/bf2;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v2, Lׅ/ey0;

    .line 132
    .line 133
    invoke-direct {v2, p0}, Lׅ/ey0;-><init>(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v2, v8, v3}, Lׅ/bf2;->q0(Lׅ/ey0;Lׅ/td0;Lׅ/td0;)Lׅ/gg2;

    .line 137
    .line 138
    .line 139
    move-result-object v7
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Lׅ/nu0; {:try_start_2 .. :try_end_2} :catch_2

    .line 140
    goto :goto_3

    .line 141
    :catch_2
    move-exception v0

    .line 142
    goto :goto_2

    .line 143
    :catch_3
    move-exception v0

    .line 144
    :goto_2
    sget-object v2, Lׅ/ke2;->В:Lׅ/zm0;

    .line 145
    .line 146
    const-class v3, Lׅ/bf2;

    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    new-array v8, v5, [Ljava/lang/Object;

    .line 153
    .line 154
    const-string v9, "newReconnectionServiceImpl"

    .line 155
    .line 156
    aput-object v9, v8, v4

    .line 157
    .line 158
    aput-object v3, v8, v6

    .line 159
    .line 160
    invoke-virtual {v2, v0, v1, v8}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_1
    :goto_3
    iput-object v7, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->B:Lׅ/gg2;

    .line 164
    .line 165
    if-eqz v7, :cond_2

    .line 166
    .line 167
    :try_start_3
    check-cast v7, Lׅ/zf2;

    .line 168
    .line 169
    invoke-virtual {v7}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {v7, v6, v0}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_4

    .line 174
    .line 175
    .line 176
    goto :goto_4

    .line 177
    :catch_4
    move-exception v0

    .line 178
    const-class v2, Lׅ/gg2;

    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    new-array v3, v5, [Ljava/lang/Object;

    .line 185
    .line 186
    const-string v5, "onCreate"

    .line 187
    .line 188
    aput-object v5, v3, v4

    .line 189
    .line 190
    aput-object v2, v3, v6

    .line 191
    .line 192
    sget-object v2, Lcom/google/android/gms/cast/framework/ReconnectionService;->A:Lׅ/zm0;

    .line 193
    .line 194
    invoke-virtual {v2, v0, v1, v3}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    :goto_4
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 198
    .line 199
    .line 200
    :cond_2
    return-void
.end method

.method public final onDestroy()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->B:Lׅ/gg2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    check-cast v0, Lׅ/zf2;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v2, v1}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    const-class v1, Lׅ/gg2;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x2

    .line 24
    new-array v2, v2, [Ljava/lang/Object;

    .line 25
    .line 26
    const-string v3, "onDestroy"

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    aput-object v3, v2, v4

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    aput-object v1, v2, v3

    .line 33
    .line 34
    const-string v1, "Unable to call %s on %s."

    .line 35
    .line 36
    sget-object v3, Lcom/google/android/gms/cast/framework/ReconnectionService;->A:Lׅ/zm0;

    .line 37
    .line 38
    invoke-virtual {v3, v0, v1, v2}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->B:Lׅ/gg2;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    :try_start_0
    check-cast v0, Lׅ/zf2;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v2, p1}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, p3}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    return p2

    .line 33
    :catch_0
    move-exception p1

    .line 34
    const-class p2, Lׅ/gg2;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    new-array p3, v1, [Ljava/lang/Object;

    .line 41
    .line 42
    const-string v0, "onStartCommand"

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    aput-object v0, p3, v2

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    aput-object p2, p3, v0

    .line 49
    .line 50
    const-string p2, "Unable to call %s on %s."

    .line 51
    .line 52
    sget-object v0, Lcom/google/android/gms/cast/framework/ReconnectionService;->A:Lׅ/zm0;

    .line 53
    .line 54
    invoke-virtual {v0, p1, p2, p3}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    return v1
.end method
