.class public final Lcom/google/android/gms/internal/cast/F1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lce/k;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/f2;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/f2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic onSessionEnded(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/f2;->b(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic onSessionEnding(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 6
    .line 7
    return-void
.end method

.method public final synthetic onSessionResumeFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/f2;->b(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onSessionResumed(Lce/i;Z)V
    .locals 3

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 14
    .line 15
    const-string v2, "onSessionResumed with wasSuspended = %b"

    .line 16
    .line 17
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->e()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 28
    .line 29
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/j3;->h()Lcom/google/android/gms/internal/cast/c3;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lcom/google/android/gms/internal/cast/c3;->q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 49
    .line 50
    .line 51
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 52
    .line 53
    check-cast v1, Lcom/google/android/gms/internal/cast/c3;

    .line 54
    .line 55
    invoke-virtual {v1, p2}, Lcom/google/android/gms/internal/cast/c3;->t(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 59
    .line 60
    .line 61
    iget-object p2, p1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 62
    .line 63
    check-cast p2, Lcom/google/android/gms/internal/cast/k3;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lcom/google/android/gms/internal/cast/c3;

    .line 70
    .line 71
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/cast/k3;->z(Lcom/google/android/gms/internal/cast/c3;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 79
    .line 80
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 81
    .line 82
    const/16 v0, 0xe3

    .line 83
    .line 84
    invoke-virtual {p2, p1, v0}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->a()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->c()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public final onSessionResuming(Lce/i;Ljava/lang/String;)V
    .locals 9

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 8
    .line 9
    const-string v2, "onSessionResuming with sessionId = %s"

    .line 10
    .line 11
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/f2;->h(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/4 v0, 0x1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    new-array p1, v2, [Ljava/lang/Object;

    .line 27
    .line 28
    const-string p2, "Use the existing ApplicationAnalyticsSession if it is available and valid."

    .line 29
    .line 30
    invoke-virtual {v1, p2, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 34
    .line 35
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_0
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->f:Landroid/content/SharedPreferences;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/google/android/gms/internal/cast/f2;->b:Lcom/google/android/gms/internal/cast/F;

    .line 43
    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    sget-object p1, Lcom/google/android/gms/internal/cast/t2;->q:Lge/b;

    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_1
    new-instance v4, Lcom/google/android/gms/internal/cast/t2;

    .line 51
    .line 52
    invoke-direct {v4, v3}, Lcom/google/android/gms/internal/cast/t2;-><init>(Lcom/google/android/gms/internal/cast/F;)V

    .line 53
    .line 54
    .line 55
    const-string v5, "is_output_switcher_enabled"

    .line 56
    .line 57
    invoke-interface {p1, v5, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    iput-boolean v5, v4, Lcom/google/android/gms/internal/cast/t2;->o:Z

    .line 62
    .line 63
    const-string v5, "application_id"

    .line 64
    .line 65
    invoke-interface {p1, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_2

    .line 70
    .line 71
    const-string v6, ""

    .line 72
    .line 73
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->b:Ljava/lang/String;

    .line 78
    .line 79
    const-string v5, "receiver_metrics_id"

    .line 80
    .line 81
    invoke-interface {p1, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_2

    .line 86
    .line 87
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->c:Ljava/lang/String;

    .line 92
    .line 93
    const-string v5, "analytics_session_id"

    .line 94
    .line 95
    invoke-interface {p1, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_2

    .line 100
    .line 101
    const-wide/16 v7, 0x0

    .line 102
    .line 103
    invoke-interface {p1, v5, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 104
    .line 105
    .line 106
    move-result-wide v7

    .line 107
    iput-wide v7, v4, Lcom/google/android/gms/internal/cast/t2;->d:J

    .line 108
    .line 109
    const-string v5, "event_sequence_number"

    .line 110
    .line 111
    invoke-interface {p1, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    if-eqz v7, :cond_2

    .line 116
    .line 117
    invoke-interface {p1, v5, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    iput v5, v4, Lcom/google/android/gms/internal/cast/t2;->e:I

    .line 122
    .line 123
    const-string v5, "receiver_session_id"

    .line 124
    .line 125
    invoke-interface {p1, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-eqz v7, :cond_2

    .line 130
    .line 131
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->f:Ljava/lang/String;

    .line 136
    .line 137
    const-string v5, "device_capabilities"

    .line 138
    .line 139
    invoke-interface {p1, v5, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    iput v5, v4, Lcom/google/android/gms/internal/cast/t2;->g:I

    .line 144
    .line 145
    const-string v5, "device_model_name"

    .line 146
    .line 147
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->h:Ljava/lang/String;

    .line 152
    .line 153
    const-string v5, "manufacturer"

    .line 154
    .line 155
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->i:Ljava/lang/String;

    .line 160
    .line 161
    const-string v5, "product_name"

    .line 162
    .line 163
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->j:Ljava/lang/String;

    .line 168
    .line 169
    const-string v5, "build_type"

    .line 170
    .line 171
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->k:Ljava/lang/String;

    .line 176
    .line 177
    const-string v5, "cast_build_version"

    .line 178
    .line 179
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->l:Ljava/lang/String;

    .line 184
    .line 185
    const-string v5, "system_build_number"

    .line 186
    .line 187
    invoke-interface {p1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    iput-object v5, v4, Lcom/google/android/gms/internal/cast/t2;->m:Ljava/lang/String;

    .line 192
    .line 193
    const-string v5, "device_category"

    .line 194
    .line 195
    invoke-interface {p1, v5, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    iput v5, v4, Lcom/google/android/gms/internal/cast/t2;->n:I

    .line 200
    .line 201
    const-string v5, "analytics_session_start_type"

    .line 202
    .line 203
    invoke-interface {p1, v5, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    iput p1, v4, Lcom/google/android/gms/internal/cast/t2;->p:I

    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_2
    :goto_0
    const/4 v4, 0x0

    .line 211
    :goto_1
    iput-object v4, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 212
    .line 213
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/f2;->h(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    const-wide/16 v4, 0x1

    .line 218
    .line 219
    if-eqz p1, :cond_3

    .line 220
    .line 221
    new-array p1, v2, [Ljava/lang/Object;

    .line 222
    .line 223
    const-string p2, "Use the restored ApplicationAnalyticsSession if it is valid."

    .line 224
    .line 225
    invoke-virtual {v1, p2, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 229
    .line 230
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 234
    .line 235
    iget-wide p1, p1, Lcom/google/android/gms/internal/cast/t2;->d:J

    .line 236
    .line 237
    add-long/2addr p1, v4

    .line 238
    sput-wide p1, Lcom/google/android/gms/internal/cast/t2;->r:J

    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_3
    new-array p1, v2, [Ljava/lang/Object;

    .line 242
    .line 243
    const-string v6, "The restored ApplicationAnalyticsSession is not valid, create a new one."

    .line 244
    .line 245
    invoke-virtual {v1, v6, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    new-instance p1, Lcom/google/android/gms/internal/cast/t2;

    .line 249
    .line 250
    invoke-direct {p1, v3}, Lcom/google/android/gms/internal/cast/t2;-><init>(Lcom/google/android/gms/internal/cast/F;)V

    .line 251
    .line 252
    .line 253
    sget-wide v6, Lcom/google/android/gms/internal/cast/t2;->r:J

    .line 254
    .line 255
    add-long/2addr v6, v4

    .line 256
    sput-wide v6, Lcom/google/android/gms/internal/cast/t2;->r:J

    .line 257
    .line 258
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 259
    .line 260
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 261
    .line 262
    if-eqz v1, :cond_4

    .line 263
    .line 264
    iget-object v1, v1, Lce/e;->g:Lcom/google/android/gms/internal/cast/Z;

    .line 265
    .line 266
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/Z;->A()Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_4

    .line 271
    .line 272
    move v2, v0

    .line 273
    :cond_4
    iput-boolean v2, p1, Lcom/google/android/gms/internal/cast/t2;->o:Z

    .line 274
    .line 275
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 276
    .line 277
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    sget-object v1, Lce/b;->n:Lge/b;

    .line 281
    .line 282
    const-string v1, "Must be called from the main thread."

    .line 283
    .line 284
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    sget-object v2, Lce/b;->p:Lce/b;

    .line 288
    .line 289
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    iget-object v1, v2, Lce/b;->e:Lce/c;

    .line 296
    .line 297
    iget-object v1, v1, Lce/c;->a:Ljava/lang/String;

    .line 298
    .line 299
    iput-object v1, p1, Lcom/google/android/gms/internal/cast/t2;->b:Ljava/lang/String;

    .line 300
    .line 301
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 302
    .line 303
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/t2;->f:Ljava/lang/String;

    .line 307
    .line 308
    :goto_2
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 309
    .line 310
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 314
    .line 315
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 316
    .line 317
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/j3;->h()Lcom/google/android/gms/internal/cast/c3;

    .line 322
    .line 323
    .line 324
    move-result-object p2

    .line 325
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c3;->q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;

    .line 326
    .line 327
    .line 328
    move-result-object p2

    .line 329
    invoke-virtual {p2}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 330
    .line 331
    .line 332
    iget-object v1, p2, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 333
    .line 334
    check-cast v1, Lcom/google/android/gms/internal/cast/c3;

    .line 335
    .line 336
    const/16 v2, 0xa

    .line 337
    .line 338
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/cast/c3;->v(I)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {p2}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    check-cast p2, Lcom/google/android/gms/internal/cast/c3;

    .line 346
    .line 347
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/cast/j3;->i(Lcom/google/android/gms/internal/cast/c3;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/j3;->h()Lcom/google/android/gms/internal/cast/c3;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c3;->q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;

    .line 355
    .line 356
    .line 357
    move-result-object p2

    .line 358
    invoke-virtual {p2}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 359
    .line 360
    .line 361
    iget-object v1, p2, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 362
    .line 363
    check-cast v1, Lcom/google/android/gms/internal/cast/c3;

    .line 364
    .line 365
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/cast/c3;->t(Z)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 369
    .line 370
    .line 371
    iget-object v0, p1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 372
    .line 373
    check-cast v0, Lcom/google/android/gms/internal/cast/k3;

    .line 374
    .line 375
    invoke-virtual {p2}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 376
    .line 377
    .line 378
    move-result-object p2

    .line 379
    check-cast p2, Lcom/google/android/gms/internal/cast/c3;

    .line 380
    .line 381
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/cast/k3;->z(Lcom/google/android/gms/internal/cast/c3;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 385
    .line 386
    .line 387
    move-result-object p1

    .line 388
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 389
    .line 390
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 391
    .line 392
    const/16 p2, 0xe2

    .line 393
    .line 394
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 395
    .line 396
    .line 397
    return-void
.end method

.method public final synthetic onSessionStartFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/f2;->b(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onSessionStarted(Lce/i;Ljava/lang/String;)V
    .locals 3

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 8
    .line 9
    const-string v2, "onSessionStarted with sessionId = %s"

    .line 10
    .line 11
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->e()V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 22
    .line 23
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/t2;->f:Ljava/lang/String;

    .line 24
    .line 25
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 36
    .line 37
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 38
    .line 39
    const/16 v0, 0xde

    .line 40
    .line 41
    invoke-virtual {p2, p1, v0}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->a()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->c()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final onSessionStarting(Lce/i;)V
    .locals 4

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v2, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const-string v3, "onSessionStarting"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    new-array p1, v1, [Ljava/lang/Object;

    .line 22
    .line 23
    const-string v1, "Start a session while there\'s already an active session. Create a new one."

    .line 24
    .line 25
    invoke-virtual {v0, v1, p1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->d()V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget p1, p1, Lcom/google/android/gms/internal/cast/t2;->p:I

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    if-ne p1, v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/j3;->h()Lcom/google/android/gms/internal/cast/c3;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Lcom/google/android/gms/internal/cast/c3;->q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 53
    .line 54
    .line 55
    iget-object v1, p1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 56
    .line 57
    check-cast v1, Lcom/google/android/gms/internal/cast/c3;

    .line 58
    .line 59
    const/16 v2, 0x11

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/cast/c3;->v(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/google/android/gms/internal/cast/c3;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/j3;->i(Lcom/google/android/gms/internal/cast/c3;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 78
    .line 79
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 80
    .line 81
    const/16 v0, 0xdd

    .line 82
    .line 83
    invoke-virtual {p0, p1, v0}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final onSessionSuspended(Lce/i;I)V
    .locals 3

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 14
    .line 15
    const-string v2, "onSessionSuspended with reason = %d"

    .line 16
    .line 17
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F1;->a:Lcom/google/android/gms/internal/cast/f2;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->e()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 28
    .line 29
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 35
    .line 36
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/cast/G2;->a(Lcom/google/android/gms/internal/cast/t2;I)Lcom/google/android/gms/internal/cast/k3;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 41
    .line 42
    const/16 v0, 0xe1

    .line 43
    .line 44
    invoke-virtual {p2, p1, v0}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->a()V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 51
    .line 52
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->d:LRe/u0;

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
