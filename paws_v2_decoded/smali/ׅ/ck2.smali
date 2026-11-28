.class public final Lׅ/ck2;
.super Lׅ/de0;
.source "_"


# instance fields
.field public final Х:I

.field public х:Lׅ/ed;


# direct methods
.method public constructor <init>(Lׅ/ed;I)V
    .locals 2

    .line 1
    const-string v0, "com.google.android.gms.common.internal.IGmsCallbacks"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {p0, v0, v1}, Lׅ/de0;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 8
    .line 9
    iput p2, p0, Lׅ/ck2;->Х:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final k0(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p1, v1, :cond_7

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-eq p1, v2, :cond_6

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq p1, v2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lcom/google/android/gms/common/internal/zzj;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 22
    .line 23
    invoke-static {p2, v3}, Lׅ/xi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lcom/google/android/gms/common/internal/zzj;

    .line 28
    .line 29
    invoke-static {p2}, Lׅ/xi2;->А(Landroid/os/Parcel;)V

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 33
    .line 34
    const-string v4, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService"

    .line 35
    .line 36
    invoke-static {p2, v4}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object v3, p2, Lׅ/ed;->C:Lcom/google/android/gms/common/internal/zzj;

    .line 43
    .line 44
    invoke-virtual {p2}, Lׅ/ed;->p()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_5

    .line 49
    .line 50
    iget-object p2, v3, Lcom/google/android/gms/common/internal/zzj;->x:Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 51
    .line 52
    invoke-static {}, Lׅ/ej1;->В()Lׅ/ej1;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-nez p2, :cond_1

    .line 57
    .line 58
    move-object p2, v0

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object p2, p2, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->B:Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 61
    .line 62
    :goto_0
    monitor-enter v4

    .line 63
    if-nez p2, :cond_4

    .line 64
    .line 65
    :try_start_0
    sget-object p2, Lׅ/ej1;->А:Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 66
    .line 67
    :cond_2
    :goto_1
    iput-object p2, v4, Lׅ/ej1;->В:Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    :cond_3
    monitor-exit v4

    .line 70
    goto :goto_3

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :try_start_1
    iget-object v5, v4, Lׅ/ej1;->В:Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 74
    .line 75
    if-eqz v5, :cond_2

    .line 76
    .line 77
    iget v5, v5, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->B:I

    .line 78
    .line 79
    iget v6, p2, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->B:I

    .line 80
    .line 81
    if-ge v5, v6, :cond_3

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :goto_2
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    throw p1

    .line 86
    :cond_5
    :goto_3
    iget-object p2, v3, Lcom/google/android/gms/common/internal/zzj;->B:Landroid/os/Bundle;

    .line 87
    .line 88
    iget-object v3, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 89
    .line 90
    const-string v4, "onPostInitComplete can be called only once per call to getRemoteService"

    .line 91
    .line 92
    invoke-static {v3, v4}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v3, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 96
    .line 97
    iget v4, p0, Lׅ/ck2;->Х:I

    .line 98
    .line 99
    invoke-virtual {v3, p1, v2, p2, v4}, Lׅ/ed;->р(ILandroid/os/IBinder;Landroid/os/Bundle;I)V

    .line 100
    .line 101
    .line 102
    iput-object v0, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 106
    .line 107
    .line 108
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 109
    .line 110
    invoke-static {p2, p1}, Lׅ/xi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Landroid/os/Bundle;

    .line 115
    .line 116
    invoke-static {p2}, Lׅ/xi2;->А(Landroid/os/Parcel;)V

    .line 117
    .line 118
    .line 119
    new-instance p1, Ljava/lang/Exception;

    .line 120
    .line 121
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string p2, "GmsClient"

    .line 125
    .line 126
    const-string v0, "received deprecated onAccountValidationComplete callback, ignoring"

    .line 127
    .line 128
    invoke-static {p2, v0, p1}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    sget-object v3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 141
    .line 142
    invoke-static {p2, v3}, Lׅ/xi2;->В(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Landroid/os/Bundle;

    .line 147
    .line 148
    invoke-static {p2}, Lׅ/xi2;->А(Landroid/os/Parcel;)V

    .line 149
    .line 150
    .line 151
    iget-object p2, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 152
    .line 153
    const-string v4, "onPostInitComplete can be called only once per call to getRemoteService"

    .line 154
    .line 155
    invoke-static {p2, v4}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget-object p2, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 159
    .line 160
    iget v4, p0, Lׅ/ck2;->Х:I

    .line 161
    .line 162
    invoke-virtual {p2, p1, v2, v3, v4}, Lׅ/ed;->р(ILandroid/os/IBinder;Landroid/os/Bundle;I)V

    .line 163
    .line 164
    .line 165
    iput-object v0, p0, Lׅ/ck2;->х:Lׅ/ed;

    .line 166
    .line 167
    :goto_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 168
    .line 169
    .line 170
    return v1
.end method
