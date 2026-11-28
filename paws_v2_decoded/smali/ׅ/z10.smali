.class public final Lׅ/z10;
.super Lׅ/m30;
.source "_"


# static fields
.field public static final C:Lׅ/mt1;

.field public static final synthetic H:[Lkotlin/reflect/KProperty;

.field public static final O:Lׅ/st1;

.field public static final P:Lׅ/st1;

.field public static final a:Lׅ/yx1;

.field public static final c:Lׅ/mt1;

.field public static final o:Lׅ/v70;

.field public static final p:Lׅ/st1;

.field public static final Н:Lׅ/z10;

.field public static final О:Lׅ/st1;

.field public static final Р:Lj$/util/concurrent/ConcurrentHashMap;

.field public static final С:Lׅ/mt1;

.field public static final о:Lׅ/st1;

.field public static final р:Lׅ/st1;

.field public static final с:Lׅ/mt1;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lkotlin/jvm/internal/PropertyReference1Impl;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v3, Lkotlin/jvm/internal/CallableReference;->NO_RECEIVER:Ljava/lang/Object;

    .line 5
    .line 6
    const-class v2, Lׅ/z10;

    .line 7
    .line 8
    const-string v4, "profiles"

    .line 9
    .line 10
    const-string v5, "getProfiles()Lcom/maxmpz/preference/fastprefs/FSPrefsForPref;"

    .line 11
    .line 12
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/PropertyReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    new-array v2, v1, [Lkotlin/reflect/KProperty;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v0, v2, v3

    .line 20
    .line 21
    sput-object v2, Lׅ/z10;->H:[Lkotlin/reflect/KProperty;

    .line 22
    .line 23
    new-instance v0, Lׅ/z10;

    .line 24
    .line 25
    const-string v2, "foutp"

    .line 26
    .line 27
    invoke-direct {v0, v2}, Lׅ/m30;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lׅ/z10;->Н:Lׅ/z10;

    .line 31
    .line 32
    new-instance v2, Lj$/util/concurrent/ConcurrentHashMap;

    .line 33
    .line 34
    const/16 v4, 0x10

    .line 35
    .line 36
    const v5, 0x3f666666    # 0.9f

    .line 37
    .line 38
    .line 39
    invoke-direct {v2, v4, v5}, Lj$/util/concurrent/ConcurrentHashMap;-><init>(IF)V

    .line 40
    .line 41
    .line 42
    sput-object v2, Lׅ/z10;->Р:Lj$/util/concurrent/ConcurrentHashMap;

    .line 43
    .line 44
    const-string v2, "output_headset"

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-virtual {v0, v2, v4}, Lׅ/m30;->d(Ljava/lang/String;Ljava/lang/String;)Lׅ/st1;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    sput-object v2, Lׅ/z10;->P:Lׅ/st1;

    .line 52
    .line 53
    const-string v2, "output_speaker"

    .line 54
    .line 55
    invoke-virtual {v0, v2, v4}, Lׅ/m30;->d(Ljava/lang/String;Ljava/lang/String;)Lׅ/st1;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    sput-object v2, Lׅ/z10;->р:Lׅ/st1;

    .line 60
    .line 61
    const-string v2, "output_bt"

    .line 62
    .line 63
    invoke-virtual {v0, v2, v4}, Lׅ/m30;->d(Ljava/lang/String;Ljava/lang/String;)Lׅ/st1;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    sput-object v2, Lׅ/z10;->p:Lׅ/st1;

    .line 68
    .line 69
    const-string v2, "output_usb"

    .line 70
    .line 71
    invoke-virtual {v0, v2, v4}, Lׅ/m30;->d(Ljava/lang/String;Ljava/lang/String;)Lׅ/st1;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    sput-object v2, Lׅ/z10;->О:Lׅ/st1;

    .line 76
    .line 77
    const-string v2, "output_other"

    .line 78
    .line 79
    invoke-virtual {v0, v2, v4}, Lׅ/m30;->d(Ljava/lang/String;Ljava/lang/String;)Lׅ/st1;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    sput-object v2, Lׅ/z10;->O:Lׅ/st1;

    .line 84
    .line 85
    const-string v2, "output_chromecast"

    .line 86
    .line 87
    invoke-virtual {v0, v2, v4}, Lׅ/m30;->d(Ljava/lang/String;Ljava/lang/String;)Lׅ/st1;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sput-object v2, Lׅ/z10;->о:Lׅ/st1;

    .line 92
    .line 93
    iget-object v2, v0, Lׅ/m30;->y:Lׅ/l30;

    .line 94
    .line 95
    new-instance v5, Lׅ/v70;

    .line 96
    .line 97
    iget-object v6, v0, Lׅ/m30;->A:Lׅ/y10;

    .line 98
    .line 99
    invoke-direct {v5, v6, v2}, Lׅ/v70;-><init>(Lׅ/y10;Lׅ/l30;)V

    .line 100
    .line 101
    .line 102
    iget-object v2, v0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    sput-object v5, Lׅ/z10;->o:Lׅ/v70;

    .line 108
    .line 109
    const-string v5, "global_follow_sr"

    .line 110
    .line 111
    invoke-virtual {v0, v5, v3}, Lׅ/m30;->с(Ljava/lang/String;Z)Lׅ/mt1;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    sput-object v5, Lׅ/z10;->C:Lׅ/mt1;

    .line 116
    .line 117
    const-string v5, "global_pipeline64"

    .line 118
    .line 119
    invoke-virtual {v0, v5, v3}, Lׅ/m30;->с(Ljava/lang/String;Z)Lׅ/mt1;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    sput-object v5, Lׅ/z10;->С:Lׅ/mt1;

    .line 124
    .line 125
    const-string v5, "global_dsd_remaster"

    .line 126
    .line 127
    invoke-virtual {v0, v5, v3}, Lׅ/m30;->с(Ljava/lang/String;Z)Lׅ/mt1;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    sput-object v5, Lׅ/z10;->c:Lׅ/mt1;

    .line 132
    .line 133
    const-string v5, "global_perfect_bit_perfect"

    .line 134
    .line 135
    invoke-virtual {v0, v5, v3}, Lׅ/m30;->с(Ljava/lang/String;Z)Lׅ/mt1;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    sub-int/2addr v5, v1

    .line 144
    const-string v7, " in FastStaticPrefs="

    .line 145
    .line 146
    const/16 v8, 0xa

    .line 147
    .line 148
    if-ne v8, v5, :cond_1

    .line 149
    .line 150
    sput-object v3, Lׅ/z10;->с:Lׅ/mt1;

    .line 151
    .line 152
    new-instance v3, Lׅ/yx1;

    .line 153
    .line 154
    iget-object v5, v0, Lׅ/m30;->y:Lׅ/l30;

    .line 155
    .line 156
    invoke-direct {v3, v4, v6, v5}, Lׅ/zx1;-><init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    sub-int/2addr v4, v1

    .line 167
    const/16 v5, 0xb

    .line 168
    .line 169
    if-ne v5, v4, :cond_0

    .line 170
    .line 171
    sput-object v3, Lׅ/z10;->a:Lׅ/yx1;

    .line 172
    .line 173
    invoke-virtual {v0}, Lׅ/m30;->о()V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_0
    new-instance v3, Ljava/lang/AssertionError;

    .line 178
    .line 179
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    sub-int/2addr v2, v1

    .line 184
    new-instance v1, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    const-string v4, "bad slot=11 expecting="

    .line 187
    .line 188
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-direct {v3, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    throw v3

    .line 208
    :cond_1
    new-instance v3, Ljava/lang/AssertionError;

    .line 209
    .line 210
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    sub-int/2addr v2, v1

    .line 215
    new-instance v1, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    const-string v4, "bad slot=10 expecting="

    .line 218
    .line 219
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-direct {v3, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    throw v3
.end method

.method public static final e(Ljava/lang/String;)Lׅ/x10;
    .locals 2

    .line 1
    sget-object v0, Lׅ/z10;->Р:Lj$/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0, p0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Lׅ/x10;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-object v1

    .line 14
    :cond_0
    :try_start_1
    new-instance v1, Lׅ/x10;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lׅ/x10;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lׅ/qz0;->A(Lׅ/x10;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    monitor-exit v0

    .line 26
    return-object v1

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    monitor-exit v0

    .line 29
    throw p0
.end method

.method public static final f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;
    .locals 4

    .line 1
    sget-object v0, Lׅ/z10;->Н:Lׅ/z10;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    if-eqz p2, :cond_5

    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-ltz v0, :cond_2

    .line 32
    .line 33
    const/4 v3, 0x6

    .line 34
    if-ge v0, v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_3

    .line 41
    .line 42
    :cond_2
    move-object v0, v2

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-static {v0}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v3, "_"

    .line 49
    .line 50
    invoke-static {v0, v3, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_0
    invoke-virtual {v1, v0, v2}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    const/4 v0, 0x1

    .line 68
    goto :goto_2

    .line 69
    :cond_5
    :goto_1
    const/4 v0, 0x0

    .line 70
    :goto_2
    if-eqz v0, :cond_6

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_6
    move-object p2, v2

    .line 74
    :goto_3
    if-eqz p2, :cond_8

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_7

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_7
    invoke-static {p0, p1, p2}, Lׅ/qz0;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    goto :goto_5

    .line 88
    :cond_8
    :goto_4
    invoke-static {p0, p1}, Lׅ/qz0;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    :goto_5
    invoke-static {p0}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public static final g(Ljava/lang/String;IZ)Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v0, 0x5

    .line 2
    if-eqz p1, :cond_d

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-eq p1, v1, :cond_c

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    const-string v2, "_"

    .line 9
    .line 10
    const/4 v3, 0x6

    .line 11
    sget-object v4, Lׅ/z10;->Н:Lׅ/z10;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    if-eq p1, v1, :cond_7

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    if-eq p1, v1, :cond_2

    .line 18
    .line 19
    const/4 p0, 0x4

    .line 20
    if-eq p1, p0, :cond_1

    .line 21
    .line 22
    if-eq p1, v0, :cond_0

    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_0
    sget-object p0, Lׅ/z10;->о:Lׅ/st1;

    .line 27
    .line 28
    iget-object v5, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_1
    sget-object p0, Lׅ/z10;->O:Lׅ/st1;

    .line 33
    .line 34
    iget-object v5, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 35
    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :cond_2
    sget-object v1, Lׅ/z10;->О:Lׅ/st1;

    .line 39
    .line 40
    if-eqz p0, :cond_6

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-nez v6, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-ltz p1, :cond_5

    .line 57
    .line 58
    if-ge p1, v3, :cond_5

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-nez v3, :cond_4

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    invoke-static {p1}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-static {v3, v2, p0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    :cond_5
    :goto_0
    iget-object p0, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v4, v5, p0}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    goto :goto_4

    .line 82
    :cond_6
    :goto_1
    iget-object v5, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_7
    sget-object v1, Lׅ/z10;->p:Lׅ/st1;

    .line 86
    .line 87
    if-eqz p0, :cond_b

    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-nez v6, :cond_8

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_8
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    if-ltz p1, :cond_a

    .line 104
    .line 105
    if-ge p1, v3, :cond_a

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-nez v3, :cond_9

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_9
    invoke-static {p1}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-static {v3, v2, p0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    :cond_a
    :goto_2
    iget-object p0, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v4, v5, p0}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    goto :goto_4

    .line 129
    :cond_b
    :goto_3
    iget-object v5, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_c
    sget-object p0, Lׅ/z10;->р:Lׅ/st1;

    .line 133
    .line 134
    iget-object v5, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_d
    sget-object p0, Lׅ/z10;->P:Lׅ/st1;

    .line 138
    .line 139
    iget-object v5, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 140
    .line 141
    :goto_4
    if-eqz p2, :cond_11

    .line 142
    .line 143
    if-eqz v5, :cond_f

    .line 144
    .line 145
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-nez p0, :cond_e

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_e
    return-object v5

    .line 153
    :cond_f
    :goto_5
    if-ne p1, v0, :cond_10

    .line 154
    .line 155
    const-string p0, "com.maxmpz.audioplayer/output.cc"

    .line 156
    .line 157
    return-object p0

    .line 158
    :cond_10
    invoke-static {p1}, Lׅ/qz0;->x(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_11
    return-object v5
.end method

.method public static h()Lׅ/m20;
    .locals 2

    .line 1
    sget-object v0, Lׅ/z10;->H:[Lkotlin/reflect/KProperty;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    sget-object v0, Lׅ/z10;->o:Lׅ/v70;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/v70;->B:Lׅ/m20;

    .line 9
    .line 10
    return-object v0
.end method

.method public static i()Ljava/util/ArrayList;
    .locals 1

    .line 1
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lׅ/l20;->х:Lj$/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    invoke-virtual {v0}, Lj$/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->g(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->c(Ljava/util/ArrayList;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public static final j(ILjava/lang/String;Ljava/lang/String;)Z
    .locals 4

    .line 1
    sget-object v0, Lׅ/z10;->Н:Lׅ/z10;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz p2, :cond_3

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-ltz p0, :cond_1

    .line 8
    .line 9
    const/4 v3, 0x6

    .line 10
    if-ge p0, v3, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {p0}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v2, "_"

    .line 24
    .line 25
    invoke-static {p0, v2, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :cond_1
    :goto_0
    if-eqz v2, :cond_a

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iget-object p0, p0, Lׅ/l20;->A:Lׅ/y10;

    .line 39
    .line 40
    iget p0, p0, Lׅ/y10;->B:I

    .line 41
    .line 42
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    const-string p1, ""

    .line 49
    .line 50
    :cond_2
    invoke-virtual {p2, v2, p1}, Lׅ/l20;->x(Ljava/lang/String;Ljava/lang/String;)Lׅ/i20;

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object p1, p1, Lׅ/l20;->A:Lׅ/y10;

    .line 58
    .line 59
    iget p1, p1, Lׅ/y10;->B:I

    .line 60
    .line 61
    if-eq p0, p1, :cond_a

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    iget-object p2, v0, Lׅ/m30;->A:Lׅ/y10;

    .line 65
    .line 66
    iget p2, p2, Lׅ/y10;->B:I

    .line 67
    .line 68
    if-eqz p0, :cond_9

    .line 69
    .line 70
    if-eq p0, v1, :cond_8

    .line 71
    .line 72
    const/4 v2, 0x2

    .line 73
    if-eq p0, v2, :cond_7

    .line 74
    .line 75
    const/4 v2, 0x3

    .line 76
    if-eq p0, v2, :cond_6

    .line 77
    .line 78
    const/4 v2, 0x4

    .line 79
    if-eq p0, v2, :cond_5

    .line 80
    .line 81
    const/4 v2, 0x5

    .line 82
    if-eq p0, v2, :cond_4

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_4
    sget-object p0, Lׅ/z10;->о:Lׅ/st1;

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_5
    sget-object p0, Lׅ/z10;->O:Lׅ/st1;

    .line 92
    .line 93
    invoke-virtual {p0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_6
    sget-object p0, Lׅ/z10;->О:Lׅ/st1;

    .line 98
    .line 99
    invoke-virtual {p0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_7
    sget-object p0, Lׅ/z10;->p:Lׅ/st1;

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_8
    sget-object p0, Lׅ/z10;->р:Lׅ/st1;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_9
    sget-object p0, Lׅ/z10;->P:Lׅ/st1;

    .line 116
    .line 117
    invoke-virtual {p0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    :goto_1
    iget-object p0, v0, Lׅ/m30;->A:Lׅ/y10;

    .line 121
    .line 122
    iget p0, p0, Lׅ/y10;->B:I

    .line 123
    .line 124
    if-eq p2, p0, :cond_a

    .line 125
    .line 126
    :goto_2
    return v1

    .line 127
    :cond_a
    :goto_3
    const/4 p0, 0x0

    .line 128
    return p0
.end method


# virtual methods
.method public final x(I)Lׅ/q71;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lׅ/jc;

    .line 4
    .line 5
    const/16 v0, 0xf

    .line 6
    .line 7
    invoke-direct {p1, v0}, Lׅ/jc;-><init>(I)V

    .line 8
    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method
