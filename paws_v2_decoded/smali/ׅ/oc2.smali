.class public final Lׅ/oc2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/y80;
.implements Lׅ/z80;


# instance fields
.field public final A:Ljava/util/LinkedList;

.field public H:Lcom/google/android/gms/common/ConnectionResult;

.field public K:Z

.field public final synthetic P:Lׅ/a90;

.field public final X:Lׅ/ka1;

.field public final x:Ljava/util/HashSet;

.field public final y:Ljava/util/HashMap;

.field public final К:Lׅ/yc2;

.field public final Н:Ljava/util/ArrayList;

.field public Р:I

.field public final Х:Lׅ/y5;

.field public final у:I

.field public final х:Lׅ/v5;


# direct methods
.method public constructor <init>(Lׅ/a90;Lׅ/v80;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 5
    .line 6
    new-instance v0, Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/oc2;->A:Ljava/util/LinkedList;

    .line 12
    .line 13
    new-instance v0, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/oc2;->x:Ljava/util/HashSet;

    .line 19
    .line 20
    new-instance v0, Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lׅ/oc2;->y:Ljava/util/HashMap;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lׅ/oc2;->Н:Ljava/util/ArrayList;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Lׅ/oc2;->H:Lcom/google/android/gms/common/ConnectionResult;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    iput v1, p0, Lׅ/oc2;->Р:I

    .line 39
    .line 40
    iget-object v1, p1, Lׅ/a90;->Н:Lׅ/fd;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {p2}, Lׅ/v80;->В()Lׅ/ls0;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v5, Lׅ/y6;

    .line 51
    .line 52
    iget-object v2, v1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v2, Lׅ/i9;

    .line 55
    .line 56
    iget-object v3, v1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v3, Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, v1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Ljava/lang/String;

    .line 63
    .line 64
    invoke-direct {v5, v2, v3, v1}, Lׅ/y6;-><init>(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget-object v1, p2, Lׅ/v80;->A:Lׅ/g7;

    .line 68
    .line 69
    iget-object v1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 70
    .line 71
    move-object v2, v1

    .line 72
    check-cast v2, Lׅ/vp0;

    .line 73
    .line 74
    invoke-static {v2}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object v6, p2, Lׅ/v80;->х:Lׅ/u5;

    .line 78
    .line 79
    iget-object v3, p2, Lׅ/v80;->В:Landroid/content/Context;

    .line 80
    .line 81
    move-object v8, p0

    .line 82
    move-object v7, p0

    .line 83
    invoke-virtual/range {v2 .. v8}, Lׅ/vp0;->В(Landroid/content/Context;Landroid/os/Looper;Lׅ/y6;Ljava/lang/Object;Lׅ/y80;Lׅ/z80;)Lׅ/v5;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iget-object v2, p2, Lׅ/v80;->А:Lׅ/z4;

    .line 88
    .line 89
    if-eqz v2, :cond_1

    .line 90
    .line 91
    instance-of v3, v1, Lׅ/ed;

    .line 92
    .line 93
    if-nez v3, :cond_0

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    move-object v3, v1

    .line 97
    check-cast v3, Lׅ/ed;

    .line 98
    .line 99
    iput-object v2, v3, Lׅ/ed;->O:Lׅ/z4;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_1
    :goto_0
    iget-object v2, p2, Lׅ/v80;->B:Ljava/lang/String;

    .line 103
    .line 104
    if-eqz v2, :cond_2

    .line 105
    .line 106
    instance-of v3, v1, Lׅ/ed;

    .line 107
    .line 108
    if-eqz v3, :cond_2

    .line 109
    .line 110
    move-object v3, v1

    .line 111
    check-cast v3, Lׅ/ed;

    .line 112
    .line 113
    iput-object v2, v3, Lׅ/ed;->О:Ljava/lang/String;

    .line 114
    .line 115
    :cond_2
    :goto_1
    iput-object v1, v7, Lׅ/oc2;->х:Lׅ/v5;

    .line 116
    .line 117
    iget-object v2, p2, Lׅ/v80;->Х:Lׅ/y5;

    .line 118
    .line 119
    iput-object v2, v7, Lׅ/oc2;->Х:Lׅ/y5;

    .line 120
    .line 121
    new-instance v2, Lׅ/ka1;

    .line 122
    .line 123
    const/16 v3, 0x12

    .line 124
    .line 125
    invoke-direct {v2, v3}, Lׅ/ka1;-><init>(I)V

    .line 126
    .line 127
    .line 128
    iput-object v2, v7, Lׅ/oc2;->X:Lׅ/ka1;

    .line 129
    .line 130
    iget v2, p2, Lׅ/v80;->x:I

    .line 131
    .line 132
    iput v2, v7, Lׅ/oc2;->у:I

    .line 133
    .line 134
    invoke-interface {v1}, Lׅ/v5;->B()Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_3

    .line 139
    .line 140
    iget-object v0, p1, Lׅ/a90;->х:Landroid/content/Context;

    .line 141
    .line 142
    iget-object p1, p1, Lׅ/a90;->Н:Lׅ/fd;

    .line 143
    .line 144
    new-instance v1, Lׅ/yc2;

    .line 145
    .line 146
    invoke-virtual {p2}, Lׅ/v80;->В()Lׅ/ls0;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    new-instance v2, Lׅ/y6;

    .line 151
    .line 152
    iget-object v3, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v3, Lׅ/i9;

    .line 155
    .line 156
    iget-object v4, p2, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v4, Ljava/lang/String;

    .line 159
    .line 160
    iget-object p2, p2, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast p2, Ljava/lang/String;

    .line 163
    .line 164
    invoke-direct {v2, v3, v4, p2}, Lׅ/y6;-><init>(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-direct {v1, v0, p1, v2}, Lׅ/yc2;-><init>(Landroid/content/Context;Lׅ/fd;Lׅ/y6;)V

    .line 168
    .line 169
    .line 170
    iput-object v1, v7, Lׅ/oc2;->К:Lׅ/yc2;

    .line 171
    .line 172
    return-void

    .line 173
    :cond_3
    iput-object v0, v7, Lׅ/oc2;->К:Lׅ/yc2;

    .line 174
    .line 175
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/oc2;->A:Ljava/util/LinkedList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Lׅ/vc2;

    .line 20
    .line 21
    iget-object v5, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 22
    .line 23
    check-cast v5, Lׅ/ed;

    .line 24
    .line 25
    invoke-virtual {v5}, Lׅ/ed;->H()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-nez v5, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-virtual {p0, v4}, Lׅ/oc2;->х(Lׅ/vc2;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    invoke-virtual {v1, v4}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    return-void
.end method

.method public final B(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/oc2;->H:Lcom/google/android/gms/common/ConnectionResult;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, Lׅ/oc2;->K:Z

    .line 13
    .line 14
    iget-object v2, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 15
    .line 16
    check-cast v2, Lׅ/ed;

    .line 17
    .line 18
    iget-object v2, v2, Lׅ/ed;->В:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/oc2;->X:Lׅ/ka1;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v5, "The connection to Google Play services was lost"

    .line 28
    .line 29
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    if-ne p1, v1, :cond_0

    .line 33
    .line 34
    const-string p1, " due to service disconnection."

    .line 35
    .line 36
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v5, 0x3

    .line 41
    if-ne p1, v5, :cond_1

    .line 42
    .line 43
    const-string p1, " due to dead object exception."

    .line 44
    .line 45
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    if-eqz v2, :cond_2

    .line 49
    .line 50
    const-string p1, " Last reason for disconnect: "

    .line 51
    .line 52
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance v2, Lcom/google/android/gms/common/api/Status;

    .line 63
    .line 64
    const/16 v4, 0x14

    .line 65
    .line 66
    invoke-direct {v2, v4, p1, v0, v0}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v1, v2}, Lׅ/ka1;->C(ZLcom/google/android/gms/common/api/Status;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 73
    .line 74
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 75
    .line 76
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 77
    .line 78
    const/16 v2, 0x9

    .line 79
    .line 80
    invoke-static {v1, v2, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const-wide/16 v3, 0x1388

    .line 85
    .line 86
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 87
    .line 88
    .line 89
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 90
    .line 91
    const/16 v2, 0xb

    .line 92
    .line 93
    invoke-static {v1, v2, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const-wide/32 v2, 0x1d4c0

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, p1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 101
    .line 102
    .line 103
    iget-object p1, v0, Lׅ/a90;->X:Lׅ/ka1;

    .line 104
    .line 105
    iget-object p1, p1, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p1, Landroid/util/SparseIntArray;

    .line 108
    .line 109
    monitor-enter p1

    .line 110
    :try_start_0
    invoke-virtual {p1}, Landroid/util/SparseIntArray;->clear()V

    .line 111
    .line 112
    .line 113
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    iget-object p1, p0, Lׅ/oc2;->y:Ljava/util/HashMap;

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_3

    .line 129
    .line 130
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Lׅ/xc2;

    .line 135
    .line 136
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    return-void

    .line 141
    :catchall_0
    move-exception v0

    .line 142
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    throw v0
.end method

.method public final G(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final H()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lׅ/a90;->Р:Lcom/google/android/gms/common/api/Status;

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lׅ/oc2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lׅ/oc2;->X:Lׅ/ka1;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v2, v3, v1}, Lׅ/ka1;->C(ZLcom/google/android/gms/common/api/Status;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lׅ/oc2;->y:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-array v2, v3, [Lׅ/xl0;

    .line 29
    .line 30
    invoke-interface {v1, v2}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, [Lׅ/xl0;

    .line 35
    .line 36
    array-length v2, v1

    .line 37
    :goto_0
    if-ge v3, v2, :cond_0

    .line 38
    .line 39
    aget-object v4, v1, v3

    .line 40
    .line 41
    new-instance v5, Lׅ/ed2;

    .line 42
    .line 43
    new-instance v6, Lׅ/b02;

    .line 44
    .line 45
    invoke-direct {v6}, Lׅ/b02;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-direct {v5, v4, v6}, Lׅ/ed2;-><init>(Lׅ/xl0;Lׅ/b02;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v5}, Lׅ/oc2;->Н(Lׅ/vc2;)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance v1, Lcom/google/android/gms/common/ConnectionResult;

    .line 58
    .line 59
    const/4 v2, 0x4

    .line 60
    invoke-direct {v1, v2}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1}, Lׅ/oc2;->y(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 67
    .line 68
    check-cast v1, Lׅ/ed;

    .line 69
    .line 70
    invoke-virtual {v1}, Lׅ/ed;->H()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_1

    .line 75
    .line 76
    new-instance v1, Lׅ/xz1;

    .line 77
    .line 78
    const/4 v2, 0x7

    .line 79
    invoke-direct {v1, v2, p0}, Lׅ/xz1;-><init>(ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance v2, Lׅ/t0;

    .line 83
    .line 84
    const/16 v3, 0x1b

    .line 85
    .line 86
    invoke-direct {v2, v3, v1}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 90
    .line 91
    .line 92
    :cond_1
    return-void
.end method

.method public final K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v1}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/oc2;->К:Lׅ/yc2;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v1, Lׅ/yc2;->у:Lׅ/uu1;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast v1, Lׅ/ed;

    .line 17
    .line 18
    invoke-virtual {v1}, Lׅ/ed;->A()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 22
    .line 23
    iget-object v1, v1, Lׅ/a90;->Н:Lׅ/fd;

    .line 24
    .line 25
    invoke-static {v1}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput-object v1, p0, Lׅ/oc2;->H:Lcom/google/android/gms/common/ConnectionResult;

    .line 30
    .line 31
    iget-object v2, v0, Lׅ/a90;->X:Lׅ/ka1;

    .line 32
    .line 33
    iget-object v2, v2, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Landroid/util/SparseIntArray;

    .line 36
    .line 37
    monitor-enter v2

    .line 38
    :try_start_0
    invoke-virtual {v2}, Landroid/util/SparseIntArray;->clear()V

    .line 39
    .line 40
    .line 41
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    invoke-virtual {p0, p1}, Lׅ/oc2;->y(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 46
    .line 47
    instance-of v2, v2, Lׅ/kd2;

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    iget v2, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 53
    .line 54
    const/16 v4, 0x18

    .line 55
    .line 56
    if-eq v2, v4, :cond_1

    .line 57
    .line 58
    iput-boolean v3, v0, Lׅ/a90;->B:Z

    .line 59
    .line 60
    iget-object v2, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 61
    .line 62
    const/16 v4, 0x13

    .line 63
    .line 64
    invoke-virtual {v2, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const-wide/32 v5, 0x493e0

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v4, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    iget v2, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 75
    .line 76
    const/4 v4, 0x4

    .line 77
    if-ne v2, v4, :cond_2

    .line 78
    .line 79
    sget-object p1, Lׅ/a90;->P:Lcom/google/android/gms/common/api/Status;

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Lׅ/oc2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_2
    const/16 v4, 0x19

    .line 86
    .line 87
    if-ne v2, v4, :cond_3

    .line 88
    .line 89
    iget-object p2, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 90
    .line 91
    invoke-static {p2, p1}, Lׅ/a90;->А(Lׅ/y5;Lcom/google/android/gms/common/ConnectionResult;)Lcom/google/android/gms/common/api/Status;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p0, p1}, Lׅ/oc2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    iget-object v2, p0, Lׅ/oc2;->A:Ljava/util/LinkedList;

    .line 100
    .line 101
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-eqz v4, :cond_4

    .line 106
    .line 107
    iput-object p1, p0, Lׅ/oc2;->H:Lcom/google/android/gms/common/ConnectionResult;

    .line 108
    .line 109
    return-void

    .line 110
    :cond_4
    if-eqz p2, :cond_5

    .line 111
    .line 112
    iget-object p1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 113
    .line 114
    invoke-static {p1}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 115
    .line 116
    .line 117
    const/4 p1, 0x0

    .line 118
    invoke-virtual {p0, v1, p2, p1}, Lׅ/oc2;->Х(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_5
    iget-boolean p2, v0, Lׅ/a90;->H:Z

    .line 123
    .line 124
    if-eqz p2, :cond_a

    .line 125
    .line 126
    iget-object p2, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 127
    .line 128
    invoke-static {p2, p1}, Lׅ/a90;->А(Lׅ/y5;Lcom/google/android/gms/common/ConnectionResult;)Lcom/google/android/gms/common/api/Status;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {p0, v4, v1, v3}, Lׅ/oc2;->Х(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    if-eqz v1, :cond_6

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_6
    invoke-virtual {p0, p1}, Lׅ/oc2;->А(Lcom/google/android/gms/common/ConnectionResult;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-nez v1, :cond_9

    .line 147
    .line 148
    iget v1, p0, Lׅ/oc2;->у:I

    .line 149
    .line 150
    invoke-virtual {v0, p1, v1}, Lׅ/a90;->Х(Lcom/google/android/gms/common/ConnectionResult;I)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-nez v1, :cond_9

    .line 155
    .line 156
    iget v1, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 157
    .line 158
    const/16 v2, 0x12

    .line 159
    .line 160
    if-ne v1, v2, :cond_7

    .line 161
    .line 162
    iput-boolean v3, p0, Lׅ/oc2;->K:Z

    .line 163
    .line 164
    :cond_7
    iget-boolean v1, p0, Lׅ/oc2;->K:Z

    .line 165
    .line 166
    if-eqz v1, :cond_8

    .line 167
    .line 168
    iget-object p1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 169
    .line 170
    const/16 v0, 0x9

    .line 171
    .line 172
    invoke-static {p1, v0, p2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    const-wide/16 v0, 0x1388

    .line 177
    .line 178
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :cond_8
    invoke-static {p2, p1}, Lׅ/a90;->А(Lׅ/y5;Lcom/google/android/gms/common/ConnectionResult;)Lcom/google/android/gms/common/api/Status;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p0, p1}, Lׅ/oc2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 187
    .line 188
    .line 189
    :cond_9
    :goto_0
    return-void

    .line 190
    :cond_a
    iget-object p2, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 191
    .line 192
    invoke-static {p2, p1}, Lׅ/a90;->А(Lׅ/y5;Lcom/google/android/gms/common/ConnectionResult;)Lcom/google/android/gms/common/api/Status;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p0, p1}, Lׅ/oc2;->X(Lcom/google/android/gms/common/api/Status;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :catchall_0
    move-exception p1

    .line 201
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 202
    throw p1
.end method

.method public final X(Lcom/google/android/gms/common/api/Status;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, p1, v0, v1}, Lׅ/oc2;->Х(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/oc2;->В()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v1, Lׅ/t0;

    .line 20
    .line 21
    const/16 v2, 0x1a

    .line 22
    .line 23
    invoke-direct {v1, v2, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final x()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    const/16 v2, 0xc

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 8
    .line 9
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-wide v3, v0, Lׅ/a90;->В:J

    .line 17
    .line 18
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final y(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oc2;->x:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    sget-object v0, Lcom/google/android/gms/common/ConnectionResult;->y:Lcom/google/android/gms/common/ConnectionResult;

    .line 20
    .line 21
    invoke-static {p1, v0}, Lׅ/mr;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 28
    .line 29
    check-cast p1, Lׅ/ed;

    .line 30
    .line 31
    invoke-virtual {p1}, Lׅ/ed;->H()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object p1, p1, Lׅ/ed;->B:Lׅ/ev0;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 43
    .line 44
    const-string v0, "Failed to connect when checking package"

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 51
    throw p1

    .line 52
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_3
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final А(Lcom/google/android/gms/common/ConnectionResult;)Z
    .locals 1

    .line 1
    sget-object p1, Lׅ/a90;->р:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    monitor-exit p1

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    throw v0
.end method

.method public final В()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/a90;->Н:Lׅ/fd;

    .line 6
    .line 7
    invoke-static {v2}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-object v2, p0, Lׅ/oc2;->H:Lcom/google/android/gms/common/ConnectionResult;

    .line 12
    .line 13
    sget-object v2, Lcom/google/android/gms/common/ConnectionResult;->y:Lcom/google/android/gms/common/ConnectionResult;

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lׅ/oc2;->y(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 16
    .line 17
    .line 18
    iget-boolean v2, p0, Lׅ/oc2;->K:Z

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    iget-object v1, v1, Lׅ/a90;->Н:Lׅ/fd;

    .line 23
    .line 24
    const/16 v2, 0xb

    .line 25
    .line 26
    iget-object v3, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    const/16 v2, 0x9

    .line 32
    .line 33
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-boolean v1, p0, Lׅ/oc2;->K:Z

    .line 38
    .line 39
    :cond_0
    iget-object v1, p0, Lׅ/oc2;->y:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lׅ/xc2;

    .line 60
    .line 61
    iget-object v2, v2, Lׅ/xc2;->В:Lׅ/k32;

    .line 62
    .line 63
    iget-object v3, v2, Lׅ/k32;->X:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v3, [Lcom/google/android/gms/common/Feature;

    .line 66
    .line 67
    invoke-virtual {p0, v3}, Lׅ/oc2;->у([Lcom/google/android/gms/common/Feature;)Lcom/google/android/gms/common/Feature;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    :try_start_0
    new-instance v3, Lׅ/b02;

    .line 78
    .line 79
    invoke-direct {v3}, Lׅ/b02;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v2, v2, Lׅ/k32;->x:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, Lׅ/qb1;

    .line 85
    .line 86
    iget-object v2, v2, Lׅ/qb1;->В:Lׅ/xz1;

    .line 87
    .line 88
    invoke-virtual {v2, v0, v3}, Lׅ/xz1;->accept(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catch_0
    move-exception v2

    .line 93
    goto :goto_1

    .line 94
    :catch_1
    move-exception v2

    .line 95
    :goto_1
    const-string v3, "GoogleApiManager"

    .line 96
    .line 97
    const-string v4, "Failed to register listener on re-connection."

    .line 98
    .line 99
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 100
    .line 101
    .line 102
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catch_2
    const/4 v1, 0x3

    .line 107
    invoke-virtual {p0, v1}, Lׅ/oc2;->О(I)V

    .line 108
    .line 109
    .line 110
    const-string v1, "DeadObjectException thrown while calling register listener method."

    .line 111
    .line 112
    check-cast v0, Lׅ/ed;

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_2
    invoke-virtual {p0}, Lׅ/oc2;->A()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Lׅ/oc2;->x()V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final К(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    new-instance v5, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    add-int/lit8 v3, v3, 0x19

    .line 33
    .line 34
    add-int/2addr v3, v4

    .line 35
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 36
    .line 37
    .line 38
    const-string v3, "onSignInFailed for "

    .line 39
    .line 40
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, " with "

    .line 47
    .line 48
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v0, Lׅ/ed;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-virtual {p0, p1, v0}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final Н(Lׅ/vc2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 9
    .line 10
    check-cast v0, Lׅ/ed;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/ed;->H()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lׅ/oc2;->A:Ljava/util/LinkedList;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lׅ/oc2;->х(Lׅ/vc2;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/oc2;->x()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lׅ/oc2;->H:Lcom/google/android/gms/common/ConnectionResult;

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iget v0, p1, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p1, Lcom/google/android/gms/common/ConnectionResult;->X:Landroid/app/PendingIntent;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p0, p1, v0}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    invoke-virtual {p0}, Lׅ/oc2;->Р()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final О(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lׅ/oc2;->B(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v1, Lׅ/cj;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v1, p1, v2, p0}, Lׅ/cj;-><init>(IILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final Р()V
    .locals 15

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v1}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const-string v1, " is not available: "

    .line 9
    .line 10
    const-string v2, "The service for "

    .line 11
    .line 12
    iget-object v3, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 13
    .line 14
    move-object v4, v3

    .line 15
    check-cast v4, Lׅ/ed;

    .line 16
    .line 17
    invoke-virtual {v4}, Lׅ/ed;->H()Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-nez v5, :cond_6

    .line 22
    .line 23
    invoke-virtual {v4}, Lׅ/ed;->Р()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_0

    .line 28
    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_0
    const/16 v5, 0xa

    .line 32
    .line 33
    :try_start_0
    iget-object v6, v0, Lׅ/a90;->X:Lׅ/ka1;

    .line 34
    .line 35
    iget-object v7, v0, Lׅ/a90;->х:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v6, v7, v3}, Lׅ/ka1;->о(Landroid/content/Context;Lׅ/v5;)I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    const/4 v7, 0x0

    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    new-instance v0, Lcom/google/android/gms/common/ConnectionResult;

    .line 45
    .line 46
    invoke-direct {v0, v6, v7}, Lcom/google/android/gms/common/ConnectionResult;-><init>(ILandroid/app/PendingIntent;)V

    .line 47
    .line 48
    .line 49
    const-string v4, "GoogleApiManager"

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v0}, Lcom/google/android/gms/common/ConnectionResult;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    add-int/lit8 v8, v8, 0x23

    .line 68
    .line 69
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    add-int/2addr v8, v9

    .line 74
    new-instance v9, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {v4, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0, v7}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :catch_0
    move-exception v0

    .line 103
    goto/16 :goto_2

    .line 104
    .line 105
    :cond_1
    new-instance v1, Lׅ/sx1;

    .line 106
    .line 107
    iget-object v2, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 108
    .line 109
    invoke-direct {v1, v0, v3, v2}, Lׅ/sx1;-><init>(Lׅ/a90;Lׅ/v5;Lׅ/y5;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v3}, Lׅ/v5;->B()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    const/4 v2, 0x2

    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    iget-object v13, p0, Lׅ/oc2;->К:Lׅ/yc2;

    .line 120
    .line 121
    invoke-static {v13}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, v13, Lׅ/yc2;->у:Lׅ/uu1;

    .line 125
    .line 126
    if-eqz v0, :cond_2

    .line 127
    .line 128
    check-cast v0, Lׅ/ed;

    .line 129
    .line 130
    invoke-virtual {v0}, Lׅ/ed;->A()V

    .line 131
    .line 132
    .line 133
    :cond_2
    iget-object v11, v13, Lׅ/yc2;->y:Lׅ/y6;

    .line 134
    .line 135
    invoke-static {v13}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iput-object v0, v11, Lׅ/y6;->Х:Ljava/io/Serializable;

    .line 144
    .line 145
    iget-object v8, v13, Lׅ/yc2;->X:Lׅ/lc2;

    .line 146
    .line 147
    iget-object v9, v13, Lׅ/yc2;->х:Landroid/content/Context;

    .line 148
    .line 149
    iget-object v0, v13, Lׅ/yc2;->Х:Landroid/os/Handler;

    .line 150
    .line 151
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    iget-object v3, v11, Lׅ/y6;->х:Ljava/lang/Object;

    .line 156
    .line 157
    move-object v12, v3

    .line 158
    check-cast v12, Lׅ/vu1;

    .line 159
    .line 160
    move-object v14, v13

    .line 161
    invoke-virtual/range {v8 .. v14}, Lׅ/lc2;->В(Landroid/content/Context;Landroid/os/Looper;Lׅ/y6;Ljava/lang/Object;Lׅ/y80;Lׅ/z80;)Lׅ/v5;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    check-cast v3, Lׅ/uu1;

    .line 166
    .line 167
    iput-object v3, v13, Lׅ/yc2;->у:Lׅ/uu1;

    .line 168
    .line 169
    iput-object v1, v13, Lׅ/yc2;->К:Lׅ/sx1;

    .line 170
    .line 171
    iget-object v3, v13, Lׅ/yc2;->x:Ljava/util/Set;

    .line 172
    .line 173
    if-eqz v3, :cond_4

    .line 174
    .line 175
    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    if-eqz v3, :cond_3

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_3
    iget-object v0, v13, Lׅ/yc2;->у:Lׅ/uu1;

    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 185
    .line 186
    .line 187
    new-instance v3, Lׅ/z4;

    .line 188
    .line 189
    const/16 v6, 0xc

    .line 190
    .line 191
    invoke-direct {v3, v6, v0}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iput-object v3, v0, Lׅ/ed;->у:Lׅ/dd;

    .line 195
    .line 196
    invoke-virtual {v0, v2, v7}, Lׅ/ed;->о(ILandroid/os/IInterface;)V

    .line 197
    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_4
    :goto_0
    new-instance v3, Lׅ/t0;

    .line 201
    .line 202
    const/16 v6, 0x1c

    .line 203
    .line 204
    invoke-direct {v3, v6, v13}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 208
    .line 209
    .line 210
    :cond_5
    :goto_1
    :try_start_1
    iput-object v1, v4, Lׅ/ed;->у:Lׅ/dd;

    .line 211
    .line 212
    invoke-virtual {v4, v2, v7}, Lׅ/ed;->о(ILandroid/os/IInterface;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :catch_1
    move-exception v0

    .line 217
    new-instance v1, Lcom/google/android/gms/common/ConnectionResult;

    .line 218
    .line 219
    invoke-direct {v1, v5}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0, v1, v0}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 223
    .line 224
    .line 225
    return-void

    .line 226
    :goto_2
    new-instance v1, Lcom/google/android/gms/common/ConnectionResult;

    .line 227
    .line 228
    invoke-direct {v1, v5}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0, v1, v0}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 232
    .line 233
    .line 234
    :cond_6
    :goto_3
    return-void
.end method

.method public final Х(Lcom/google/android/gms/common/api/Status;Ljava/lang/Exception;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/vp0;->X(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x1

    .line 15
    :goto_0
    if-eqz p2, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :cond_1
    if-eq v2, v0, :cond_6

    .line 19
    .line 20
    iget-object v0, p0, Lׅ/oc2;->A:Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_5

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lׅ/vc2;

    .line 37
    .line 38
    if-eqz p3, :cond_3

    .line 39
    .line 40
    iget v2, v1, Lׅ/vc2;->В:I

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    if-ne v2, v3, :cond_2

    .line 44
    .line 45
    :cond_3
    if-eqz p1, :cond_4

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Lׅ/vc2;->А(Lcom/google/android/gms/common/api/Status;)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    invoke-virtual {v1, p2}, Lׅ/vc2;->A(Ljava/lang/Exception;)V

    .line 52
    .line 53
    .line 54
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_5
    return-void

    .line 59
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    const-string p2, "Status XOR exception should be null"

    .line 62
    .line 63
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public final у([Lcom/google/android/gms/common/Feature;)Lcom/google/android/gms/common/Feature;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_6

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_4

    .line 8
    :cond_0
    iget-object v1, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 9
    .line 10
    check-cast v1, Lׅ/ed;

    .line 11
    .line 12
    iget-object v1, v1, Lׅ/ed;->C:Lcom/google/android/gms/common/internal/zzj;

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object v1, v1, Lcom/google/android/gms/common/internal/zzj;->A:[Lcom/google/android/gms/common/Feature;

    .line 19
    .line 20
    :goto_0
    const/4 v2, 0x0

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    new-array v1, v2, [Lcom/google/android/gms/common/Feature;

    .line 24
    .line 25
    :cond_2
    new-instance v3, Lׅ/h9;

    .line 26
    .line 27
    array-length v4, v1

    .line 28
    invoke-direct {v3, v4}, Lׅ/wu1;-><init>(I)V

    .line 29
    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    :goto_1
    array-length v5, v1

    .line 33
    if-ge v4, v5, :cond_3

    .line 34
    .line 35
    aget-object v5, v1, v4

    .line 36
    .line 37
    iget-object v6, v5, Lcom/google/android/gms/common/Feature;->B:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v5}, Lcom/google/android/gms/common/Feature;->В()J

    .line 40
    .line 41
    .line 42
    move-result-wide v7

    .line 43
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v3, v6, v5}, Lׅ/wu1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    add-int/lit8 v4, v4, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    array-length v1, p1

    .line 54
    :goto_2
    if-ge v2, v1, :cond_6

    .line 55
    .line 56
    aget-object v4, p1, v2

    .line 57
    .line 58
    iget-object v5, v4, Lcom/google/android/gms/common/Feature;->B:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v3, v5}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, Ljava/lang/Long;

    .line 65
    .line 66
    if-eqz v5, :cond_5

    .line 67
    .line 68
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v5

    .line 72
    invoke-virtual {v4}, Lcom/google/android/gms/common/Feature;->В()J

    .line 73
    .line 74
    .line 75
    move-result-wide v7

    .line 76
    cmp-long v9, v5, v7

    .line 77
    .line 78
    if-gez v9, :cond_4

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_5
    :goto_3
    return-object v4

    .line 85
    :cond_6
    :goto_4
    return-object v0
.end method

.method public final х(Lׅ/vc2;)Z
    .locals 10

    .line 1
    const-string v0, "DeadObjectException thrown while running ApiCallRunner."

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz p1, :cond_5

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Lׅ/vc2;->В(Lׅ/oc2;)[Lcom/google/android/gms/common/Feature;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {p0, v2}, Lׅ/oc2;->у([Lcom/google/android/gms/common/Feature;)Lcom/google/android/gms/common/Feature;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    iget-object v2, p0, Lׅ/oc2;->X:Lׅ/ka1;

    .line 17
    .line 18
    iget-object v3, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 19
    .line 20
    invoke-interface {v3}, Lׅ/v5;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    invoke-virtual {p1, v2, v4}, Lׅ/vc2;->х(Lׅ/ka1;Z)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p1, p0}, Lׅ/vc2;->Х(Lׅ/oc2;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return v1

    .line 31
    :catch_0
    invoke-virtual {p0, v1}, Lׅ/oc2;->О(I)V

    .line 32
    .line 33
    .line 34
    check-cast v3, Lׅ/ed;

    .line 35
    .line 36
    invoke-virtual {v3, v0}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_0
    iget-object v0, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v3, v2, Lcom/google/android/gms/common/Feature;->B:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/google/android/gms/common/Feature;->В()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    add-int/lit8 v6, v6, 0x35

    .line 65
    .line 66
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    add-int/2addr v6, v7

    .line 75
    const/4 v7, 0x2

    .line 76
    add-int/2addr v6, v7

    .line 77
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    new-instance v9, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    add-int/2addr v6, v8

    .line 84
    add-int/2addr v6, v7

    .line 85
    invoke-direct {v9, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 86
    .line 87
    .line 88
    const-string v6, " could not execute call because it requires feature ("

    .line 89
    .line 90
    const-string v8, ", "

    .line 91
    .line 92
    invoke-static {v9, v0, v6, v3, v8}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v0, ")."

    .line 99
    .line 100
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const-string v3, "GoogleApiManager"

    .line 108
    .line 109
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lׅ/oc2;->P:Lׅ/a90;

    .line 113
    .line 114
    iget-boolean v4, v0, Lׅ/a90;->H:Z

    .line 115
    .line 116
    if-eqz v4, :cond_4

    .line 117
    .line 118
    invoke-virtual {p1, p0}, Lׅ/vc2;->B(Lׅ/oc2;)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_4

    .line 123
    .line 124
    iget-object p1, p0, Lׅ/oc2;->Х:Lׅ/y5;

    .line 125
    .line 126
    new-instance v1, Lׅ/pc2;

    .line 127
    .line 128
    invoke-direct {v1, p1, v2}, Lׅ/pc2;-><init>(Lׅ/y5;Lcom/google/android/gms/common/Feature;)V

    .line 129
    .line 130
    .line 131
    iget-object p1, p0, Lׅ/oc2;->Н:Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    const-wide/16 v5, 0x1388

    .line 138
    .line 139
    const/16 v8, 0xf

    .line 140
    .line 141
    if-ltz v4, :cond_1

    .line 142
    .line 143
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Lׅ/pc2;

    .line 148
    .line 149
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 150
    .line 151
    invoke-virtual {v1, v8, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 155
    .line 156
    invoke-static {v1, v8, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    iget-object v0, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 161
    .line 162
    invoke-virtual {v0, p1, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 163
    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_1
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    iget-object p1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 171
    .line 172
    invoke-static {p1, v8, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    iget-object v4, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 177
    .line 178
    invoke-virtual {v4, p1, v5, v6}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 179
    .line 180
    .line 181
    iget-object p1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 182
    .line 183
    const/16 v4, 0x10

    .line 184
    .line 185
    invoke-static {p1, v4, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iget-object v1, v0, Lׅ/a90;->Н:Lׅ/fd;

    .line 190
    .line 191
    const-wide/32 v4, 0x1d4c0

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, p1, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 195
    .line 196
    .line 197
    new-instance p1, Lcom/google/android/gms/common/ConnectionResult;

    .line 198
    .line 199
    const/4 v1, 0x0

    .line 200
    invoke-direct {p1, v7, v1}, Lcom/google/android/gms/common/ConnectionResult;-><init>(ILandroid/app/PendingIntent;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, p1}, Lׅ/oc2;->А(Lcom/google/android/gms/common/ConnectionResult;)Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    const-string v4, ", version: "

    .line 208
    .line 209
    if-nez v1, :cond_2

    .line 210
    .line 211
    iget v1, p0, Lׅ/oc2;->у:I

    .line 212
    .line 213
    invoke-virtual {v0, p1, v1}, Lׅ/a90;->Х(Lcom/google/android/gms/common/ConnectionResult;I)Z

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    if-eqz p1, :cond_3

    .line 218
    .line 219
    iget-object p1, v2, Lcom/google/android/gms/common/Feature;->B:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v2}, Lcom/google/android/gms/common/Feature;->В()J

    .line 222
    .line 223
    .line 224
    move-result-wide v0

    .line 225
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    add-int/lit8 v2, v2, 0x37

    .line 238
    .line 239
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    new-instance v6, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    add-int/2addr v2, v5

    .line 246
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 247
    .line 248
    .line 249
    const-string v2, "Notification displayed for missing feature: "

    .line 250
    .line 251
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v6, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 268
    .line 269
    .line 270
    goto :goto_0

    .line 271
    :cond_2
    iget-object p1, v2, Lcom/google/android/gms/common/Feature;->B:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {v2}, Lcom/google/android/gms/common/Feature;->В()J

    .line 274
    .line 275
    .line 276
    move-result-wide v0

    .line 277
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    add-int/lit8 v2, v2, 0x3d

    .line 290
    .line 291
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    new-instance v6, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    add-int/2addr v2, v5

    .line 298
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 299
    .line 300
    .line 301
    const-string v2, "A dialog should be displayed for missing feature: "

    .line 302
    .line 303
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v6, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 320
    .line 321
    .line 322
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 323
    return p1

    .line 324
    :cond_4
    new-instance v0, Lׅ/v42;

    .line 325
    .line 326
    invoke-direct {v0, v2}, Lׅ/v42;-><init>(Lcom/google/android/gms/common/Feature;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p1, v0}, Lׅ/vc2;->A(Ljava/lang/Exception;)V

    .line 330
    .line 331
    .line 332
    return v1

    .line 333
    :cond_5
    iget-object v2, p0, Lׅ/oc2;->X:Lׅ/ka1;

    .line 334
    .line 335
    iget-object v3, p0, Lׅ/oc2;->х:Lׅ/v5;

    .line 336
    .line 337
    invoke-interface {v3}, Lׅ/v5;->B()Z

    .line 338
    .line 339
    .line 340
    move-result v4

    .line 341
    invoke-virtual {p1, v2, v4}, Lׅ/vc2;->х(Lׅ/ka1;Z)V

    .line 342
    .line 343
    .line 344
    :try_start_1
    invoke-virtual {p1, p0}, Lׅ/vc2;->Х(Lׅ/oc2;)V
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_1

    .line 345
    .line 346
    .line 347
    return v1

    .line 348
    :catch_1
    invoke-virtual {p0, v1}, Lׅ/oc2;->О(I)V

    .line 349
    .line 350
    .line 351
    check-cast v3, Lׅ/ed;

    .line 352
    .line 353
    invoke-virtual {v3, v0}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    return v1
.end method
