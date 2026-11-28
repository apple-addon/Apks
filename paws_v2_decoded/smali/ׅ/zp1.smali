.class public final Lׅ/zp1;
.super Lׅ/dp1;
.source "_"


# static fields
.field public static c0:Z


# instance fields
.field public final D:Ljava/nio/ByteBuffer;

.field public final E:Lcom/maxmpz/widget/StateBus;

.field public F:Ljava/lang/String;

.field public G:Landroid/graphics/drawable/InsetDrawable;

.field public I:Ljava/lang/String;

.field public J:I

.field public L:Ljava/lang/String;

.field public M:Z

.field public N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

.field public Q:Lׅ/b51;

.field public R:Ljava/lang/String;

.field public S:J

.field public T:Ljava/lang/String;

.field public U:Lcom/maxmpz/audioplayer/preference/ButtonPref;

.field public final V:Ljava/util/ArrayList;

.field public final W:Ljava/lang/String;

.field public final Y:Lׅ/jp1;

.field public Z:Lׅ/ou1;

.field public final a0:Lׅ/jp1;

.field public final b0:Lׅ/jp1;

.field public final z:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V
    .locals 3

    .line 1
    const v0, 0x7f160009

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/dp1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "__NativePluginManager"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string p3, "null cannot be cast to non-null type com.maxmpz.audioplayer.plugin.NativePluginManager"

    .line 20
    .line 21
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 25
    .line 26
    iput-object p1, p0, Lׅ/zp1;->z:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 27
    .line 28
    const/16 p1, 0x3c

    .line 29
    .line 30
    const/4 p3, 0x0

    .line 31
    invoke-static {p3, p3, p3, p1}, Lׅ/ww0;->A(IIII)Ljava/nio/ByteBuffer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lׅ/zp1;->D:Ljava/nio/ByteBuffer;

    .line 36
    .line 37
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 38
    .line 39
    const v0, 0x7f0d0035

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lׅ/zp1;->E:Lcom/maxmpz/widget/StateBus;

    .line 47
    .line 48
    const-string p1, ""

    .line 49
    .line 50
    iput-object p1, p0, Lׅ/zp1;->I:Ljava/lang/String;

    .line 51
    .line 52
    const/4 v0, -0x1

    .line 53
    iput v0, p0, Lׅ/zp1;->J:I

    .line 54
    .line 55
    sget-object v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->NULL:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 56
    .line 57
    iput-object v0, p0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 58
    .line 59
    sget-object v0, Lׅ/b51;->С:Lׅ/b51;

    .line 60
    .line 61
    iput-object v0, p0, Lׅ/zp1;->Q:Lׅ/b51;

    .line 62
    .line 63
    iput-object p1, p0, Lׅ/zp1;->R:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 66
    .line 67
    const v0, -0x7ffffffd

    .line 68
    .line 69
    .line 70
    const/4 v1, 0x3

    .line 71
    filled-new-array {v0, v1}, [I

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-instance v1, Ljava/util/ArrayList;

    .line 76
    .line 77
    const/16 v2, 0xa

    .line 78
    .line 79
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 91
    .line 92
    invoke-virtual {p1, v1, v0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->А(Ljava/util/ArrayList;[I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result p2

    .line 103
    if-eqz p2, :cond_1

    .line 104
    .line 105
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    check-cast p2, Lׅ/b51;

    .line 110
    .line 111
    iget-boolean p2, p2, Lׅ/b51;->C:Z

    .line 112
    .line 113
    if-eqz p2, :cond_0

    .line 114
    .line 115
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    const/4 p2, 0x1

    .line 124
    if-le p1, p2, :cond_2

    .line 125
    .line 126
    new-instance p1, Lׅ/lw;

    .line 127
    .line 128
    const/16 v0, 0x9

    .line 129
    .line 130
    invoke-direct {p1, v0}, Lׅ/lw;-><init>(I)V

    .line 131
    .line 132
    .line 133
    invoke-static {v1, p1}, Lkotlin/collections/CollectionsKt;->с(Ljava/util/ArrayList;Ljava/util/Comparator;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    iput-object v1, p0, Lׅ/zp1;->V:Ljava/util/ArrayList;

    .line 137
    .line 138
    const p1, 0x7f0803b6

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 142
    .line 143
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iput-object p1, p0, Lׅ/zp1;->W:Ljava/lang/String;

    .line 148
    .line 149
    new-instance p1, Lׅ/jp1;

    .line 150
    .line 151
    invoke-direct {p1, p0, p3}, Lׅ/jp1;-><init>(Lׅ/zp1;I)V

    .line 152
    .line 153
    .line 154
    iput-object p1, p0, Lׅ/zp1;->Y:Lׅ/jp1;

    .line 155
    .line 156
    new-instance p1, Lׅ/jp1;

    .line 157
    .line 158
    invoke-direct {p1, p0, p2}, Lׅ/jp1;-><init>(Lׅ/zp1;I)V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Lׅ/zp1;->a0:Lׅ/jp1;

    .line 162
    .line 163
    new-instance p1, Lׅ/jp1;

    .line 164
    .line 165
    const/4 p2, 0x2

    .line 166
    invoke-direct {p1, p0, p2}, Lׅ/jp1;-><init>(Lׅ/zp1;I)V

    .line 167
    .line 168
    .line 169
    iput-object p1, p0, Lׅ/zp1;->b0:Lׅ/jp1;

    .line 170
    .line 171
    return-void
.end method

.method public static c0(Lׅ/zp1;Lׅ/x10;Z)Z
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    iget-object v1, p1, Lׅ/x10;->D:Lׅ/ci0;

    .line 4
    .line 5
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/16 v4, 0x22

    .line 9
    .line 10
    if-lt v2, v4, :cond_1a

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    if-nez p2, :cond_f

    .line 15
    .line 16
    iget p2, v1, Lׅ/zf0;->А:I

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lׅ/zf0;->у(I)V

    .line 19
    .line 20
    .line 21
    if-gtz p2, :cond_1

    .line 22
    .line 23
    sget-object v1, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 24
    .line 25
    iget-object v6, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 26
    .line 27
    if-nez v6, :cond_0

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v1, v5

    .line 37
    :goto_0
    invoke-static {v0, v6, v1}, Lׅ/si;->B(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/companion/AssociationInfo;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/companion/AssociationInfo;->getId()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    :cond_1
    if-lez p2, :cond_e

    .line 48
    .line 49
    iget-object v1, p1, Lׅ/x10;->Н:Ljava/lang/String;

    .line 50
    .line 51
    if-gtz p2, :cond_2

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_2
    sget-object v6, Lׅ/pl2;->Х:[Ljava/lang/String;

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    :goto_1
    const/4 v8, 0x6

    .line 59
    if-ge v7, v8, :cond_4

    .line 60
    .line 61
    aget-object v8, v6, v7

    .line 62
    .line 63
    iget v9, p0, Lׅ/zp1;->J:I

    .line 64
    .line 65
    invoke-static {v9}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    invoke-static {v8, v9}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    invoke-static {v8, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    if-nez v9, :cond_3

    .line 78
    .line 79
    invoke-static {v8}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    iget-object v9, v8, Lׅ/x10;->z:Lׅ/zh0;

    .line 84
    .line 85
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 86
    .line 87
    if-eqz v9, :cond_3

    .line 88
    .line 89
    iget-object v8, v8, Lׅ/x10;->D:Lׅ/ci0;

    .line 90
    .line 91
    iget v8, v8, Lׅ/zf0;->А:I

    .line 92
    .line 93
    if-ne v8, p2, :cond_3

    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    sget-object p0, Lׅ/z10;->Н:Lׅ/z10;

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    iget-object v6, p0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 110
    .line 111
    invoke-virtual {v6}, Lj$/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    :cond_5
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-eqz v7, :cond_a

    .line 124
    .line 125
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    check-cast v7, Ljava/lang/String;

    .line 130
    .line 131
    const/16 v9, 0x5f

    .line 132
    .line 133
    invoke-static {v7, v9, v2, v8}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-lez v9, :cond_5

    .line 138
    .line 139
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    sub-int/2addr v10, v3

    .line 144
    if-lt v9, v10, :cond_6

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_6
    invoke-virtual {v7, v2, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    invoke-static {v7}, Lׅ/qz0;->K(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    if-nez v10, :cond_7

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_7
    invoke-virtual {p0, v7, v5}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    if-eqz v7, :cond_5

    .line 163
    .line 164
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    if-nez v11, :cond_8

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_8
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v11

    .line 175
    if-nez v11, :cond_9

    .line 176
    .line 177
    invoke-static {v7, v9}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    goto :goto_3

    .line 182
    :cond_9
    invoke-static {v7, v9, v10}, Lׅ/qz0;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v7

    .line 186
    :goto_3
    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    if-nez v9, :cond_5

    .line 191
    .line 192
    invoke-static {v7}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    iget-object v9, v7, Lׅ/x10;->z:Lׅ/zh0;

    .line 197
    .line 198
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 199
    .line 200
    if-eqz v9, :cond_5

    .line 201
    .line 202
    iget-object v7, v7, Lׅ/x10;->D:Lׅ/ci0;

    .line 203
    .line 204
    iget v7, v7, Lׅ/zf0;->А:I

    .line 205
    .line 206
    if-ne v7, p2, :cond_5

    .line 207
    .line 208
    goto :goto_6

    .line 209
    :cond_a
    :goto_4
    if-gtz p2, :cond_b

    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_b
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 213
    .line 214
    if-ge p0, v4, :cond_c

    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_c
    const-class p0, Landroid/companion/CompanionDeviceManager;

    .line 218
    .line 219
    invoke-virtual {v0, p0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    move-object v5, p0

    .line 224
    check-cast v5, Landroid/companion/CompanionDeviceManager;

    .line 225
    .line 226
    :goto_5
    if-nez v5, :cond_d

    .line 227
    .line 228
    goto :goto_6

    .line 229
    :cond_d
    :try_start_0
    invoke-virtual {v5, p2}, Landroid/companion/CompanionDeviceManager;->disassociate(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 230
    .line 231
    .line 232
    goto :goto_6

    .line 233
    :catchall_0
    move-exception p0

    .line 234
    new-instance v0, Ljava/lang/StringBuilder;

    .line 235
    .line 236
    const-string v1, "Failed to remove CDM association: id="

    .line 237
    .line 238
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    const-string v0, "CDMHelper"

    .line 249
    .line 250
    invoke-static {v0, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 251
    .line 252
    .line 253
    :cond_e
    :goto_6
    sget-object p0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 254
    .line 255
    new-instance p2, Lׅ/pi1;

    .line 256
    .line 257
    const/4 v0, 0x5

    .line 258
    invoke-direct {p2, v0, p1}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, p2}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 262
    .line 263
    .line 264
    goto/16 :goto_c

    .line 265
    .line 266
    :cond_f
    sget-object p2, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    .line 267
    .line 268
    if-eqz p2, :cond_19

    .line 269
    .line 270
    iget-object v6, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 271
    .line 272
    if-nez v6, :cond_10

    .line 273
    .line 274
    :try_start_1
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 278
    goto :goto_7

    .line 279
    :catchall_1
    nop

    .line 280
    move-object v6, v5

    .line 281
    :cond_10
    :goto_7
    iget-object v7, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 282
    .line 283
    if-nez v7, :cond_11

    .line 284
    .line 285
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v7

    .line 289
    goto :goto_8

    .line 290
    :cond_11
    move-object v7, v5

    .line 291
    :goto_8
    invoke-static {v0, v6, v7}, Lׅ/si;->B(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/companion/AssociationInfo;

    .line 292
    .line 293
    .line 294
    move-result-object v7

    .line 295
    if-eqz v7, :cond_14

    .line 296
    .line 297
    invoke-virtual {v7}, Landroid/companion/AssociationInfo;->getId()I

    .line 298
    .line 299
    .line 300
    move-result p0

    .line 301
    if-lez p0, :cond_13

    .line 302
    .line 303
    iget p2, v1, Lׅ/zf0;->А:I

    .line 304
    .line 305
    if-ne p2, p0, :cond_12

    .line 306
    .line 307
    goto :goto_9

    .line 308
    :cond_12
    invoke-virtual {v1, p0}, Lׅ/zf0;->у(I)V

    .line 309
    .line 310
    .line 311
    :cond_13
    :goto_9
    sget-object p0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 312
    .line 313
    new-instance p2, Lׅ/pi1;

    .line 314
    .line 315
    const/4 v0, 0x5

    .line 316
    invoke-direct {p2, v0, p1}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0, p2}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 320
    .line 321
    .line 322
    goto :goto_c

    .line 323
    :cond_14
    new-instance v1, Lׅ/kp1;

    .line 324
    .line 325
    const/4 v7, 0x1

    .line 326
    invoke-direct {v1, v7, p1, p0}, Lׅ/kp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    .line 327
    .line 328
    .line 329
    if-nez v6, :cond_15

    .line 330
    .line 331
    goto :goto_b

    .line 332
    :cond_15
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 333
    .line 334
    if-ge p0, v4, :cond_16

    .line 335
    .line 336
    goto :goto_a

    .line 337
    :cond_16
    const-class p0, Landroid/companion/CompanionDeviceManager;

    .line 338
    .line 339
    invoke-virtual {v0, p0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    move-object v5, p0

    .line 344
    check-cast v5, Landroid/companion/CompanionDeviceManager;

    .line 345
    .line 346
    :goto_a
    if-nez v5, :cond_17

    .line 347
    .line 348
    goto :goto_b

    .line 349
    :cond_17
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    invoke-static {v5, v6, p0}, Lׅ/si;->В(Landroid/companion/CompanionDeviceManager;Ljava/lang/String;Ljava/lang/String;)Landroid/companion/AssociationInfo;

    .line 354
    .line 355
    .line 356
    move-result-object p0

    .line 357
    if-eqz p0, :cond_18

    .line 358
    .line 359
    invoke-virtual {p0}, Landroid/companion/AssociationInfo;->getId()I

    .line 360
    .line 361
    .line 362
    move-result p0

    .line 363
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    invoke-virtual {v1, p0}, Lׅ/kp1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    goto :goto_b

    .line 371
    :cond_18
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 372
    .line 373
    .line 374
    move-result-object p0

    .line 375
    new-instance p1, Landroid/companion/AssociationRequest$Builder;

    .line 376
    .line 377
    invoke-direct {p1}, Landroid/companion/AssociationRequest$Builder;-><init>()V

    .line 378
    .line 379
    .line 380
    invoke-virtual {p1, v3}, Landroid/companion/AssociationRequest$Builder;->setSingleDevice(Z)Landroid/companion/AssociationRequest$Builder;

    .line 381
    .line 382
    .line 383
    move-result-object p1

    .line 384
    invoke-virtual {p1, v6}, Landroid/companion/AssociationRequest$Builder;->setDisplayName(Ljava/lang/CharSequence;)Landroid/companion/AssociationRequest$Builder;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    new-instance v0, Landroid/companion/BluetoothDeviceFilter$Builder;

    .line 389
    .line 390
    invoke-direct {v0}, Landroid/companion/BluetoothDeviceFilter$Builder;-><init>()V

    .line 391
    .line 392
    .line 393
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object p2

    .line 397
    invoke-virtual {v0, p2}, Landroid/companion/BluetoothDeviceFilter$Builder;->setAddress(Ljava/lang/String;)Landroid/companion/BluetoothDeviceFilter$Builder;

    .line 398
    .line 399
    .line 400
    move-result-object p2

    .line 401
    invoke-virtual {p2}, Landroid/companion/BluetoothDeviceFilter$Builder;->build()Landroid/companion/BluetoothDeviceFilter;

    .line 402
    .line 403
    .line 404
    move-result-object p2

    .line 405
    invoke-virtual {p1, p2}, Landroid/companion/AssociationRequest$Builder;->addDeviceFilter(Landroid/companion/DeviceFilter;)Landroid/companion/AssociationRequest$Builder;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    invoke-virtual {p1}, Landroid/companion/AssociationRequest$Builder;->build()Landroid/companion/AssociationRequest;

    .line 410
    .line 411
    .line 412
    move-result-object p1

    .line 413
    new-instance p2, Lׅ/ri;

    .line 414
    .line 415
    invoke-direct {p2, p0, v1}, Lׅ/ri;-><init>(Landroid/app/Activity;Lׅ/kp1;)V

    .line 416
    .line 417
    .line 418
    new-instance p0, Landroid/os/Handler;

    .line 419
    .line 420
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v5, p1, p2, p0}, Landroid/companion/CompanionDeviceManager;->associate(Landroid/companion/AssociationRequest;Landroid/companion/CompanionDeviceManager$Callback;Landroid/os/Handler;)V

    .line 428
    .line 429
    .line 430
    :cond_19
    :goto_b
    const/4 v3, 0x0

    .line 431
    :cond_1a
    :goto_c
    return v3
.end method

.method public static d0(JJIZ)Z
    .locals 1

    .line 1
    and-long/2addr p0, p2

    .line 2
    cmp-long v0, p0, p2

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    if-eq p4, p0, :cond_0

    .line 8
    .line 9
    if-nez p4, :cond_1

    .line 10
    .line 11
    if-eqz p5, :cond_1

    .line 12
    .line 13
    :cond_0
    return p0

    .line 14
    :cond_1
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public static e0(ZII[Ljava/lang/CharSequence;[I)V
    .locals 7

    .line 1
    const v0, 0x3ff03ff0

    .line 2
    .line 3
    .line 4
    and-int v1, p1, v0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    :goto_0
    invoke-static {p1}, Lׅ/pl2;->k(I)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_1
    if-gt v1, v2, :cond_3

    .line 20
    .line 21
    if-ge v3, p2, :cond_3

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    shl-int/2addr v4, v1

    .line 25
    and-int v5, v4, v0

    .line 26
    .line 27
    invoke-static {v5}, Lׅ/pl2;->l(I)I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_2

    .line 32
    .line 33
    and-int v6, p1, v4

    .line 34
    .line 35
    if-eqz v6, :cond_2

    .line 36
    .line 37
    const-string v6, "-"

    .line 38
    .line 39
    invoke-static {v4, v6}, Lׅ/pl2;->o(ILjava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    aput-object v6, p3, v3

    .line 44
    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_1
    move v4, v5

    .line 49
    :goto_2
    aput v4, p4, v3

    .line 50
    .line 51
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    return-void
.end method

.method public static j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;
    .locals 9

    .line 1
    and-long/2addr p2, p4

    .line 2
    const-wide/16 p4, 0x0

    .line 3
    .line 4
    cmp-long v0, p2, p4

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    const/4 v2, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p2, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    const/4 v6, 0x1

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x0

    .line 16
    move-object v0, p0

    .line 17
    move-object v1, p1

    .line 18
    move v3, p6

    .line 19
    move/from16 v4, p7

    .line 20
    .line 21
    move-object/from16 v5, p8

    .line 22
    .line 23
    invoke-virtual/range {v0 .. v8}, Lׅ/zp1;->i0(Ljava/lang/String;ZZZLׅ/ni;ZLׅ/y0;Lkotlin/jvm/functions/Function1;)Landroid/preference/TwoStatePreference;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static o0(Lׅ/zp1;Ljava/lang/String;JJLׅ/ni;Lׅ/xp1;I)Landroid/preference/Preference;
    .locals 0

    .line 1
    and-int/lit8 p8, p8, 0x20

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    const/4 p7, 0x0

    .line 6
    :cond_0
    and-long/2addr p2, p4

    .line 7
    cmp-long p8, p2, p4

    .line 8
    .line 9
    if-nez p8, :cond_1

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 p2, 0x0

    .line 14
    :goto_0
    new-instance p3, Lׅ/mp1;

    .line 15
    .line 16
    invoke-direct {p3, p2, p6, p7, p0}, Lׅ/mp1;-><init>(ZLׅ/ni;Lׅ/xp1;Lׅ/zp1;)V

    .line 17
    .line 18
    .line 19
    const/4 p4, 0x4

    .line 20
    invoke-static {p0, p2, p1, p3, p4}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method


# virtual methods
.method public final C()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zp1;->Z:Lׅ/ou1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ou1;->Х()V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, v0, Lׅ/ou1;->у:Z

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    iput-boolean v1, v0, Lׅ/ou1;->у:Z

    .line 15
    .line 16
    iget-object v1, v0, Lׅ/ou1;->Н:Lׅ/lu1;

    .line 17
    .line 18
    invoke-static {v1}, Lׅ/cu1;->у(Lׅ/lu1;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    const/4 v1, 0x0

    .line 22
    iput-object v1, v0, Lׅ/ou1;->Х:Lkotlin/jvm/functions/Function0;

    .line 23
    .line 24
    :cond_1
    invoke-super {p0}, Lׅ/no1;->C()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final M()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/yq1;->H()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "device"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {v2}, Lׅ/cz0;->y(I)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-string v2, "profileName"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lׅ/zp1;->J:I

    .line 44
    .line 45
    iput-object v1, p0, Lׅ/zp1;->I:Ljava/lang/String;

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    return v0

    .line 49
    :cond_2
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v3, "FAIL device="

    .line 52
    .line 53
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v1, " deviceId="

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "SettingsHelperAudioOutputDeviceOpts"

    .line 72
    .line 73
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    return v0
.end method

.method public final O()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/yq1;->O()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/zp1;->I:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v2, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-static {v2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v2, 0x0

    .line 32
    :goto_0
    const-string v3, "&profileName="

    .line 33
    .line 34
    invoke-static {v3, v2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_1
    const-string v2, ""

    .line 40
    .line 41
    :goto_2
    const-string v3, "?device="

    .line 42
    .line 43
    invoke-static {v0, v3, v1, v2}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method

.method public final S()V
    .locals 63

    move-object/from16 v0, p0

    .line 1
    iget v1, v0, Lׅ/zp1;->J:I

    iget-object v2, v0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 2
    invoke-static {v1}, Lׅ/cz0;->y(I)Z

    move-result v3

    const-string v11, "com.maxmpz.audioplayer/output.cc"

    const/4 v12, 0x5

    const/4 v13, 0x1

    const-string v4, "SettingsHelperAudioOutputDeviceOpts"

    const/4 v14, 0x0

    if-nez v3, :cond_1

    .line 3
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "resolvePlugin !deviceId="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    :goto_0
    const/4 v1, 0x0

    goto :goto_2

    .line 4
    :cond_1
    invoke-static {v2, v1, v13}, Lׅ/z10;->g(Ljava/lang/String;IZ)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_0

    .line 5
    :cond_2
    invoke-virtual {v0, v2}, Lׅ/zp1;->r0(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    const/4 v1, 0x1

    goto :goto_2

    .line 6
    :cond_3
    iget-object v3, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->isValid()Z

    move-result v3

    .line 7
    iget-object v5, v0, Lׅ/zp1;->Q:Lׅ/b51;

    invoke-virtual {v5}, Lׅ/b51;->B()Z

    move-result v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "resolvePlugin FAILED selectedUniqName="

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " plugin.isValid="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, " selectedPluginInfo.isValid="

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 8
    invoke-static {v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    if-ne v1, v12, :cond_4

    move-object v1, v11

    goto :goto_1

    .line 9
    :cond_4
    invoke-static {v1}, Lׅ/qz0;->x(I)Ljava/lang/String;

    move-result-object v1

    .line 10
    :goto_1
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_5

    goto :goto_0

    .line 11
    :cond_5
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    .line 12
    invoke-virtual {v0, v1}, Lׅ/zp1;->r0(Ljava/lang/String;)Z

    move-result v1

    :goto_2
    if-nez v1, :cond_6

    .line 13
    invoke-virtual {v0}, Lׅ/no1;->x()V

    return-void

    :cond_6
    const v1, 0x7f0d00b4

    .line 14
    iget-object v15, v0, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    invoke-interface {v15, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v1

    .line 15
    iget v2, v0, Lׅ/zp1;->J:I

    iget-object v3, v0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 16
    invoke-static {v3, v2, v14}, Lׅ/z10;->g(Ljava/lang/String;IZ)Ljava/lang/String;

    move-result-object v2

    .line 17
    iput-boolean v14, v0, Lׅ/zp1;->M:Z

    const v3, 0x7f0d0784

    .line 18
    invoke-interface {v15, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v3

    const v4, 0x7f0d00bb

    .line 19
    invoke-interface {v15, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v4

    .line 20
    iget-object v5, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget v5, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    if-ne v5, v1, :cond_9

    .line 21
    iget v1, v0, Lׅ/zp1;->J:I

    if-ne v4, v1, :cond_7

    iget-object v1, v0, Lׅ/zp1;->L:Ljava/lang/String;

    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    const/4 v1, 0x1

    goto :goto_3

    :cond_7
    const/4 v1, 0x0

    :goto_3
    if-eqz v1, :cond_8

    const v3, 0x7f0d0783

    .line 22
    invoke-interface {v15, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    move-result v3

    const v4, 0x7f0d00bd

    .line 23
    invoke-interface {v15, v4}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v4

    const v5, 0x7f0d038a

    .line 24
    invoke-interface {v15, v5}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lׅ/m31;

    move/from16 v16, v1

    goto :goto_4

    :cond_8
    move/from16 v16, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    goto :goto_4

    :cond_9
    const v1, 0x7f0d0797

    .line 25
    invoke-interface {v15, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lׅ/pz0;

    if-eqz v1, :cond_a

    .line 26
    iget-object v3, v1, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget-object v4, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    iget v3, v1, Lׅ/pz0;->B:I

    iget v4, v0, Lׅ/zp1;->J:I

    if-ne v3, v4, :cond_a

    iget-object v1, v1, Lׅ/pz0;->А:Ljava/lang/String;

    iget-object v3, v0, Lׅ/zp1;->L:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 27
    iput-boolean v13, v0, Lׅ/zp1;->M:Z

    :cond_a
    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v16, 0x0

    .line 28
    :goto_4
    iget-object v1, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget v7, v0, Lׅ/zp1;->J:I

    iget-object v8, v0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 29
    iget-object v9, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    invoke-static {v7}, Lׅ/cz0;->x(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10, v8}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    move-result-object v18

    const/16 v21, 0x0

    const/16 v22, 0x0

    .line 30
    iget-object v8, v0, Lׅ/zp1;->D:Ljava/nio/ByteBuffer;

    move-object/from16 v19, v1

    move/from16 v20, v7

    move-object/from16 v17, v8

    invoke-static/range {v17 .. v22}, Lׅ/qz0;->х(Ljava/nio/ByteBuffer;Lׅ/x10;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;III)J

    .line 31
    iget-object v1, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    iget v7, v0, Lׅ/zp1;->J:I

    iget-object v8, v0, Lׅ/zp1;->D:Ljava/nio/ByteBuffer;

    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v8

    invoke-static {v1, v7, v8}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    move-result-wide v17

    .line 32
    iget-object v1, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    iget v7, v0, Lׅ/zp1;->J:I

    sget-object v8, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->В:Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;

    invoke-virtual {v8, v1, v7, v14}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->х(IIZ)I

    move-result v1

    .line 33
    iget-object v7, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget v7, v7, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    iget v9, v0, Lׅ/zp1;->J:I

    invoke-virtual {v8, v7, v9, v13}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->х(IIZ)I

    move-result v23

    .line 34
    iget-object v7, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget v7, v7, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    iget v9, v0, Lׅ/zp1;->J:I

    invoke-virtual {v8, v7, v9}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->A(II)I

    move-result v24

    .line 35
    iget-object v7, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget v7, v7, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    iget v9, v0, Lׅ/zp1;->J:I

    .line 36
    invoke-virtual {v8, v7, v9}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->B(II)I

    move-result v25

    .line 37
    const-string v7, ""

    const v8, 0x7f0808b7

    const-string v9, " - "

    iget-object v10, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    if-eqz v3, :cond_b

    .line 38
    invoke-virtual {v10, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 39
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v9, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    goto :goto_5

    :cond_b
    move-object v6, v7

    :goto_5
    const-wide/high16 v19, 0x2000000000000000L

    and-long v19, v17, v19

    const-wide/16 v33, 0x0

    cmp-long v8, v19, v33

    if-eqz v8, :cond_c

    const/16 v19, 0x1

    goto :goto_6

    :cond_c
    const/16 v19, 0x0

    :goto_6
    if-eqz v19, :cond_d

    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->bitCount(I)I

    move-result v19

    if-lez v19, :cond_d

    const/16 v35, 0x1

    goto :goto_7

    :cond_d
    const/16 v35, 0x0

    .line 41
    :goto_7
    sget-object v19, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    invoke-virtual/range {v19 .. v19}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    move-result v36

    .line 42
    invoke-virtual/range {v19 .. v19}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->В()J

    move-result-wide v37

    if-eqz v2, :cond_e

    .line 43
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_10

    .line 44
    :cond_e
    iget v2, v0, Lׅ/zp1;->J:I

    if-ne v2, v12, :cond_f

    move-object v2, v11

    goto :goto_8

    .line 45
    :cond_f
    invoke-static {v2}, Lׅ/qz0;->x(I)Ljava/lang/String;

    move-result-object v2

    .line 46
    :goto_8
    iget-object v13, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget-object v13, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    invoke-static {v13, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_10

    .line 47
    iget v13, v0, Lׅ/zp1;->J:I

    iget-object v12, v0, Lׅ/zp1;->L:Ljava/lang/String;

    invoke-static {v13, v2, v12}, Lׅ/z10;->j(ILjava/lang/String;Ljava/lang/String;)Z

    .line 48
    sget-object v2, Lׅ/z10;->Н:Lׅ/z10;

    .line 49
    invoke-virtual {v2, v14}, Lׅ/m30;->c(Z)V

    .line 50
    :cond_10
    iget-object v2, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget-object v2, v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    iget v12, v0, Lׅ/zp1;->J:I

    iget-object v13, v0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 51
    invoke-static {v12}, Lׅ/cz0;->x(I)Ljava/lang/String;

    move-result-object v12

    if-eqz v13, :cond_12

    .line 52
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v19

    if-nez v19, :cond_11

    goto :goto_9

    :cond_11
    invoke-static {v2, v12, v13}, Lׅ/qz0;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_a

    .line 53
    :cond_12
    :goto_9
    invoke-static {v2, v12}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 54
    :goto_a
    iput-object v2, v0, Lׅ/zp1;->F:Ljava/lang/String;

    .line 55
    invoke-static {v2}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    move-result-object v2

    iget-object v12, v2, Lׅ/x10;->h:Lׅ/ci0;

    iget-object v13, v2, Lׅ/x10;->с:Lׅ/ci0;

    .line 56
    iget-object v14, v2, Lׅ/x10;->g:Lׅ/ci0;

    .line 57
    iget v14, v14, Lׅ/zf0;->А:I

    .line 58
    sget-object v19, Lׅ/z10;->Н:Lׅ/z10;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v44, v2

    .line 59
    sget-object v2, Lׅ/z10;->c:Lׅ/mt1;

    .line 60
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    const-wide/32 v19, 0x4000000

    move/from16 v22, v2

    move/from16 v21, v14

    .line 61
    invoke-static/range {v17 .. v22}, Lׅ/zp1;->d0(JJIZ)Z

    move-result v2

    .line 62
    iget v14, v12, Lׅ/zf0;->А:I

    move/from16 v40, v2

    .line 63
    sget-object v2, Lׅ/z10;->с:Lׅ/mt1;

    .line 64
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    const-wide/32 v19, 0x8000000

    move/from16 v22, v2

    move/from16 v21, v14

    .line 65
    invoke-static/range {v17 .. v22}, Lׅ/zp1;->d0(JJIZ)Z

    move-result v2

    const-wide/32 v19, 0x800000

    and-long v19, v17, v19

    cmp-long v14, v19, v33

    if-eqz v14, :cond_13

    const/4 v14, 0x1

    :goto_b
    move/from16 v19, v2

    goto :goto_c

    :cond_13
    const/4 v14, 0x0

    goto :goto_b

    :goto_c
    const/4 v2, -0x2

    move-object/from16 v20, v5

    if-eqz v14, :cond_14

    .line 66
    iget v5, v13, Lׅ/zf0;->А:I

    if-ne v5, v2, :cond_14

    move-object v5, v6

    const/4 v6, 0x1

    goto :goto_d

    :cond_14
    move-object v5, v6

    const/4 v6, 0x0

    :goto_d
    if-eqz v19, :cond_15

    if-nez v40, :cond_15

    const/16 v21, 0x1

    goto :goto_e

    :cond_15
    const/16 v21, 0x0

    :goto_e
    if-nez v6, :cond_17

    if-nez v21, :cond_17

    if-eqz v14, :cond_16

    .line 67
    sget-object v2, Lׅ/z10;->C:Lׅ/mt1;

    .line 68
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    if-eqz v2, :cond_16

    .line 69
    iget v2, v13, Lׅ/zf0;->А:I

    if-nez v2, :cond_16

    goto :goto_f

    :cond_16
    const/16 v22, 0x0

    goto :goto_10

    :cond_17
    :goto_f
    const/16 v22, 0x1

    .line 70
    :goto_10
    iget v2, v0, Lׅ/zp1;->J:I

    move/from16 v41, v14

    const/4 v14, 0x2

    if-ne v2, v14, :cond_18

    const-wide/high16 v26, 0x1000000000000000L

    and-long v26, v17, v26

    cmp-long v2, v26, v33

    if-eqz v2, :cond_18

    const/16 v48, 0x1

    goto :goto_11

    :cond_18
    const/16 v48, 0x0

    :goto_11
    const v2, 0x7f080361

    .line 71
    invoke-virtual {v10, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 72
    const-string v14, " "

    invoke-static {v14, v2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v42, v5

    .line 73
    iget-boolean v5, v0, Lׅ/no1;->m:Z

    if-eqz v5, :cond_1a

    move/from16 v43, v6

    :cond_19
    move-object/from16 v45, v7

    move/from16 v26, v8

    goto :goto_12

    .line 74
    :cond_1a
    iget v5, v0, Lׅ/zp1;->J:I

    move/from16 v43, v6

    const/4 v6, 0x5

    if-ne v5, v6, :cond_19

    iget-object v5, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget-object v5, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 75
    invoke-virtual {v11, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_19

    .line 76
    new-instance v26, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    const/16 v30, 0x6

    const/16 v31, 0x0

    iget-object v5, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    const/16 v28, 0x0

    const/16 v29, 0x0

    move-object/from16 v27, v5

    invoke-direct/range {v26 .. v31}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v5, v26

    const v6, 0x7f08057d

    .line 77
    invoke-virtual {v5, v6}, Landroid/preference/Preference;->setTitle(I)V

    const v6, 0x7f08058f

    .line 78
    invoke-virtual {v5, v6}, Landroid/preference/Preference;->setSummary(I)V

    .line 79
    const-string v6, "configure_cc_button"

    invoke-virtual {v5, v6}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 80
    const-string v6, "ui_player#cc_button"

    invoke-virtual {v5, v6}, Lcom/maxmpz/audioplayer/preference/PrefBase;->setTarget(Ljava/lang/String;)V

    const/4 v6, 0x1

    .line 81
    invoke-virtual {v5, v6}, Landroid/preference/Preference;->setOrder(I)V

    .line 82
    invoke-virtual {v5}, Landroid/preference/Preference;->getExtras()Landroid/os/Bundle;

    move-result-object v6

    move-object/from16 v45, v7

    .line 83
    const-string v7, "hash"

    move/from16 v26, v8

    const-string v8, "cc_button"

    invoke-virtual {v6, v7, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    iget-object v6, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v6, v5}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 85
    :goto_12
    const-string v5, "eq_preset"

    .line 86
    iget-object v6, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v6, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v5

    .line 87
    check-cast v5, Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 88
    iput-object v5, v0, Lׅ/zp1;->U:Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 89
    iget-object v6, v0, Lׅ/zp1;->T:Ljava/lang/String;

    invoke-virtual {v0, v6}, Lׅ/zp1;->f0(Ljava/lang/String;)Lׅ/dw1;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 90
    iget-wide v6, v0, Lׅ/zp1;->S:J

    cmp-long v8, v6, v33

    if-eqz v8, :cond_1b

    const/4 v6, 0x1

    goto :goto_13

    :cond_1b
    const/4 v6, 0x0

    :goto_13
    invoke-virtual {v5, v6}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIsVisible(Z)V

    .line 91
    iget-boolean v6, v0, Lׅ/no1;->m:Z

    if-nez v6, :cond_1c

    .line 92
    new-instance v6, Lׅ/ep1;

    const/4 v7, 0x1

    invoke-direct {v6, v0, v7}, Lׅ/ep1;-><init>(Lׅ/zp1;I)V

    invoke-virtual {v5, v6}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 93
    new-instance v6, Lׅ/ep1;

    const/4 v7, 0x2

    invoke-direct {v6, v0, v7}, Lׅ/ep1;-><init>(Lׅ/zp1;I)V

    invoke-virtual {v5, v6}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setOnClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 94
    invoke-virtual {v0}, Lׅ/zp1;->h0()V

    .line 95
    :cond_1c
    iget-boolean v5, v0, Lׅ/zp1;->M:Z

    if-nez v3, :cond_1e

    if-eqz v5, :cond_1d

    goto :goto_14

    :cond_1d
    const/4 v6, 0x0

    goto :goto_15

    :cond_1e
    :goto_14
    const/4 v6, 0x1

    .line 96
    :goto_15
    new-instance v7, Lׅ/qe1;

    invoke-direct {v7, v3, v5, v0}, Lׅ/qe1;-><init>(ZZLׅ/zp1;)V

    new-instance v8, Lׅ/cp1;

    invoke-direct {v8, v3, v5, v0}, Lׅ/cp1;-><init>(ZZLׅ/zp1;)V

    const-string v5, "safe"

    invoke-virtual {v0, v6, v5, v7, v8}, Lׅ/no1;->N(ZLjava/lang/String;Lׅ/qe1;Lkotlin/jvm/functions/Function1;)Landroid/preference/Preference;

    .line 97
    iget-object v5, v0, Lׅ/zp1;->R:Ljava/lang/String;

    .line 98
    const-string v6, "output_api"

    .line 99
    iget-object v7, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v7, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v6

    .line 100
    check-cast v6, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 101
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->getEntries()[Ljava/lang/CharSequence;

    move-result-object v7

    array-length v7, v7

    iget-object v8, v0, Lׅ/zp1;->z:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    move/from16 v49, v3

    const-string v3, "BAD drawable=0x"

    move/from16 v27, v7

    const-string v7, "AUtils"

    move-object/from16 v50, v12

    if-nez v27, :cond_29

    .line 102
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v51, v14

    .line 103
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v52, v13

    .line 104
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v53, v2

    const/16 v2, 0x10

    .line 105
    new-array v2, v2, [I

    move-object/from16 v27, v2

    .line 106
    iget-object v2, v0, Lׅ/zp1;->V:Ljava/util/ArrayList;

    move/from16 v54, v1

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v1

    move-object/from16 v57, v4

    move-object/from16 v56, v9

    move-object/from16 v55, v15

    move-object/from16 v15, v27

    const/4 v4, 0x0

    const/4 v9, 0x0

    :goto_16
    if-ge v9, v1, :cond_28

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v27

    add-int/lit8 v9, v9, 0x1

    move/from16 v28, v1

    move-object/from16 v1, v27

    check-cast v1, Lׅ/b51;

    move-object/from16 v27, v2

    .line 107
    iget-object v2, v1, Lׅ/b51;->B:Ljava/lang/String;

    move/from16 v29, v9

    invoke-virtual {v8, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    move-result-object v9

    if-nez v9, :cond_1f

    move-object/from16 v2, v27

    move/from16 v1, v28

    move/from16 v9, v29

    goto :goto_16

    .line 108
    :cond_1f
    iget v9, v9, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    invoke-static {v9}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->В(I)I

    move-result v9

    move-object/from16 v30, v5

    const/4 v5, -0x1

    if-ne v9, v5, :cond_20

    const/4 v9, 0x0

    .line 109
    :cond_20
    iget v5, v0, Lׅ/zp1;->J:I

    const/16 v39, 0x1

    shl-int v5, v39, v5

    and-int/2addr v5, v9

    if-eqz v5, :cond_21

    .line 110
    invoke-virtual {v11, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_22

    .line 111
    iget v5, v0, Lׅ/zp1;->J:I

    const/4 v9, 0x5

    if-eq v5, v9, :cond_22

    :cond_21
    move-object/from16 v2, v27

    move/from16 v1, v28

    move/from16 v9, v29

    move-object/from16 v5, v30

    goto :goto_16

    .line 112
    :cond_22
    invoke-virtual {v8, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object v5

    if-eqz v5, :cond_24

    .line 113
    invoke-virtual {v5}, Lׅ/jg0;->A()Z

    move-result v9

    const/16 v39, 0x1

    xor-int/lit8 v9, v9, 0x1

    .line 114
    invoke-virtual {v5}, Lׅ/jg0;->B()I

    move-result v5

    move/from16 v31, v9

    if-eqz v5, :cond_23

    const/4 v9, -0x1

    if-eq v5, v9, :cond_23

    .line 115
    :try_start_0
    invoke-virtual {v10, v5}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_17

    .line 116
    :catchall_0
    sget v9, Lkotlin/text/HexFormat;->В:I

    .line 117
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    move-result-object v9

    .line 118
    invoke-static {v5, v9}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    move-result-object v5

    .line 119
    invoke-static {v3, v5, v7}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_23
    const/4 v5, 0x0

    goto :goto_17

    :cond_24
    const/4 v5, 0x0

    const/16 v31, 0x1

    .line 120
    :goto_17
    iget v9, v1, Lׅ/b51;->y:I

    if-eqz v9, :cond_26

    invoke-virtual {v10, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_25

    goto :goto_18

    :cond_25
    move-object/from16 v1, v45

    goto :goto_18

    :cond_26
    invoke-virtual {v1, v10}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    .line 121
    :goto_18
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    array-length v1, v15

    if-ne v4, v1, :cond_27

    int-to-float v1, v4

    const/high16 v2, 0x3fe00000    # 1.75f

    mul-float v1, v1, v2

    float-to-int v1, v1

    const/16 v2, 0x8

    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    .line 125
    new-array v5, v1, [I

    .line 126
    invoke-static {v4, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    const/4 v9, 0x0

    invoke-static {v15, v9, v5, v9, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v15, v5

    goto :goto_19

    :cond_27
    const/16 v2, 0x8

    const/4 v9, 0x0

    move-object v5, v15

    :goto_19
    add-int/lit8 v47, v4, 0x1

    .line 127
    aput v31, v15, v4

    move-object v15, v5

    move-object/from16 v2, v27

    move/from16 v1, v28

    move/from16 v9, v29

    move-object/from16 v5, v30

    move/from16 v4, v47

    goto/16 :goto_16

    :cond_28
    move-object/from16 v30, v5

    const/16 v2, 0x8

    const/4 v9, 0x0

    .line 128
    new-array v1, v9, [Ljava/lang/CharSequence;

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/CharSequence;

    .line 129
    invoke-virtual {v6, v1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setEntries([Ljava/lang/CharSequence;)V

    .line 130
    new-array v1, v9, [Ljava/lang/String;

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    .line 131
    invoke-virtual {v6, v1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setStringValues([Ljava/lang/String;)V

    .line 132
    new-array v1, v9, [Landroid/graphics/drawable/Drawable;

    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Landroid/graphics/drawable/Drawable;

    .line 133
    new-array v5, v4, [I

    .line 134
    invoke-static {v15, v9, v5, v9, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 135
    invoke-virtual {v6, v1, v5}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setIcons([Landroid/graphics/drawable/Drawable;[I)V

    .line 136
    iget-object v1, v0, Lׅ/zp1;->b0:Lׅ/jp1;

    invoke-virtual {v6, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    move-object/from16 v1, v30

    goto :goto_1a

    :cond_29
    move/from16 v54, v1

    move-object/from16 v53, v2

    move-object/from16 v57, v4

    move-object/from16 v56, v9

    move-object/from16 v52, v13

    move-object/from16 v51, v14

    move-object/from16 v55, v15

    const/16 v2, 0x8

    move-object v1, v5

    .line 137
    :goto_1a
    invoke-virtual {v6, v1}, Lcom/maxmpz/audioplayer/preference/TagListPreference;->setStringValue(Ljava/lang/String;)V

    .line 138
    new-instance v1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 139
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v6, 0x1

    .line 140
    iput-boolean v6, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 141
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x17

    if-lt v4, v5, :cond_2f

    if-eqz v26, :cond_2a

    goto :goto_21

    .line 142
    :cond_2a
    sget-boolean v4, Lׅ/zp1;->c0:Z

    if-nez v4, :cond_2f

    .line 143
    const-string v4, "power"

    invoke-virtual {v10, v4}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type android.os.PowerManager"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/os/PowerManager;

    .line 144
    :try_start_1
    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/os/PowerManager;->isIgnoringBatteryOptimizations(Ljava/lang/String;)Z

    move-result v5

    iput-boolean v5, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1b

    :catchall_1
    nop

    .line 145
    :goto_1b
    iget-boolean v5, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    if-eqz v5, :cond_2c

    .line 146
    :try_start_2
    invoke-virtual {v10}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    .line 147
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/16 v9, 0x21

    const-string v12, "com.maxmpz.audioplayer.unlock"

    if-lt v6, v9, :cond_2b

    .line 148
    :try_start_3
    invoke-static/range {v33 .. v34}, Landroid/content/pm/PackageManager$PackageInfoFlags;->of(J)Landroid/content/pm/PackageManager$PackageInfoFlags;

    move-result-object v6

    invoke-virtual {v5, v12, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;Landroid/content/pm/PackageManager$PackageInfoFlags;)Landroid/content/pm/PackageInfo;

    goto :goto_1c

    :catchall_2
    nop

    goto :goto_1d

    :cond_2b
    const/4 v9, 0x0

    .line 149
    invoke-virtual {v5, v12, v9}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 150
    :goto_1c
    invoke-virtual {v4, v12}, Landroid/os/PowerManager;->isIgnoringBatteryOptimizations(Ljava/lang/String;)Z

    move-result v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_1e

    :cond_2c
    :goto_1d
    const/4 v4, 0x1

    .line 151
    :goto_1e
    iget-boolean v5, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    if-eqz v5, :cond_2e

    if-nez v4, :cond_2d

    goto :goto_1f

    :cond_2d
    const/4 v4, 0x0

    goto :goto_20

    :cond_2e
    :goto_1f
    const/4 v4, 0x1

    :goto_20
    if-nez v4, :cond_30

    const/16 v39, 0x1

    .line 152
    sput-boolean v39, Lׅ/zp1;->c0:Z

    goto :goto_22

    :cond_2f
    :goto_21
    const/4 v4, 0x0

    .line 153
    :cond_30
    :goto_22
    new-instance v5, Lׅ/pi;

    const/4 v12, 0x6

    invoke-direct {v5, v0, v12, v1}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const-string v1, "bg_warn"

    const/4 v13, 0x4

    invoke-static {v0, v4, v1, v5, v13}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 154
    iget-object v1, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget-object v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    const-string v4, "com.maxmpz.audioplayer/output.usbx"

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    new-instance v4, Lׅ/y0;

    const/4 v14, 0x7

    invoke-direct {v4, v14, v0}, Lׅ/y0;-><init>(ILjava/lang/Object;)V

    const-string v5, "output_hint"

    invoke-static {v0, v1, v5, v4, v13}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 155
    const-string v1, "top_output_info"

    .line 156
    iget-object v4, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v4, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v1

    .line 157
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    const/16 v15, 0xa

    if-eqz v1, :cond_36

    .line 158
    iget v4, v0, Lׅ/zp1;->J:I

    invoke-static {v4}, Lׅ/f11;->K(I)I

    move-result v4

    if-eqz v4, :cond_31

    const/4 v5, -0x1

    if-eq v4, v5, :cond_31

    .line 159
    :try_start_4
    invoke-virtual {v10, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_23

    .line 160
    :catchall_3
    sget v5, Lkotlin/text/HexFormat;->В:I

    .line 161
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    move-result-object v5

    .line 162
    invoke-static {v4, v5}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    move-result-object v4

    .line 163
    invoke-static {v3, v4, v7}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_31
    const/4 v4, 0x0

    .line 164
    :goto_23
    invoke-virtual {v1, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 165
    new-instance v4, Lׅ/dw1;

    .line 166
    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    const v5, 0x7f0804b2

    .line 167
    invoke-virtual {v10, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v28

    .line 168
    iget v5, v0, Lׅ/zp1;->J:I

    invoke-static {v10, v5}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v29

    const/16 v30, 0x0

    const/16 v31, 0x1

    .line 169
    iget-object v5, v0, Lׅ/zp1;->W:Ljava/lang/String;

    move-object/from16 v27, v5

    move-object/from16 v26, v10

    invoke-static/range {v26 .. v31}, Lׅ/qa0;->х(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/CharSequence;

    move-result-object v5

    move-object/from16 v6, v26

    .line 170
    invoke-virtual {v4, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 171
    iget-object v5, v0, Lׅ/zp1;->L:Ljava/lang/String;

    if-eqz v5, :cond_33

    .line 172
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v9

    if-nez v9, :cond_32

    goto :goto_24

    .line 173
    :cond_32
    invoke-virtual {v4, v15}, Lׅ/dw1;->В(C)V

    const v9, 0x7f0804b9

    .line 174
    invoke-virtual {v6, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v28

    const/16 v30, 0x0

    const/16 v31, 0x1

    .line 175
    iget-object v9, v0, Lׅ/zp1;->W:Ljava/lang/String;

    move-object/from16 v29, v5

    move-object/from16 v26, v6

    move-object/from16 v27, v9

    invoke-static/range {v26 .. v31}, Lׅ/qa0;->х(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/CharSequence;

    move-result-object v5

    .line 176
    invoke-virtual {v4, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    goto :goto_25

    :cond_33
    :goto_24
    if-eqz v57, :cond_35

    .line 177
    invoke-virtual/range {v57 .. v57}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_34

    goto :goto_25

    .line 178
    :cond_34
    invoke-virtual {v4, v15}, Lׅ/dw1;->В(C)V

    move-object/from16 v5, v57

    .line 179
    invoke-virtual {v4, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 180
    :cond_35
    :goto_25
    invoke-virtual {v1, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    goto :goto_26

    :cond_36
    move-object v6, v10

    .line 181
    :goto_26
    iget-object v1, v0, Lׅ/zp1;->Q:Lׅ/b51;

    .line 182
    const-string v4, "top_output_info2"

    .line 183
    iget-object v5, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v5, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v4

    .line 184
    check-cast v4, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 185
    iget-object v5, v0, Lׅ/zp1;->R:Ljava/lang/String;

    invoke-virtual {v8, v5}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object v5

    if-eqz v5, :cond_38

    .line 186
    invoke-virtual {v5}, Lׅ/jg0;->A()Z

    move-result v8

    const/16 v39, 0x1

    xor-int/lit8 v8, v8, 0x1

    invoke-virtual {v4, v8}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 187
    invoke-virtual {v5}, Lׅ/jg0;->B()I

    move-result v8

    if-eqz v8, :cond_37

    const/4 v9, -0x1

    if-eq v8, v9, :cond_37

    .line 188
    :try_start_5
    invoke-virtual {v6, v8}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_27

    .line 189
    :catchall_4
    sget v9, Lkotlin/text/HexFormat;->В:I

    .line 190
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    move-result-object v9

    .line 191
    invoke-static {v8, v9}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    move-result-object v8

    .line 192
    invoke-static {v3, v8, v7}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_37
    const/4 v3, 0x0

    .line 193
    :goto_27
    invoke-virtual {v4, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 194
    :cond_38
    invoke-virtual {v1, v6}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 195
    new-instance v7, Lׅ/dw1;

    .line 196
    invoke-direct {v7}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 197
    new-instance v8, Landroid/text/style/ForegroundColorSpan;

    const v9, 0x1010435

    invoke-static {v6, v9}, Lcom/maxmpz/utils/AUtils;->u(Landroid/content/Context;I)I

    move-result v9

    invoke-direct {v8, v9}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    invoke-virtual {v7, v3, v8}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 198
    instance-of v3, v5, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;

    if-eqz v3, :cond_3a

    .line 199
    check-cast v5, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;

    invoke-virtual {v5, v6}, Lcom/maxmpz/audioplayer/output/athd/AthdPluginService;->у(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_3d

    .line 200
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_39

    goto :goto_29

    .line 201
    :cond_39
    invoke-virtual {v7, v15}, Lׅ/dw1;->В(C)V

    const v3, 0x7f080a6c

    .line 202
    invoke-virtual {v6, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 203
    invoke-static {v1, v3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    goto :goto_29

    :cond_3a
    if-eqz v5, :cond_3d

    .line 204
    iget v3, v1, Lׅ/b51;->р:I

    if-eqz v3, :cond_3b

    invoke-virtual {v6, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_28

    :cond_3b
    iget-object v1, v1, Lׅ/b51;->P:Ljava/lang/String;

    :goto_28
    if-eqz v1, :cond_3d

    .line 205
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_3c

    goto :goto_29

    .line 206
    :cond_3c
    invoke-virtual {v7, v15}, Lׅ/dw1;->В(C)V

    .line 207
    invoke-virtual {v7, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 208
    :cond_3d
    :goto_29
    invoke-virtual {v4, v7}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 209
    iget-object v1, v0, Lׅ/zp1;->Q:Lׅ/b51;

    .line 210
    const-string v3, "output_info"

    .line 211
    iget-object v4, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v4, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v3

    .line 212
    check-cast v3, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 213
    new-instance v4, Lׅ/dw1;

    .line 214
    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 215
    const-string v26, "-"

    const v5, 0x7f080a6a

    iget-object v7, v0, Lׅ/zp1;->W:Ljava/lang/String;

    const v8, 0x7f0809de

    if-eqz v16, :cond_43

    if-eqz v49, :cond_3e

    const v9, 0x7f0808b7

    .line 216
    invoke-virtual {v6, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 217
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v10, v56

    invoke-virtual {v10, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    goto :goto_2a

    :cond_3e
    move-object/from16 v10, v56

    move-object/from16 v9, v45

    .line 218
    :goto_2a
    invoke-virtual {v6, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    if-eqz v1, :cond_3f

    .line 219
    invoke-virtual {v1, v6}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v27

    move-object/from16 v5, v27

    goto :goto_2b

    :cond_3f
    move-object/from16 v5, v26

    :goto_2b
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 220
    invoke-static {v5, v2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 221
    invoke-virtual {v4, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 222
    invoke-virtual {v4, v15}, Lׅ/dw1;->В(C)V

    .line 223
    new-instance v2, Lׅ/dw1;

    .line 224
    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    move-object/from16 v14, v55

    const/4 v5, 0x0

    .line 225
    invoke-static {v6, v2, v5, v14}, Lׅ/ww0;->K(Landroid/content/Context;Lׅ/dw1;Ljava/lang/String;Lcom/maxmpz/widget/StateBus;)V

    .line 226
    new-instance v9, Lׅ/dw1;

    .line 227
    invoke-direct {v9, v7}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 228
    invoke-virtual {v6, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 229
    const-string v5, "%1$s"

    const-string v12, "%2$s"

    filled-new-array {v5, v12}, [Ljava/lang/String;

    move-result-object v5

    const/4 v12, 0x2

    new-array v15, v12, [Ljava/lang/CharSequence;

    const/16 v47, 0x0

    aput-object v8, v15, v47

    const/16 v39, 0x1

    aput-object v2, v15, v39

    .line 230
    invoke-static {v9, v5, v15}, Landroid/text/TextUtils;->replace(Ljava/lang/CharSequence;[Ljava/lang/String;[Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    .line 231
    invoke-virtual {v4, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    if-nez v1, :cond_41

    .line 232
    iget-object v1, v0, Lׅ/zp1;->G:Landroid/graphics/drawable/InsetDrawable;

    if-nez v1, :cond_40

    new-instance v1, Landroid/graphics/drawable/InsetDrawable;

    .line 233
    new-instance v2, Lcom/maxmpz/widget/base/ProgressBar;

    .line 234
    invoke-direct {v2, v6}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;)V

    .line 235
    invoke-virtual {v2}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    .line 236
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    iget v5, v5, Landroid/util/DisplayMetrics;->density:F

    const/high16 v8, 0x41000000    # 8.0f

    mul-float v5, v5, v8

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    .line 237
    invoke-direct {v1, v2, v5}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 238
    iput-object v1, v0, Lׅ/zp1;->G:Landroid/graphics/drawable/InsetDrawable;

    .line 239
    :cond_40
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 240
    invoke-virtual {v1}, Landroid/graphics/drawable/InsetDrawable;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    instance-of v2, v1, Landroid/graphics/drawable/Animatable;

    if-eqz v2, :cond_42

    check-cast v1, Landroid/graphics/drawable/Animatable;

    invoke-interface {v1}, Landroid/graphics/drawable/Animatable;->start()V

    goto :goto_2c

    :cond_41
    const v1, 0x7f0202a3

    .line 241
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    :cond_42
    :goto_2c
    const/16 v1, 0xff

    .line 242
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlpha(I)V

    goto :goto_2d

    :cond_43
    move-object/from16 v14, v55

    move-object/from16 v10, v56

    .line 243
    invoke-virtual {v6, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f080348

    invoke-virtual {v6, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    const/4 v12, 0x2

    .line 244
    new-array v5, v12, [Ljava/lang/Object;

    const/16 v47, 0x0

    aput-object v1, v5, v47

    const/16 v39, 0x1

    aput-object v2, v5, v39

    .line 245
    invoke-static {v7, v5}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 246
    invoke-virtual {v4, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    const v1, 0x7f0202a4

    .line 247
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    const/16 v1, 0x80

    .line 248
    invoke-virtual {v3, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlpha(I)V

    .line 249
    :goto_2d
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 250
    invoke-virtual {v3, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 251
    new-instance v1, Lׅ/cx;

    invoke-direct {v1}, Lׅ/cx;-><init>()V

    .line 252
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    move/from16 v8, v54

    and-int/lit16 v3, v8, 0x3ff0

    const v12, 0x7f08028f

    if-eqz v41, :cond_44

    const/4 v4, -0x2

    .line 253
    invoke-virtual {v1, v4}, Lׅ/cx;->В(I)V

    .line 254
    invoke-virtual {v6, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_44
    const v15, 0x7f0801b9

    const/4 v4, -0x3

    if-eqz v48, :cond_45

    .line 255
    invoke-virtual {v1, v4}, Lׅ/cx;->В(I)V

    .line 256
    invoke-virtual {v6, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_45
    const/4 v9, 0x0

    .line 257
    invoke-virtual {v1, v9}, Lׅ/cx;->В(I)V

    const v5, 0x7f080571

    .line 258
    invoke-virtual {v6, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    and-int/lit16 v9, v8, 0x3ff0

    if-nez v9, :cond_46

    const/4 v9, -0x1

    goto :goto_2e

    .line 259
    :cond_46
    invoke-static {v3}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    move-result v9

    .line 260
    :goto_2e
    invoke-static {v3}, Lׅ/pl2;->k(I)I

    move-result v4

    const/16 v15, 0x3c

    if-gt v9, v4, :cond_49

    :goto_2f
    const/16 v39, 0x1

    shl-int v32, v39, v9

    const v41, 0x3ff03ff0

    and-int v32, v32, v41

    and-int v41, v3, v32

    if-eqz v41, :cond_47

    .line 261
    invoke-static/range {v32 .. v32}, Lׅ/pl2;->l(I)I

    move-result v5

    if-eqz v5, :cond_47

    .line 262
    invoke-virtual {v1, v5}, Lׅ/cx;->В(I)V

    move-object/from16 v12, v53

    .line 263
    invoke-static {v12, v5, v15}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_47
    move-object/from16 v12, v53

    :goto_30
    if-eq v9, v4, :cond_48

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v53, v12

    const v5, 0x7f080571

    const v12, 0x7f08028f

    goto :goto_2f

    :cond_48
    :goto_31
    move-object/from16 v3, v52

    goto :goto_32

    :cond_49
    move-object/from16 v12, v53

    goto :goto_31

    .line 264
    :goto_32
    iget v5, v3, Lׅ/zf0;->А:I

    if-eqz v40, :cond_4a

    if-nez v19, :cond_4a

    const/4 v3, 0x1

    goto :goto_33

    :cond_4a
    const/4 v3, 0x0

    .line 265
    :goto_33
    iget v4, v1, Lׅ/cx;->B:I

    const/4 v9, 0x1

    if-le v4, v9, :cond_4b

    const/4 v4, 0x1

    goto :goto_34

    :cond_4b
    const/4 v4, 0x0

    :goto_34
    new-instance v0, Lׅ/ip1;

    move v15, v4

    move-object/from16 v62, v6

    move-object/from16 v60, v7

    move/from16 v54, v8

    move-object/from16 v61, v10

    move-object/from16 v59, v12

    move/from16 v8, v19

    move-object/from16 v58, v20

    move/from16 v4, v22

    move/from16 v7, v40

    move-object/from16 v12, v42

    move/from16 v6, v43

    move-object/from16 v9, v44

    move-object/from16 v10, p0

    invoke-direct/range {v0 .. v10}, Lׅ/ip1;-><init>(Lׅ/cx;Ljava/util/ArrayList;ZZIZZZLׅ/x10;Lׅ/zp1;)V

    move-object v3, v1

    move v1, v7

    move v2, v8

    move-object v6, v9

    move v9, v4

    move-object v4, v0

    move-object v0, v10

    const-string v7, "sample_rate"

    invoke-static {v0, v15, v7, v4, v13}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 266
    const-string v4, "sample_rate_static"

    .line 267
    iget-object v7, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v7, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v4

    .line 268
    check-cast v4, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 269
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    if-eqz v16, :cond_4c

    const v7, 0x7f0d079c

    .line 270
    invoke-interface {v14, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v7

    goto :goto_35

    :cond_4c
    const/4 v7, 0x0

    .line 271
    :goto_35
    iget v3, v3, Lׅ/cx;->B:I

    const/4 v8, 0x1

    if-le v3, v8, :cond_57

    move-object/from16 v3, v59

    if-eqz v16, :cond_4e

    const/16 v8, 0x3c

    .line 272
    invoke-static {v3, v7, v8}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v7

    const v13, 0x7f0d0786

    .line 273
    invoke-interface {v14, v13}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v13

    if-eqz v13, :cond_4d

    goto :goto_36

    :cond_4d
    const v13, 0x7f0d04ff

    .line 274
    invoke-interface {v14, v13}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v13

    .line 275
    :goto_36
    invoke-static {v3, v13, v8}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v13

    goto :goto_37

    :cond_4e
    move-object/from16 v7, v26

    const/4 v13, 0x0

    .line 276
    :goto_37
    new-instance v8, Lׅ/dw1;

    .line 277
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    if-eqz v9, :cond_50

    if-eqz v1, :cond_4f

    if-eqz v2, :cond_50

    :cond_4f
    move-object/from16 v3, v62

    const v10, 0x7f08028f

    goto :goto_38

    :cond_50
    move-object/from16 v10, v62

    goto :goto_3a

    .line 278
    :goto_38
    invoke-virtual {v3, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    move/from16 v40, v1

    move-object v1, v10

    move-object v10, v3

    :goto_39
    const v3, 0x7f08094b

    goto :goto_3b

    :goto_3a
    if-eqz v1, :cond_51

    if-nez v2, :cond_51

    .line 279
    iget-object v15, v6, Lׅ/x10;->j:Lׅ/ci0;

    .line 280
    iget v15, v15, Lׅ/zf0;->А:I

    move/from16 v40, v1

    const/16 v1, 0x3c

    .line 281
    invoke-static {v3, v15, v1}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v1

    goto :goto_39

    :cond_51
    move/from16 v40, v1

    const/16 v1, 0x3c

    if-nez v5, :cond_52

    const v15, 0x7f080571

    .line 282
    invoke-virtual {v10, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_39

    :cond_52
    const/4 v15, -0x3

    if-ne v5, v15, :cond_53

    const v15, 0x7f0801b9

    .line 283
    invoke-virtual {v10, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_39

    .line 284
    :cond_53
    invoke-static {v3, v5, v1}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v1

    goto :goto_39

    .line 285
    :goto_3b
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v15

    invoke-static {v1, v15}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v8, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    if-eqz v2, :cond_55

    move-object/from16 v1, v61

    .line 286
    invoke-virtual {v8, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    const v1, 0x7f08012b

    .line 287
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 288
    new-instance v3, Lׅ/sl;

    .line 289
    const-string v15, "settings/audio_bit_perfect#global_follow_sr"

    invoke-direct {v3, v15}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 290
    invoke-virtual {v8, v1, v3}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    :cond_54
    :goto_3c
    const/16 v1, 0xa

    goto :goto_3d

    :cond_55
    move-object/from16 v1, v61

    if-eqz v40, :cond_54

    .line 291
    invoke-virtual {v8, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    const v1, 0x7f080223

    .line 292
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 293
    new-instance v3, Landroid/text/style/URLSpan;

    const-string v15, "#dsd_remaster_sample_rate"

    invoke-direct {v3, v15}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v1, v3}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    goto :goto_3c

    .line 294
    :goto_3d
    invoke-virtual {v8, v1}, Lׅ/dw1;->В(C)V

    const v15, 0x7f080a6a

    .line 295
    invoke-virtual {v10, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v7, v3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 296
    invoke-virtual {v8, v12}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    if-eqz v13, :cond_56

    .line 297
    invoke-virtual {v8, v1}, Lׅ/dw1;->В(C)V

    const v1, 0x7f080570

    .line 298
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x2

    .line 299
    new-array v1, v7, [Ljava/lang/Object;

    const/16 v47, 0x0

    aput-object v3, v1, v47

    const/16 v39, 0x1

    aput-object v13, v1, v39

    move-object/from16 v13, v60

    invoke-static {v13, v1}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v8, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    goto :goto_3e

    :cond_56
    move-object/from16 v13, v60

    .line 300
    :goto_3e
    invoke-virtual {v4, v8}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    :goto_3f
    const/4 v1, -0x3

    goto :goto_41

    :cond_57
    move/from16 v40, v1

    move-object/from16 v3, v59

    move-object/from16 v13, v60

    move-object/from16 v10, v62

    const v15, 0x7f080a6a

    const v1, 0x7f0808bb

    .line 301
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    if-nez v7, :cond_58

    move-object/from16 v3, v26

    goto :goto_40

    :cond_58
    const/16 v8, 0x3c

    .line 302
    invoke-static {v3, v7, v8}, Lׅ/pl2;->O(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v3

    .line 303
    :goto_40
    invoke-static {v3, v1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    goto :goto_3f

    :goto_41
    if-ne v5, v1, :cond_59

    const/4 v1, 0x1

    goto :goto_42

    :cond_59
    const/4 v1, 0x0

    .line 304
    :goto_42
    const-string v3, "codec_sr_hint"

    const/16 v4, 0xc

    const/4 v5, 0x0

    invoke-static {v0, v1, v3, v5, v4}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 305
    const-string v1, "follow_sr_hint1"

    invoke-static {v0, v9, v1, v5, v4}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 306
    new-instance v0, Lׅ/hp1;

    move-object v1, v11

    move-object v11, v5

    move-wide/from16 v4, v17

    move-object/from16 v17, v1

    move-object/from16 v3, p0

    move/from16 v7, v23

    move/from16 v1, v40

    move/from16 v8, v54

    const/16 v15, 0xc

    invoke-direct/range {v0 .. v8}, Lׅ/hp1;-><init>(ZZLׅ/zp1;JLׅ/x10;II)V

    move-object v1, v0

    move-object v0, v3

    move-wide/from16 v18, v4

    move-object/from16 v44, v6

    const-string v2, "allowed_srs"

    const/4 v3, 0x4

    invoke-static {v0, v9, v2, v1, v3}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 307
    const-string v1, "follow_sr_hint2"

    invoke-static {v0, v9, v1, v11, v15}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    if-eqz v9, :cond_5a

    move-wide/from16 v2, v18

    goto :goto_43

    :cond_5a
    move-wide/from16 v2, v33

    .line 308
    :goto_43
    new-instance v8, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0x1

    .line 309
    const-class v43, Lׅ/x10;

    const-string v45, "prefer_base_rate"

    const-string v46, "getPrefer_base_rate()Z"

    move-object/from16 v40, v8

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v9, v44

    .line 310
    const-string v1, "prefer_base_rate"

    const-wide/32 v4, 0x20000000

    const/4 v6, 0x1

    const/4 v7, 0x0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 311
    new-instance v1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 312
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 313
    iget-object v2, v9, Lׅ/x10;->z:Lׅ/zh0;

    .line 314
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 315
    iput-boolean v2, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 316
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1c

    if-lt v3, v4, :cond_5f

    const-wide/32 v4, 0x1000000

    and-long v4, v18, v4

    cmp-long v6, v4, v33

    if-eqz v6, :cond_5f

    .line 317
    sget-object v4, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->A:Landroid/bluetooth/BluetoothDevice;

    if-eqz v4, :cond_5e

    const/16 v2, 0x22

    if-lt v3, v2, :cond_5d

    .line 318
    iget-object v2, v0, Lׅ/zp1;->L:Ljava/lang/String;

    if-nez v2, :cond_5b

    .line 319
    :try_start_6
    invoke-virtual {v4}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    move-result-object v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    goto :goto_44

    :catchall_5
    nop

    const/4 v6, 0x0

    :goto_44
    move-object v2, v6

    .line 320
    :cond_5b
    iget-object v3, v0, Lׅ/zp1;->L:Ljava/lang/String;

    if-nez v3, :cond_5c

    invoke-virtual {v4}, Landroid/bluetooth/BluetoothDevice;->getAddress()Ljava/lang/String;

    move-result-object v6

    goto :goto_45

    :cond_5c
    const/4 v6, 0x0

    .line 321
    :goto_45
    invoke-static {v10, v2, v6}, Lׅ/si;->B(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/companion/AssociationInfo;

    move-result-object v2

    if-nez v2, :cond_5d

    const/4 v2, 0x0

    .line 322
    iput-boolean v2, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    :cond_5d
    const/4 v2, 0x1

    :cond_5e
    const/4 v3, 0x0

    goto :goto_46

    :cond_5f
    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 323
    :goto_46
    new-instance v5, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0x19

    .line 324
    const-class v43, Lׅ/x10;

    const-string v45, "set_codec_sr"

    const-string v46, "getSet_codec_sr()Z"

    move-object/from16 v40, v5

    move-object/from16 v44, v9

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 325
    new-instance v7, Lׅ/y0;

    const/16 v11, 0x8

    invoke-direct {v7, v11, v1}, Lׅ/y0;-><init>(ILjava/lang/Object;)V

    new-instance v8, Lׅ/kp1;

    const/4 v1, 0x0

    invoke-direct {v8, v1, v9, v0}, Lׅ/kp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    const-string v1, "set_codec_sr"

    const/4 v4, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {v0 .. v8}, Lׅ/zp1;->i0(Ljava/lang/String;ZZZLׅ/ni;ZLׅ/y0;Lkotlin/jvm/functions/Function1;)Landroid/preference/TwoStatePreference;

    const/16 v39, 0x1

    xor-int/lit8 v1, v3, 0x1

    .line 326
    const-string v2, "set_codec_sr_hint"

    const/4 v5, 0x0

    invoke-static {v0, v1, v2, v5, v15}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 327
    new-instance v4, Lkotlin/jvm/internal/Ref$IntRef;

    .line 328
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 329
    iget-object v1, v9, Lׅ/x10;->a:Lׅ/ci0;

    .line 330
    iget v1, v1, Lׅ/zf0;->А:I

    .line 331
    iput v1, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 332
    new-instance v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 333
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 334
    iget-object v7, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    const v1, 0x7f080571

    invoke-virtual {v7, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 335
    iput-object v1, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    if-eqz v24, :cond_60

    const/4 v8, 0x1

    goto :goto_47

    :cond_60
    const/4 v8, 0x0

    .line 336
    :goto_47
    new-instance v0, Lׅ/fp1;

    move-object/from16 v1, p0

    move-object v6, v9

    move/from16 v2, v24

    move/from16 v3, v48

    invoke-direct/range {v0 .. v6}, Lׅ/fp1;-><init>(Lׅ/zp1;IZLkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lׅ/x10;)V

    move-object/from16 v44, v1

    move-object v1, v0

    move-object/from16 v0, v44

    move-object/from16 v44, v6

    const-string v3, "sample_fmt"

    const/4 v4, 0x4

    invoke-static {v0, v8, v3, v1, v4}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 337
    const-string v1, "sample_bits_static"

    .line 338
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v1

    .line 339
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 340
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    if-eqz v2, :cond_65

    if-eqz v16, :cond_62

    const v2, 0x7f0d00b3

    .line 341
    invoke-interface {v14, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v2

    .line 342
    invoke-static {v7, v2}, Lׅ/vp0;->r(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v26

    const v2, 0x7f0d0785

    .line 343
    invoke-interface {v14, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v2

    const/4 v9, -0x1

    if-eq v2, v9, :cond_61

    goto :goto_48

    :cond_61
    const v2, 0x7f0d04fe

    .line 344
    invoke-interface {v14, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v2

    .line 345
    :goto_48
    invoke-static {v7, v2}, Lׅ/vp0;->r(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v6

    :goto_49
    move-object/from16 v2, v26

    goto :goto_4a

    :cond_62
    const/4 v6, 0x0

    goto :goto_49

    .line 346
    :goto_4a
    new-instance v3, Lׅ/dw1;

    .line 347
    invoke-direct {v3}, Landroid/text/SpannableStringBuilder;-><init>()V

    const v4, 0x7f08094b

    .line 348
    invoke-virtual {v7, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 349
    iget-object v5, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    invoke-static {v5, v4}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    const/16 v4, 0xa

    .line 350
    invoke-virtual {v3, v4}, Lׅ/dw1;->В(C)V

    const v5, 0x7f080a6a

    .line 351
    invoke-virtual {v7, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 352
    invoke-static {v2, v5}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 353
    invoke-virtual {v3, v12}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    if-eqz v6, :cond_64

    .line 354
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_63

    goto :goto_4b

    .line 355
    :cond_63
    invoke-virtual {v3, v4}, Lׅ/dw1;->В(C)V

    const v2, 0x7f080570

    .line 356
    invoke-virtual {v7, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x2

    .line 357
    new-array v4, v7, [Ljava/lang/Object;

    const/16 v47, 0x0

    aput-object v2, v4, v47

    const/16 v39, 0x1

    aput-object v6, v4, v39

    .line 358
    invoke-static {v13, v4}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 359
    invoke-virtual {v3, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 360
    :cond_64
    :goto_4b
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    const/4 v9, 0x0

    goto :goto_4e

    :cond_65
    if-eqz v16, :cond_67

    .line 361
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const v3, 0x7f080126

    .line 362
    invoke-virtual {v7, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, v51

    .line 363
    invoke-static {v4, v3}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v6, 0x1

    const/4 v9, 0x0

    .line 364
    invoke-static {v2, v14, v6, v3, v9}, Lׅ/vp0;->i(Ljava/lang/StringBuilder;Lcom/maxmpz/widget/StateBus;ZLjava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_66

    .line 365
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v26

    :cond_66
    :goto_4c
    move-object/from16 v2, v26

    goto :goto_4d

    :cond_67
    const/4 v9, 0x0

    goto :goto_4c

    :goto_4d
    const v3, 0x7f0808ba

    .line 366
    invoke-virtual {v7, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 367
    invoke-static {v2, v3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 368
    :goto_4e
    const-string v1, "sr_and_format_warnings"

    .line 369
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v1

    .line 370
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    if-eqz v1, :cond_6b

    .line 371
    new-instance v2, Lׅ/dw1;

    .line 372
    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    const-wide/32 v3, 0x400000

    and-long v3, v18, v3

    cmp-long v5, v3, v33

    if-nez v5, :cond_68

    const v3, 0x7f08056b

    .line 373
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 374
    invoke-virtual {v2, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    :cond_68
    const-wide/high16 v3, 0x800000000000000L

    and-long v3, v18, v3

    cmp-long v5, v3, v33

    if-eqz v5, :cond_6a

    .line 375
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v3

    if-lez v3, :cond_69

    const-string v3, "\n\n"

    invoke-virtual {v2, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    :cond_69
    const v3, 0x7f0808b8

    .line 376
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 377
    invoke-virtual {v2, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 378
    :cond_6a
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    :cond_6b
    if-eqz v35, :cond_6d

    const-wide v1, 0x20000000000L

    and-long v1, v37, v1

    cmp-long v3, v1, v33

    if-eqz v3, :cond_6c

    const/4 v6, 0x1

    goto :goto_4f

    :cond_6c
    const/4 v6, 0x0

    :goto_4f
    if-eqz v6, :cond_6d

    const/4 v6, 0x1

    goto :goto_50

    :cond_6d
    const/4 v6, 0x0

    .line 379
    :goto_50
    const-string v1, "direct_no_effect"

    const/4 v5, 0x0

    invoke-static {v0, v6, v1, v5, v15}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    if-eqz v35, :cond_6e

    if-nez v36, :cond_6e

    const/4 v6, 0x1

    goto :goto_51

    :cond_6e
    const/4 v6, 0x0

    .line 380
    :goto_51
    const-string v1, "pref_sr_format_effects_override_hint"

    invoke-static {v0, v6, v1, v5, v15}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 381
    new-instance v6, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0x18

    .line 382
    const-class v43, Lׅ/x10;

    const-string v45, "pipeline64"

    const-string v46, "getPipeline64()I"

    move-object/from16 v40, v6

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v10, v44

    const/4 v7, 0x0

    const/16 v8, 0x60

    .line 383
    const-string v1, "pipeline64"

    const-wide/32 v4, 0x2000000

    move-wide/from16 v2, v18

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->o0(Lׅ/zp1;Ljava/lang/String;JJLׅ/ni;Lׅ/xp1;I)Landroid/preference/Preference;

    move-result-object v1

    if-eqz v1, :cond_6f

    const/4 v6, 0x1

    goto :goto_52

    :cond_6f
    const/4 v6, 0x0

    .line 384
    :goto_52
    iget-object v0, v10, Lׅ/x10;->f:Lׅ/ci0;

    .line 385
    iget v1, v0, Lׅ/zf0;->А:I

    .line 386
    sget-object v12, Lׅ/z10;->Н:Lׅ/z10;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 387
    sget-object v0, Lׅ/z10;->С:Lׅ/mt1;

    .line 388
    iget-boolean v2, v0, Lׅ/hh;->А:Z

    .line 389
    new-instance v0, Lׅ/vp1;

    const v4, 0x7f08012b

    const-string v5, "audio_bit_perfect#global_pipeline64"

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, Lׅ/vp1;-><init>(IZLׅ/zp1;ILjava/lang/String;)V

    move-object v1, v0

    move-object v0, v3

    const-string v2, "pipeline64_static"

    const/4 v3, 0x4

    invoke-static {v0, v6, v2, v1, v3}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    move-object v1, v10

    move/from16 v4, v16

    move-wide/from16 v2, v18

    move/from16 v5, v25

    .line 390
    invoke-virtual/range {v0 .. v5}, Lׅ/zp1;->l0(Lׅ/x10;JZI)V

    move-object/from16 v44, v1

    .line 391
    new-instance v6, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0x17

    .line 392
    const-class v43, Lׅ/x10;

    const-string v45, "perfect_bit_perfect"

    const-string v46, "getPerfect_bit_perfect()I"

    move-object/from16 v40, v6

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v10, v44

    .line 393
    new-instance v7, Lׅ/xp1;

    .line 394
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    const/16 v8, 0x40

    .line 395
    const-string v1, "perfect_bit_perfect"

    const-wide/32 v4, 0x8000000

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->o0(Lׅ/zp1;Ljava/lang/String;JJLׅ/ni;Lׅ/xp1;I)Landroid/preference/Preference;

    move-result-object v1

    if-eqz v1, :cond_70

    const/4 v6, 0x1

    :goto_53
    move-object/from16 v0, v50

    goto :goto_54

    :cond_70
    const/4 v6, 0x0

    goto :goto_53

    .line 396
    :goto_54
    iget v1, v0, Lׅ/zf0;->А:I

    .line 397
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 398
    sget-object v0, Lׅ/z10;->с:Lׅ/mt1;

    .line 399
    iget-boolean v2, v0, Lׅ/hh;->А:Z

    .line 400
    new-instance v0, Lׅ/vp1;

    const v4, 0x7f08012b

    const-string v5, "audio_bit_perfect#global_perfect_bit_perfect"

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, Lׅ/vp1;-><init>(IZLׅ/zp1;ILjava/lang/String;)V

    move-object v1, v0

    move-object v0, v3

    const-string v2, "perfect_bit_perfect_static"

    const/4 v3, 0x4

    invoke-static {v0, v6, v2, v1, v3}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    move-object/from16 v12, v58

    if-eqz v12, :cond_71

    .line 401
    iget-wide v1, v12, Lׅ/m31;->В:J

    goto :goto_55

    :cond_71
    move-wide/from16 v1, v33

    .line 402
    :goto_55
    iget-object v13, v10, Lׅ/x10;->u:Lׅ/zh0;

    const-wide/32 v3, 0x40000

    and-long v3, v18, v3

    cmp-long v5, v3, v33

    if-eqz v5, :cond_72

    const/4 v14, 0x1

    goto :goto_56

    :cond_72
    const/4 v14, 0x0

    .line 403
    :goto_56
    new-instance v3, Lׅ/kp1;

    invoke-direct {v3, v10, v0}, Lׅ/kp1;-><init>(Lׅ/x10;Lׅ/zp1;)V

    const-string v4, "volume_type"

    const/4 v5, 0x4

    invoke-static {v0, v14, v4, v3, v5}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 404
    new-instance v3, Lׅ/wp1;

    invoke-direct {v3, v1, v2, v0, v10}, Lׅ/wp1;-><init>(JLׅ/zp1;Lׅ/x10;)V

    const-string v1, "volume_type_static"

    invoke-static {v0, v14, v1, v3, v5}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 405
    const-string v1, "volume_type_hints"

    const/4 v5, 0x0

    invoke-static {v0, v14, v1, v5, v15}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 406
    new-instance v8, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0x1b

    .line 407
    const-class v43, Lׅ/x10;

    const-string v45, "sync_hw_volume"

    const-string v46, "getSync_hw_volume()Z"

    move-object/from16 v40, v8

    move-object/from16 v44, v10

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 408
    const-string v1, "sync_hw_volume"

    const-wide/32 v4, 0x40000

    const/4 v6, 0x1

    const/4 v7, 0x1

    move-wide/from16 v2, v18

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 409
    const-string v1, "sync_hw_volume_hint"

    const/4 v5, 0x0

    invoke-static {v0, v14, v1, v5, v15}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 410
    new-instance v8, Lׅ/ni;

    const/16 v42, 0x1c

    .line 411
    const-class v43, Lׅ/x10;

    const-string v45, "restore_hw_volume"

    const-string v46, "getRestore_hw_volume()Z"

    move-object/from16 v40, v8

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 412
    const-string v1, "restore_hw_volume"

    const-wide v4, 0x200000000L

    const/4 v7, 0x0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    move-result-object v1

    if-eqz v1, :cond_73

    .line 413
    iget-boolean v4, v13, Lׅ/hh;->А:Z

    .line 414
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    :cond_73
    const-wide v4, 0x200000000L

    and-long/2addr v4, v2

    cmp-long v1, v4, v33

    if-eqz v1, :cond_74

    .line 415
    iget-boolean v1, v13, Lׅ/hh;->А:Z

    if-nez v1, :cond_74

    const/4 v6, 0x1

    goto :goto_57

    :cond_74
    const/4 v6, 0x0

    .line 416
    :goto_57
    const-string v1, "restore_hw_volume_hint"

    const/4 v5, 0x0

    .line 417
    invoke-static {v0, v6, v1, v5, v15}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 418
    new-instance v8, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0x5

    .line 419
    const-class v43, Lׅ/x10;

    const-string v45, "use_float"

    const-string v46, "getUse_float()Z"

    move-object/from16 v40, v8

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v10, v44

    .line 420
    const-string v1, "float"

    const-wide/16 v4, 0x80

    const/4 v6, 0x1

    const/4 v7, 0x0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    move-result-object v1

    const/4 v13, 0x3

    if-nez v35, :cond_76

    .line 421
    iget v4, v0, Lׅ/zp1;->J:I

    if-ne v4, v13, :cond_75

    goto :goto_58

    :cond_75
    if-eqz v1, :cond_77

    const v4, 0x7f080795

    .line 422
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setSummary(I)V

    goto :goto_59

    :cond_76
    :goto_58
    if-eqz v1, :cond_77

    const v4, 0x7f080796

    .line 423
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setSummary(I)V

    .line 424
    :cond_77
    :goto_59
    invoke-virtual {v0, v10}, Lׅ/zp1;->k0(Lׅ/x10;)V

    .line 425
    new-instance v40, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0xe

    .line 426
    const-class v43, Lׅ/x10;

    const-string v45, "reconfig_delay_ms"

    const-string v46, "getReconfig_delay_ms()I"

    move-object/from16 v44, v10

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v40

    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    and-long/2addr v4, v2

    cmp-long v6, v4, v33

    if-eqz v6, :cond_78

    const/4 v6, 0x1

    goto :goto_5a

    :cond_78
    const/4 v6, 0x0

    .line 427
    :goto_5a
    new-instance v4, Lׅ/pi;

    const/4 v5, 0x5

    invoke-direct {v4, v1, v5, v0}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const-string v1, "reconfig_delay_ms"

    const/4 v7, 0x4

    invoke-static {v0, v6, v1, v4, v7}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 428
    new-instance v40, Lׅ/ni;

    const/16 v41, 0x0

    const/16 v42, 0xf

    .line 429
    const-class v43, Lׅ/x10;

    const-string v45, "vis_latency_ms"

    const-string v46, "getVis_latency_ms()I"

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v40

    .line 430
    new-instance v4, Lׅ/pi;

    invoke-direct {v4, v1, v5, v0}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const-string v1, "vis_latency_ms"

    const/4 v10, 0x1

    invoke-static {v0, v10, v1, v4, v7}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 431
    new-instance v8, Lׅ/ni;

    const/16 v42, 0x10

    .line 432
    const-class v43, Lׅ/x10;

    const-string v45, "pause_usb_release"

    const-string v46, "getPause_usb_release()Z"

    move-object/from16 v40, v8

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 433
    const-string v1, "pause_usb_release"

    const-wide v4, 0x100000000L

    const/4 v6, 0x1

    const/4 v7, 0x1

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 434
    new-instance v8, Lׅ/ni;

    const/16 v42, 0x11

    .line 435
    const-class v43, Lׅ/x10;

    const-string v45, "play_silence_in_background"

    const-string v46, "getPlay_silence_in_background()Z"

    move-object/from16 v40, v8

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 436
    const-string v1, "play_silence_in_background"

    const-wide/high16 v4, 0x200000000000000L

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 437
    new-instance v8, Lׅ/ni;

    const/16 v42, 0x12

    .line 438
    const-class v43, Lׅ/x10;

    const-string v45, "allow_dsd_dop"

    const-string v46, "getAllow_dsd_dop()Z"

    move-object/from16 v40, v8

    invoke-direct/range {v40 .. v46}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v14, v44

    .line 439
    const-string v1, "allow_dsd_dop"

    const-wide/32 v4, 0x10000

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 440
    new-instance v8, Lׅ/ni;

    const/16 v0, 0x13

    invoke-direct {v8, v14, v0}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    .line 441
    const-string v1, "prefer_dsd_raw"

    const-wide/32 v4, 0x20000

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 442
    new-instance v8, Lׅ/ni;

    const/16 v0, 0x14

    invoke-direct {v8, v14, v0}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    const-string v1, "warmup"

    const-wide/16 v4, 0x2

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 443
    new-instance v8, Lׅ/ni;

    const/16 v0, 0x15

    invoke-direct {v8, v14, v0}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    .line 444
    const-string v1, "pcm_dsd_extra_warmup"

    const-wide/32 v4, 0x40000000

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 445
    new-instance v8, Lׅ/ni;

    const/4 v0, 0x6

    invoke-direct {v8, v14, v0}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    .line 446
    const-string v1, "target_alt_sr_quirk"

    const-wide/32 v4, 0x10000000

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 447
    new-instance v8, Lׅ/ni;

    const/4 v0, 0x7

    invoke-direct {v8, v14, v0}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    .line 448
    const-string v1, "force_usb_full_speed"

    const-wide/32 v4, 0x80000

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 449
    iget v1, v0, Lׅ/zp1;->J:I

    const/4 v5, 0x5

    if-ne v1, v5, :cond_79

    iget-object v1, v0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    iget-object v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    move-object/from16 v4, v17

    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_79

    const/4 v9, 0x1

    :cond_79
    int-to-long v4, v9

    .line 450
    new-instance v8, Lׅ/ni;

    sget-object v9, Lׅ/p20;->Н:Lׅ/p20;

    invoke-direct {v8, v11, v9}, Lׅ/ni;-><init>(ILjava/lang/Object;)V

    const-string v1, "cc_force_aa"

    move-wide/from16 v17, v2

    move-wide v2, v4

    const-wide/16 v4, 0x1

    const/4 v6, 0x1

    const/4 v7, 0x0

    move-wide/from16 v10, v17

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 451
    new-instance v8, Lׅ/ni;

    const/16 v0, 0x9

    invoke-direct {v8, v0, v9}, Lׅ/ni;-><init>(ILjava/lang/Object;)V

    const-string v1, "cc_show_meta"

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 452
    invoke-virtual {v0, v10, v11, v14}, Lׅ/zp1;->m0(JLׅ/x10;)V

    .line 453
    invoke-virtual {v0, v10, v11, v14, v12}, Lׅ/zp1;->n0(JLׅ/x10;Lׅ/m31;)V

    .line 454
    new-instance v8, Lׅ/ni;

    const/16 v1, 0xa

    invoke-direct {v8, v14, v1}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    .line 455
    const-string v1, "no_headroom"

    const-wide/16 v4, 0x20

    move-wide v2, v10

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 456
    new-instance v8, Lׅ/ni;

    const/16 v0, 0xb

    invoke-direct {v8, v14, v0}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    const-string v1, "no_equ"

    const-wide/16 v4, 0x40

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 457
    new-instance v8, Lׅ/ni;

    invoke-direct {v8, v14, v15}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    const-string v1, "no_duck"

    const-wide/16 v4, 0x2000

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 458
    new-instance v8, Lׅ/ni;

    const/16 v0, 0xd

    invoke-direct {v8, v14, v0}, Lׅ/ni;-><init>(Lׅ/x10;I)V

    const-string v1, "no_af"

    const-wide/32 v4, 0x100000

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 459
    const-string v1, "restore_defaults"

    .line 460
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v1

    .line 461
    new-instance v2, Lׅ/ep1;

    invoke-direct {v2, v0, v13}, Lׅ/ep1;-><init>(Lׅ/zp1;I)V

    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    return-void
.end method

.method public final V()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 12
    .line 13
    iget v1, p0, Lׅ/zp1;->J:I

    .line 14
    .line 15
    invoke-static {v0, v1}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_1
    invoke-virtual {p0, v0}, Lׅ/yq1;->v(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/dp1;->d()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/zp1;->F:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final f0(Ljava/lang/String;)Lׅ/dw1;
    .locals 7

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v4, p1

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const-string v0, "-"

    .line 13
    .line 14
    move-object v4, v0

    .line 15
    :goto_1
    new-instance v0, Lׅ/dw1;

    .line 16
    .line 17
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const v1, 0x7f080257

    .line 21
    .line 22
    .line 23
    const v2, 0x7f080257

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const/4 v2, 0x1

    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/4 p1, 0x0

    .line 43
    goto :goto_3

    .line 44
    :cond_3
    :goto_2
    const/4 p1, 0x1

    .line 45
    :goto_3
    xor-int/lit8 v6, p1, 0x1

    .line 46
    .line 47
    iget-object v2, p0, Lׅ/zp1;->W:Ljava/lang/String;

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    invoke-static/range {v1 .. v6}, Lׅ/qa0;->х(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/CharSequence;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {v0, p1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    return-object v0
.end method

.method public final g0(ILandroid/preference/Preference;)V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lׅ/zp1;->M:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    move-object v3, v0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/zp1;->R:Ljava/lang/String;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :goto_1
    iget v4, p0, Lׅ/zp1;->J:I

    .line 12
    .line 13
    iget-object v5, p0, Lׅ/zp1;->L:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v6, 0x1

    .line 16
    const-string v2, "SettingsHelperAudioOutputDeviceOpts"

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    move v8, p1

    .line 20
    move-object v7, p2

    .line 21
    invoke-virtual/range {v1 .. v8}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final h0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :goto_0
    const-string v2, "RestLibrary"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lׅ/bf1;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    new-instance v2, Lׅ/kk;

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    invoke-direct {v2, v1, v0, p0, v3}, Lׅ/kk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v1, "__Executors"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "null cannot be cast to non-null type com.maxmpz.async.Executors"

    .line 42
    .line 43
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    check-cast v0, Lׅ/e10;

    .line 47
    .line 48
    new-instance v1, Lׅ/r8;

    .line 49
    .line 50
    const/4 v3, 0x5

    .line 51
    invoke-direct {v1, v3, v2}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Lׅ/e10;->A()Lׅ/hd;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 59
    .line 60
    new-instance v0, Lׅ/dz;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v0}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 70
    .line 71
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 72
    .line 73
    .line 74
    throw v0
.end method

.method public final i0(Ljava/lang/String;ZZZLׅ/ni;ZLׅ/y0;Lkotlin/jvm/functions/Function1;)Landroid/preference/TwoStatePreference;
    .locals 8

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p3, 0x0

    .line 7
    goto :goto_1

    .line 8
    :cond_1
    :goto_0
    const/4 p3, 0x1

    .line 9
    :goto_1
    new-instance v0, Lׅ/lp1;

    .line 10
    .line 11
    move-object v7, p0

    .line 12
    move v1, p2

    .line 13
    move v6, p4

    .line 14
    move-object v3, p5

    .line 15
    move v4, p6

    .line 16
    move-object v2, p7

    .line 17
    move-object/from16 v5, p8

    .line 18
    .line 19
    invoke-direct/range {v0 .. v7}, Lׅ/lp1;-><init>(ZLkotlin/jvm/functions/Function1;Lׅ/ni;ZLkotlin/jvm/functions/Function1;ZLׅ/zp1;)V

    .line 20
    .line 21
    .line 22
    const/4 p2, 0x4

    .line 23
    invoke-static {p0, p3, p1, v0, p2}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/preference/TwoStatePreference;

    .line 28
    .line 29
    return-object p1
.end method

.method public final k0(Lׅ/x10;)V
    .locals 6

    .line 1
    iget-object v0, p1, Lׅ/x10;->Р:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    iget-object v1, p1, Lׅ/x10;->P:Lׅ/ci0;

    .line 6
    .line 7
    iget v1, v1, Lׅ/zf0;->А:I

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/x10;->H:Lׅ/ci0;

    .line 10
    .line 11
    iget p1, p1, Lׅ/zf0;->А:I

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const v5, 0x7f0f0039

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    if-ltz p1, :cond_0

    .line 32
    .line 33
    array-length v5, v4

    .line 34
    if-ge p1, v5, :cond_0

    .line 35
    .line 36
    aget-object p1, v4, p1

    .line 37
    .line 38
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, ", "

    .line 42
    .line 43
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    :cond_0
    const p1, 0x7f0801ec

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0, p1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const/4 p1, 0x1

    .line 65
    if-le v1, p1, :cond_1

    .line 66
    .line 67
    const-string p1, " x "

    .line 68
    .line 69
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    :cond_1
    const-string p1, "buffer_size"

    .line 76
    .line 77
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 78
    .line 79
    invoke-virtual {v0, p1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance v0, Lׅ/ep1;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-direct {v0, p0, v1}, Lׅ/ep1;-><init>(Lׅ/zp1;I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v2}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public final l0(Lׅ/x10;JZI)V
    .locals 19

    .line 1
    move-object/from16 v4, p1

    .line 2
    .line 3
    iget-object v9, v4, Lׅ/x10;->g:Lׅ/ci0;

    .line 4
    .line 5
    new-instance v0, Lׅ/ni;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x4

    .line 9
    const-class v3, Lׅ/x10;

    .line 10
    .line 11
    const-string v5, "dsd_remaster"

    .line 12
    .line 13
    const-string v6, "getDsd_remaster()I"

    .line 14
    .line 15
    invoke-direct/range {v0 .. v6}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object v10, v4

    .line 19
    const/4 v7, 0x0

    .line 20
    const/16 v8, 0x60

    .line 21
    .line 22
    const-string v1, "dsd_remaster"

    .line 23
    .line 24
    const-wide/32 v4, 0x4000000

    .line 25
    .line 26
    .line 27
    move-wide/from16 v2, p2

    .line 28
    .line 29
    move-object v6, v0

    .line 30
    move-object/from16 v0, p0

    .line 31
    .line 32
    invoke-static/range {v0 .. v8}, Lׅ/zp1;->o0(Lׅ/zp1;Ljava/lang/String;JJLׅ/ni;Lׅ/xp1;I)Landroid/preference/Preference;

    .line 33
    .line 34
    .line 35
    move-result-object v11

    .line 36
    const/4 v12, 0x0

    .line 37
    const/4 v13, 0x1

    .line 38
    if-eqz v11, :cond_0

    .line 39
    .line 40
    const/4 v6, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v6, 0x0

    .line 43
    :goto_0
    iget v1, v9, Lׅ/zf0;->А:I

    .line 44
    .line 45
    sget-object v0, Lׅ/z10;->Н:Lׅ/z10;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    sget-object v7, Lׅ/z10;->c:Lׅ/mt1;

    .line 51
    .line 52
    iget-boolean v2, v7, Lׅ/hh;->А:Z

    .line 53
    .line 54
    new-instance v0, Lׅ/vp1;

    .line 55
    .line 56
    const v4, 0x7f08012b

    .line 57
    .line 58
    .line 59
    const-string v5, "audio_bit_perfect#global_dsd_remaster"

    .line 60
    .line 61
    move-object/from16 v3, p0

    .line 62
    .line 63
    invoke-direct/range {v0 .. v5}, Lׅ/vp1;-><init>(IZLׅ/zp1;ILjava/lang/String;)V

    .line 64
    .line 65
    .line 66
    move-object v8, v3

    .line 67
    const-string v1, "dsd_remaster_static"

    .line 68
    .line 69
    const/4 v14, 0x4

    .line 70
    invoke-static {v8, v6, v1, v0, v14}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 71
    .line 72
    .line 73
    if-eqz v11, :cond_1

    .line 74
    .line 75
    iget v4, v9, Lׅ/zf0;->А:I

    .line 76
    .line 77
    iget-boolean v5, v7, Lׅ/hh;->А:Z

    .line 78
    .line 79
    const-wide/32 v2, 0x4000000

    .line 80
    .line 81
    .line 82
    move-wide/from16 v0, p2

    .line 83
    .line 84
    invoke-static/range {v0 .. v5}, Lׅ/zp1;->d0(JJIZ)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_1

    .line 89
    .line 90
    const/4 v9, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    const/4 v9, 0x0

    .line 93
    :goto_1
    new-instance v0, Lׅ/np1;

    .line 94
    .line 95
    move/from16 v1, p5

    .line 96
    .line 97
    invoke-direct {v0, v1, v12, v8, v10}, Lׅ/np1;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const-string v1, "dsd_remaster_sample_rate"

    .line 101
    .line 102
    invoke-static {v8, v9, v1, v0, v14}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 103
    .line 104
    .line 105
    new-instance v0, Lkotlin/jvm/internal/Ref$IntRef;

    .line 106
    .line 107
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 108
    .line 109
    .line 110
    const-wide/16 v15, 0x0

    .line 111
    .line 112
    if-eqz p4, :cond_3

    .line 113
    .line 114
    const-wide/32 v1, 0x8000000

    .line 115
    .line 116
    .line 117
    and-long v1, p2, v1

    .line 118
    .line 119
    iget-object v3, v8, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    .line 120
    .line 121
    cmp-long v4, v1, v15

    .line 122
    .line 123
    if-eqz v4, :cond_2

    .line 124
    .line 125
    const v1, 0x7f0d00ae

    .line 126
    .line 127
    .line 128
    invoke-interface {v3, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-gez v1, :cond_2

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_2
    const v1, 0x7f0d079c

    .line 136
    .line 137
    .line 138
    invoke-interface {v3, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    iput v1, v0, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 143
    .line 144
    :cond_3
    :goto_2
    new-instance v1, Lׅ/pi;

    .line 145
    .line 146
    const/4 v2, 0x7

    .line 147
    invoke-direct {v1, v0, v2, v8}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    const-string v0, "dsd_remaster_sample_rate_static"

    .line 151
    .line 152
    invoke-static {v8, v9, v0, v1, v14}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 153
    .line 154
    .line 155
    if-eqz v9, :cond_4

    .line 156
    .line 157
    move-wide/from16 v17, p2

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_4
    move-wide/from16 v17, v15

    .line 161
    .line 162
    :goto_3
    new-instance v0, Lׅ/ni;

    .line 163
    .line 164
    const/4 v1, 0x0

    .line 165
    const/4 v2, 0x2

    .line 166
    const-class v3, Lׅ/x10;

    .line 167
    .line 168
    const-string v5, "dsd_remaster_allow_48k"

    .line 169
    .line 170
    const-string v6, "getDsd_remaster_allow_48k()Z"

    .line 171
    .line 172
    move-object v4, v10

    .line 173
    invoke-direct/range {v0 .. v6}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const-string v1, "dsd_remaster_allow_48k"

    .line 177
    .line 178
    const-wide v4, 0x80000000L

    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    const/4 v6, 0x1

    .line 184
    const/4 v7, 0x0

    .line 185
    move-object v2, v8

    .line 186
    move-object v8, v0

    .line 187
    move-object v0, v2

    .line 188
    move-wide/from16 v2, v17

    .line 189
    .line 190
    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 191
    .line 192
    .line 193
    move-object v8, v0

    .line 194
    if-eqz v11, :cond_5

    .line 195
    .line 196
    const/4 v0, 0x1

    .line 197
    goto :goto_4

    .line 198
    :cond_5
    const/4 v0, 0x0

    .line 199
    :goto_4
    const/4 v1, 0x0

    .line 200
    const/16 v2, 0xc

    .line 201
    .line 202
    const-string v3, "dsd_remaster_hint"

    .line 203
    .line 204
    invoke-static {v8, v0, v3, v1, v2}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 205
    .line 206
    .line 207
    if-eqz v9, :cond_6

    .line 208
    .line 209
    move-wide/from16 v9, p2

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_6
    move-wide v9, v15

    .line 213
    :goto_5
    new-instance v0, Lׅ/ni;

    .line 214
    .line 215
    const/4 v1, 0x0

    .line 216
    const/4 v2, 0x3

    .line 217
    const-class v3, Lׅ/x10;

    .line 218
    .line 219
    const-string v5, "dsd_remaster_gain_mb"

    .line 220
    .line 221
    const-string v6, "getDsd_remaster_gain_mb()I"

    .line 222
    .line 223
    move-object/from16 v4, p1

    .line 224
    .line 225
    invoke-direct/range {v0 .. v6}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    const-wide/32 v1, 0x4000000

    .line 229
    .line 230
    .line 231
    and-long/2addr v1, v9

    .line 232
    cmp-long v3, v1, v15

    .line 233
    .line 234
    if-eqz v3, :cond_7

    .line 235
    .line 236
    const/4 v12, 0x1

    .line 237
    :cond_7
    new-instance v1, Lׅ/pi;

    .line 238
    .line 239
    const/16 v2, 0x8

    .line 240
    .line 241
    invoke-direct {v1, v0, v2, v8}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    const-string v0, "dsd_remaster_gain_mb"

    .line 245
    .line 246
    invoke-static {v8, v12, v0, v1, v14}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 247
    .line 248
    .line 249
    return-void
.end method

.method public final m0(JLׅ/x10;)V
    .locals 9

    .line 1
    new-instance v0, Lׅ/ni;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x16

    .line 5
    .line 6
    const-class v3, Lׅ/x10;

    .line 7
    .line 8
    const-string v5, "no_dvc"

    .line 9
    .line 10
    const-string v6, "getNo_dvc()Z"

    .line 11
    .line 12
    move-object v4, p3

    .line 13
    invoke-direct/range {v0 .. v6}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "no_dvc"

    .line 17
    .line 18
    const-wide/16 v4, 0x10

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x1

    .line 22
    move-wide v2, p1

    .line 23
    move-object v8, v0

    .line 24
    move-object v0, p0

    .line 25
    invoke-static/range {v0 .. v8}, Lׅ/zp1;->j0(Lׅ/zp1;Ljava/lang/String;JJZZLׅ/ni;)Landroid/preference/TwoStatePreference;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    and-long/2addr v0, v2

    .line 32
    const-wide/16 v2, 0x0

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    const/4 v4, 0x1

    .line 36
    cmp-long v5, v0, v2

    .line 37
    .line 38
    if-nez v5, :cond_0

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    :goto_0
    if-eqz p1, :cond_2

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1, v4}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 48
    .line 49
    .line 50
    const v1, 0x7f080669

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setSummary(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    const v1, 0x7f080792

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setSummary(I)V

    .line 61
    .line 62
    .line 63
    :cond_2
    :goto_1
    if-eqz p1, :cond_3

    .line 64
    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    const/4 p1, 0x0

    .line 70
    :goto_2
    iget-object p3, p3, Lׅ/x10;->О:Lׅ/zh0;

    .line 71
    .line 72
    iget-boolean p3, p3, Lׅ/hh;->А:Z

    .line 73
    .line 74
    if-eqz p3, :cond_4

    .line 75
    .line 76
    const/4 p2, -0x1

    .line 77
    const/4 v1, -0x1

    .line 78
    goto :goto_3

    .line 79
    :cond_4
    const/4 v1, 0x0

    .line 80
    :goto_3
    sget-object p2, Lׅ/p20;->H:Lׅ/mt1;

    .line 81
    .line 82
    iget-boolean v2, p2, Lׅ/hh;->А:Z

    .line 83
    .line 84
    new-instance v0, Lׅ/vp1;

    .line 85
    .line 86
    const v4, 0x7f08059c

    .line 87
    .line 88
    .line 89
    const-string v5, "audio_dvc#dvc_enabled"

    .line 90
    .line 91
    move-object v3, p0

    .line 92
    invoke-direct/range {v0 .. v5}, Lׅ/vp1;-><init>(IZLׅ/zp1;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    move-object p2, v0

    .line 96
    move-object v0, v3

    .line 97
    const/4 p3, 0x4

    .line 98
    const-string v1, "no_dvc_static"

    .line 99
    .line 100
    invoke-static {p0, p1, v1, p2, p3}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final n0(JLׅ/x10;Lׅ/m31;)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/zp1;->J:I

    .line 2
    .line 3
    invoke-static {}, Lׅ/mr;->m()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    const-wide/16 v0, 0x10

    .line 13
    .line 14
    and-long/2addr p1, v0

    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    cmp-long v2, p1, v0

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    const/4 v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    new-instance v3, Lׅ/ni;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/16 v5, 0x1a

    .line 30
    .line 31
    const-class v6, Lׅ/x10;

    .line 32
    .line 33
    const-string v8, "shizuku_absvol"

    .line 34
    .line 35
    const-string v9, "getShizuku_absvol()Z"

    .line 36
    .line 37
    move-object v7, p3

    .line 38
    invoke-direct/range {v3 .. v9}, Lׅ/ni;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    move-object p1, v7

    .line 42
    new-instance v8, Lׅ/kp1;

    .line 43
    .line 44
    const/4 p2, 0x4

    .line 45
    invoke-direct {v8, p2, p1, p0}, Lׅ/kp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    .line 46
    .line 47
    .line 48
    const/4 v6, 0x1

    .line 49
    const-string v1, "shizuku_absvol"

    .line 50
    .line 51
    move-object v5, v3

    .line 52
    const/4 v3, 0x1

    .line 53
    const/4 v4, 0x1

    .line 54
    const/4 v7, 0x0

    .line 55
    move-object v0, p0

    .line 56
    invoke-virtual/range {v0 .. v8}, Lׅ/zp1;->i0(Ljava/lang/String;ZZZLׅ/ni;ZLׅ/y0;Lkotlin/jvm/functions/Function1;)Landroid/preference/TwoStatePreference;

    .line 57
    .line 58
    .line 59
    new-instance p2, Lׅ/re0;

    .line 60
    .line 61
    const/4 p3, 0x2

    .line 62
    invoke-direct {p2, p0, p1, p4, p3}, Lׅ/re0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    const/4 p3, 0x4

    .line 66
    const-string p4, "shizuku_absvol_static"

    .line 67
    .line 68
    invoke-static {p0, v2, p4, p2, p3}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 69
    .line 70
    .line 71
    const/4 p2, 0x0

    .line 72
    const/16 p3, 0xc

    .line 73
    .line 74
    const-string p4, "shizuku_absvol_hint"

    .line 75
    .line 76
    invoke-static {p0, v2, p4, p2, p3}, Lׅ/no1;->Q(Lׅ/no1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lׅ/yq1;->H()Landroid/os/Bundle;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    iget-object p3, v0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 84
    .line 85
    invoke-virtual {p3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    const-string p4, "shizuku_continue"

    .line 90
    .line 91
    if-eqz p3, :cond_1

    .line 92
    .line 93
    invoke-virtual {p3, p4}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    invoke-virtual {p2, p4}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result p3

    .line 100
    if-nez p3, :cond_2

    .line 101
    .line 102
    return-void

    .line 103
    :cond_2
    invoke-virtual {p2, p4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    if-eqz v2, :cond_3

    .line 107
    .line 108
    iget-object p2, p1, Lׅ/x10;->F:Lׅ/zh0;

    .line 109
    .line 110
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 111
    .line 112
    if-nez p2, :cond_3

    .line 113
    .line 114
    new-instance p2, Lׅ/ka;

    .line 115
    .line 116
    const/16 p3, 0x1a

    .line 117
    .line 118
    invoke-direct {p2, p0, p3, p1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    iget-object p1, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 122
    .line 123
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 124
    .line 125
    .line 126
    :cond_3
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const v0, 0x7f0d0049

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    instance-of v0, p5, Lׅ/be1;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/zp1;->h0()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v0, 0x7f0d081d

    .line 15
    .line 16
    .line 17
    if-ne p2, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x5

    .line 20
    invoke-static {p0, v0}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    invoke-super/range {p0 .. p5}, Lׅ/dp1;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final p0(Lׅ/x10;Z)Z
    .locals 6

    .line 1
    new-instance v0, Lׅ/kp1;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1, p1, p0}, Lׅ/kp1;-><init>(ILׅ/x10;Lׅ/zp1;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/zp1;->Z:Lׅ/ou1;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Lׅ/ou1;

    .line 12
    .line 13
    const-string v2, "audio_output_device_opts#shizuku_absvol"

    .line 14
    .line 15
    const v3, 0x7f080964

    .line 16
    .line 17
    .line 18
    iget-object v4, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    iget-object v5, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 21
    .line 22
    invoke-direct {v1, v4, v5, v2, v3}, Lׅ/ou1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Landroid/os/Handler;Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lׅ/zp1;->Z:Lׅ/ou1;

    .line 26
    .line 27
    :cond_0
    new-instance v2, Lׅ/yb0;

    .line 28
    .line 29
    const/4 v3, 0x7

    .line 30
    invoke-direct {v2, p0, v3, p1}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p2, v0, v2}, Lׅ/ou1;->А(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1
.end method

.method public final q0(IILkotlin/jvm/functions/Function0;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 6
    .line 7
    .line 8
    const v1, 0x7f080a84

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Lׅ/yf;

    .line 20
    .line 21
    const/16 v1, 0xc

    .line 22
    .line 23
    invoke-direct {v0, v1, p3}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const p2, 0x7f080205

    .line 31
    .line 32
    .line 33
    const/4 p3, 0x0

    .line 34
    invoke-virtual {p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final r0(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zp1;->z:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    if-nez v1, :cond_1

    .line 18
    .line 19
    sget-object v1, Lׅ/b51;->С:Lׅ/b51;

    .line 20
    .line 21
    :cond_1
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    sget-object p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->NULL:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 28
    .line 29
    :cond_2
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->isValid()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {v1}, Lׅ/b51;->B()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iput-object v1, p0, Lׅ/zp1;->Q:Lׅ/b51;

    .line 42
    .line 43
    iput-object p1, p0, Lׅ/zp1;->N:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 44
    .line 45
    iget-object p1, p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 46
    .line 47
    iput-object p1, p0, Lׅ/zp1;->R:Ljava/lang/String;

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    return p1

    .line 51
    :cond_3
    const/4 p1, 0x0

    .line 52
    return p1
.end method
