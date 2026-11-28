.class public final Lcom/apple/android/music/foothill/impl/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lg7/d;

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lg7/d;)V
    .locals 1

    .line 1
    const-string v0, "connector"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/foothill/impl/d;->a:Lg7/d;

    .line 10
    .line 11
    return-void
.end method

.method public static b(Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;I)Ljava/lang/String;
    .locals 6

    .line 1
    int-to-long v0, p1

    .line 2
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/16 p1, 0x24

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 p1, 0xe

    .line 12
    .line 13
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldFilledFlag()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const-string p0, "0"

    .line 20
    .line 21
    invoke-static {p1, p0}, LGj/w;->A(ILjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwID()Lorg/bytedeco/javacpp/BytePointer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldLength()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    int-to-long v0, p0

    .line 35
    invoke-static {p1, v0, v1}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v0, Lai/w;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lai/w;-><init>([B)V

    .line 42
    .line 43
    .line 44
    new-instance v4, LPb/c;

    .line 45
    .line 46
    const/4 p0, 0x0

    .line 47
    invoke-direct {v4, p0}, LPb/c;-><init>(I)V

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    const/4 v3, 0x0

    .line 52
    const-string v1, ""

    .line 53
    .line 54
    const/16 v5, 0x1e

    .line 55
    .line 56
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 11

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/foothill/impl/d;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-object v0

    .line 8
    :cond_0
    :try_start_1
    new-instance v0, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 9
    .line 10
    const-wide/16 v1, 0x6

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;-><init>(J)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v3, v4}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldFilledFlag(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    sget-object v5, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->Companion:Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo$a;

    .line 30
    .line 31
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->access$getKFairPlayAndroidHwProperties$cp()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    invoke-virtual {v3, v5}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldEnum(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3, v4}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldLength(I)V

    .line 46
    .line 47
    .line 48
    const-wide/16 v5, 0x1

    .line 49
    .line 50
    invoke-virtual {v0, v5, v6}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3, v4}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldFilledFlag(Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v5, v6}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-static {}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->access$getKFairPlayAndroidMacAddress$cp()I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    invoke-virtual {v3, v7}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldEnum(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v5, v6}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3, v4}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->AndroidHwIDFieldLength(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;->at(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;

    .line 76
    .line 77
    .line 78
    sget-object v1, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 79
    .line 80
    const/4 v2, 0x2

    .line 81
    invoke-virtual {v1, v0, v2}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGetAndroidGUIDFields(Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;I)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-static {v1}, LH1/a;->n(I)V

    .line 86
    .line 87
    .line 88
    invoke-static {v0, v4}, Lcom/apple/android/music/foothill/impl/d;->b(Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const/4 v2, 0x1

    .line 93
    invoke-static {v0, v2}, Lcom/apple/android/music/foothill/impl/d;->b(Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iget-object v3, p0, Lcom/apple/android/music/foothill/impl/d;->a:Lg7/d;

    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    const-string v3, "00000000000001"

    .line 103
    .line 104
    iget-object v5, p0, Lcom/apple/android/music/foothill/impl/d;->a:Lg7/d;

    .line 105
    .line 106
    invoke-virtual {v5}, Lg7/d;->a()[B

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    const-string v6, "SHA-1"

    .line 111
    .line 112
    invoke-static {v6}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    array-length v7, v5

    .line 117
    invoke-virtual {v6, v5, v4, v7}, Ljava/security/MessageDigest;->update([BII)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v6}, Ljava/security/MessageDigest;->digest()[B

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    new-instance v5, Lai/w;

    .line 128
    .line 129
    invoke-direct {v5, v4}, Lai/w;-><init>([B)V

    .line 130
    .line 131
    .line 132
    new-instance v9, LPb/c;

    .line 133
    .line 134
    const/4 v4, 0x0

    .line 135
    invoke-direct {v9, v4}, LPb/c;-><init>(I)V

    .line 136
    .line 137
    .line 138
    const-string v6, ""

    .line 139
    .line 140
    const/16 v10, 0x1e

    .line 141
    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v8, 0x0

    .line 144
    invoke-static/range {v5 .. v10}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    const/16 v6, 0xe

    .line 153
    .line 154
    if-lez v5, :cond_1

    .line 155
    .line 156
    invoke-static {v6, v4}, LGj/B;->r0(ILjava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    goto :goto_0

    .line 161
    :cond_1
    const-string v4, "0"

    .line 162
    .line 163
    invoke-static {v6, v4}, LGj/w;->A(ILjava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    :goto_0
    const-string v5, "0"

    .line 168
    .line 169
    invoke-static {v6, v5}, LGj/w;->A(ILjava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    const-string v7, "0"

    .line 174
    .line 175
    invoke-static {v6, v7}, LGj/w;->A(ILjava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    new-instance v7, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    const-string v1, "."

    .line 188
    .line 189
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string v1, "."

    .line 196
    .line 197
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const-string v1, "."

    .line 204
    .line 205
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const-string v1, "."

    .line 212
    .line 213
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    const-string v1, "."

    .line 220
    .line 221
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 232
    .line 233
    .line 234
    iput-object v1, p0, Lcom/apple/android/music/foothill/impl/d;->b:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 235
    .line 236
    monitor-exit p0

    .line 237
    return-object v1

    .line 238
    :catchall_0
    move-exception v0

    .line 239
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 240
    throw v0
.end method
