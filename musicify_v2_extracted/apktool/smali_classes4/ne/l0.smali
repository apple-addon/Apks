.class public abstract Lne/l0;
.super LIe/i;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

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
    const/4 p0, 0x0

    .line 12
    return p0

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
    sget-object v3, Lne/Y;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 22
    .line 23
    invoke-static {p2, v3}, LIe/j;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lne/Y;

    .line 28
    .line 29
    invoke-static {p2}, LIe/j;->c(Landroid/os/Parcel;)V

    .line 30
    .line 31
    .line 32
    check-cast p0, Lne/T;

    .line 33
    .line 34
    iget-object p2, p0, Lne/T;->f:Lne/b;

    .line 35
    .line 36
    const-string v4, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService"

    .line 37
    .line 38
    invoke-static {p2, v4}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iput-object v3, p2, Lne/b;->Z:Lne/Y;

    .line 45
    .line 46
    invoke-virtual {p2}, Lne/b;->F()Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_5

    .line 51
    .line 52
    iget-object p2, v3, Lne/Y;->d:Lne/e;

    .line 53
    .line 54
    invoke-static {}, Lne/n;->a()Lne/n;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    if-nez p2, :cond_1

    .line 59
    .line 60
    move-object p2, v0

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object p2, p2, Lne/e;->a:Lne/o;

    .line 63
    .line 64
    :goto_0
    monitor-enter v4

    .line 65
    if-nez p2, :cond_4

    .line 66
    .line 67
    :try_start_0
    sget-object p2, Lne/n;->c:Lne/o;

    .line 68
    .line 69
    :cond_2
    :goto_1
    iput-object p2, v4, Lne/n;->a:Lne/o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    :cond_3
    monitor-exit v4

    .line 72
    goto :goto_3

    .line 73
    :catchall_0
    move-exception p0

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    :try_start_1
    iget-object v5, v4, Lne/n;->a:Lne/o;

    .line 76
    .line 77
    if-eqz v5, :cond_2

    .line 78
    .line 79
    iget v5, v5, Lne/o;->a:I

    .line 80
    .line 81
    iget v6, p2, Lne/o;->a:I

    .line 82
    .line 83
    if-ge v5, v6, :cond_3

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :goto_2
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    throw p0

    .line 88
    :cond_5
    :goto_3
    iget-object p2, v3, Lne/Y;->a:Landroid/os/Bundle;

    .line 89
    .line 90
    iget-object v3, p0, Lne/T;->f:Lne/b;

    .line 91
    .line 92
    const-string v4, "onPostInitComplete can be called only once per call to getRemoteService"

    .line 93
    .line 94
    invoke-static {v3, v4}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-object v3, p0, Lne/T;->f:Lne/b;

    .line 98
    .line 99
    iget v4, p0, Lne/T;->g:I

    .line 100
    .line 101
    invoke-virtual {v3, p1, v2, p2, v4}, Lne/b;->E(ILandroid/os/IBinder;Landroid/os/Bundle;I)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lne/T;->f:Lne/b;

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 108
    .line 109
    .line 110
    sget-object p0, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 111
    .line 112
    invoke-static {p2, p0}, LIe/j;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Landroid/os/Bundle;

    .line 117
    .line 118
    invoke-static {p2}, LIe/j;->c(Landroid/os/Parcel;)V

    .line 119
    .line 120
    .line 121
    new-instance p0, Ljava/lang/Exception;

    .line 122
    .line 123
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    sget-object v3, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 136
    .line 137
    invoke-static {p2, v3}, LIe/j;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Landroid/os/Bundle;

    .line 142
    .line 143
    invoke-static {p2}, LIe/j;->c(Landroid/os/Parcel;)V

    .line 144
    .line 145
    .line 146
    check-cast p0, Lne/T;

    .line 147
    .line 148
    iget-object p2, p0, Lne/T;->f:Lne/b;

    .line 149
    .line 150
    const-string v4, "onPostInitComplete can be called only once per call to getRemoteService"

    .line 151
    .line 152
    invoke-static {p2, v4}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iget-object p2, p0, Lne/T;->f:Lne/b;

    .line 156
    .line 157
    iget v4, p0, Lne/T;->g:I

    .line 158
    .line 159
    invoke-virtual {p2, p1, v2, v3, v4}, Lne/b;->E(ILandroid/os/IBinder;Landroid/os/Bundle;I)V

    .line 160
    .line 161
    .line 162
    iput-object v0, p0, Lne/T;->f:Lne/b;

    .line 163
    .line 164
    :goto_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 165
    .line 166
    .line 167
    return v1
.end method
