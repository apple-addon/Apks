.class public final Le7/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld7/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld7/b<",
        "Lcom/apple/mediaservices/amsfacade/AmsApi;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:Le7/a$a;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Le7/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Le7/a;->b:Le7/a$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Le7/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Le7/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/util/LinkedHashMap;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSKit;->Companion:Lcom/apple/mediaservices/amskit/AMSKit$Companion;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/AMSKit$Companion;->init()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Llb/b;->h()Llb/b$b;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v1, v1, Llb/b$b;->a:Lcom/apple/android/music/foothill/impl/c;

    .line 19
    .line 20
    new-instance v3, Lob/e;

    .line 21
    .line 22
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v4}, Llb/b;->h()Llb/b$b;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget-object v4, v4, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 31
    .line 32
    invoke-direct {v3, v4}, Lob/e;-><init>(Lcom/apple/android/music/foothill/impl/e;)V

    .line 33
    .line 34
    .line 35
    new-instance v4, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 36
    .line 37
    invoke-direct {v4}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;-><init>()V

    .line 38
    .line 39
    .line 40
    sget-object v5, Ljb/i;->a:Ljb/i;

    .line 41
    .line 42
    new-instance v6, LC3/d;

    .line 43
    .line 44
    const/4 v7, 0x4

    .line 45
    invoke-direct {v6, v0, v7, v4}, LC3/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object v5, Ljb/i;->b:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    sget-object v5, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->Companion:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;

    .line 57
    .line 58
    new-instance v6, Le7/e;

    .line 59
    .line 60
    sget-object v7, Le7/a;->b:Le7/a$a;

    .line 61
    .line 62
    invoke-direct {v6}, Le7/e;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5, v6, v4}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;->make(Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    new-instance v5, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 70
    .line 71
    invoke-direct {v5, v2}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;-><init>(Landroid/content/Context;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5, v7}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->bundleInfo(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    move-object v6, v1

    .line 79
    new-instance v1, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 80
    .line 81
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    invoke-virtual {v7}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-virtual {v7}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    const/16 v15, 0x1ffc

    .line 94
    .line 95
    const/16 v16, 0x0

    .line 96
    .line 97
    move-object v8, v4

    .line 98
    const/4 v4, 0x0

    .line 99
    move-object v9, v5

    .line 100
    const/4 v5, 0x0

    .line 101
    move-object v10, v6

    .line 102
    const/4 v6, 0x0

    .line 103
    move-object v11, v3

    .line 104
    move-object v3, v7

    .line 105
    const/4 v7, 0x0

    .line 106
    move-object v12, v8

    .line 107
    const/4 v8, 0x0

    .line 108
    move-object v13, v9

    .line 109
    const/4 v9, 0x0

    .line 110
    move-object v14, v10

    .line 111
    const/4 v10, 0x0

    .line 112
    move-object/from16 v17, v11

    .line 113
    .line 114
    const/4 v11, 0x0

    .line 115
    move-object/from16 v18, v12

    .line 116
    .line 117
    const/4 v12, 0x0

    .line 118
    move-object/from16 v19, v13

    .line 119
    .line 120
    const/4 v13, 0x0

    .line 121
    move-object/from16 v20, v14

    .line 122
    .line 123
    const/4 v14, 0x0

    .line 124
    move-object/from16 v21, v18

    .line 125
    .line 126
    move-object/from16 v0, v19

    .line 127
    .line 128
    invoke-direct/range {v1 .. v16}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;ZLjava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->deviceInfo(Lcom/apple/mediaservices/amskit/device/IDeviceInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    new-instance v1, Le7/l;

    .line 136
    .line 137
    invoke-direct {v1, v2}, Le7/l;-><init>(Landroid/content/Context;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->networkProvider(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {}, Lja/c;->g()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_0

    .line 149
    .line 150
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;->Async:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_0
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;->Disabled:Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;

    .line 154
    .line 155
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->metricsMode(Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;->FileSystem:Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->databaseMode(Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    new-instance v1, Le7/j;

    .line 166
    .line 167
    move-object/from16 v11, v17

    .line 168
    .line 169
    invoke-direct {v1, v11}, Le7/j;-><init>(Lob/e;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->mescalProvider(Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    new-instance v1, Le7/h;

    .line 177
    .line 178
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-virtual {v3}, Llb/b;->h()Llb/b$b;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    iget-object v3, v3, Llb/b$b;->d:Lob/b;

    .line 187
    .line 188
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-virtual {v4}, Llb/b;->h()Llb/b$b;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    iget-object v4, v4, Llb/b$b;->e:Lob/b;

    .line 197
    .line 198
    invoke-direct {v1, v3, v4}, Le7/h;-><init>(Lob/b;Lob/b;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->fairPlayDeviceIdentityProvider(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    new-instance v1, LI/k1;

    .line 206
    .line 207
    move-object/from16 v14, v20

    .line 208
    .line 209
    invoke-direct {v1, v14}, LI/k1;-><init>(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->fairPlayCoreProvider(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    move-object/from16 v8, v21

    .line 217
    .line 218
    invoke-virtual {v0, v8}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->accountProvider(Lcom/apple/mediaservices/amskit/AccountProviderOverride;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    new-instance v1, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;

    .line 223
    .line 224
    new-instance v3, Le7/d;

    .line 225
    .line 226
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 227
    .line 228
    .line 229
    invoke-direct {v1, v3}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption$AnisetteProvider;-><init>(Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->anisetteProvider(Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-static {v2}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    if-eqz v1, :cond_1

    .line 241
    .line 242
    new-instance v1, Le7/i;

    .line 243
    .line 244
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->externalAppIntegrityProvider(Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 248
    .line 249
    .line 250
    :cond_1
    new-instance v1, Le7/k;

    .line 251
    .line 252
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {v2}, Llb/b;->h()Llb/b$b;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    iget-object v2, v2, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 261
    .line 262
    invoke-direct {v1, v2}, Le7/k;-><init>(Lcom/apple/android/music/foothill/impl/a;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->nativeAnisetteProvider(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    new-instance v1, LBa/P;

    .line 270
    .line 271
    const/16 v2, 0x8

    .line 272
    .line 273
    move-object/from16 v3, p0

    .line 274
    .line 275
    invoke-direct {v1, v3, v2}, LBa/P;-><init>(Ljava/lang/Object;I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->environmentProvider(Loi/a;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    new-instance v1, Le7/b;

    .line 283
    .line 284
    invoke-direct {v1, v3}, Le7/b;-><init>(Le7/a;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->iCloudConfig(Lcom/apple/mediaservices/amsfacade/ICloudConfig;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    new-instance v1, Le7/c;

    .line 292
    .line 293
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->dialogHandler(Lcom/apple/mediaservices/amsfacade/DialogHandler;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    sget-object v1, Le7/g;->a:LH0/h;

    .line 301
    .line 302
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->pageViewWrapper(Loi/q;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->build()Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    return-object v0
.end method
