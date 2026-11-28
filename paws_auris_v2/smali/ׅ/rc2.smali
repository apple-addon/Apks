.class public final Lׅ/rc2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/qy0;


# instance fields
.field public final A:I

.field public final B:Lׅ/a90;

.field public final X:Lׅ/y5;

.field public final x:J

.field public final y:J


# direct methods
.method public constructor <init>(Lׅ/a90;ILׅ/y5;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rc2;->B:Lׅ/a90;

    .line 5
    .line 6
    iput p2, p0, Lׅ/rc2;->A:I

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/rc2;->X:Lׅ/y5;

    .line 9
    .line 10
    iput-wide p4, p0, Lׅ/rc2;->x:J

    .line 11
    .line 12
    iput-wide p6, p0, Lׅ/rc2;->y:J

    .line 13
    .line 14
    return-void
.end method

.method public static В(Lׅ/oc2;Lׅ/ed;I)Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;
    .locals 4

    .line 1
    iget-object p1, p1, Lׅ/ed;->C:Lcom/google/android/gms/common/internal/zzj;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p1, Lcom/google/android/gms/common/internal/zzj;->x:Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 9
    .line 10
    :goto_0
    if-eqz p1, :cond_6

    .line 11
    .line 12
    iget-boolean v1, p1, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->A:Z

    .line 13
    .line 14
    if-eqz v1, :cond_6

    .line 15
    .line 16
    iget-object v1, p1, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->x:[I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    iget-object v1, p1, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->K:[I

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_1
    :goto_1
    array-length v3, v1

    .line 27
    if-ge v2, v3, :cond_4

    .line 28
    .line 29
    aget v3, v1, v2

    .line 30
    .line 31
    if-ne v3, p2, :cond_2

    .line 32
    .line 33
    goto :goto_4

    .line 34
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    :goto_2
    array-length v3, v1

    .line 38
    if-ge v2, v3, :cond_6

    .line 39
    .line 40
    aget v3, v1, v2

    .line 41
    .line 42
    if-ne v3, p2, :cond_5

    .line 43
    .line 44
    :cond_4
    :goto_3
    iget p0, p0, Lׅ/oc2;->Р:I

    .line 45
    .line 46
    iget p2, p1, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->y:I

    .line 47
    .line 48
    if-ge p0, p2, :cond_6

    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_6
    :goto_4
    return-object v0
.end method


# virtual methods
.method public final O(Lׅ/ew0;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/rc2;->B:Lׅ/a90;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/a90;->х()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_6

    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lׅ/ej1;->В()Lׅ/ej1;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v2, v2, Lׅ/ej1;->В:Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-boolean v3, v2, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->A:Z

    .line 22
    .line 23
    if-eqz v3, :cond_a

    .line 24
    .line 25
    :cond_1
    iget-object v3, v0, Lׅ/rc2;->X:Lׅ/y5;

    .line 26
    .line 27
    iget-object v4, v1, Lׅ/a90;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 28
    .line 29
    invoke-virtual {v4, v3}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lׅ/oc2;

    .line 34
    .line 35
    if-eqz v3, :cond_a

    .line 36
    .line 37
    iget-object v4, v3, Lׅ/oc2;->х:Lׅ/v5;

    .line 38
    .line 39
    instance-of v5, v4, Lׅ/ed;

    .line 40
    .line 41
    if-eqz v5, :cond_a

    .line 42
    .line 43
    check-cast v4, Lׅ/ed;

    .line 44
    .line 45
    iget-wide v5, v0, Lׅ/rc2;->x:J

    .line 46
    .line 47
    const-wide/16 v8, 0x0

    .line 48
    .line 49
    const/4 v10, 0x0

    .line 50
    cmp-long v11, v5, v8

    .line 51
    .line 52
    if-lez v11, :cond_2

    .line 53
    .line 54
    const/4 v12, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    const/4 v12, 0x0

    .line 57
    :goto_0
    iget v13, v4, Lׅ/ed;->р:I

    .line 58
    .line 59
    if-eqz v2, :cond_5

    .line 60
    .line 61
    iget-boolean v14, v2, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->X:Z

    .line 62
    .line 63
    and-int/2addr v12, v14

    .line 64
    iget v14, v2, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->x:I

    .line 65
    .line 66
    iget v15, v2, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->y:I

    .line 67
    .line 68
    iget v2, v2, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->B:I

    .line 69
    .line 70
    iget-object v7, v4, Lׅ/ed;->C:Lcom/google/android/gms/common/internal/zzj;

    .line 71
    .line 72
    if-eqz v7, :cond_4

    .line 73
    .line 74
    invoke-virtual {v4}, Lׅ/ed;->Р()Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-nez v7, :cond_4

    .line 79
    .line 80
    iget v7, v0, Lׅ/rc2;->A:I

    .line 81
    .line 82
    invoke-static {v3, v4, v7}, Lׅ/rc2;->В(Lׅ/oc2;Lׅ/ed;I)Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-eqz v3, :cond_a

    .line 87
    .line 88
    iget-boolean v4, v3, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->X:Z

    .line 89
    .line 90
    if-eqz v4, :cond_3

    .line 91
    .line 92
    if-lez v11, :cond_3

    .line 93
    .line 94
    const/4 v7, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    const/4 v7, 0x0

    .line 97
    :goto_1
    iget v15, v3, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;->y:I

    .line 98
    .line 99
    move v12, v7

    .line 100
    :cond_4
    move v3, v14

    .line 101
    move v4, v15

    .line 102
    goto :goto_2

    .line 103
    :cond_5
    const/16 v14, 0x1388

    .line 104
    .line 105
    const/16 v15, 0x64

    .line 106
    .line 107
    const/4 v2, 0x0

    .line 108
    const/16 v3, 0x1388

    .line 109
    .line 110
    const/16 v4, 0x64

    .line 111
    .line 112
    :goto_2
    invoke-virtual/range {p1 .. p1}, Lׅ/ew0;->К()Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    const/4 v11, -0x1

    .line 117
    if-eqz v7, :cond_6

    .line 118
    .line 119
    const/4 v15, 0x0

    .line 120
    const/16 v16, 0x0

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    invoke-virtual/range {p1 .. p1}, Lׅ/ew0;->X()Ljava/lang/Exception;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    instance-of v10, v7, Lׅ/x5;

    .line 128
    .line 129
    if-eqz v10, :cond_8

    .line 130
    .line 131
    check-cast v7, Lׅ/x5;

    .line 132
    .line 133
    iget-object v7, v7, Lׅ/x5;->B:Lcom/google/android/gms/common/api/Status;

    .line 134
    .line 135
    iget v10, v7, Lcom/google/android/gms/common/api/Status;->B:I

    .line 136
    .line 137
    iget-object v7, v7, Lcom/google/android/gms/common/api/Status;->x:Lcom/google/android/gms/common/ConnectionResult;

    .line 138
    .line 139
    if-nez v7, :cond_7

    .line 140
    .line 141
    move v15, v10

    .line 142
    :goto_3
    const/16 v16, -0x1

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_7
    iget v7, v7, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 146
    .line 147
    move/from16 v16, v7

    .line 148
    .line 149
    move v15, v10

    .line 150
    goto :goto_4

    .line 151
    :cond_8
    const/16 v10, 0x65

    .line 152
    .line 153
    const/16 v15, 0x65

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :goto_4
    if-eqz v12, :cond_9

    .line 157
    .line 158
    iget-wide v7, v0, Lׅ/rc2;->y:J

    .line 159
    .line 160
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 161
    .line 162
    .line 163
    move-result-wide v9

    .line 164
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 165
    .line 166
    .line 167
    move-result-wide v11

    .line 168
    sub-long/2addr v11, v7

    .line 169
    long-to-int v11, v11

    .line 170
    move-wide/from16 v17, v5

    .line 171
    .line 172
    move-wide/from16 v19, v9

    .line 173
    .line 174
    move/from16 v24, v11

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_9
    move-wide/from16 v17, v8

    .line 178
    .line 179
    move-wide/from16 v19, v17

    .line 180
    .line 181
    const/16 v24, -0x1

    .line 182
    .line 183
    :goto_5
    iget v14, v0, Lׅ/rc2;->A:I

    .line 184
    .line 185
    move/from16 v23, v13

    .line 186
    .line 187
    new-instance v13, Lcom/google/android/gms/common/internal/MethodInvocation;

    .line 188
    .line 189
    const/16 v21, 0x0

    .line 190
    .line 191
    const/16 v22, 0x0

    .line 192
    .line 193
    invoke-direct/range {v13 .. v24}, Lcom/google/android/gms/common/internal/MethodInvocation;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 194
    .line 195
    .line 196
    move-object/from16 v17, v13

    .line 197
    .line 198
    int-to-long v5, v3

    .line 199
    new-instance v16, Lׅ/sc2;

    .line 200
    .line 201
    move/from16 v18, v2

    .line 202
    .line 203
    move/from16 v21, v4

    .line 204
    .line 205
    move-wide/from16 v19, v5

    .line 206
    .line 207
    invoke-direct/range {v16 .. v21}, Lׅ/sc2;-><init>(Lcom/google/android/gms/common/internal/MethodInvocation;IJI)V

    .line 208
    .line 209
    .line 210
    move-object/from16 v2, v16

    .line 211
    .line 212
    iget-object v1, v1, Lׅ/a90;->Н:Lׅ/fd;

    .line 213
    .line 214
    const/16 v3, 0x12

    .line 215
    .line 216
    invoke-virtual {v1, v3, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-virtual {v1, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 221
    .line 222
    .line 223
    :cond_a
    :goto_6
    return-void
.end method
