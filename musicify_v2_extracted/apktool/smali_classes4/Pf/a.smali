.class public LPf/a;
.super Landroid/os/Binder;
.source "MusicApp"

# interfaces
.implements Landroid/os/IInterface;


# virtual methods
.method public final asBinder()Landroid/os/IBinder;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-le p1, v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1, p2, p3, p4}, Landroid/os/Binder;->onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/os/Binder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p2, p3}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    check-cast p0, LPf/f;

    .line 22
    .line 23
    const/4 p3, 0x2

    .line 24
    const/4 p4, 0x0

    .line 25
    if-ne p1, p3, :cond_6

    .line 26
    .line 27
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 28
    .line 29
    sget p3, LPf/b;->a:I

    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-nez p3, :cond_2

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-interface {p1, p2}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroid/os/Parcelable;

    .line 44
    .line 45
    :goto_0
    check-cast p1, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-virtual {p2}, Landroid/os/Parcel;->dataAvail()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-gtz p2, :cond_5

    .line 52
    .line 53
    check-cast p0, LOf/h;

    .line 54
    .line 55
    iget-object p2, p0, LOf/h;->h:LOf/i;

    .line 56
    .line 57
    iget-object p2, p2, LOf/i;->a:LPf/p;

    .line 58
    .line 59
    if-eqz p2, :cond_4

    .line 60
    .line 61
    iget-object p3, p0, LOf/h;->g:LVe/l;

    .line 62
    .line 63
    iget-object v0, p2, LPf/p;->f:Ljava/lang/Object;

    .line 64
    .line 65
    monitor-enter v0

    .line 66
    :try_start_0
    iget-object v2, p2, LPf/p;->e:Ljava/util/HashSet;

    .line 67
    .line 68
    invoke-virtual {v2, p3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 72
    iget-object p3, p2, LPf/p;->f:Ljava/lang/Object;

    .line 73
    .line 74
    monitor-enter p3

    .line 75
    :try_start_1
    iget-object v0, p2, LPf/p;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-lez v0, :cond_3

    .line 82
    .line 83
    iget-object v0, p2, LPf/p;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-lez v0, :cond_3

    .line 90
    .line 91
    iget-object p2, p2, LPf/p;->b:LPf/g;

    .line 92
    .line 93
    const-string v0, "Leaving the connection open for other ongoing calls."

    .line 94
    .line 95
    new-array v2, p4, [Ljava/lang/Object;

    .line 96
    .line 97
    invoke-virtual {p2, v0, v2}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    monitor-exit p3

    .line 101
    goto :goto_2

    .line 102
    :catchall_0
    move-exception p0

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    new-instance p3, LPf/k;

    .line 106
    .line 107
    invoke-direct {p3, p2}, LPf/k;-><init>(LPf/p;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2}, LPf/p;->a()Landroid/os/Handler;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :goto_1
    :try_start_2
    monitor-exit p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 119
    throw p0

    .line 120
    :catchall_1
    move-exception p0

    .line 121
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 122
    throw p0

    .line 123
    :cond_4
    :goto_2
    iget-object p2, p0, LOf/h;->f:LPf/g;

    .line 124
    .line 125
    const-string p3, "onGetLaunchReviewFlowInfo"

    .line 126
    .line 127
    new-array p4, p4, [Ljava/lang/Object;

    .line 128
    .line 129
    invoke-virtual {p2, p3, p4}, LPf/g;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    const-string p2, "confirmation_intent"

    .line 133
    .line 134
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    check-cast p2, Landroid/app/PendingIntent;

    .line 139
    .line 140
    const-string p3, "is_review_no_op"

    .line 141
    .line 142
    invoke-virtual {p1, p3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    iget-object p0, p0, LOf/h;->g:LVe/l;

    .line 147
    .line 148
    new-instance p3, LOf/c;

    .line 149
    .line 150
    invoke-direct {p3, p2, p1}, LOf/c;-><init>(Landroid/app/PendingIntent;Z)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, p3}, LVe/l;->d(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    return v1

    .line 157
    :cond_5
    new-instance p0, Landroid/os/BadParcelableException;

    .line 158
    .line 159
    const-string p1, "Parcel data not fully consumed, unread size: "

    .line 160
    .line 161
    invoke-static {p2, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-direct {p0, p1}, Landroid/os/BadParcelableException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p0

    .line 169
    :cond_6
    return p4
.end method
