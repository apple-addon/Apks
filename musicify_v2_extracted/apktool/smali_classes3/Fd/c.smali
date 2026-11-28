.class public final LFd/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LId/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LFd/c$a;,
        LFd/c$b;
    }
.end annotation


# instance fields
.field public final a:LCk/q0;

.field public final b:Landroid/net/ConnectivityManager;

.field public final c:Landroid/content/Context;

.field public final d:Ljava/net/URL;

.field public final e:LQd/a;

.field public final f:LQd/a;

.field public final g:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LQd/a;LQd/a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LKg/d;

    .line 5
    .line 6
    invoke-direct {v0}, LKg/d;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v1, LGd/b;->a:LGd/b;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, LGd/b;->configure(LJg/b;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    iput-boolean v1, v0, LKg/d;->d:Z

    .line 16
    .line 17
    new-instance v1, LCk/q0;

    .line 18
    .line 19
    invoke-direct {v1, v0}, LCk/q0;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, LFd/c;->a:LCk/q0;

    .line 23
    .line 24
    iput-object p1, p0, LFd/c;->c:Landroid/content/Context;

    .line 25
    .line 26
    const-string v0, "connectivity"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 33
    .line 34
    iput-object p1, p0, LFd/c;->b:Landroid/net/ConnectivityManager;

    .line 35
    .line 36
    sget-object p1, LFd/a;->c:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p1}, LFd/c;->c(Ljava/lang/String;)Ljava/net/URL;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, LFd/c;->d:Ljava/net/URL;

    .line 43
    .line 44
    iput-object p3, p0, LFd/c;->e:LQd/a;

    .line 45
    .line 46
    iput-object p2, p0, LFd/c;->f:LQd/a;

    .line 47
    .line 48
    const p1, 0x1fbd0

    .line 49
    .line 50
    .line 51
    iput p1, p0, LFd/c;->g:I

    .line 52
    .line 53
    return-void
.end method

.method public static c(Ljava/lang/String;)Ljava/net/URL;
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-object v0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v2, "Invalid url: "

    .line 11
    .line 12
    invoke-static {v2, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v1, p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    throw v1
.end method


# virtual methods
.method public final a(LHd/j;)LHd/j;
    .locals 6

    .line 1
    iget-object v0, p0, LFd/c;->b:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, LHd/p;->m()LHd/j$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    iget-object v2, p1, LHd/j$a;->f:Ljava/util/HashMap;

    .line 14
    .line 15
    const-string v3, "Property \"autoMetadata\" has not been set"

    .line 16
    .line 17
    if-eqz v2, :cond_8

    .line 18
    .line 19
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v4, "sdk-version"

    .line 24
    .line 25
    invoke-virtual {v2, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const-string v1, "model"

    .line 29
    .line 30
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1, v1, v2}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v1, "hardware"

    .line 36
    .line 37
    sget-object v2, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1, v1, v2}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v1, "device"

    .line 43
    .line 44
    sget-object v2, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, v1, v2}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v1, "product"

    .line 50
    .line 51
    sget-object v2, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v1, v2}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string v1, "os-uild"

    .line 57
    .line 58
    sget-object v2, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p1, v1, v2}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v1, "manufacturer"

    .line 64
    .line 65
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p1, v1, v2}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v1, "fingerprint"

    .line 71
    .line 72
    sget-object v2, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p1, v1, v2}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 89
    .line 90
    .line 91
    move-result-wide v4

    .line 92
    invoke-virtual {v1, v4, v5}, Ljava/util/TimeZone;->getOffset(J)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    div-int/lit16 v1, v1, 0x3e8

    .line 97
    .line 98
    int-to-long v1, v1

    .line 99
    iget-object v4, p1, LHd/j$a;->f:Ljava/util/HashMap;

    .line 100
    .line 101
    if-eqz v4, :cond_7

    .line 102
    .line 103
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const-string v2, "tz-offset"

    .line 108
    .line 109
    invoke-virtual {v4, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    if-nez v0, :cond_0

    .line 113
    .line 114
    sget-object v1, LGd/w$b;->NONE:LGd/w$b;

    .line 115
    .line 116
    invoke-virtual {v1}, LGd/w$b;->e()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    goto :goto_0

    .line 121
    :cond_0
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getType()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    :goto_0
    iget-object v2, p1, LHd/j$a;->f:Ljava/util/HashMap;

    .line 126
    .line 127
    if-eqz v2, :cond_6

    .line 128
    .line 129
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    const-string v4, "net-type"

    .line 134
    .line 135
    invoke-virtual {v2, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    const/4 v2, -0x1

    .line 140
    if-nez v0, :cond_1

    .line 141
    .line 142
    sget-object v0, LGd/w$a;->UNKNOWN_MOBILE_SUBTYPE:LGd/w$a;

    .line 143
    .line 144
    invoke-virtual {v0}, LGd/w$a;->e()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    goto :goto_1

    .line 149
    :cond_1
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->getSubtype()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-ne v0, v2, :cond_2

    .line 154
    .line 155
    sget-object v0, LGd/w$a;->COMBINED:LGd/w$a;

    .line 156
    .line 157
    invoke-virtual {v0}, LGd/w$a;->e()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    goto :goto_1

    .line 162
    :cond_2
    invoke-static {v0}, LGd/w$a;->a(I)LGd/w$a;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    if-eqz v4, :cond_3

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_3
    move v0, v1

    .line 170
    :goto_1
    iget-object v4, p1, LHd/j$a;->f:Ljava/util/HashMap;

    .line 171
    .line 172
    if-eqz v4, :cond_5

    .line 173
    .line 174
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const-string v3, "mobile-subtype"

    .line 179
    .line 180
    invoke-virtual {v4, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const-string v3, "country"

    .line 192
    .line 193
    invoke-virtual {p1, v3, v0}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    const-string v3, "locale"

    .line 205
    .line 206
    invoke-virtual {p1, v3, v0}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    iget-object p0, p0, LFd/c;->c:Landroid/content/Context;

    .line 210
    .line 211
    const-string v0, "phone"

    .line 212
    .line 213
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    check-cast v0, Landroid/telephony/TelephonyManager;

    .line 218
    .line 219
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    if-eqz v0, :cond_4

    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_4
    const-string v0, ""

    .line 227
    .line 228
    :goto_2
    const-string v3, "mcc_mnc"

    .line 229
    .line 230
    invoke-virtual {p1, v3, v0}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    iget v2, p0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 246
    .line 247
    goto :goto_3

    .line 248
    :catch_0
    const-string p0, "TRuntime."

    .line 249
    .line 250
    const-string v0, "CctTransportBackend"

    .line 251
    .line 252
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    const/4 v0, 0x6

    .line 257
    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 258
    .line 259
    .line 260
    :goto_3
    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    const-string v0, "application_build"

    .line 265
    .line 266
    invoke-virtual {p1, v0, p0}, LHd/p$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p1}, LHd/j$a;->b()LHd/j;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    return-object p0

    .line 274
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 275
    .line 276
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw p0

    .line 280
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 281
    .line 282
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw p0

    .line 286
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 287
    .line 288
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    throw p0

    .line 292
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 293
    .line 294
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw p0
.end method

.method public final b(LId/a;)LId/b;
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v3, v1, LId/a;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, LHd/p;

    .line 27
    .line 28
    invoke-virtual {v4}, LHd/p;->k()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_0

    .line 37
    .line 38
    new-instance v6, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Ljava/util/List;

    .line 55
    .line 56
    invoke-interface {v5, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    new-instance v3, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    const-string v6, "TRuntime."

    .line 78
    .line 79
    const-string v7, "CctTransportBackend"

    .line 80
    .line 81
    if-eqz v4, :cond_11

    .line 82
    .line 83
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    check-cast v4, Ljava/util/Map$Entry;

    .line 88
    .line 89
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    check-cast v9, Ljava/util/List;

    .line 94
    .line 95
    const/4 v10, 0x0

    .line 96
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    check-cast v9, LHd/p;

    .line 101
    .line 102
    sget-object v19, LGd/x;->DEFAULT:LGd/x;

    .line 103
    .line 104
    iget-object v10, v0, LFd/c;->f:LQd/a;

    .line 105
    .line 106
    invoke-interface {v10}, LQd/a;->b()J

    .line 107
    .line 108
    .line 109
    move-result-wide v11

    .line 110
    iget-object v10, v0, LFd/c;->e:LQd/a;

    .line 111
    .line 112
    invoke-interface {v10}, LQd/a;->b()J

    .line 113
    .line 114
    .line 115
    move-result-wide v13

    .line 116
    sget-object v10, LGd/o$a;->ANDROID_FIREBASE:LGd/o$a;

    .line 117
    .line 118
    const-string v15, "sdk-version"

    .line 119
    .line 120
    invoke-virtual {v9, v15}, LHd/p;->h(Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v15

    .line 124
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v21

    .line 128
    const-string v15, "model"

    .line 129
    .line 130
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v22

    .line 134
    const-string v15, "hardware"

    .line 135
    .line 136
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v23

    .line 140
    const-string v15, "device"

    .line 141
    .line 142
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v24

    .line 146
    const-string v15, "product"

    .line 147
    .line 148
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v25

    .line 152
    const-string v15, "os-uild"

    .line 153
    .line 154
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v26

    .line 158
    const-string v15, "manufacturer"

    .line 159
    .line 160
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v27

    .line 164
    const-string v15, "fingerprint"

    .line 165
    .line 166
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v28

    .line 170
    const-string v15, "country"

    .line 171
    .line 172
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v30

    .line 176
    const-string v15, "locale"

    .line 177
    .line 178
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v29

    .line 182
    const-string v15, "mcc_mnc"

    .line 183
    .line 184
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v31

    .line 188
    const-string v15, "application_build"

    .line 189
    .line 190
    invoke-virtual {v9, v15}, LHd/p;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v32

    .line 194
    new-instance v20, LGd/c;

    .line 195
    .line 196
    invoke-direct/range {v20 .. v32}, LGd/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    move-object/from16 v9, v20

    .line 200
    .line 201
    new-instance v15, LGd/e;

    .line 202
    .line 203
    invoke-direct {v15, v10, v9}, LGd/e;-><init>(LGd/o$a;LGd/c;)V

    .line 204
    .line 205
    .line 206
    :try_start_0
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    check-cast v9, Ljava/lang/String;

    .line 211
    .line 212
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result v9

    .line 216
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v9
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 220
    move-object/from16 v16, v9

    .line 221
    .line 222
    const/16 v17, 0x0

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :catch_0
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    check-cast v9, Ljava/lang/String;

    .line 230
    .line 231
    move-object/from16 v17, v9

    .line 232
    .line 233
    const/16 v16, 0x0

    .line 234
    .line 235
    :goto_2
    new-instance v9, Ljava/util/ArrayList;

    .line 236
    .line 237
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    check-cast v4, Ljava/util/List;

    .line 245
    .line 246
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 251
    .line 252
    .line 253
    move-result v10

    .line 254
    if-eqz v10, :cond_10

    .line 255
    .line 256
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v10

    .line 260
    check-cast v10, LHd/p;

    .line 261
    .line 262
    invoke-virtual {v10}, LHd/p;->d()LHd/o;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    iget-object v5, v8, LHd/o;->a:LEd/c;

    .line 267
    .line 268
    move-object/from16 v21, v2

    .line 269
    .line 270
    new-instance v2, LEd/c;

    .line 271
    .line 272
    move-object/from16 v22, v4

    .line 273
    .line 274
    const-string v4, "proto"

    .line 275
    .line 276
    invoke-direct {v2, v4}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v5, v2}, LEd/c;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    iget-object v4, v8, LHd/o;->b:[B

    .line 284
    .line 285
    if-eqz v2, :cond_2

    .line 286
    .line 287
    new-instance v2, LGd/j$a;

    .line 288
    .line 289
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 290
    .line 291
    .line 292
    iput-object v4, v2, LGd/j$a;->e:[B

    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_2
    new-instance v2, LEd/c;

    .line 296
    .line 297
    const-string v8, "json"

    .line 298
    .line 299
    invoke-direct {v2, v8}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v5, v2}, LEd/c;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    if-eqz v2, :cond_f

    .line 307
    .line 308
    new-instance v2, Ljava/lang/String;

    .line 309
    .line 310
    const-string v5, "UTF-8"

    .line 311
    .line 312
    invoke-static {v5}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-direct {v2, v4, v5}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 317
    .line 318
    .line 319
    new-instance v4, LGd/j$a;

    .line 320
    .line 321
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 322
    .line 323
    .line 324
    iput-object v2, v4, LGd/j$a;->f:Ljava/lang/String;

    .line 325
    .line 326
    move-object v2, v4

    .line 327
    :goto_4
    invoke-virtual {v10}, LHd/p;->e()J

    .line 328
    .line 329
    .line 330
    move-result-wide v4

    .line 331
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    iput-object v4, v2, LGd/j$a;->a:Ljava/lang/Long;

    .line 336
    .line 337
    invoke-virtual {v10}, LHd/p;->l()J

    .line 338
    .line 339
    .line 340
    move-result-wide v4

    .line 341
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    iput-object v4, v2, LGd/j$a;->d:Ljava/lang/Long;

    .line 346
    .line 347
    invoke-virtual {v10}, LHd/p;->b()Ljava/util/Map;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    const-string v5, "tz-offset"

    .line 352
    .line 353
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v4

    .line 357
    check-cast v4, Ljava/lang/String;

    .line 358
    .line 359
    if-nez v4, :cond_3

    .line 360
    .line 361
    const-wide/16 v4, 0x0

    .line 362
    .line 363
    goto :goto_5

    .line 364
    :cond_3
    invoke-static {v4}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 369
    .line 370
    .line 371
    move-result-wide v4

    .line 372
    :goto_5
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    iput-object v4, v2, LGd/j$a;->g:Ljava/lang/Long;

    .line 377
    .line 378
    const-string v4, "net-type"

    .line 379
    .line 380
    invoke-virtual {v10, v4}, LHd/p;->h(Ljava/lang/String;)I

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    invoke-static {v4}, LGd/w$b;->a(I)LGd/w$b;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    const-string v5, "mobile-subtype"

    .line 389
    .line 390
    invoke-virtual {v10, v5}, LHd/p;->h(Ljava/lang/String;)I

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    invoke-static {v5}, LGd/w$a;->a(I)LGd/w$a;

    .line 395
    .line 396
    .line 397
    move-result-object v5

    .line 398
    new-instance v8, LGd/m;

    .line 399
    .line 400
    invoke-direct {v8, v4, v5}, LGd/m;-><init>(LGd/w$b;LGd/w$a;)V

    .line 401
    .line 402
    .line 403
    iput-object v8, v2, LGd/j$a;->h:LGd/m;

    .line 404
    .line 405
    invoke-virtual {v10}, LHd/p;->c()Ljava/lang/Integer;

    .line 406
    .line 407
    .line 408
    move-result-object v4

    .line 409
    if-eqz v4, :cond_4

    .line 410
    .line 411
    invoke-virtual {v10}, LHd/p;->c()Ljava/lang/Integer;

    .line 412
    .line 413
    .line 414
    move-result-object v4

    .line 415
    iput-object v4, v2, LGd/j$a;->b:Ljava/lang/Integer;

    .line 416
    .line 417
    :cond_4
    invoke-virtual {v10}, LHd/p;->i()Ljava/lang/Integer;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    if-eqz v4, :cond_5

    .line 422
    .line 423
    invoke-virtual {v10}, LHd/p;->i()Ljava/lang/Integer;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    new-instance v5, LGd/h;

    .line 428
    .line 429
    invoke-direct {v5, v4}, LGd/h;-><init>(Ljava/lang/Integer;)V

    .line 430
    .line 431
    .line 432
    new-instance v4, LGd/i;

    .line 433
    .line 434
    invoke-direct {v4, v5}, LGd/i;-><init>(LGd/h;)V

    .line 435
    .line 436
    .line 437
    sget-object v5, LGd/p$a;->EVENT_OVERRIDE:LGd/p$a;

    .line 438
    .line 439
    new-instance v8, LGd/f;

    .line 440
    .line 441
    invoke-direct {v8, v4, v5}, LGd/f;-><init>(LGd/i;LGd/p$a;)V

    .line 442
    .line 443
    .line 444
    iput-object v8, v2, LGd/j$a;->c:LGd/f;

    .line 445
    .line 446
    :cond_5
    invoke-virtual {v10}, LHd/p;->f()[B

    .line 447
    .line 448
    .line 449
    move-result-object v4

    .line 450
    if-nez v4, :cond_6

    .line 451
    .line 452
    invoke-virtual {v10}, LHd/p;->g()[B

    .line 453
    .line 454
    .line 455
    move-result-object v4

    .line 456
    if-eqz v4, :cond_9

    .line 457
    .line 458
    :cond_6
    invoke-virtual {v10}, LHd/p;->f()[B

    .line 459
    .line 460
    .line 461
    move-result-object v4

    .line 462
    if-eqz v4, :cond_7

    .line 463
    .line 464
    invoke-virtual {v10}, LHd/p;->f()[B

    .line 465
    .line 466
    .line 467
    move-result-object v4

    .line 468
    goto :goto_6

    .line 469
    :cond_7
    const/4 v4, 0x0

    .line 470
    :goto_6
    invoke-virtual {v10}, LHd/p;->g()[B

    .line 471
    .line 472
    .line 473
    move-result-object v5

    .line 474
    if-eqz v5, :cond_8

    .line 475
    .line 476
    invoke-virtual {v10}, LHd/p;->g()[B

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    goto :goto_7

    .line 481
    :cond_8
    const/4 v5, 0x0

    .line 482
    :goto_7
    new-instance v8, LGd/g;

    .line 483
    .line 484
    invoke-direct {v8, v4, v5}, LGd/g;-><init>([B[B)V

    .line 485
    .line 486
    .line 487
    iput-object v8, v2, LGd/j$a;->i:LGd/g;

    .line 488
    .line 489
    :cond_9
    iget-object v4, v2, LGd/j$a;->a:Ljava/lang/Long;

    .line 490
    .line 491
    if-nez v4, :cond_a

    .line 492
    .line 493
    const-string v4, " eventTimeMs"

    .line 494
    .line 495
    goto :goto_8

    .line 496
    :cond_a
    const-string v4, ""

    .line 497
    .line 498
    :goto_8
    iget-object v5, v2, LGd/j$a;->d:Ljava/lang/Long;

    .line 499
    .line 500
    if-nez v5, :cond_b

    .line 501
    .line 502
    const-string v5, " eventUptimeMs"

    .line 503
    .line 504
    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v4

    .line 508
    :cond_b
    iget-object v5, v2, LGd/j$a;->g:Ljava/lang/Long;

    .line 509
    .line 510
    if-nez v5, :cond_c

    .line 511
    .line 512
    const-string v5, " timezoneOffsetSeconds"

    .line 513
    .line 514
    invoke-static {v4, v5}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v4

    .line 518
    :cond_c
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 519
    .line 520
    .line 521
    move-result v5

    .line 522
    if-eqz v5, :cond_e

    .line 523
    .line 524
    new-instance v23, LGd/j;

    .line 525
    .line 526
    iget-object v4, v2, LGd/j$a;->a:Ljava/lang/Long;

    .line 527
    .line 528
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 529
    .line 530
    .line 531
    move-result-wide v24

    .line 532
    iget-object v4, v2, LGd/j$a;->b:Ljava/lang/Integer;

    .line 533
    .line 534
    iget-object v5, v2, LGd/j$a;->c:LGd/f;

    .line 535
    .line 536
    iget-object v8, v2, LGd/j$a;->d:Ljava/lang/Long;

    .line 537
    .line 538
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 539
    .line 540
    .line 541
    move-result-wide v28

    .line 542
    iget-object v8, v2, LGd/j$a;->e:[B

    .line 543
    .line 544
    iget-object v10, v2, LGd/j$a;->f:Ljava/lang/String;

    .line 545
    .line 546
    move-object/from16 v26, v4

    .line 547
    .line 548
    iget-object v4, v2, LGd/j$a;->g:Ljava/lang/Long;

    .line 549
    .line 550
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 551
    .line 552
    .line 553
    move-result-wide v32

    .line 554
    iget-object v4, v2, LGd/j$a;->h:LGd/m;

    .line 555
    .line 556
    iget-object v2, v2, LGd/j$a;->i:LGd/g;

    .line 557
    .line 558
    move-object/from16 v35, v2

    .line 559
    .line 560
    move-object/from16 v34, v4

    .line 561
    .line 562
    move-object/from16 v27, v5

    .line 563
    .line 564
    move-object/from16 v30, v8

    .line 565
    .line 566
    move-object/from16 v31, v10

    .line 567
    .line 568
    invoke-direct/range {v23 .. v35}, LGd/j;-><init>(JLjava/lang/Integer;LGd/f;J[BLjava/lang/String;JLGd/m;LGd/g;)V

    .line 569
    .line 570
    .line 571
    move-object/from16 v2, v23

    .line 572
    .line 573
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    :cond_d
    :goto_9
    move-object/from16 v2, v21

    .line 577
    .line 578
    move-object/from16 v4, v22

    .line 579
    .line 580
    goto/16 :goto_3

    .line 581
    .line 582
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 583
    .line 584
    const-string v1, "Missing required properties:"

    .line 585
    .line 586
    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    throw v0

    .line 594
    :cond_f
    invoke-virtual {v6, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v2

    .line 598
    const/4 v4, 0x5

    .line 599
    invoke-static {v2, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 600
    .line 601
    .line 602
    move-result v2

    .line 603
    if-eqz v2, :cond_d

    .line 604
    .line 605
    new-instance v2, Ljava/lang/StringBuilder;

    .line 606
    .line 607
    const-string v8, "Received event of unsupported encoding "

    .line 608
    .line 609
    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    goto :goto_9

    .line 616
    :cond_10
    move-object/from16 v21, v2

    .line 617
    .line 618
    new-instance v10, LGd/k;

    .line 619
    .line 620
    move-object/from16 v18, v9

    .line 621
    .line 622
    invoke-direct/range {v10 .. v19}, LGd/k;-><init>(JJLGd/e;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/ArrayList;LGd/x;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    move-object/from16 v2, v21

    .line 629
    .line 630
    goto/16 :goto_1

    .line 631
    .line 632
    :cond_11
    const/4 v4, 0x5

    .line 633
    new-instance v2, LGd/d;

    .line 634
    .line 635
    invoke-direct {v2, v3}, LGd/d;-><init>(Ljava/util/ArrayList;)V

    .line 636
    .line 637
    .line 638
    const-wide/16 v8, -0x1

    .line 639
    .line 640
    iget-object v1, v1, LId/a;->b:[B

    .line 641
    .line 642
    iget-object v3, v0, LFd/c;->d:Ljava/net/URL;

    .line 643
    .line 644
    if-eqz v1, :cond_13

    .line 645
    .line 646
    :try_start_1
    invoke-static {v1}, LFd/a;->a([B)LFd/a;

    .line 647
    .line 648
    .line 649
    move-result-object v1

    .line 650
    iget-object v5, v1, LFd/a;->b:Ljava/lang/String;

    .line 651
    .line 652
    if-eqz v5, :cond_12

    .line 653
    .line 654
    goto :goto_a

    .line 655
    :cond_12
    const/4 v5, 0x0

    .line 656
    :goto_a
    iget-object v1, v1, LFd/a;->a:Ljava/lang/String;

    .line 657
    .line 658
    if-eqz v1, :cond_14

    .line 659
    .line 660
    invoke-static {v1}, LFd/c;->c(Ljava/lang/String;)Ljava/net/URL;

    .line 661
    .line 662
    .line 663
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 664
    goto :goto_b

    .line 665
    :catch_1
    new-instance v0, LId/b;

    .line 666
    .line 667
    sget-object v1, LId/g$a;->FATAL_ERROR:LId/g$a;

    .line 668
    .line 669
    invoke-direct {v0, v1, v8, v9}, LId/b;-><init>(LId/g$a;J)V

    .line 670
    .line 671
    .line 672
    return-object v0

    .line 673
    :cond_13
    const/4 v5, 0x0

    .line 674
    :cond_14
    :goto_b
    :try_start_2
    new-instance v1, LFd/c$a;

    .line 675
    .line 676
    invoke-direct {v1, v3, v2, v5}, LFd/c$a;-><init>(Ljava/net/URL;LGd/d;Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    new-instance v2, LFd/b;

    .line 680
    .line 681
    const/4 v3, 0x0

    .line 682
    invoke-direct {v2, v0, v3}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 683
    .line 684
    .line 685
    move v5, v4

    .line 686
    :cond_15
    invoke-virtual {v2, v1}, LFd/b;->b(LFd/c$a;)LFd/c$b;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    iget-object v3, v0, LFd/c$b;->b:Ljava/net/URL;

    .line 691
    .line 692
    if-eqz v3, :cond_16

    .line 693
    .line 694
    const-string v4, "Following redirect to: %s"

    .line 695
    .line 696
    invoke-static {v7, v4, v3}, LLd/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 697
    .line 698
    .line 699
    new-instance v4, LFd/c$a;

    .line 700
    .line 701
    iget-object v10, v1, LFd/c$a;->b:LGd/d;

    .line 702
    .line 703
    iget-object v1, v1, LFd/c$a;->c:Ljava/lang/String;

    .line 704
    .line 705
    invoke-direct {v4, v3, v10, v1}, LFd/c$a;-><init>(Ljava/net/URL;LGd/d;Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    move-object v1, v4

    .line 709
    goto :goto_c

    .line 710
    :cond_16
    const/4 v1, 0x0

    .line 711
    :goto_c
    if-eqz v1, :cond_17

    .line 712
    .line 713
    add-int/lit8 v5, v5, -0x1

    .line 714
    .line 715
    const/4 v3, 0x1

    .line 716
    if-ge v5, v3, :cond_15

    .line 717
    .line 718
    :cond_17
    iget v1, v0, LFd/c$b;->a:I

    .line 719
    .line 720
    const/16 v2, 0xc8

    .line 721
    .line 722
    if-ne v1, v2, :cond_18

    .line 723
    .line 724
    iget-wide v0, v0, LFd/c$b;->c:J

    .line 725
    .line 726
    new-instance v2, LId/b;

    .line 727
    .line 728
    sget-object v3, LId/g$a;->OK:LId/g$a;

    .line 729
    .line 730
    invoke-direct {v2, v3, v0, v1}, LId/b;-><init>(LId/g$a;J)V

    .line 731
    .line 732
    .line 733
    return-object v2

    .line 734
    :cond_18
    const/16 v0, 0x1f4

    .line 735
    .line 736
    if-ge v1, v0, :cond_1b

    .line 737
    .line 738
    const/16 v0, 0x194

    .line 739
    .line 740
    if-ne v1, v0, :cond_19

    .line 741
    .line 742
    goto :goto_d

    .line 743
    :cond_19
    const/16 v0, 0x190

    .line 744
    .line 745
    if-ne v1, v0, :cond_1a

    .line 746
    .line 747
    new-instance v0, LId/b;

    .line 748
    .line 749
    sget-object v1, LId/g$a;->INVALID_PAYLOAD:LId/g$a;

    .line 750
    .line 751
    invoke-direct {v0, v1, v8, v9}, LId/b;-><init>(LId/g$a;J)V

    .line 752
    .line 753
    .line 754
    return-object v0

    .line 755
    :cond_1a
    new-instance v0, LId/b;

    .line 756
    .line 757
    sget-object v1, LId/g$a;->FATAL_ERROR:LId/g$a;

    .line 758
    .line 759
    invoke-direct {v0, v1, v8, v9}, LId/b;-><init>(LId/g$a;J)V

    .line 760
    .line 761
    .line 762
    return-object v0

    .line 763
    :cond_1b
    :goto_d
    new-instance v0, LId/b;

    .line 764
    .line 765
    sget-object v1, LId/g$a;->TRANSIENT_ERROR:LId/g$a;

    .line 766
    .line 767
    invoke-direct {v0, v1, v8, v9}, LId/b;-><init>(LId/g$a;J)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 768
    .line 769
    .line 770
    return-object v0

    .line 771
    :catch_2
    invoke-virtual {v6, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 772
    .line 773
    .line 774
    move-result-object v0

    .line 775
    const/4 v1, 0x6

    .line 776
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 777
    .line 778
    .line 779
    new-instance v0, LId/b;

    .line 780
    .line 781
    sget-object v1, LId/g$a;->TRANSIENT_ERROR:LId/g$a;

    .line 782
    .line 783
    invoke-direct {v0, v1, v8, v9}, LId/b;-><init>(LId/g$a;J)V

    .line 784
    .line 785
    .line 786
    return-object v0
.end method
