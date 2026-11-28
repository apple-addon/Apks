.class public final Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JE\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0\r0\nj\u0002`\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u0006\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LQj/j0;",
        "Ljava/lang/ref/WeakReference;",
        "Landroid/content/Context;",
        "activityContextHint",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;",
        "makeFactory",
        "(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;",
        "Lgk/c;",
        "json",
        "Lgk/c;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;->makeFactory$lambda$1(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final makeFactory$lambda$1(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 21

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const-string v1, "data"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "context"

    .line 9
    .line 10
    move-object/from16 v2, p3

    .line 11
    .line 12
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption$Companion;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption$Companion;->make(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    instance-of v3, v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 22
    .line 23
    if-eqz v3, :cond_3

    .line 24
    .line 25
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    move-object v8, v1

    .line 32
    check-cast v8, Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;

    .line 33
    .line 34
    :try_start_0
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->access$getJson$cp()Lgk/c;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v3, 0x1

    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-static {v0, v4, v3, v4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    sget-object v3, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData$Companion;

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData$Companion;->serializer()Lbk/c;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v1, v3, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;
    :try_end_0
    .catch Lbk/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;->getType()Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    sget-object v3, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    aget v1, v3, v1

    .line 70
    .line 71
    packed-switch v1, :pswitch_data_0

    .line 72
    .line 73
    .line 74
    new-instance v0, Lai/n;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw v0

    .line 80
    :pswitch_0
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 81
    .line 82
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 83
    .line 84
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 85
    .line 86
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 87
    .line 88
    new-instance v5, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v6, "Unsupported buy type "

    .line 91
    .line 92
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;->getType()Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    const/4 v7, 0x0

    .line 107
    const/4 v8, 0x0

    .line 108
    const/4 v6, 0x0

    .line 109
    const/16 v9, 0x38

    .line 110
    .line 111
    const/4 v10, 0x0

    .line 112
    invoke-direct/range {v2 .. v10}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    return-object v0

    .line 120
    :pswitch_1
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;->getExternalStoreSKU()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    if-nez v1, :cond_0

    .line 125
    .line 126
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 127
    .line 128
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 129
    .line 130
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 131
    .line 132
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 133
    .line 134
    const/4 v6, 0x0

    .line 135
    const/4 v7, 0x0

    .line 136
    const-string v4, "externalStoreSKU missing from `Buy` type purchase with Android billing"

    .line 137
    .line 138
    const/4 v5, 0x0

    .line 139
    const/16 v8, 0x38

    .line 140
    .line 141
    const/4 v9, 0x0

    .line 142
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    return-object v0

    .line 150
    :cond_0
    sget-object v11, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 151
    .line 152
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;->getBag()Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    if-nez v2, :cond_1

    .line 157
    .line 158
    new-instance v12, Lcom/apple/mediaservices/amskit/AMSException;

    .line 159
    .line 160
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 161
    .line 162
    sget-object v14, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 163
    .line 164
    const/16 v17, 0x0

    .line 165
    .line 166
    const/16 v18, 0x0

    .line 167
    .line 168
    const-string v15, "Bag was null"

    .line 169
    .line 170
    const/16 v16, 0x0

    .line 171
    .line 172
    const/16 v19, 0x38

    .line 173
    .line 174
    const/16 v20, 0x0

    .line 175
    .line 176
    invoke-direct/range {v12 .. v20}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v11, v12}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    return-object v0

    .line 184
    :cond_1
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;->getExternalOfferTag()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    if-eqz v1, :cond_2

    .line 193
    .line 194
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    :cond_2
    move-object v7, v4

    .line 199
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyActionData;->getRedeemCode()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    move-object v4, v2

    .line 204
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;

    .line 205
    .line 206
    const/4 v10, 0x0

    .line 207
    move-object/from16 v3, p0

    .line 208
    .line 209
    move-object/from16 v5, p1

    .line 210
    .line 211
    invoke-direct/range {v2 .. v10}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;LQj/j0;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;Ljava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v11, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    return-object v0

    .line 219
    :goto_0
    move-object v6, v0

    .line 220
    goto :goto_1

    .line 221
    :catch_0
    move-exception v0

    .line 222
    goto :goto_0

    .line 223
    :goto_1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 224
    .line 225
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 226
    .line 227
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 228
    .line 229
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 230
    .line 231
    const/4 v5, 0x0

    .line 232
    const/4 v7, 0x0

    .line 233
    const-string v4, "failed to parse json data"

    .line 234
    .line 235
    const/16 v8, 0x28

    .line 236
    .line 237
    const/4 v9, 0x0

    .line 238
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    return-object v0

    .line 246
    :cond_3
    instance-of v0, v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 247
    .line 248
    if-eqz v0, :cond_4

    .line 249
    .line 250
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 251
    .line 252
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 257
    .line 258
    invoke-virtual {v1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    return-object v0

    .line 263
    :cond_4
    new-instance v0, Lai/n;

    .line 264
    .line 265
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 266
    .line 267
    .line 268
    throw v0

    .line 269
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final makeFactory(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;)",
            "Loi/p<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-string p0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "activityContextHint"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcb/k1;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, Lcb/k1;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
