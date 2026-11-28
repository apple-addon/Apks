.class public final Lcom/apple/android/music/metrics/f;
.super LN8/j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/metrics/f$c;,
        Lcom/apple/android/music/metrics/f$d;,
        Lcom/apple/android/music/metrics/f$e;
    }
.end annotation


# static fields
.field public static s:Lcom/apple/android/music/metrics/f;


# instance fields
.field public final q:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public r:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LN8/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/metrics/f;->q:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/metrics/f;->r:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public static declared-synchronized f()Lcom/apple/android/music/metrics/f;
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/music/metrics/f;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/apple/android/music/metrics/f;->s:Lcom/apple/android/music/metrics/f;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/metrics/f;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/apple/android/music/metrics/f;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/apple/android/music/metrics/f;->s:Lcom/apple/android/music/metrics/f;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v1, Lcom/apple/android/music/metrics/f;->s:Lcom/apple/android/music/metrics/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v1
.end method

.method public static g(Landroid/telephony/SignalStrength;)Ljava/util/HashMap;
    .locals 13

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/telephony/SignalStrength;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v2, "[{}:]"

    .line 16
    .line 17
    const-string v3, ""

    .line 18
    .line 19
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v2, "SignalStrength"

    .line 24
    .line 25
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string v2, " = "

    .line 30
    .line 31
    const-string v4, "="

    .line 32
    .line 33
    invoke-virtual {p0, v2, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v2, ","

    .line 38
    .line 39
    invoke-virtual {p0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    array-length v2, p0

    .line 44
    const/4 v5, 0x0

    .line 45
    move v6, v5

    .line 46
    :goto_0
    if-ge v6, v2, :cond_3

    .line 47
    .line 48
    aget-object v7, p0, v6

    .line 49
    .line 50
    const-string v8, "SignalBarInfo"

    .line 51
    .line 52
    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    if-eqz v9, :cond_0

    .line 57
    .line 58
    const-string v9, "signalBarInfo"

    .line 59
    .line 60
    invoke-virtual {v7, v8, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-virtual {v0, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_0
    invoke-virtual {v7, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-eqz v8, :cond_2

    .line 73
    .line 74
    const-string v8, "Invalid"

    .line 75
    .line 76
    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-nez v8, :cond_2

    .line 81
    .line 82
    new-instance v8, Ljava/util/HashMap;

    .line 83
    .line 84
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v9, " "

    .line 88
    .line 89
    invoke-virtual {v7, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    move v9, v5

    .line 94
    :goto_1
    array-length v10, v7

    .line 95
    if-ge v9, v10, :cond_1

    .line 96
    .line 97
    aget-object v10, v7, v9

    .line 98
    .line 99
    invoke-virtual {v10, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    aget-object v11, v10, v5

    .line 104
    .line 105
    const/4 v12, 0x1

    .line 106
    aget-object v10, v10, v12

    .line 107
    .line 108
    invoke-virtual {v8, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    add-int/lit8 v9, v9, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_1
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    :cond_2
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    const-string p0, "signalStrength"

    .line 121
    .line 122
    invoke-virtual {v0, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    return-object v0
.end method


# virtual methods
.method public final b(Lcom/apple/android/music/figarometrics/events/Event$EventType;)Lzh/m;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/figarometrics/events/Event$EventType;",
            ")",
            "Lzh/m<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    invoke-super {p0, p1}, LN8/j;->b(Lcom/apple/android/music/figarometrics/events/Event$EventType;)Lzh/m;

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    new-instance v5, Lcom/apple/android/music/metrics/f$b;

    .line 10
    .line 11
    invoke-direct {v5, p0}, Lcom/apple/android/music/metrics/f$b;-><init>(Lcom/apple/android/music/metrics/f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v4, v5}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    sget-object v5, LWh/a;->c:LOh/f;

    .line 19
    .line 20
    invoke-virtual {v4, v5}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    sget-object v5, Lcom/apple/android/music/figarometrics/events/Event$EventType;->loadUrl:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 25
    .line 26
    invoke-virtual {p1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 33
    .line 34
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    goto/16 :goto_c

    .line 39
    .line 40
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 44
    .line 45
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    move v6, v3

    .line 64
    :goto_0
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    div-int/lit16 v7, v7, 0x3e8

    .line 69
    .line 70
    if-gt v6, v7, :cond_2

    .line 71
    .line 72
    mul-int/lit16 v7, v6, 0x3e8

    .line 73
    .line 74
    add-int/2addr v6, v2

    .line 75
    mul-int/lit16 v8, v6, 0x3e8

    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    if-le v8, v9, :cond_1

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    :cond_1
    invoke-virtual {v5, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    new-instance v5, Ljava/util/HashMap;

    .line 92
    .line 93
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v6, "batterymanager"

    .line 97
    .line 98
    invoke-virtual {p1, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    check-cast v6, Landroid/os/BatteryManager;

    .line 103
    .line 104
    const/4 v7, 0x4

    .line 105
    invoke-virtual {v6, v7}, Landroid/os/BatteryManager;->getIntProperty(I)I

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    const-string v8, "battery_level"

    .line 114
    .line 115
    invoke-virtual {v5, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    new-instance v6, Landroid/content/IntentFilter;

    .line 119
    .line 120
    const-string v8, "android.intent.action.BATTERY_CHANGED"

    .line 121
    .line 122
    invoke-direct {v6, v8}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    const/4 v9, 0x0

    .line 126
    invoke-virtual {p1, v9, v6}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    const/4 v10, -0x1

    .line 131
    if-nez v6, :cond_3

    .line 132
    .line 133
    sget-object v6, Lcom/apple/android/music/metrics/f$c;->UNKNOWN:Lcom/apple/android/music/metrics/f$c;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_3
    const-string v11, "status"

    .line 137
    .line 138
    invoke-virtual {v6, v11, v10}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eq v6, v0, :cond_7

    .line 143
    .line 144
    if-eq v6, v1, :cond_6

    .line 145
    .line 146
    if-eq v6, v7, :cond_5

    .line 147
    .line 148
    const/4 v7, 0x5

    .line 149
    if-eq v6, v7, :cond_4

    .line 150
    .line 151
    sget-object v6, Lcom/apple/android/music/metrics/f$c;->UNKNOWN:Lcom/apple/android/music/metrics/f$c;

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_4
    sget-object v6, Lcom/apple/android/music/metrics/f$c;->FULL:Lcom/apple/android/music/metrics/f$c;

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_5
    sget-object v6, Lcom/apple/android/music/metrics/f$c;->NOT_CHARGING:Lcom/apple/android/music/metrics/f$c;

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_6
    sget-object v6, Lcom/apple/android/music/metrics/f$c;->DISCHARGING:Lcom/apple/android/music/metrics/f$c;

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_7
    sget-object v6, Lcom/apple/android/music/metrics/f$c;->CHARGING:Lcom/apple/android/music/metrics/f$c;

    .line 164
    .line 165
    :goto_1
    invoke-virtual {v6}, Lcom/apple/android/music/metrics/f$c;->a()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    const-string v7, "battery_status"

    .line 170
    .line 171
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    new-instance v6, Landroid/content/IntentFilter;

    .line 175
    .line 176
    invoke-direct {v6, v8}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, v9, v6}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    if-nez v6, :cond_8

    .line 184
    .line 185
    move v6, v10

    .line 186
    goto :goto_2

    .line 187
    :cond_8
    const-string v7, "temperature"

    .line 188
    .line 189
    invoke-virtual {v6, v7, v10}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    :goto_2
    if-le v6, v10, :cond_9

    .line 194
    .line 195
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    const-string v7, "battery_temperature"

    .line 200
    .line 201
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    :cond_9
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    .line 210
    .line 211
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Lmb/b;

    .line 216
    .line 217
    invoke-virtual {v6, p1}, Lmb/b;->a(Landroid/content/Context;)Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    if-eqz v6, :cond_10

    .line 222
    .line 223
    invoke-static {p1}, Lgc/d;->b(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    if-eqz p0, :cond_a

    .line 228
    .line 229
    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getFrequency()I

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    goto :goto_3

    .line 234
    :cond_a
    move p0, v3

    .line 235
    :goto_3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    const-string v0, "wifi_frequency"

    .line 240
    .line 241
    invoke-virtual {v5, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    invoke-static {p1}, Lgc/d;->b(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    if-eqz p0, :cond_b

    .line 249
    .line 250
    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getRssi()I

    .line 251
    .line 252
    .line 253
    move-result p0

    .line 254
    goto :goto_4

    .line 255
    :cond_b
    move p0, v3

    .line 256
    :goto_4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    const-string v0, "wifi_rssi"

    .line 261
    .line 262
    invoke-virtual {v5, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    invoke-static {p1}, Lgc/d;->b(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    if-eqz p0, :cond_c

    .line 270
    .line 271
    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getLinkSpeed()I

    .line 272
    .line 273
    .line 274
    move-result p0

    .line 275
    goto :goto_5

    .line 276
    :cond_c
    move p0, v10

    .line 277
    :goto_5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    const-string v0, "wifi_link_speed"

    .line 282
    .line 283
    invoke-virtual {v5, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    invoke-static {p1}, Lgc/d;->b(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    if-eqz p0, :cond_d

    .line 291
    .line 292
    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getRxLinkSpeedMbps()I

    .line 293
    .line 294
    .line 295
    move-result p0

    .line 296
    goto :goto_6

    .line 297
    :cond_d
    move p0, v10

    .line 298
    :goto_6
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    const-string v0, "wifi_rx_link_speed"

    .line 303
    .line 304
    invoke-virtual {v5, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    invoke-static {p1}, Lgc/d;->b(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    if-eqz p0, :cond_e

    .line 312
    .line 313
    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getTxLinkSpeedMbps()I

    .line 314
    .line 315
    .line 316
    move-result v10

    .line 317
    :cond_e
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    const-string v0, "wifi_tx_link_speed"

    .line 322
    .line 323
    invoke-virtual {v5, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    invoke-static {p1}, Lgc/d;->b(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    if-eqz p0, :cond_f

    .line 331
    .line 332
    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getWifiStandard()I

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    :cond_f
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object p0

    .line 340
    const-string p1, "wifi_standard"

    .line 341
    .line 342
    invoke-virtual {v5, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    invoke-static {v5}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    goto/16 :goto_c

    .line 350
    .line 351
    :cond_10
    const-string v6, "phone"

    .line 352
    .line 353
    invoke-virtual {p1, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v6

    .line 357
    check-cast v6, Landroid/telephony/TelephonyManager;

    .line 358
    .line 359
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    if-eqz v6, :cond_17

    .line 364
    .line 365
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 366
    .line 367
    .line 368
    move-result v6

    .line 369
    if-nez v6, :cond_17

    .line 370
    .line 371
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 372
    .line 373
    .line 374
    move-result-object v6

    .line 375
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 376
    .line 377
    .line 378
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    check-cast v6, Lmb/b;

    .line 383
    .line 384
    invoke-virtual {v6, p1}, Lmb/b;->e(Landroid/content/Context;)Z

    .line 385
    .line 386
    .line 387
    move-result v6

    .line 388
    if-eqz v6, :cond_17

    .line 389
    .line 390
    invoke-static {p1}, Lgc/d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v6

    .line 394
    if-eqz v6, :cond_11

    .line 395
    .line 396
    invoke-static {p1}, Lgc/d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v6

    .line 400
    invoke-virtual {v6, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v6

    .line 404
    goto :goto_7

    .line 405
    :cond_11
    move-object v6, v9

    .line 406
    :goto_7
    const-string v7, "mcc"

    .line 407
    .line 408
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    invoke-static {p1}, Lgc/d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    if-eqz v6, :cond_12

    .line 416
    .line 417
    invoke-static {p1}, Lgc/d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    invoke-virtual {v6, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v6

    .line 425
    goto :goto_8

    .line 426
    :cond_12
    move-object v6, v9

    .line 427
    :goto_8
    const-string v7, "mnc"

    .line 428
    .line 429
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    if-eqz v6, :cond_13

    .line 437
    .line 438
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 439
    .line 440
    .line 441
    move-result-object v6

    .line 442
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v6

    .line 446
    if-eqz v6, :cond_13

    .line 447
    .line 448
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 449
    .line 450
    .line 451
    move-result-object v6

    .line 452
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 457
    .line 458
    .line 459
    move-result v6

    .line 460
    if-nez v6, :cond_13

    .line 461
    .line 462
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 463
    .line 464
    .line 465
    move-result-object v6

    .line 466
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 470
    .line 471
    .line 472
    move-result-object v6

    .line 473
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v6

    .line 477
    goto :goto_9

    .line 478
    :cond_13
    move-object v6, v9

    .line 479
    :goto_9
    const-string v7, "sim_mcc_mnc"

    .line 480
    .line 481
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    if-eqz v6, :cond_14

    .line 489
    .line 490
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 491
    .line 492
    .line 493
    move-result-object v6

    .line 494
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v6

    .line 498
    if-eqz v6, :cond_14

    .line 499
    .line 500
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 501
    .line 502
    .line 503
    move-result-object v6

    .line 504
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v6

    .line 508
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 509
    .line 510
    .line 511
    move-result v6

    .line 512
    if-nez v6, :cond_14

    .line 513
    .line 514
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 515
    .line 516
    .line 517
    move-result-object v6

    .line 518
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 522
    .line 523
    .line 524
    move-result-object v6

    .line 525
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v6

    .line 529
    goto :goto_a

    .line 530
    :cond_14
    move-object v6, v9

    .line 531
    :goto_a
    const-string v7, "sim_operatorname"

    .line 532
    .line 533
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 537
    .line 538
    .line 539
    move-result-object v6

    .line 540
    if-eqz v6, :cond_15

    .line 541
    .line 542
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 543
    .line 544
    .line 545
    move-result-object v6

    .line 546
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v6

    .line 550
    if-eqz v6, :cond_15

    .line 551
    .line 552
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 553
    .line 554
    .line 555
    move-result-object v6

    .line 556
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v6

    .line 560
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 561
    .line 562
    .line 563
    move-result v6

    .line 564
    if-nez v6, :cond_15

    .line 565
    .line 566
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 567
    .line 568
    .line 569
    move-result-object v6

    .line 570
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 574
    .line 575
    .line 576
    move-result-object v6

    .line 577
    invoke-virtual {v6}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v6

    .line 581
    goto :goto_b

    .line 582
    :cond_15
    move-object v6, v9

    .line 583
    :goto_b
    const-string v7, "network_operatorname"

    .line 584
    .line 585
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    invoke-static {p1}, Lmb/a;->c(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 589
    .line 590
    .line 591
    move-result-object p1

    .line 592
    invoke-virtual {p1}, Landroid/telephony/TelephonyManager;->isNetworkRoaming()Z

    .line 593
    .line 594
    .line 595
    move-result p1

    .line 596
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 597
    .line 598
    .line 599
    move-result-object p1

    .line 600
    const-string v6, "is_roaming"

    .line 601
    .line 602
    invoke-virtual {v5, v6, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    sget-object p1, Lec/b;->INSTANCE:Lec/b;

    .line 606
    .line 607
    invoke-virtual {p1}, Lec/b;->p()Z

    .line 608
    .line 609
    .line 610
    move-result v6

    .line 611
    if-nez v6, :cond_16

    .line 612
    .line 613
    invoke-virtual {p1}, Lec/b;->s()V

    .line 614
    .line 615
    .line 616
    :cond_16
    invoke-virtual {p1}, Lec/b;->q()Lzh/i;

    .line 617
    .line 618
    .line 619
    move-result-object v6

    .line 620
    invoke-virtual {p1}, Lec/b;->o()Lzh/i;

    .line 621
    .line 622
    .line 623
    move-result-object v7

    .line 624
    invoke-virtual {p1}, Lec/b;->r()Lzh/i;

    .line 625
    .line 626
    .line 627
    move-result-object p1

    .line 628
    new-instance v8, Lcom/apple/android/music/metrics/e;

    .line 629
    .line 630
    invoke-direct {v8, p0, v5}, Lcom/apple/android/music/metrics/e;-><init>(Lcom/apple/android/music/metrics/f;Ljava/util/HashMap;)V

    .line 631
    .line 632
    .line 633
    const-string p0, "source3 is null"

    .line 634
    .line 635
    invoke-static {p1, p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    new-instance p0, LFh/a$b;

    .line 639
    .line 640
    invoke-direct {p0, v8}, LFh/a$b;-><init>(Lcom/apple/android/music/metrics/e;)V

    .line 641
    .line 642
    .line 643
    sget v5, Lzh/c;->a:I

    .line 644
    .line 645
    new-array v1, v1, [Lzh/j;

    .line 646
    .line 647
    aput-object v6, v1, v3

    .line 648
    .line 649
    aput-object v7, v1, v2

    .line 650
    .line 651
    aput-object p1, v1, v0

    .line 652
    .line 653
    const-string p1, "bufferSize"

    .line 654
    .line 655
    invoke-static {v5, p1}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 656
    .line 657
    .line 658
    new-instance p1, LKh/z;

    .line 659
    .line 660
    invoke-direct {p1, v1, p0, v5}, LKh/z;-><init>([Lzh/j;LDh/g;I)V

    .line 661
    .line 662
    .line 663
    const-string p0, "observable is null"

    .line 664
    .line 665
    invoke-static {p1, p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    new-instance p0, LKh/t;

    .line 669
    .line 670
    invoke-direct {p0, p1, v9}, LKh/t;-><init>(Lzh/i;Ljava/lang/Boolean;)V

    .line 671
    .line 672
    .line 673
    goto :goto_c

    .line 674
    :cond_17
    invoke-static {v5}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 675
    .line 676
    .line 677
    move-result-object p0

    .line 678
    :goto_c
    new-instance p1, Lcom/apple/android/music/metrics/f$a;

    .line 679
    .line 680
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 681
    .line 682
    .line 683
    invoke-static {v4, p0, p1}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 684
    .line 685
    .line 686
    move-result-object p0

    .line 687
    return-object p0
.end method

.method public final e(Lcom/apple/android/music/figarometrics/events/Event;)Z
    .locals 7

    .line 1
    invoke-super {p0, p1}, LN8/j;->e(Lcom/apple/android/music/figarometrics/events/Event;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    invoke-static {}, Lja/c;->g()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/Event;->getEventType()Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->pageRender:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget-object p0, p0, LN8/j;->c:LN8/m;

    .line 27
    .line 28
    iget-object p0, p0, LN8/m;->d:Ljava/util/Map;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const-string v0, "sessionDurationPageRender"

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const-string v0, "sessionDuration"

    .line 36
    .line 37
    :goto_0
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Double;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Double;->longValue()J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v0, Landroid/content/Context;

    .line 58
    .line 59
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 60
    .line 61
    .line 62
    move-result-wide v4

    .line 63
    long-to-float v4, v4

    .line 64
    long-to-float v2, v2

    .line 65
    invoke-static {v0}, LO8/a$a;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const/4 v5, 0x0

    .line 70
    invoke-static {v5}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    const-string v6, "key_performance_metrics_session_start_time"

    .line 75
    .line 76
    invoke-interface {v3, v6, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v3}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    const-string v5, "valueOf(...)"

    .line 85
    .line 86
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    add-float/2addr v3, v2

    .line 94
    cmpg-float v2, v4, v3

    .line 95
    .line 96
    const/4 v3, 0x1

    .line 97
    if-gez v2, :cond_2

    .line 98
    .line 99
    return v3

    .line 100
    :cond_2
    invoke-static {v0}, LO8/a$a;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    const-string v4, "key_force_performance_metrics"

    .line 105
    .line 106
    invoke-interface {v2, v4, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_3

    .line 111
    .line 112
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 113
    .line 114
    .line 115
    move-result-wide p0

    .line 116
    long-to-float p0, p0

    .line 117
    invoke-static {p0, v0}, LO8/a;->c(FLandroid/content/Context;)V

    .line 118
    .line 119
    .line 120
    return v3

    .line 121
    :cond_3
    new-instance v2, Ljava/util/Random;

    .line 122
    .line 123
    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/util/Random;->nextFloat()F

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    float-to-double v4, v2

    .line 131
    if-eqz p1, :cond_4

    .line 132
    .line 133
    const-string p1, "samplingPercentageUsersPageRender"

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    const-string p1, "samplingPercentageUsers"

    .line 137
    .line 138
    :goto_1
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Ljava/lang/Double;

    .line 143
    .line 144
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 145
    .line 146
    .line 147
    move-result-wide p0

    .line 148
    cmpg-double p0, v4, p0

    .line 149
    .line 150
    if-gez p0, :cond_5

    .line 151
    .line 152
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 153
    .line 154
    .line 155
    move-result-wide p0

    .line 156
    long-to-float p0, p0

    .line 157
    invoke-static {p0, v0}, LO8/a;->c(FLandroid/content/Context;)V

    .line 158
    .line 159
    .line 160
    return v3

    .line 161
    :cond_5
    :goto_2
    return v1
.end method
