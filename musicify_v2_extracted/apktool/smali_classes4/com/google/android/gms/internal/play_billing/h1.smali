.class public final Lcom/google/android/gms/internal/play_billing/h1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:Lcom/google/android/gms/internal/play_billing/h1;


# instance fields
.field public final a:Lcom/google/android/gms/internal/play_billing/V1;

.field public b:Z

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/h1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/play_billing/h1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/gms/internal/play_billing/h1;->d:Lcom/google/android/gms/internal/play_billing/h1;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/internal/play_billing/V1;

    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/V1;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 2
    new-instance p1, Lcom/google/android/gms/internal/play_billing/V1;

    invoke-direct {p1}, Lcom/google/android/gms/internal/play_billing/V1;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/h1;->c()V

    .line 4
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/h1;->c()V

    return-void
.end method

.method public static a(Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)I
    .locals 4

    .line 1
    shl-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    sget-object v0, Lcom/google/android/gms/internal/play_billing/r2;->zzj:Lcom/google/android/gms/internal/play_billing/r2;

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    add-int/2addr p1, p1

    .line 12
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/play_billing/r2;->zza:Lcom/google/android/gms/internal/play_billing/r2;

    .line 13
    .line 14
    sget-object v0, Lcom/google/android/gms/internal/play_billing/s2;->zza:Lcom/google/android/gms/internal/play_billing/s2;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v0, 0x4

    .line 21
    const/16 v1, 0x8

    .line 22
    .line 23
    packed-switch p0, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    new-instance p0, Ljava/lang/RuntimeException;

    .line 27
    .line 28
    const-string p1, "There is no way to get here, but the compiler thinks otherwise."

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :pswitch_0
    check-cast p2, Ljava/lang/Long;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    add-long v2, v0, v0

    .line 41
    .line 42
    const/16 p0, 0x3f

    .line 43
    .line 44
    shr-long/2addr v0, p0

    .line 45
    xor-long/2addr v0, v2

    .line 46
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :pswitch_1
    check-cast p2, Ljava/lang/Integer;

    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    add-int p2, p0, p0

    .line 59
    .line 60
    shr-int/lit8 p0, p0, 0x1f

    .line 61
    .line 62
    xor-int/2addr p0, p2

    .line 63
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    goto/16 :goto_3

    .line 68
    .line 69
    :pswitch_2
    check-cast p2, Ljava/lang/Long;

    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    :goto_0
    move v0, v1

    .line 75
    goto/16 :goto_3

    .line 76
    .line 77
    :pswitch_3
    check-cast p2, Ljava/lang/Integer;

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    goto/16 :goto_3

    .line 83
    .line 84
    :pswitch_4
    instance-of p0, p2, Lcom/google/android/gms/internal/play_billing/r1;

    .line 85
    .line 86
    if-eqz p0, :cond_1

    .line 87
    .line 88
    check-cast p2, Lcom/google/android/gms/internal/play_billing/r1;

    .line 89
    .line 90
    invoke-interface {p2}, Lcom/google/android/gms/internal/play_billing/r1;->a()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    int-to-long v0, p0

    .line 95
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    goto/16 :goto_3

    .line 100
    .line 101
    :cond_1
    check-cast p2, Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    int-to-long v0, p0

    .line 108
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    goto/16 :goto_3

    .line 113
    .line 114
    :pswitch_5
    check-cast p2, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    goto/16 :goto_3

    .line 125
    .line 126
    :pswitch_6
    instance-of p0, p2, Lcom/google/android/gms/internal/play_billing/U0;

    .line 127
    .line 128
    if-eqz p0, :cond_2

    .line 129
    .line 130
    check-cast p2, Lcom/google/android/gms/internal/play_billing/U0;

    .line 131
    .line 132
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 137
    .line 138
    .line 139
    move-result p2

    .line 140
    :goto_1
    add-int v0, p2, p0

    .line 141
    .line 142
    goto/16 :goto_3

    .line 143
    .line 144
    :cond_2
    check-cast p2, [B

    .line 145
    .line 146
    array-length p0, p2

    .line 147
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    goto :goto_1

    .line 152
    :pswitch_7
    instance-of p0, p2, Lcom/google/android/gms/internal/play_billing/y1;

    .line 153
    .line 154
    if-eqz p0, :cond_4

    .line 155
    .line 156
    check-cast p2, Lcom/google/android/gms/internal/play_billing/y1;

    .line 157
    .line 158
    iget-object p0, p2, Lcom/google/android/gms/internal/play_billing/y1;->c:Lcom/google/android/gms/internal/play_billing/U0;

    .line 159
    .line 160
    if-eqz p0, :cond_3

    .line 161
    .line 162
    iget-object p0, p2, Lcom/google/android/gms/internal/play_billing/y1;->c:Lcom/google/android/gms/internal/play_billing/U0;

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    goto :goto_2

    .line 169
    :cond_3
    iget-object p0, p2, Lcom/google/android/gms/internal/play_billing/y1;->d:Lcom/google/android/gms/internal/play_billing/L1;

    .line 170
    .line 171
    invoke-interface {p0}, Lcom/google/android/gms/internal/play_billing/L1;->p()I

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    :goto_2
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    goto :goto_1

    .line 180
    :cond_4
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L1;

    .line 181
    .line 182
    invoke-interface {p2}, Lcom/google/android/gms/internal/play_billing/L1;->p()I

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 187
    .line 188
    .line 189
    move-result p2

    .line 190
    goto :goto_1

    .line 191
    :pswitch_8
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L1;

    .line 192
    .line 193
    invoke-interface {p2}, Lcom/google/android/gms/internal/play_billing/L1;->p()I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    goto :goto_3

    .line 198
    :pswitch_9
    instance-of p0, p2, Lcom/google/android/gms/internal/play_billing/U0;

    .line 199
    .line 200
    if-eqz p0, :cond_5

    .line 201
    .line 202
    check-cast p2, Lcom/google/android/gms/internal/play_billing/U0;

    .line 203
    .line 204
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 205
    .line 206
    .line 207
    move-result p0

    .line 208
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 209
    .line 210
    .line 211
    move-result p2

    .line 212
    goto :goto_1

    .line 213
    :cond_5
    check-cast p2, Ljava/lang/String;

    .line 214
    .line 215
    sget p0, Lcom/google/android/gms/internal/play_billing/o2;->a:I

    .line 216
    .line 217
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/l2;->a(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result p0

    .line 221
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 222
    .line 223
    .line 224
    move-result p2

    .line 225
    goto :goto_1

    .line 226
    :pswitch_a
    check-cast p2, Ljava/lang/Boolean;

    .line 227
    .line 228
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    const/4 v0, 0x1

    .line 232
    goto :goto_3

    .line 233
    :pswitch_b
    check-cast p2, Ljava/lang/Integer;

    .line 234
    .line 235
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    goto :goto_3

    .line 239
    :pswitch_c
    check-cast p2, Ljava/lang/Long;

    .line 240
    .line 241
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    goto/16 :goto_0

    .line 245
    .line 246
    :pswitch_d
    check-cast p2, Ljava/lang/Integer;

    .line 247
    .line 248
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 249
    .line 250
    .line 251
    move-result p0

    .line 252
    int-to-long v0, p0

    .line 253
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    goto :goto_3

    .line 258
    :pswitch_e
    check-cast p2, Ljava/lang/Long;

    .line 259
    .line 260
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 261
    .line 262
    .line 263
    move-result-wide v0

    .line 264
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    goto :goto_3

    .line 269
    :pswitch_f
    check-cast p2, Ljava/lang/Long;

    .line 270
    .line 271
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 272
    .line 273
    .line 274
    move-result-wide v0

    .line 275
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    goto :goto_3

    .line 280
    :pswitch_10
    check-cast p2, Ljava/lang/Float;

    .line 281
    .line 282
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 283
    .line 284
    .line 285
    goto :goto_3

    .line 286
    :pswitch_11
    check-cast p2, Ljava/lang/Double;

    .line 287
    .line 288
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    goto/16 :goto_0

    .line 292
    .line 293
    :goto_3
    add-int/2addr v0, p1

    .line 294
    return v0

    .line 295
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static d(Lcom/google/android/gms/internal/play_billing/W0;Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/r2;->zzj:Lcom/google/android/gms/internal/play_billing/r2;

    .line 2
    .line 3
    if-eq p1, v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/r2;->a()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, p2, v0}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 10
    .line 11
    .line 12
    sget-object p2, Lcom/google/android/gms/internal/play_billing/s2;->zza:Lcom/google/android/gms/internal/play_billing/s2;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    packed-switch p1, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    check-cast p3, Ljava/lang/Long;

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    add-long v0, p1, p1

    .line 29
    .line 30
    const/16 p3, 0x3f

    .line 31
    .line 32
    shr-long/2addr p1, p3

    .line 33
    xor-long/2addr p1, v0

    .line 34
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/W0;->u(J)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    check-cast p3, Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    add-int p2, p1, p1

    .line 45
    .line 46
    shr-int/lit8 p1, p1, 0x1f

    .line 47
    .line 48
    xor-int/2addr p1, p2

    .line 49
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_2
    check-cast p3, Ljava/lang/Long;

    .line 54
    .line 55
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 56
    .line 57
    .line 58
    move-result-wide p1

    .line 59
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/W0;->k(J)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_3
    check-cast p3, Ljava/lang/Integer;

    .line 64
    .line 65
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->i(I)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :pswitch_4
    instance-of p1, p3, Lcom/google/android/gms/internal/play_billing/r1;

    .line 74
    .line 75
    if-eqz p1, :cond_0

    .line 76
    .line 77
    check-cast p3, Lcom/google/android/gms/internal/play_billing/r1;

    .line 78
    .line 79
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/r1;->a()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->m(I)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_0
    check-cast p3, Ljava/lang/Integer;

    .line 88
    .line 89
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->m(I)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :pswitch_5
    check-cast p3, Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_6
    instance-of p1, p3, Lcom/google/android/gms/internal/play_billing/U0;

    .line 108
    .line 109
    if-eqz p1, :cond_1

    .line 110
    .line 111
    check-cast p3, Lcom/google/android/gms/internal/play_billing/U0;

    .line 112
    .line 113
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/play_billing/W0;->g(Lcom/google/android/gms/internal/play_billing/U0;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_1
    check-cast p3, [B

    .line 118
    .line 119
    array-length p1, p3

    .line 120
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 121
    .line 122
    .line 123
    const/4 p2, 0x0

    .line 124
    invoke-virtual {p0, p3, p2, p1}, Lcom/google/android/gms/internal/play_billing/W0;->d([BII)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :pswitch_7
    check-cast p3, Lcom/google/android/gms/internal/play_billing/L1;

    .line 129
    .line 130
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/play_billing/W0;->n(Lcom/google/android/gms/internal/play_billing/L1;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :pswitch_8
    check-cast p3, Lcom/google/android/gms/internal/play_billing/L1;

    .line 135
    .line 136
    invoke-interface {p3, p0}, Lcom/google/android/gms/internal/play_billing/L1;->a(Lcom/google/android/gms/internal/play_billing/W0;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :pswitch_9
    instance-of p1, p3, Lcom/google/android/gms/internal/play_billing/U0;

    .line 141
    .line 142
    if-eqz p1, :cond_2

    .line 143
    .line 144
    check-cast p3, Lcom/google/android/gms/internal/play_billing/U0;

    .line 145
    .line 146
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/play_billing/W0;->g(Lcom/google/android/gms/internal/play_billing/U0;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_2
    check-cast p3, Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/play_billing/W0;->p(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :pswitch_a
    check-cast p3, Ljava/lang/Boolean;

    .line 157
    .line 158
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->c(B)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :pswitch_b
    check-cast p3, Ljava/lang/Integer;

    .line 167
    .line 168
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->i(I)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :pswitch_c
    check-cast p3, Ljava/lang/Long;

    .line 177
    .line 178
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 179
    .line 180
    .line 181
    move-result-wide p1

    .line 182
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/W0;->k(J)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :pswitch_d
    check-cast p3, Ljava/lang/Integer;

    .line 187
    .line 188
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->m(I)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :pswitch_e
    check-cast p3, Ljava/lang/Long;

    .line 197
    .line 198
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 199
    .line 200
    .line 201
    move-result-wide p1

    .line 202
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/W0;->u(J)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :pswitch_f
    check-cast p3, Ljava/lang/Long;

    .line 207
    .line 208
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 209
    .line 210
    .line 211
    move-result-wide p1

    .line 212
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/W0;->u(J)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :pswitch_10
    check-cast p3, Ljava/lang/Float;

    .line 217
    .line 218
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/W0;->i(I)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :pswitch_11
    check-cast p3, Ljava/lang/Double;

    .line 231
    .line 232
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    .line 233
    .line 234
    .line 235
    move-result-wide p1

    .line 236
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 237
    .line 238
    .line 239
    move-result-wide p1

    .line 240
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/W0;->k(J)V

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    :cond_3
    check-cast p3, Lcom/google/android/gms/internal/play_billing/L1;

    .line 245
    .line 246
    const/4 p1, 0x3

    .line 247
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 248
    .line 249
    .line 250
    invoke-interface {p3, p0}, Lcom/google/android/gms/internal/play_billing/L1;->a(Lcom/google/android/gms/internal/play_billing/W0;)V

    .line 251
    .line 252
    .line 253
    const/4 p1, 0x4

    .line 254
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    nop

    .line 259
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f(Ljava/util/Map$Entry;)Z
    .locals 0

    .line 1
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/android/gms/internal/play_billing/g1;

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/google/android/gms/internal/play_billing/g1;->c()Lcom/google/android/gms/internal/play_billing/s2;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    throw p0
.end method

.method public static final g(Ljava/util/Map$Entry;)I
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/gms/internal/play_billing/g1;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/g1;->c()Lcom/google/android/gms/internal/play_billing/s2;

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
.end method


# virtual methods
.method public final b()Ljava/util/Iterator;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/util/Collections;->emptyIterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->c:Z

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    new-instance p0, Lcom/google/android/gms/internal/play_billing/x1;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/Z1;->entrySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/google/android/gms/internal/play_billing/Y1;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/Y1;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/play_billing/x1;-><init>(Ljava/util/Iterator;)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/Z1;->entrySet()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/google/android/gms/internal/play_billing/Y1;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Y1;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public final c()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/h1;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 7
    .line 8
    iget v1, v0, Lcom/google/android/gms/internal/play_billing/Z1;->b:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/Z1;->d(I)Lcom/google/android/gms/internal/play_billing/W1;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-object v3, v3, Lcom/google/android/gms/internal/play_billing/W1;->b:Ljava/lang/Object;

    .line 18
    .line 19
    instance-of v4, v3, Lcom/google/android/gms/internal/play_billing/p1;

    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    check-cast v3, Lcom/google/android/gms/internal/play_billing/p1;

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/p1;->s()V

    .line 26
    .line 27
    .line 28
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/Z1;->b()Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/util/Map$Entry;

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    instance-of v3, v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 56
    .line 57
    if-eqz v3, :cond_3

    .line 58
    .line 59
    check-cast v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/p1;->s()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_4
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/V1;->a()V

    .line 66
    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    iput-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/h1;->b:Z

    .line 70
    .line 71
    return-void
.end method

.method public final clone()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/h1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/h1;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 7
    .line 8
    iget v2, v1, Lcom/google/android/gms/internal/play_billing/Z1;->b:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-gtz v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/Z1;->b()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->c:Z

    .line 28
    .line 29
    iput-boolean p0, v0, Lcom/google/android/gms/internal/play_billing/h1;->c:Z

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Ljava/util/Map$Entry;

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/google/android/gms/internal/play_billing/g1;

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/g1;->d()Z

    .line 48
    .line 49
    .line 50
    throw v3

    .line 51
    :cond_1
    const/4 p0, 0x0

    .line 52
    invoke-virtual {v1, p0}, Lcom/google/android/gms/internal/play_billing/Z1;->d(I)Lcom/google/android/gms/internal/play_billing/W1;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/W1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/W1;->b:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/g1;->d()Z

    .line 61
    .line 62
    .line 63
    throw v3
.end method

.method public final e()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 2
    .line 3
    iget v0, p0, Lcom/google/android/gms/internal/play_billing/Z1;->b:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-gtz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Z1;->b()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/h1;->f(Ljava/util/Map$Entry;)Z

    .line 31
    .line 32
    .line 33
    throw v1

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/Z1;->d(I)Lcom/google/android/gms/internal/play_billing/W1;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/h1;->f(Ljava/util/Map$Entry;)Z

    .line 40
    .line 41
    .line 42
    throw v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_2

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/google/android/gms/internal/play_billing/h1;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_1
    check-cast p1, Lcom/google/android/gms/internal/play_billing/h1;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Z1;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/Z1;->size()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eq v1, v3, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    invoke-virtual {p0}, Ljava/util/AbstractMap;->keySet()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p1}, Ljava/util/AbstractMap;->keySet()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Z1;->entrySet()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/google/android/gms/internal/play_billing/Y1;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Y1;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    :cond_4
    move-object v1, p0

    .line 56
    check-cast v1, Lcom/google/android/gms/internal/play_billing/X1;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/X1;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_a

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/X1;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Ljava/util/Map$Entry;

    .line 69
    .line 70
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {p1, v3}, Lcom/google/android/gms/internal/play_billing/Z1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    if-ne v1, v3, :cond_5

    .line 83
    .line 84
    move v1, v0

    .line 85
    goto :goto_0

    .line 86
    :cond_5
    if-eqz v1, :cond_6

    .line 87
    .line 88
    if-nez v3, :cond_7

    .line 89
    .line 90
    :cond_6
    move v1, v2

    .line 91
    goto :goto_0

    .line 92
    :cond_7
    instance-of v4, v1, Lcom/google/android/gms/internal/play_billing/y1;

    .line 93
    .line 94
    if-eqz v4, :cond_8

    .line 95
    .line 96
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    goto :goto_0

    .line 101
    :cond_8
    instance-of v4, v3, Lcom/google/android/gms/internal/play_billing/y1;

    .line 102
    .line 103
    if-eqz v4, :cond_9

    .line 104
    .line 105
    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    goto :goto_0

    .line 110
    :cond_9
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    :goto_0
    if-nez v1, :cond_4

    .line 115
    .line 116
    :goto_1
    return v2

    .line 117
    :cond_a
    :goto_2
    return v0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Z1;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
