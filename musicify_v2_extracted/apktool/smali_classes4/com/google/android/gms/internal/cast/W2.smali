.class public final synthetic Lcom/google/android/gms/internal/cast/W2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/t3;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/t3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/W2;->a:Lcom/google/android/gms/internal/cast/t3;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/W2;->a:Lcom/google/android/gms/internal/cast/t3;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/t3;->f:Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/t3;->g:Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x1

    .line 19
    if-eq v3, v2, :cond_1

    .line 20
    .line 21
    const-wide/32 v2, 0x5265c00

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const-wide/32 v2, 0xa4cb800

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v4

    .line 32
    iget-wide v6, p0, Lcom/google/android/gms/internal/cast/t3;->h:J

    .line 33
    .line 34
    const-wide/16 v8, 0x0

    .line 35
    .line 36
    cmp-long v10, v6, v8

    .line 37
    .line 38
    if-eqz v10, :cond_3

    .line 39
    .line 40
    sub-long v6, v4, v6

    .line 41
    .line 42
    cmp-long v2, v6, v2

    .line 43
    .line 44
    if-ltz v2, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    :goto_1
    return-void

    .line 48
    :cond_3
    :goto_2
    const/4 v2, 0x0

    .line 49
    new-array v2, v2, [Ljava/lang/Object;

    .line 50
    .line 51
    sget-object v3, Lcom/google/android/gms/internal/cast/t3;->i:Lge/b;

    .line 52
    .line 53
    const-string v6, "Upload the feature usage report."

    .line 54
    .line 55
    invoke-virtual {v3, v6, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/google/android/gms/internal/cast/Z2;->p()Lcom/google/android/gms/internal/cast/Y2;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    sget-object v3, Lcom/google/android/gms/internal/cast/t3;->j:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 65
    .line 66
    .line 67
    iget-object v6, v2, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 68
    .line 69
    check-cast v6, Lcom/google/android/gms/internal/cast/Z2;

    .line 70
    .line 71
    invoke-virtual {v6, v3}, Lcom/google/android/gms/internal/cast/Z2;->r(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 75
    .line 76
    .line 77
    iget-object v3, v2, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 78
    .line 79
    check-cast v3, Lcom/google/android/gms/internal/cast/Z2;

    .line 80
    .line 81
    iget-object v6, p0, Lcom/google/android/gms/internal/cast/t3;->c:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v3, v6}, Lcom/google/android/gms/internal/cast/Z2;->q(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Lcom/google/android/gms/internal/cast/Z2;

    .line 91
    .line 92
    new-instance v3, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 98
    .line 99
    .line 100
    invoke-static {}, Lcom/google/android/gms/internal/cast/S2;->p()Lcom/google/android/gms/internal/cast/R2;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v6}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 105
    .line 106
    .line 107
    iget-object v7, v6, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 108
    .line 109
    check-cast v7, Lcom/google/android/gms/internal/cast/S2;

    .line 110
    .line 111
    invoke-virtual {v7, v3}, Lcom/google/android/gms/internal/cast/S2;->r(Ljava/util/ArrayList;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 115
    .line 116
    .line 117
    iget-object v3, v6, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 118
    .line 119
    check-cast v3, Lcom/google/android/gms/internal/cast/S2;

    .line 120
    .line 121
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/cast/S2;->q(Lcom/google/android/gms/internal/cast/Z2;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v6}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Lcom/google/android/gms/internal/cast/S2;

    .line 129
    .line 130
    invoke-static {}, Lcom/google/android/gms/internal/cast/k3;->q()Lcom/google/android/gms/internal/cast/j3;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v3}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 135
    .line 136
    .line 137
    iget-object v6, v3, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 138
    .line 139
    check-cast v6, Lcom/google/android/gms/internal/cast/k3;

    .line 140
    .line 141
    invoke-virtual {v6, v2}, Lcom/google/android/gms/internal/cast/k3;->C(Lcom/google/android/gms/internal/cast/S2;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    check-cast v2, Lcom/google/android/gms/internal/cast/k3;

    .line 149
    .line 150
    iget-object v3, p0, Lcom/google/android/gms/internal/cast/t3;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 151
    .line 152
    const/16 v6, 0xf3

    .line 153
    .line 154
    invoke-virtual {v3, v2, v6}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 155
    .line 156
    .line 157
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/t3;->b:Landroid/content/SharedPreferences;

    .line 158
    .line 159
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    if-nez v6, :cond_6

    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 170
    .line 171
    .line 172
    invoke-interface {v1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    :cond_4
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_6

    .line 184
    .line 185
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    check-cast v1, Lcom/google/android/gms/internal/cast/N2;

    .line 190
    .line 191
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/N2;->a()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    const-string v6, "feature_usage_timestamp_reported_feature_"

    .line 200
    .line 201
    invoke-static {v6, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    invoke-interface {v2, v7}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result v10

    .line 209
    if-eqz v10, :cond_5

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_5
    const-string v7, "feature_usage_timestamp_detected_feature_"

    .line 213
    .line 214
    invoke-static {v7, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    :goto_4
    invoke-static {v6, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-static {v7, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    if-nez v6, :cond_4

    .line 227
    .line 228
    invoke-interface {v2, v7, v8, v9}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 229
    .line 230
    .line 231
    move-result-wide v10

    .line 232
    invoke-interface {v3, v7}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 233
    .line 234
    .line 235
    cmp-long v6, v10, v8

    .line 236
    .line 237
    if-eqz v6, :cond_4

    .line 238
    .line 239
    invoke-interface {v3, v1, v10, v11}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 240
    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_6
    iput-wide v4, p0, Lcom/google/android/gms/internal/cast/t3;->h:J

    .line 244
    .line 245
    const-string p0, "feature_usage_last_report_time"

    .line 246
    .line 247
    invoke-interface {v3, p0, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 252
    .line 253
    .line 254
    return-void
.end method
