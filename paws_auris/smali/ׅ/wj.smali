.class public final Lׅ/wj;
.super Lׅ/mp1;
.source "_"


# static fields
.field public static final Н:Lׅ/sn0;


# instance fields
.field public final A:Ljava/util/HashSet;

.field public K:Lׅ/gt2;

.field public final X:Lׅ/di2;

.field public final x:Lׅ/wt2;

.field public y:Lׅ/ui2;

.field public final А:Landroid/content/Context;

.field public К:Lcom/google/android/gms/cast/CastDevice;

.field public final Х:Lcom/google/android/gms/cast/framework/CastOptions;

.field public у:Lׅ/hd1;

.field public final х:Lׅ/dg2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "CastSession"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/wj;->Н:Lׅ/sn0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/di2;Lׅ/wt2;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lׅ/mp1;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lׅ/wj;->A:Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Lׅ/wj;->А:Landroid/content/Context;

    .line 16
    .line 17
    iput-object p4, p0, Lׅ/wj;->Х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 18
    .line 19
    iput-object p5, p0, Lׅ/wj;->X:Lׅ/di2;

    .line 20
    .line 21
    iput-object p6, p0, Lׅ/wj;->x:Lׅ/wt2;

    .line 22
    .line 23
    invoke-virtual {p0}, Lׅ/mp1;->A()Lׅ/pe0;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    new-instance p3, Lׅ/fi2;

    .line 28
    .line 29
    invoke-direct {p3, p0}, Lׅ/fi2;-><init>(Lׅ/wj;)V

    .line 30
    .line 31
    .line 32
    sget-object p5, Lׅ/ye2;->В:Lׅ/sn0;

    .line 33
    .line 34
    const/4 p5, 0x0

    .line 35
    if-nez p2, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :try_start_0
    invoke-static {p1}, Lׅ/ye2;->B(Landroid/content/Context;)Lׅ/pf2;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p4, p2, p3}, Lׅ/pf2;->m0(Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/pe0;Lׅ/fi2;)Lׅ/dg2;

    .line 43
    .line 44
    .line 45
    move-result-object p5
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lׅ/sv0; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    goto :goto_0

    .line 49
    :catch_1
    move-exception p1

    .line 50
    :goto_0
    sget-object p2, Lׅ/ye2;->В:Lׅ/sn0;

    .line 51
    .line 52
    const-class p3, Lׅ/pf2;

    .line 53
    .line 54
    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    const/4 p4, 0x2

    .line 59
    new-array p4, p4, [Ljava/lang/Object;

    .line 60
    .line 61
    const-string p6, "newCastSessionImpl"

    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    aput-object p6, p4, v0

    .line 65
    .line 66
    const/4 p6, 0x1

    .line 67
    aput-object p3, p4, p6

    .line 68
    .line 69
    const-string p3, "Unable to call %s on %s."

    .line 70
    .line 71
    invoke-virtual {p2, p1, p3, p4}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    iput-object p5, p0, Lׅ/wj;->х:Lׅ/dg2;

    .line 75
    .line 76
    return-void
.end method

.method public static X(Lׅ/wj;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/wj;->x:Lׅ/wt2;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/wt2;->р:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    iput-boolean v1, v0, Lׅ/wt2;->р:Z

    .line 11
    .line 12
    iget-object v3, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 13
    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    iget-object v4, v0, Lׅ/wt2;->Н:Lׅ/fk;

    .line 17
    .line 18
    invoke-static {}, Lׅ/uh;->у()V

    .line 19
    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    iget-object v3, v3, Lׅ/hd1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 24
    .line 25
    invoke-virtual {v3, v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v3, v0, Lׅ/wt2;->А:Lׅ/di2;

    .line 29
    .line 30
    invoke-virtual {v3, v2}, Lׅ/di2;->i0(Lׅ/ft0;)V

    .line 31
    .line 32
    .line 33
    iget-object v3, v0, Lׅ/wt2;->x:Lׅ/dn;

    .line 34
    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    invoke-virtual {v3}, Lׅ/dn;->X()V

    .line 38
    .line 39
    .line 40
    iput-object v2, v3, Lׅ/dn;->y:Ljava/lang/Object;

    .line 41
    .line 42
    :cond_2
    iget-object v3, v0, Lׅ/wt2;->y:Lׅ/dn;

    .line 43
    .line 44
    if-eqz v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v3}, Lׅ/dn;->X()V

    .line 47
    .line 48
    .line 49
    iput-object v2, v3, Lׅ/dn;->y:Ljava/lang/Object;

    .line 50
    .line 51
    :cond_3
    iget-object v3, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 52
    .line 53
    if-eqz v3, :cond_4

    .line 54
    .line 55
    invoke-virtual {v3, v2, v2}, Lׅ/ft0;->E(Lׅ/ys0;Landroid/os/Handler;)V

    .line 56
    .line 57
    .line 58
    iget-object v3, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 59
    .line 60
    new-instance v4, Landroid/os/Bundle;

    .line 61
    .line 62
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v5, Landroid/support/v4/media/MediaMetadataCompat;

    .line 66
    .line 67
    invoke-direct {v5, v4}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v5}, Lׅ/ft0;->F(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1, v2}, Lׅ/wt2;->К(ILcom/google/android/gms/cast/MediaInfo;)V

    .line 74
    .line 75
    .line 76
    :cond_4
    iget-object v3, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 77
    .line 78
    if-eqz v3, :cond_5

    .line 79
    .line 80
    invoke-virtual {v3, v1}, Lׅ/ft0;->z(Z)V

    .line 81
    .line 82
    .line 83
    iget-object v1, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 84
    .line 85
    invoke-virtual {v1}, Lׅ/ft0;->u()V

    .line 86
    .line 87
    .line 88
    iput-object v2, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 89
    .line 90
    :cond_5
    iput-object v2, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 91
    .line 92
    iput-object v2, v0, Lׅ/wt2;->Р:Lcom/google/android/gms/cast/CastDevice;

    .line 93
    .line 94
    invoke-virtual {v0}, Lׅ/wt2;->y()V

    .line 95
    .line 96
    .line 97
    if-nez p1, :cond_6

    .line 98
    .line 99
    invoke-virtual {v0}, Lׅ/wt2;->у()V

    .line 100
    .line 101
    .line 102
    :cond_6
    :goto_0
    iget-object p1, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 103
    .line 104
    if-eqz p1, :cond_7

    .line 105
    .line 106
    invoke-virtual {p1}, Lׅ/ui2;->y()Lׅ/kx0;

    .line 107
    .line 108
    .line 109
    iput-object v2, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 110
    .line 111
    :cond_7
    iput-object v2, p0, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 112
    .line 113
    iget-object p1, p0, Lׅ/wj;->у:Lׅ/hd1;

    .line 114
    .line 115
    if-eqz p1, :cond_8

    .line 116
    .line 117
    invoke-virtual {p1, v2}, Lׅ/hd1;->о(Lׅ/ui2;)V

    .line 118
    .line 119
    .line 120
    iput-object v2, p0, Lׅ/wj;->у:Lׅ/hd1;

    .line 121
    .line 122
    :cond_8
    return-void
.end method

.method public static x(Lׅ/wj;Ljava/lang/String;Lׅ/kx0;)V
    .locals 7

    .line 1
    sget-object v0, Lׅ/wj;->Н:Lׅ/sn0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/wj;->х:Lׅ/dg2;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    :try_start_0
    invoke-virtual {p2}, Lׅ/kx0;->К()Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/4 v5, 0x5

    .line 15
    if-eqz v4, :cond_3

    .line 16
    .line 17
    invoke-virtual {p2}, Lׅ/kx0;->y()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Lׅ/zr2;

    .line 22
    .line 23
    iget-object v4, p2, Lׅ/zr2;->B:Lcom/google/android/gms/common/api/Status;

    .line 24
    .line 25
    iget v6, v4, Lcom/google/android/gms/common/api/Status;->B:I

    .line 26
    .line 27
    if-gtz v6, :cond_1

    .line 28
    .line 29
    const/4 v6, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v6, 0x0

    .line 32
    :goto_0
    if-eqz v6, :cond_2

    .line 33
    .line 34
    const-string v4, "%s() -> success result"

    .line 35
    .line 36
    new-array v5, v3, [Ljava/lang/Object;

    .line 37
    .line 38
    aput-object p1, v5, v2

    .line 39
    .line 40
    invoke-virtual {v0, v4, v5}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lׅ/hd1;

    .line 44
    .line 45
    new-instance v4, Lׅ/lg2;

    .line 46
    .line 47
    invoke-direct {v4}, Lׅ/lg2;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-direct {p1, v4}, Lׅ/hd1;-><init>(Lׅ/lg2;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lׅ/wj;->у:Lׅ/hd1;

    .line 54
    .line 55
    iget-object v4, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 56
    .line 57
    invoke-virtual {p1, v4}, Lׅ/hd1;->о(Lׅ/ui2;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lׅ/wj;->у:Lׅ/hd1;

    .line 61
    .line 62
    new-instance v4, Lׅ/fk;

    .line 63
    .line 64
    const/4 v5, 0x3

    .line 65
    invoke-direct {v4, v5, p0}, Lׅ/fk;-><init>(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v4}, Lׅ/hd1;->Р(Lׅ/fk;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lׅ/wj;->у:Lׅ/hd1;

    .line 72
    .line 73
    invoke-virtual {p1}, Lׅ/hd1;->O()V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lׅ/wj;->x:Lׅ/wt2;

    .line 77
    .line 78
    iget-object v4, p0, Lׅ/wj;->у:Lׅ/hd1;

    .line 79
    .line 80
    invoke-static {}, Lׅ/uh;->у()V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 84
    .line 85
    invoke-virtual {p1, v4, p0}, Lׅ/wt2;->В(Lׅ/hd1;Lcom/google/android/gms/cast/CastDevice;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, p2, Lׅ/zr2;->A:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 89
    .line 90
    invoke-static {p0}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p2, Lׅ/zr2;->X:Ljava/lang/String;

    .line 94
    .line 95
    iget-object v4, p2, Lׅ/zr2;->x:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v4}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-boolean p2, p2, Lׅ/zr2;->y:Z

    .line 101
    .line 102
    check-cast v1, Lׅ/vf2;

    .line 103
    .line 104
    invoke-virtual {v1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-static {v5, p0}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v5, v4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 118
    .line 119
    .line 120
    const/4 p0, 0x4

    .line 121
    invoke-virtual {v1, p0, v5}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :catch_0
    move-exception p0

    .line 126
    goto :goto_1

    .line 127
    :cond_2
    const-string p0, "%s() -> failure result"

    .line 128
    .line 129
    new-array p2, v3, [Ljava/lang/Object;

    .line 130
    .line 131
    aput-object p1, p2, v2

    .line 132
    .line 133
    invoke-virtual {v0, p0, p2}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget p0, v4, Lcom/google/android/gms/common/api/Status;->B:I

    .line 137
    .line 138
    check-cast v1, Lׅ/vf2;

    .line 139
    .line 140
    invoke-virtual {v1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v5, p1}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_3
    invoke-virtual {p2}, Lׅ/kx0;->X()Ljava/lang/Exception;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    instance-of p1, p0, Lׅ/a6;

    .line 156
    .line 157
    if-eqz p1, :cond_4

    .line 158
    .line 159
    check-cast p0, Lׅ/a6;

    .line 160
    .line 161
    iget-object p0, p0, Lׅ/a6;->B:Lcom/google/android/gms/common/api/Status;

    .line 162
    .line 163
    iget p0, p0, Lcom/google/android/gms/common/api/Status;->B:I

    .line 164
    .line 165
    check-cast v1, Lׅ/vf2;

    .line 166
    .line 167
    invoke-virtual {v1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1, v5, p1}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :cond_4
    check-cast v1, Lׅ/vf2;

    .line 179
    .line 180
    invoke-virtual {v1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    const/16 p1, 0x9ac

    .line 185
    .line 186
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, v5, p0}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :goto_1
    const-class p1, Lׅ/dg2;

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    const/4 p2, 0x2

    .line 200
    new-array p2, p2, [Ljava/lang/Object;

    .line 201
    .line 202
    const-string v1, "methods"

    .line 203
    .line 204
    aput-object v1, p2, v2

    .line 205
    .line 206
    aput-object p1, p2, v3

    .line 207
    .line 208
    const-string p1, "Unable to call %s on %s."

    .line 209
    .line 210
    invoke-virtual {v0, p0, p1, p2}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    return-void
.end method


# virtual methods
.method public final y(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/cast/CastDevice;->К(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez p1, :cond_5

    .line 11
    .line 12
    invoke-static {}, Lׅ/uh;->у()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lׅ/mp1;->В:Lׅ/dh2;

    .line 16
    .line 17
    const-string v3, "Unable to call %s on %s."

    .line 18
    .line 19
    const-class v4, Lׅ/dh2;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    :try_start_0
    check-cast p1, Lׅ/vg2;

    .line 24
    .line 25
    invoke-virtual {p1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    const/16 v6, 0x9

    .line 30
    .line 31
    invoke-virtual {p1, v6, v5}, Lׅ/vc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget v5, Lׅ/jj2;->В:I

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v5, 0x0

    .line 46
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception p1

    .line 51
    sget-object v5, Lׅ/mp1;->B:Lׅ/sn0;

    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    new-array v7, v0, [Ljava/lang/Object;

    .line 58
    .line 59
    const-string v8, "isResuming"

    .line 60
    .line 61
    aput-object v8, v7, v2

    .line 62
    .line 63
    aput-object v6, v7, v1

    .line 64
    .line 65
    invoke-virtual {v5, p1, v3, v7}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    const/4 v5, 0x0

    .line 69
    :goto_1
    if-eqz v5, :cond_3

    .line 70
    .line 71
    iget-object p1, p0, Lׅ/mp1;->В:Lׅ/dh2;

    .line 72
    .line 73
    if-nez p1, :cond_2

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    :try_start_1
    check-cast p1, Lׅ/vg2;

    .line 77
    .line 78
    invoke-virtual {p1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    const/16 v6, 0x869

    .line 83
    .line 84
    invoke-virtual {v5, v6}, Landroid/os/Parcel;->writeInt(I)V

    .line 85
    .line 86
    .line 87
    const/16 v6, 0xf

    .line 88
    .line 89
    invoke-virtual {p1, v6, v5}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :catch_1
    move-exception p1

    .line 94
    sget-object v5, Lׅ/mp1;->B:Lׅ/sn0;

    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    new-array v0, v0, [Ljava/lang/Object;

    .line 101
    .line 102
    const-string v6, "notifyFailedToResumeSession"

    .line 103
    .line 104
    aput-object v6, v0, v2

    .line 105
    .line 106
    aput-object v4, v0, v1

    .line 107
    .line 108
    invoke-virtual {v5, p1, v3, v0}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    iget-object p1, p0, Lׅ/mp1;->В:Lׅ/dh2;

    .line 113
    .line 114
    if-nez p1, :cond_4

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    :try_start_2
    check-cast p1, Lׅ/vg2;

    .line 118
    .line 119
    invoke-virtual {p1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    const/16 v6, 0x867

    .line 124
    .line 125
    invoke-virtual {v5, v6}, Landroid/os/Parcel;->writeInt(I)V

    .line 126
    .line 127
    .line 128
    const/16 v6, 0xc

    .line 129
    .line 130
    invoke-virtual {p1, v6, v5}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :catch_2
    move-exception p1

    .line 135
    sget-object v5, Lׅ/mp1;->B:Lׅ/sn0;

    .line 136
    .line 137
    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    new-array v0, v0, [Ljava/lang/Object;

    .line 142
    .line 143
    const-string v6, "notifyFailedToStartSession"

    .line 144
    .line 145
    aput-object v6, v0, v2

    .line 146
    .line 147
    aput-object v4, v0, v1

    .line 148
    .line 149
    invoke-virtual {v5, p1, v3, v0}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :goto_2
    return-void

    .line 153
    :cond_5
    iget-object p1, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 154
    .line 155
    const/4 v3, 0x0

    .line 156
    if-eqz p1, :cond_6

    .line 157
    .line 158
    invoke-virtual {p1}, Lׅ/ui2;->y()Lׅ/kx0;

    .line 159
    .line 160
    .line 161
    iput-object v3, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 162
    .line 163
    :cond_6
    sget-object p1, Lׅ/wj;->Н:Lׅ/sn0;

    .line 164
    .line 165
    iget-object v4, p0, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 166
    .line 167
    new-array v5, v1, [Ljava/lang/Object;

    .line 168
    .line 169
    aput-object v4, v5, v2

    .line 170
    .line 171
    const-string v4, "Acquiring a connection to Google Play Services for %s"

    .line 172
    .line 173
    invoke-virtual {p1, v4, v5}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    iget-object p1, p0, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 177
    .line 178
    invoke-static {p1}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    new-instance v4, Landroid/os/Bundle;

    .line 182
    .line 183
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 184
    .line 185
    .line 186
    iget-object v5, p0, Lׅ/wj;->Х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 187
    .line 188
    if-nez v5, :cond_7

    .line 189
    .line 190
    move-object v5, v3

    .line 191
    goto :goto_3

    .line 192
    :cond_7
    iget-object v5, v5, Lcom/google/android/gms/cast/framework/CastOptions;->K:Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 193
    .line 194
    :goto_3
    if-nez v5, :cond_8

    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_8
    iget-object v3, v5, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->x:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 198
    .line 199
    :goto_4
    if-eqz v5, :cond_9

    .line 200
    .line 201
    iget-boolean v5, v5, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->y:Z

    .line 202
    .line 203
    if-eqz v5, :cond_9

    .line 204
    .line 205
    const/4 v5, 0x1

    .line 206
    goto :goto_5

    .line 207
    :cond_9
    const/4 v5, 0x0

    .line 208
    :goto_5
    if-eqz v3, :cond_a

    .line 209
    .line 210
    const/4 v3, 0x1

    .line 211
    goto :goto_6

    .line 212
    :cond_a
    const/4 v3, 0x0

    .line 213
    :goto_6
    const-string v6, "com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED"

    .line 214
    .line 215
    invoke-virtual {v4, v6, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 216
    .line 217
    .line 218
    const-string v3, "com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED"

    .line 219
    .line 220
    invoke-virtual {v4, v3, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 221
    .line 222
    .line 223
    iget-object v3, p0, Lׅ/wj;->X:Lׅ/di2;

    .line 224
    .line 225
    const-string v5, "com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED"

    .line 226
    .line 227
    invoke-virtual {v3}, Lׅ/di2;->j0()Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    invoke-virtual {v4, v5, v6}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 232
    .line 233
    .line 234
    const-string v5, "com.google.android.gms.cast.EXTRA_USE_ROUTE_CONNECTION"

    .line 235
    .line 236
    iget-boolean v3, v3, Lׅ/di2;->K:Z

    .line 237
    .line 238
    invoke-virtual {v4, v5, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 239
    .line 240
    .line 241
    new-instance v3, Lׅ/ft0;

    .line 242
    .line 243
    new-instance v5, Lׅ/gw2;

    .line 244
    .line 245
    invoke-direct {v5, p0}, Lׅ/gw2;-><init>(Lׅ/wj;)V

    .line 246
    .line 247
    .line 248
    invoke-direct {v3, p1, v5}, Lׅ/ft0;-><init>(Lcom/google/android/gms/cast/CastDevice;Lׅ/gw2;)V

    .line 249
    .line 250
    .line 251
    iput-object v4, v3, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 252
    .line 253
    new-instance p1, Lׅ/rj;

    .line 254
    .line 255
    invoke-direct {p1, v3}, Lׅ/rj;-><init>(Lׅ/ft0;)V

    .line 256
    .line 257
    .line 258
    iget-object v3, p0, Lׅ/wj;->А:Landroid/content/Context;

    .line 259
    .line 260
    sget v4, Lׅ/uj;->В:I

    .line 261
    .line 262
    new-instance v4, Lׅ/ui2;

    .line 263
    .line 264
    invoke-direct {v4, v3, p1}, Lׅ/ui2;-><init>(Landroid/content/Context;Lׅ/rj;)V

    .line 265
    .line 266
    .line 267
    new-instance p1, Lׅ/vw2;

    .line 268
    .line 269
    invoke-direct {p1, p0}, Lׅ/vw2;-><init>(Lׅ/wj;)V

    .line 270
    .line 271
    .line 272
    iget-object v3, v4, Lׅ/ui2;->f:Ljava/util/List;

    .line 273
    .line 274
    invoke-interface {v3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    iput-object v4, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 278
    .line 279
    iget-object p1, v4, Lׅ/ui2;->К:Lׅ/ri2;

    .line 280
    .line 281
    invoke-virtual {v4, p1}, Lׅ/fa0;->B(Lׅ/of2;)Lׅ/rm0;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    new-instance v3, Lׅ/cd1;

    .line 286
    .line 287
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 288
    .line 289
    .line 290
    new-instance v5, Lׅ/ip1;

    .line 291
    .line 292
    const/16 v6, 0x12

    .line 293
    .line 294
    invoke-direct {v5, v6, v4}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    new-instance v6, Lׅ/qc0;

    .line 298
    .line 299
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 300
    .line 301
    .line 302
    iput v0, v4, Lׅ/ui2;->g:I

    .line 303
    .line 304
    iput-object p1, v3, Lׅ/cd1;->А:Lׅ/rm0;

    .line 305
    .line 306
    iput-object v5, v3, Lׅ/cd1;->В:Lׅ/ip1;

    .line 307
    .line 308
    iput-object v6, v3, Lׅ/cd1;->B:Lׅ/qc0;

    .line 309
    .line 310
    new-array p1, v1, [Lcom/google/android/gms/common/Feature;

    .line 311
    .line 312
    sget-object v0, Lׅ/ch2;->В:Lcom/google/android/gms/common/Feature;

    .line 313
    .line 314
    aput-object v0, p1, v2

    .line 315
    .line 316
    iput-object p1, v3, Lׅ/cd1;->A:[Lcom/google/android/gms/common/Feature;

    .line 317
    .line 318
    const/16 p1, 0x20ec

    .line 319
    .line 320
    iput p1, v3, Lׅ/cd1;->х:I

    .line 321
    .line 322
    iget-object p1, v3, Lׅ/cd1;->А:Lׅ/rm0;

    .line 323
    .line 324
    iget-object p1, p1, Lׅ/rm0;->В:Lׅ/qm0;

    .line 325
    .line 326
    const-string v0, "Key must not be null"

    .line 327
    .line 328
    invoke-static {p1, v0}, Lׅ/uh;->H(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    new-instance v0, Lׅ/l22;

    .line 332
    .line 333
    iget-object v1, v3, Lׅ/cd1;->А:Lׅ/rm0;

    .line 334
    .line 335
    iget-object v2, v3, Lׅ/cd1;->A:[Lcom/google/android/gms/common/Feature;

    .line 336
    .line 337
    iget v5, v3, Lׅ/cd1;->х:I

    .line 338
    .line 339
    invoke-direct {v0, v3, v1, v2, v5}, Lׅ/l22;-><init>(Lׅ/cd1;Lׅ/rm0;[Lcom/google/android/gms/common/Feature;I)V

    .line 340
    .line 341
    .line 342
    new-instance v2, Lׅ/ip1;

    .line 343
    .line 344
    invoke-direct {v2, v3, p1}, Lׅ/ip1;-><init>(Lׅ/cd1;Lׅ/qm0;)V

    .line 345
    .line 346
    .line 347
    iget-object p1, v1, Lׅ/rm0;->В:Lׅ/qm0;

    .line 348
    .line 349
    const-string v1, "Listener has already been released."

    .line 350
    .line 351
    invoke-static {p1, v1}, Lׅ/uh;->H(Ljava/lang/Object;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    iget-object p1, v4, Lׅ/fa0;->у:Lׅ/ka0;

    .line 355
    .line 356
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 357
    .line 358
    .line 359
    new-instance v1, Lׅ/xz1;

    .line 360
    .line 361
    invoke-direct {v1}, Lׅ/xz1;-><init>()V

    .line 362
    .line 363
    .line 364
    invoke-virtual {p1, v1, v5, v4}, Lׅ/ka0;->B(Lׅ/xz1;ILׅ/fa0;)V

    .line 365
    .line 366
    .line 367
    new-instance v3, Lׅ/sd2;

    .line 368
    .line 369
    new-instance v5, Lׅ/ld2;

    .line 370
    .line 371
    invoke-direct {v5, v0, v2}, Lׅ/ld2;-><init>(Lׅ/l22;Lׅ/ip1;)V

    .line 372
    .line 373
    .line 374
    invoke-direct {v3, v5, v1}, Lׅ/sd2;-><init>(Lׅ/ld2;Lׅ/xz1;)V

    .line 375
    .line 376
    .line 377
    iget-object v0, p1, Lׅ/ka0;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 378
    .line 379
    new-instance v1, Lׅ/kd2;

    .line 380
    .line 381
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    invoke-direct {v1, v3, v0, v4}, Lׅ/kd2;-><init>(Lׅ/jd2;ILׅ/fa0;)V

    .line 386
    .line 387
    .line 388
    iget-object p1, p1, Lׅ/ka0;->Н:Lׅ/fd;

    .line 389
    .line 390
    const/16 v0, 0x8

    .line 391
    .line 392
    invoke-virtual {p1, v0, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 397
    .line 398
    .line 399
    return-void
.end method

.method public final Х(D)V
    .locals 3

    .line 1
    invoke-static {}, Lׅ/uh;->у()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/ui2;->Н()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lׅ/lh2;

    .line 31
    .line 32
    invoke-direct {v2, v0, p1, p2}, Lׅ/lh2;-><init>(Lׅ/ui2;D)V

    .line 33
    .line 34
    .line 35
    iput-object v2, v1, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 36
    .line 37
    const/16 p1, 0x20db

    .line 38
    .line 39
    iput p1, v1, Lׅ/wz1;->А:I

    .line 40
    .line 41
    invoke-virtual {v1}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 p2, 0x1

    .line 46
    invoke-virtual {v0, p2, p1}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v2, "Volume cannot be "

    .line 55
    .line 56
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_1
    return-void
.end method

.method public final х(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lׅ/uh;->у()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/wj;->y:Lׅ/ui2;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance p1, Lcom/google/android/gms/common/api/Status;

    .line 9
    .line 10
    const/16 v0, 0x11

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {p1, v0, v1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lcom/google/android/gms/common/ConnectionResult;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lׅ/vx1;

    .line 17
    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Lׅ/vx1;-><init>(Landroid/os/Looper;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->t(Lׅ/ck1;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string v1, "urn:x-cast:com.auris.audioplayer"

    .line 30
    .line 31
    invoke-virtual {v0, v1, p1}, Lׅ/ui2;->К(Ljava/lang/String;Ljava/lang/String;)Lׅ/kx0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, Lׅ/vx1;

    .line 36
    .line 37
    const/4 v1, 0x2

    .line 38
    invoke-direct {v0, v1}, Lׅ/vx1;-><init>(I)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Lׅ/ni2;

    .line 42
    .line 43
    invoke-direct {v1, v0}, Lׅ/ni2;-><init>(Lׅ/vx1;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v1}, Lׅ/kx0;->B(Lׅ/f01;)V

    .line 47
    .line 48
    .line 49
    new-instance v1, Lׅ/ni2;

    .line 50
    .line 51
    invoke-direct {v1, v0}, Lׅ/ni2;-><init>(Lׅ/vx1;)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lׅ/zz1;->В:Lׅ/gm1;

    .line 55
    .line 56
    new-instance v2, Lׅ/fp2;

    .line 57
    .line 58
    invoke-direct {v2, v0, v1}, Lׅ/fp2;-><init>(Ljava/util/concurrent/Executor;Lׅ/yz0;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p1, Lׅ/kx0;->А:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lׅ/b62;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Lׅ/b62;->В(Lׅ/fp2;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lׅ/kx0;->Р()V

    .line 69
    .line 70
    .line 71
    return-void
.end method
