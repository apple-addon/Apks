.class public final synthetic Lׅ/ki2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ri2;

.field public final synthetic B:I

.field public final synthetic X:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ri2;II)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/ki2;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ki2;->A:Lׅ/ri2;

    .line 4
    .line 5
    iput p2, p0, Lׅ/ki2;->X:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final B()V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/ki2;->A:Lׅ/ri2;

    .line 2
    .line 3
    iget v1, p0, Lׅ/ki2;->X:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 10
    .line 11
    iput v2, v0, Lׅ/ui2;->g:I

    .line 12
    .line 13
    iput-boolean v3, v0, Lׅ/ui2;->Н:Z

    .line 14
    .line 15
    iput-boolean v3, v0, Lׅ/ui2;->H:Z

    .line 16
    .line 17
    iget-object v4, v0, Lׅ/ui2;->f:Ljava/util/List;

    .line 18
    .line 19
    monitor-enter v4

    .line 20
    :try_start_0
    iget-object v0, v0, Lׅ/ui2;->f:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lׅ/vw2;

    .line 37
    .line 38
    invoke-virtual {v1}, Lׅ/vw2;->В()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    monitor-exit v4

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw v0

    .line 48
    :cond_1
    iget-object v4, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 49
    .line 50
    iput v3, v4, Lׅ/ui2;->g:I

    .line 51
    .line 52
    iget-object v5, v4, Lׅ/ui2;->f:Ljava/util/List;

    .line 53
    .line 54
    monitor-enter v5

    .line 55
    :try_start_1
    iget-object v4, v4, Lׅ/ui2;->f:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-eqz v6, :cond_3

    .line 66
    .line 67
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    check-cast v6, Lׅ/vw2;

    .line 72
    .line 73
    iget-object v6, v6, Lׅ/vw2;->В:Lׅ/wj;

    .line 74
    .line 75
    iget-object v6, v6, Lׅ/wj;->х:Lׅ/dg2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    .line 77
    if-nez v6, :cond_2

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    :try_start_2
    new-instance v7, Lcom/google/android/gms/common/ConnectionResult;

    .line 81
    .line 82
    invoke-direct {v7, v1}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 83
    .line 84
    .line 85
    check-cast v6, Lׅ/vf2;

    .line 86
    .line 87
    invoke-virtual {v6}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    invoke-static {v8, v7}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v6, v2, v8}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :catch_0
    move-exception v6

    .line 99
    :try_start_3
    sget-object v7, Lׅ/wj;->Н:Lׅ/sn0;

    .line 100
    .line 101
    const-class v8, Lׅ/dg2;

    .line 102
    .line 103
    invoke-virtual {v8}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    const/4 v9, 0x2

    .line 108
    new-array v9, v9, [Ljava/lang/Object;

    .line 109
    .line 110
    const-string v10, "onConnectionFailed"

    .line 111
    .line 112
    const/4 v11, 0x0

    .line 113
    aput-object v10, v9, v11

    .line 114
    .line 115
    aput-object v8, v9, v3

    .line 116
    .line 117
    const-string v8, "Unable to call %s on %s."

    .line 118
    .line 119
    invoke-virtual {v7, v6, v8, v9}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :catchall_1
    move-exception v0

    .line 124
    goto :goto_3

    .line 125
    :cond_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 126
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 127
    .line 128
    invoke-virtual {v0}, Lׅ/ui2;->X()V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :goto_3
    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 133
    throw v0
.end method

.method private final В()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/ki2;->A:Lׅ/ri2;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    iput v2, v1, Lׅ/ui2;->С:I

    .line 7
    .line 8
    iput v2, v1, Lׅ/ui2;->c:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-object v2, v1, Lׅ/ui2;->O:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 12
    .line 13
    iput-object v2, v1, Lׅ/ui2;->о:Ljava/lang/String;

    .line 14
    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    iput-wide v3, v1, Lׅ/ui2;->o:D

    .line 18
    .line 19
    invoke-virtual {v1}, Lׅ/ui2;->H()V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    iput-boolean v3, v1, Lׅ/ui2;->C:Z

    .line 24
    .line 25
    iput-object v2, v1, Lׅ/ui2;->с:Lcom/google/android/gms/cast/zzat;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    iput v2, v1, Lׅ/ui2;->g:I

    .line 29
    .line 30
    iget v4, p0, Lׅ/ki2;->X:I

    .line 31
    .line 32
    iget-object v5, v1, Lׅ/ui2;->f:Ljava/util/List;

    .line 33
    .line 34
    monitor-enter v5

    .line 35
    :try_start_0
    iget-object v1, v1, Lׅ/ui2;->f:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    check-cast v6, Lׅ/vw2;

    .line 52
    .line 53
    iget-object v6, v6, Lׅ/vw2;->В:Lׅ/wj;

    .line 54
    .line 55
    iget-object v6, v6, Lׅ/wj;->х:Lׅ/dg2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    if-nez v6, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    :try_start_1
    new-instance v7, Lcom/google/android/gms/common/ConnectionResult;

    .line 61
    .line 62
    invoke-direct {v7, v4}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 63
    .line 64
    .line 65
    check-cast v6, Lׅ/vf2;

    .line 66
    .line 67
    invoke-virtual {v6}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-static {v8, v7}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 72
    .line 73
    .line 74
    const/4 v7, 0x3

    .line 75
    invoke-virtual {v6, v7, v8}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception v6

    .line 80
    :try_start_2
    sget-object v7, Lׅ/wj;->Н:Lׅ/sn0;

    .line 81
    .line 82
    const-class v8, Lׅ/dg2;

    .line 83
    .line 84
    invoke-virtual {v8}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    const/4 v9, 0x2

    .line 89
    new-array v9, v9, [Ljava/lang/Object;

    .line 90
    .line 91
    const-string v10, "onDisconnected"

    .line 92
    .line 93
    aput-object v10, v9, v3

    .line 94
    .line 95
    aput-object v8, v9, v2

    .line 96
    .line 97
    const-string v8, "Unable to call %s on %s."

    .line 98
    .line 99
    invoke-virtual {v7, v6, v8, v9}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :catchall_0
    move-exception v0

    .line 104
    goto :goto_1

    .line 105
    :cond_1
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 106
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 107
    .line 108
    invoke-virtual {v0}, Lׅ/ui2;->X()V

    .line 109
    .line 110
    .line 111
    iget-object v1, v0, Lׅ/ui2;->К:Lׅ/ri2;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Lׅ/ui2;->Х(Lׅ/of2;)Lׅ/kx0;

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :goto_1
    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 118
    throw v0
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/ki2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ki2;->A:Lׅ/ri2;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    iput v1, v0, Lׅ/ui2;->g:I

    .line 12
    .line 13
    iget v1, p0, Lׅ/ki2;->X:I

    .line 14
    .line 15
    iget-object v2, v0, Lׅ/ui2;->f:Ljava/util/List;

    .line 16
    .line 17
    monitor-enter v2

    .line 18
    :try_start_0
    iget-object v0, v0, Lׅ/ui2;->f:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lׅ/vw2;

    .line 35
    .line 36
    iget-object v3, v3, Lׅ/vw2;->В:Lׅ/wj;

    .line 37
    .line 38
    iget-object v3, v3, Lׅ/wj;->х:Lׅ/dg2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    if-nez v3, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v4, 0x2

    .line 44
    :try_start_1
    check-cast v3, Lׅ/vf2;

    .line 45
    .line 46
    invoke-virtual {v3}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v5, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v4, v5}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catch_0
    move-exception v3

    .line 58
    :try_start_2
    sget-object v5, Lׅ/wj;->Н:Lׅ/sn0;

    .line 59
    .line 60
    const-class v6, Lׅ/dg2;

    .line 61
    .line 62
    invoke-virtual {v6}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    new-array v4, v4, [Ljava/lang/Object;

    .line 67
    .line 68
    const-string v7, "onConnectionSuspended"

    .line 69
    .line 70
    const/4 v8, 0x0

    .line 71
    aput-object v7, v4, v8

    .line 72
    .line 73
    const/4 v7, 0x1

    .line 74
    aput-object v6, v4, v7

    .line 75
    .line 76
    const-string v6, "Unable to call %s on %s."

    .line 77
    .line 78
    invoke-virtual {v5, v3, v6, v4}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    monitor-exit v2

    .line 85
    return-void

    .line 86
    :goto_1
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    throw v0

    .line 88
    :pswitch_0
    iget-object v0, p0, Lׅ/ki2;->A:Lׅ/ri2;

    .line 89
    .line 90
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 91
    .line 92
    iget-object v0, v0, Lׅ/ui2;->e:Lׅ/gw2;

    .line 93
    .line 94
    iget v1, p0, Lׅ/ki2;->X:I

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Lׅ/gw2;->B(I)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :pswitch_1
    invoke-direct {p0}, Lׅ/ki2;->B()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :pswitch_2
    invoke-direct {p0}, Lׅ/ki2;->В()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
