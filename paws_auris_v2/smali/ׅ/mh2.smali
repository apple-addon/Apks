.class public final synthetic Lׅ/mh2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/sb1;


# instance fields
.field public final synthetic A:Lׅ/hi2;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/String;

.field public final synthetic x:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lׅ/hi2;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/mh2;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/mh2;->A:Lׅ/hi2;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/mh2;->X:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/mh2;->x:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/mh2;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, -0x1

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lׅ/mh2;->A:Lׅ/hi2;

    .line 10
    .line 11
    iget-object v4, p0, Lׅ/mh2;->X:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p0, Lׅ/mh2;->x:Ljava/lang/String;

    .line 14
    .line 15
    check-cast p1, Lׅ/rv2;

    .line 16
    .line 17
    check-cast p2, Lׅ/b02;

    .line 18
    .line 19
    iget-object v6, v0, Lׅ/hi2;->р:Ljava/util/concurrent/atomic/AtomicLong;

    .line 20
    .line 21
    iget-object v7, v0, Lׅ/hi2;->b:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 24
    .line 25
    .line 26
    move-result-wide v8

    .line 27
    invoke-virtual {v0}, Lׅ/hi2;->Н()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const-string v6, "Not connected to device"

    .line 32
    .line 33
    invoke-static {v6, v0}, Lׅ/vp0;->Н(Ljava/lang/String;Z)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v7, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    iget-object v0, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 44
    .line 45
    sget-object v0, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 46
    .line 47
    new-instance v0, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 48
    .line 49
    invoke-direct {v0, v3, v3, v2, v1}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lׅ/pe2;

    .line 61
    .line 62
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v8, v9}, Landroid/os/Parcel;->writeLong(J)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1, v0}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 76
    .line 77
    .line 78
    const/16 v0, 0x9

    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move-exception p1

    .line 85
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v7, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2, p1}, Lׅ/b02;->В(Ljava/lang/Exception;)V

    .line 93
    .line 94
    .line 95
    :goto_0
    return-void

    .line 96
    :pswitch_0
    iget-object v0, p0, Lׅ/mh2;->A:Lׅ/hi2;

    .line 97
    .line 98
    iget-object v4, p0, Lׅ/mh2;->X:Ljava/lang/String;

    .line 99
    .line 100
    iget-object v5, p0, Lׅ/mh2;->x:Ljava/lang/String;

    .line 101
    .line 102
    check-cast p1, Lׅ/rv2;

    .line 103
    .line 104
    check-cast p2, Lׅ/b02;

    .line 105
    .line 106
    sget-object v6, Lׅ/hi2;->h:Lׅ/zm0;

    .line 107
    .line 108
    invoke-virtual {v0}, Lׅ/hi2;->Н()Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    const-string v7, "Not connected to device"

    .line 113
    .line 114
    invoke-static {v7, v6}, Lׅ/vp0;->Н(Ljava/lang/String;Z)V

    .line 115
    .line 116
    .line 117
    iget-object v6, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 118
    .line 119
    sget-object v6, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 120
    .line 121
    new-instance v6, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 122
    .line 123
    invoke-direct {v6, v3, v3, v2, v1}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Lׅ/pe2;

    .line 131
    .line 132
    invoke-static {v6}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {v3, v4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, v5}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    sget v4, Lׅ/wi2;->В:I

    .line 147
    .line 148
    invoke-virtual {v3, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 149
    .line 150
    .line 151
    invoke-static {v3, v1}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 152
    .line 153
    .line 154
    const/16 v1, 0xe

    .line 155
    .line 156
    invoke-virtual {p1, v1, v3}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 157
    .line 158
    .line 159
    iget-object p1, v0, Lׅ/hi2;->p:Ljava/lang/Object;

    .line 160
    .line 161
    monitor-enter p1

    .line 162
    :try_start_1
    iget-object v1, v0, Lׅ/hi2;->Р:Lׅ/b02;

    .line 163
    .line 164
    if-eqz v1, :cond_0

    .line 165
    .line 166
    const/16 v1, 0x9ad

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Lׅ/hi2;->x(I)V

    .line 169
    .line 170
    .line 171
    goto :goto_1

    .line 172
    :catchall_0
    move-exception p2

    .line 173
    goto :goto_2

    .line 174
    :cond_0
    :goto_1
    iput-object p2, v0, Lׅ/hi2;->Р:Lׅ/b02;

    .line 175
    .line 176
    monitor-exit p1

    .line 177
    return-void

    .line 178
    :goto_2
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 179
    throw p2

    .line 180
    nop

    .line 181
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
