.class public final LK4/A$d$a;
.super LK4/b$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/A$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final g:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LK4/A$d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LK4/A$e;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "android.support.v4.media.session.IMediaSession"

    .line 5
    .line 6
    invoke-virtual {p0, p0, v0}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final O1(LK4/a;)V
    .locals 4

    .line 1
    iget-object p0, p0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK4/A$d;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    new-instance v2, LK4/B$b;

    .line 23
    .line 24
    const-string v3, "android.media.session.MediaController"

    .line 25
    .line 26
    invoke-direct {v2, v3, v0, v1}, LK4/B$b;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 30
    .line 31
    invoke-virtual {v0, p1, v2}, Landroid/os/RemoteCallbackList;->register(Landroid/os/IInterface;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 35
    .line 36
    monitor-enter p0

    .line 37
    :try_start_0
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    throw p1

    .line 42
    :cond_1
    :goto_0
    return-void
.end method

.method public final getPlaybackState()LK4/C;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v0, v0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LK4/A$d;

    .line 10
    .line 11
    if-eqz v0, :cond_7

    .line 12
    .line 13
    iget-object v1, v0, LK4/A$d;->g:LK4/C;

    .line 14
    .line 15
    iget-object v0, v0, LK4/A$d;->i:LK4/z;

    .line 16
    .line 17
    if-eqz v1, :cond_6

    .line 18
    .line 19
    iget-wide v2, v1, LK4/C;->b:J

    .line 20
    .line 21
    const-wide/16 v4, -0x1

    .line 22
    .line 23
    cmp-long v6, v2, v4

    .line 24
    .line 25
    if-nez v6, :cond_0

    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_0
    const/4 v6, 0x3

    .line 30
    iget v7, v1, LK4/C;->a:I

    .line 31
    .line 32
    if-eq v7, v6, :cond_1

    .line 33
    .line 34
    const/4 v6, 0x4

    .line 35
    if-eq v7, v6, :cond_1

    .line 36
    .line 37
    const/4 v6, 0x5

    .line 38
    if-ne v7, v6, :cond_6

    .line 39
    .line 40
    :cond_1
    iget-wide v6, v1, LK4/C;->h:J

    .line 41
    .line 42
    const-wide/16 v8, 0x0

    .line 43
    .line 44
    cmp-long v10, v6, v8

    .line 45
    .line 46
    if-lez v10, :cond_6

    .line 47
    .line 48
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 49
    .line 50
    .line 51
    move-result-wide v22

    .line 52
    sub-long v6, v22, v6

    .line 53
    .line 54
    long-to-float v6, v6

    .line 55
    iget v7, v1, LK4/C;->d:F

    .line 56
    .line 57
    mul-float/2addr v7, v6

    .line 58
    float-to-long v6, v7

    .line 59
    add-long/2addr v6, v2

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    iget-object v2, v0, LK4/z;->a:Landroid/os/Bundle;

    .line 63
    .line 64
    const-string v3, "android.media.metadata.DURATION"

    .line 65
    .line 66
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-virtual {v0, v3}, LK4/z;->a(Ljava/lang/String;)J

    .line 73
    .line 74
    .line 75
    move-result-wide v4

    .line 76
    :cond_2
    cmp-long v0, v4, v8

    .line 77
    .line 78
    if-ltz v0, :cond_3

    .line 79
    .line 80
    cmp-long v0, v6, v4

    .line 81
    .line 82
    if-lez v0, :cond_3

    .line 83
    .line 84
    move-wide v13, v4

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    cmp-long v0, v6, v8

    .line 87
    .line 88
    if-gez v0, :cond_4

    .line 89
    .line 90
    move-wide v13, v8

    .line 91
    goto :goto_0

    .line 92
    :cond_4
    move-wide v13, v6

    .line 93
    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 96
    .line 97
    .line 98
    iget-object v2, v1, LK4/C;->j:Ljava/util/AbstractCollection;

    .line 99
    .line 100
    if-eqz v2, :cond_5

    .line 101
    .line 102
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 103
    .line 104
    .line 105
    :cond_5
    new-instance v11, LK4/C;

    .line 106
    .line 107
    iget v2, v1, LK4/C;->f:I

    .line 108
    .line 109
    iget-object v3, v1, LK4/C;->g:Ljava/lang/CharSequence;

    .line 110
    .line 111
    iget v12, v1, LK4/C;->a:I

    .line 112
    .line 113
    iget-wide v4, v1, LK4/C;->c:J

    .line 114
    .line 115
    iget v6, v1, LK4/C;->d:F

    .line 116
    .line 117
    iget-wide v7, v1, LK4/C;->e:J

    .line 118
    .line 119
    iget-wide v9, v1, LK4/C;->k:J

    .line 120
    .line 121
    iget-object v1, v1, LK4/C;->l:Landroid/os/Bundle;

    .line 122
    .line 123
    move-object/from16 v24, v0

    .line 124
    .line 125
    move-object/from16 v27, v1

    .line 126
    .line 127
    move/from16 v20, v2

    .line 128
    .line 129
    move-object/from16 v21, v3

    .line 130
    .line 131
    move-wide v15, v4

    .line 132
    move/from16 v17, v6

    .line 133
    .line 134
    move-wide/from16 v18, v7

    .line 135
    .line 136
    move-wide/from16 v25, v9

    .line 137
    .line 138
    invoke-direct/range {v11 .. v27}, LK4/C;-><init>(IJJFJILjava/lang/CharSequence;JLjava/util/ArrayList;JLandroid/os/Bundle;)V

    .line 139
    .line 140
    .line 141
    return-object v11

    .line 142
    :cond_6
    :goto_1
    return-object v1

    .line 143
    :cond_7
    const/4 v0, 0x0

    .line 144
    return-object v0
.end method

.method public final getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK4/A$d;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget p0, p0, LK4/A$d;->j:I

    .line 12
    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, -0x1

    .line 15
    return p0
.end method

.method public final getShuffleMode()I
    .locals 0

    .line 1
    iget-object p0, p0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK4/A$d;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget p0, p0, LK4/A$d;->k:I

    .line 12
    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, -0x1

    .line 15
    return p0
.end method

.method public final n1(LK4/a;)V
    .locals 1

    .line 1
    iget-object p0, p0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK4/A$d;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/os/RemoteCallbackList;->unregister(Landroid/os/IInterface;)Z

    .line 17
    .line 18
    .line 19
    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    .line 20
    .line 21
    .line 22
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 26
    .line 27
    monitor-enter p0

    .line 28
    :try_start_0
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_1
    :goto_0
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    iget-object p0, p0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK4/A$d;

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0
.end method
