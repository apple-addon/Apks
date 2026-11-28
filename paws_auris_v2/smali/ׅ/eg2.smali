.class public final Lׅ/eg2;
.super Lׅ/or0;
.source "_"


# static fields
.field public static final x:Lׅ/zm0;


# instance fields
.field public final A:Lׅ/qh2;

.field public final B:Lׅ/qf2;

.field public final X:Lׅ/zh2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "MediaRouterCallback"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/eg2;->x:Lׅ/zm0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lׅ/qf2;Lׅ/qh2;Lׅ/zh2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/eg2;->A:Lׅ/qh2;

    .line 10
    .line 11
    iput-object p3, p0, Lׅ/eg2;->X:Lׅ/zh2;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final A(Lׅ/ur0;Lׅ/tr0;)V
    .locals 4

    .line 1
    const/4 p1, 0x1

    .line 2
    :try_start_0
    iget-object v0, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 3
    .line 4
    iget-object v1, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 5
    .line 6
    iget-object p2, p2, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v2, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1, v2}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p2

    .line 23
    const-class v0, Lׅ/qf2;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x2

    .line 30
    new-array v1, v1, [Ljava/lang/Object;

    .line 31
    .line 32
    const-string v2, "onRouteAdded"

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    aput-object v2, v1, v3

    .line 36
    .line 37
    aput-object v0, v1, p1

    .line 38
    .line 39
    const-string p1, "Unable to call %s on %s."

    .line 40
    .line 41
    sget-object v0, Lׅ/eg2;->x:Lׅ/zm0;

    .line 42
    .line 43
    invoke-virtual {v0, p2, p1, v1}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    invoke-virtual {p0}, Lׅ/eg2;->H()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final H()V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/eg2;->X:Lׅ/zh2;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    iget-boolean v1, v0, Lׅ/zh2;->х:Z

    .line 6
    .line 7
    if-eqz v1, :cond_7

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/zh2;->В:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 10
    .line 11
    iget-boolean v1, v1, Lcom/google/android/gms/cast/framework/CastOptions;->С:Z

    .line 12
    .line 13
    if-eqz v1, :cond_7

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/zh2;->Х:Lׅ/ao1;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/ao1;->А()Lׅ/rj;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v1

    .line 26
    :goto_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-static {}, Lׅ/vp0;->x()V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 32
    .line 33
    :cond_1
    if-eqz v1, :cond_7

    .line 34
    .line 35
    new-instance v0, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lׅ/ur0;->B()V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget-object v2, v2, Lׅ/q80;->y:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v5, 0x0

    .line 55
    :cond_2
    :goto_1
    if-ge v5, v3, :cond_6

    .line 56
    .line 57
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    add-int/lit8 v5, v5, 0x1

    .line 62
    .line 63
    check-cast v6, Lׅ/tr0;

    .line 64
    .line 65
    iget-object v7, v6, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-static {v7}, Lcom/google/android/gms/cast/CastDevice;->B(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    if-eqz v7, :cond_2

    .line 72
    .line 73
    invoke-virtual {v7}, Lcom/google/android/gms/cast/CastDevice;->В()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-nez v8, :cond_4

    .line 82
    .line 83
    invoke-virtual {v7}, Lcom/google/android/gms/cast/CastDevice;->В()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    const-string v9, "__cast_ble__"

    .line 88
    .line 89
    invoke-virtual {v8, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-nez v8, :cond_4

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/google/android/gms/cast/CastDevice;->В()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result v8

    .line 103
    if-nez v8, :cond_4

    .line 104
    .line 105
    invoke-virtual {v1}, Lcom/google/android/gms/cast/CastDevice;->В()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-virtual {v8, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_3

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    invoke-virtual {v7}, Lcom/google/android/gms/cast/CastDevice;->В()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-virtual {v1}, Lcom/google/android/gms/cast/CastDevice;->В()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    invoke-static {v7, v8}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    goto :goto_3

    .line 129
    :cond_4
    :goto_2
    iget-object v7, v7, Lcom/google/android/gms/cast/CastDevice;->о:Ljava/lang/String;

    .line 130
    .line 131
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-nez v8, :cond_5

    .line 136
    .line 137
    iget-object v8, v1, Lcom/google/android/gms/cast/CastDevice;->о:Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    if-nez v9, :cond_5

    .line 144
    .line 145
    invoke-static {v7, v8}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    goto :goto_3

    .line 150
    :cond_5
    const/4 v7, 0x0

    .line 151
    :goto_3
    if-nez v7, :cond_2

    .line 152
    .line 153
    new-instance v7, Lׅ/y3;

    .line 154
    .line 155
    iget-object v6, v6, Lׅ/tr0;->А:Ljava/lang/String;

    .line 156
    .line 157
    invoke-direct {v7, v6}, Lׅ/y3;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    new-instance v6, Lׅ/rj1;

    .line 161
    .line 162
    invoke-direct {v6, v7}, Lׅ/rj1;-><init>(Lׅ/y3;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_6
    sget-object v1, Lׅ/zh2;->X:Lׅ/zm0;

    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    const/4 v3, 0x1

    .line 180
    new-array v5, v3, [Ljava/lang/Object;

    .line 181
    .line 182
    aput-object v2, v5, v4

    .line 183
    .line 184
    const-string v2, "updateRouteListingPreference with %d available routes"

    .line 185
    .line 186
    invoke-virtual {v1, v2, v5}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    new-instance v1, Lׅ/mr0;

    .line 190
    .line 191
    invoke-direct {v1}, Lׅ/mr0;-><init>()V

    .line 192
    .line 193
    .line 194
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 195
    .line 196
    iput-object v2, v1, Lׅ/mr0;->B:Ljava/util/List;

    .line 197
    .line 198
    iput-boolean v3, v1, Lׅ/mr0;->А:Z

    .line 199
    .line 200
    new-instance v2, Ljava/util/ArrayList;

    .line 201
    .line 202
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 203
    .line 204
    .line 205
    invoke-static {v2}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    iput-object v0, v1, Lׅ/mr0;->B:Ljava/util/List;

    .line 210
    .line 211
    new-instance v0, Lׅ/sj1;

    .line 212
    .line 213
    invoke-direct {v0, v1}, Lׅ/sj1;-><init>(Lׅ/mr0;)V

    .line 214
    .line 215
    .line 216
    invoke-static {}, Lׅ/ur0;->B()V

    .line 217
    .line 218
    .line 219
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    iget-object v1, v1, Lׅ/q80;->p:Lׅ/vq0;

    .line 224
    .line 225
    if-eqz v1, :cond_7

    .line 226
    .line 227
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 228
    .line 229
    const/16 v3, 0x22

    .line 230
    .line 231
    if-lt v2, v3, :cond_7

    .line 232
    .line 233
    iget-object v1, v1, Lׅ/vq0;->y:Landroid/media/MediaRouter2;

    .line 234
    .line 235
    invoke-static {v0}, Lׅ/h0;->a(Lׅ/sj1;)Landroid/media/RouteListingPreference;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    invoke-static {v1, v0}, Lׅ/h0;->с(Landroid/media/MediaRouter2;Landroid/media/RouteListingPreference;)V

    .line 240
    .line 241
    .line 242
    :cond_7
    return-void
.end method

.method public final K(Lׅ/ur0;Lׅ/tr0;I)V
    .locals 7

    .line 1
    iget p1, p2, Lׅ/tr0;->K:I

    .line 2
    .line 3
    iget-object v0, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    sget-object v2, Lׅ/eg2;->x:Lׅ/zm0;

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq p1, v3, :cond_0

    .line 10
    .line 11
    new-array p1, v3, [Ljava/lang/Object;

    .line 12
    .line 13
    aput-object v0, p1, v1

    .line 14
    .line 15
    iget-object p2, v2, Lׅ/zm0;->В:Ljava/lang/String;

    .line 16
    .line 17
    const-string p3, "ignore onRouteUnselected for non-remote routeId: %s"

    .line 18
    .line 19
    invoke-virtual {v2, p3, p1}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v4, 0x2

    .line 32
    new-array v5, v4, [Ljava/lang/Object;

    .line 33
    .line 34
    aput-object p1, v5, v1

    .line 35
    .line 36
    aput-object v0, v5, v3

    .line 37
    .line 38
    iget-object p1, v2, Lׅ/zm0;->В:Ljava/lang/String;

    .line 39
    .line 40
    const-string v6, "onRouteUnselected with reason = %d, routeId = %s"

    .line 41
    .line 42
    invoke-virtual {v2, v6, v5}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-static {p1, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    :try_start_0
    iget-object p1, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 50
    .line 51
    iget-object p2, p2, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v5, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v5, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, p3}, Landroid/os/Parcel;->writeInt(I)V

    .line 64
    .line 65
    .line 66
    const/4 p2, 0x6

    .line 67
    invoke-virtual {p1, p2, v5}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catch_0
    move-exception p1

    .line 72
    const-class p2, Lׅ/qf2;

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    new-array p3, v4, [Ljava/lang/Object;

    .line 79
    .line 80
    const-string v0, "onRouteUnselected"

    .line 81
    .line 82
    aput-object v0, p3, v1

    .line 83
    .line 84
    aput-object p2, p3, v3

    .line 85
    .line 86
    const-string p2, "Unable to call %s on %s."

    .line 87
    .line 88
    invoke-virtual {v2, p1, p2, p3}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    invoke-virtual {p0}, Lׅ/eg2;->H()V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final X(Lׅ/tr0;Lׅ/tr0;I)V
    .locals 8

    .line 1
    iget-object p2, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    sget-object v1, Lׅ/eg2;->x:Lׅ/zm0;

    .line 5
    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    iget-object v2, p1, Lׅ/tr0;->А:Ljava/lang/String;

    .line 9
    .line 10
    iget v3, p1, Lׅ/tr0;->K:I

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-eq v3, v4, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const/4 v5, 0x3

    .line 21
    new-array v5, v5, [Ljava/lang/Object;

    .line 22
    .line 23
    aput-object v2, v5, v0

    .line 24
    .line 25
    aput-object p2, v5, v4

    .line 26
    .line 27
    const/4 v6, 0x2

    .line 28
    aput-object v3, v5, v6

    .line 29
    .line 30
    iget-object v3, v1, Lׅ/zm0;->В:Ljava/lang/String;

    .line 31
    .line 32
    const-string v7, "onRouteDisconnected with disconnectedRouteId = %s, requestedRouteId = %s, reason = %d"

    .line 33
    .line 34
    invoke-virtual {v1, v7, v5}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-static {v3, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    iget-object v3, p0, Lׅ/eg2;->A:Lׅ/qh2;

    .line 42
    .line 43
    iput-boolean v0, v3, Lׅ/qh2;->K:Z

    .line 44
    .line 45
    :try_start_0
    iget-object v3, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 46
    .line 47
    invoke-virtual {v3}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const/4 v7, 0x7

    .line 52
    invoke-virtual {v3, v7, v5}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {v5}, Landroid/os/Parcel;->readInt()I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    .line 61
    .line 62
    .line 63
    const v5, 0xeff1c80

    .line 64
    .line 65
    .line 66
    if-lt v7, v5, :cond_1

    .line 67
    .line 68
    iget-object p1, p1, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 69
    .line 70
    invoke-virtual {v3}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v5, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5, v2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v5, p1}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, p3}, Landroid/os/Parcel;->writeInt(I)V

    .line 84
    .line 85
    .line 86
    const/16 p1, 0xa

    .line 87
    .line 88
    invoke-virtual {v3, p1, v5}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :catch_0
    move-exception p1

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    iget-object p1, p1, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 95
    .line 96
    invoke-virtual {v3}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p2, v2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {p2, p1}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2, p3}, Landroid/os/Parcel;->writeInt(I)V

    .line 107
    .line 108
    .line 109
    const/4 p1, 0x6

    .line 110
    invoke-virtual {v3, p1, p2}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :goto_0
    const-class p2, Lׅ/qf2;

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    new-array p3, v6, [Ljava/lang/Object;

    .line 121
    .line 122
    const-string v2, "onRouteDisconnected"

    .line 123
    .line 124
    aput-object v2, p3, v0

    .line 125
    .line 126
    aput-object p2, p3, v4

    .line 127
    .line 128
    const-string p2, "Unable to call %s on %s."

    .line 129
    .line 130
    invoke-virtual {v1, p1, p2, p3}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_2
    :goto_1
    new-array p1, v0, [Ljava/lang/Object;

    .line 135
    .line 136
    iget-object p2, v1, Lׅ/zm0;->В:Ljava/lang/String;

    .line 137
    .line 138
    const-string p3, "ignore onRouteDisconnected for invalid or non-remote disconnected route"

    .line 139
    .line 140
    invoke-virtual {v1, p3, p1}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public final x(Lׅ/ur0;Lׅ/tr0;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object p1, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 2
    .line 3
    iget-object v0, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p2, p2, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 15
    .line 16
    .line 17
    const/4 p2, 0x3

    .line 18
    invoke-virtual {p1, p2, v1}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p1

    .line 23
    const-class p2, Lׅ/qf2;

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const/4 v0, 0x2

    .line 30
    new-array v0, v0, [Ljava/lang/Object;

    .line 31
    .line 32
    const-string v1, "onRouteRemoved"

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    aput-object v1, v0, v2

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    aput-object p2, v0, v1

    .line 39
    .line 40
    const-string p2, "Unable to call %s on %s."

    .line 41
    .line 42
    sget-object v1, Lׅ/eg2;->x:Lׅ/zm0;

    .line 43
    .line 44
    invoke-virtual {v1, p1, p2, v0}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {p0}, Lׅ/eg2;->H()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final Х(Lׅ/tr0;Lׅ/tr0;)V
    .locals 7

    .line 1
    iget-object p2, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 2
    .line 3
    iget v0, p1, Lׅ/tr0;->K:I

    .line 4
    .line 5
    iget-object v1, p1, Lׅ/tr0;->А:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    sget-object v3, Lׅ/eg2;->x:Lׅ/zm0;

    .line 9
    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v0, v4, :cond_0

    .line 12
    .line 13
    new-array p1, v4, [Ljava/lang/Object;

    .line 14
    .line 15
    aput-object v1, p1, v2

    .line 16
    .line 17
    iget-object p2, v3, Lׅ/zm0;->В:Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "ignore onRouteConnected for non-remote connected routeId: %s"

    .line 20
    .line 21
    invoke-virtual {v3, v0, p1}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-array v0, v4, [Ljava/lang/Object;

    .line 30
    .line 31
    aput-object v1, v0, v2

    .line 32
    .line 33
    iget-object v5, v3, Lׅ/zm0;->В:Ljava/lang/String;

    .line 34
    .line 35
    const-string v6, "onRouteConnected with connectedRouteId = %s"

    .line 36
    .line 37
    invoke-virtual {v3, v6, v0}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v5, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/eg2;->A:Lׅ/qh2;

    .line 45
    .line 46
    iput-boolean v4, v0, Lׅ/qh2;->K:Z

    .line 47
    .line 48
    :try_start_0
    iget-object v0, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 49
    .line 50
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const/4 v6, 0x7

    .line 55
    invoke-virtual {v0, v6, v5}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v5}, Landroid/os/Parcel;->readInt()I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    .line 64
    .line 65
    .line 66
    const v5, 0xeff1c80

    .line 67
    .line 68
    .line 69
    if-lt v6, v5, :cond_1

    .line 70
    .line 71
    iget-object p1, p1, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v5, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v5, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v5, p1}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 84
    .line 85
    .line 86
    const/16 p1, 0x9

    .line 87
    .line 88
    invoke-virtual {v0, p1, v5}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :catch_0
    move-exception p1

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    iget-object p1, p1, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 95
    .line 96
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v5, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v5, p1}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 107
    .line 108
    .line 109
    const/16 p1, 0x8

    .line 110
    .line 111
    invoke-virtual {v0, p1, v5}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :goto_0
    const-class p2, Lׅ/qf2;

    .line 116
    .line 117
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    const/4 v0, 0x2

    .line 122
    new-array v0, v0, [Ljava/lang/Object;

    .line 123
    .line 124
    const-string v1, "onRouteConnected"

    .line 125
    .line 126
    aput-object v1, v0, v2

    .line 127
    .line 128
    aput-object p2, v0, v4

    .line 129
    .line 130
    const-string p2, "Unable to call %s on %s."

    .line 131
    .line 132
    invoke-virtual {v3, p1, p2, v0}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public final у(Lׅ/ur0;Lׅ/tr0;ILׅ/tr0;)V
    .locals 6

    .line 1
    iget p1, p2, Lׅ/tr0;->K:I

    .line 2
    .line 3
    iget-object v0, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    sget-object v2, Lׅ/eg2;->x:Lׅ/zm0;

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq p1, v3, :cond_0

    .line 10
    .line 11
    new-array p1, v3, [Ljava/lang/Object;

    .line 12
    .line 13
    aput-object v0, p1, v1

    .line 14
    .line 15
    iget-object p2, v2, Lׅ/zm0;->В:Ljava/lang/String;

    .line 16
    .line 17
    const-string p3, "ignore onRouteSelected for non-remote selected routeId: %s"

    .line 18
    .line 19
    invoke-virtual {v2, p3, p1}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 p3, 0x2

    .line 32
    new-array v4, p3, [Ljava/lang/Object;

    .line 33
    .line 34
    aput-object p1, v4, v1

    .line 35
    .line 36
    aput-object v0, v4, v3

    .line 37
    .line 38
    iget-object p1, v2, Lׅ/zm0;->В:Ljava/lang/String;

    .line 39
    .line 40
    const-string v5, "onRouteSelected with reason = %d, routeId = %s"

    .line 41
    .line 42
    invoke-virtual {v2, v5, v4}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {p1, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    :try_start_0
    iget-object p1, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 50
    .line 51
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const/4 v5, 0x7

    .line 56
    invoke-virtual {p1, v5, v4}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v4}, Landroid/os/Parcel;->readInt()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    invoke-virtual {v4}, Landroid/os/Parcel;->recycle()V

    .line 65
    .line 66
    .line 67
    const v4, 0xd230980

    .line 68
    .line 69
    .line 70
    if-lt v5, v4, :cond_1

    .line 71
    .line 72
    iget-object p4, p4, Lׅ/tr0;->А:Ljava/lang/String;

    .line 73
    .line 74
    iget-object p2, p2, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 75
    .line 76
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4, p4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v4, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 87
    .line 88
    .line 89
    const/16 p2, 0x8

    .line 90
    .line 91
    invoke-virtual {p1, p2, v4}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :catch_0
    move-exception p1

    .line 96
    goto :goto_0

    .line 97
    :cond_1
    iget-object p4, p4, Lׅ/tr0;->А:Ljava/lang/String;

    .line 98
    .line 99
    iget-object p2, p2, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 100
    .line 101
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0, p4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v0, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 109
    .line 110
    .line 111
    const/4 p2, 0x4

    .line 112
    invoke-virtual {p1, p2, v0}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :goto_0
    const-class p2, Lׅ/qf2;

    .line 117
    .line 118
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    new-array p3, p3, [Ljava/lang/Object;

    .line 123
    .line 124
    const-string p4, "onRouteSelected"

    .line 125
    .line 126
    aput-object p4, p3, v1

    .line 127
    .line 128
    aput-object p2, p3, v3

    .line 129
    .line 130
    const-string p2, "Unable to call %s on %s."

    .line 131
    .line 132
    invoke-virtual {v2, p1, p2, p3}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :goto_1
    invoke-virtual {p0}, Lׅ/eg2;->H()V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public final х(Lׅ/ur0;Lׅ/tr0;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lׅ/tr0;->X()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 p1, 0x2

    .line 9
    :try_start_0
    iget-object v0, p0, Lׅ/eg2;->B:Lׅ/qf2;

    .line 10
    .line 11
    iget-object v1, p2, Lׅ/tr0;->А:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p2, p2, Lׅ/tr0;->О:Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1, v2}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p2

    .line 30
    const-class v0, Lׅ/qf2;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-array p1, p1, [Ljava/lang/Object;

    .line 37
    .line 38
    const-string v1, "onRouteChanged"

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    aput-object v1, p1, v2

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    aput-object v0, p1, v1

    .line 45
    .line 46
    const-string v0, "Unable to call %s on %s."

    .line 47
    .line 48
    sget-object v1, Lׅ/eg2;->x:Lׅ/zm0;

    .line 49
    .line 50
    invoke-virtual {v1, p2, v0, p1}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    invoke-virtual {p0}, Lׅ/eg2;->H()V

    .line 54
    .line 55
    .line 56
    return-void
.end method
