.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0008\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096@\u00a2\u0006\u0002\u0010\u000cJ\u0008\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;",
        "<init>",
        "()V",
        "execute",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "itemId",
        "",
        "action",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;",
        "playbackQueryParams",
        "",
        "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "stopSubscriptionLease",
        "",
        "getSubscriptionStatus",
        "",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$Companion;

.field private static final SUBSCRIPTION_STATUS_TIMEOUT:J

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;->Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$Companion;

    .line 8
    .line 9
    const-string v0, "DefaultLeaseRequestExecutor"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    sget v0, LHj/a;->d:I

    .line 14
    .line 15
    const/16 v0, 0x2710

    .line 16
    .line 17
    sget-object v1, LHj/c;->MILLISECONDS:LHj/c;

    .line 18
    .line 19
    invoke-static {v0, v1}, LGj/a;->u(ILHj/c;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    sput-wide v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;->SUBSCRIPTION_STATUS_TIMEOUT:J

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public execute(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;

    .line 25
    .line 26
    move-object/from16 v3, p0

    .line 27
    .line 28
    invoke-direct {v2, v3, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v4, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;->label:I

    .line 36
    .line 37
    const-string v5, ", message: "

    .line 38
    .line 39
    const-string v6, "statusCode: "

    .line 40
    .line 41
    const/4 v7, -0x2

    .line 42
    const/4 v8, 0x1

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    if-ne v4, v8, :cond_1

    .line 46
    .line 47
    iget-object v0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 50
    .line 51
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ltb/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception v0

    .line 56
    goto/16 :goto_5

    .line 57
    .line 58
    :catch_1
    move-exception v0

    .line 59
    goto/16 :goto_6

    .line 60
    .line 61
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v0

    .line 69
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    :try_start_1
    sget-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;

    .line 76
    .line 77
    move-object/from16 v4, p1

    .line 78
    .line 79
    invoke-virtual {v1, v4, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;->createRequestOperation(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;)Ltb/c;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iput-object v0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;->L$0:Ljava/lang/Object;

    .line 84
    .line 85
    iput v8, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$execute$1;->label:I

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    invoke-static {v1, v2}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    if-ne v1, v3, :cond_3

    .line 95
    .line 96
    return-object v3

    .line 97
    :cond_3
    :goto_1
    check-cast v1, Ltb/f;

    .line 98
    .line 99
    invoke-static {v1}, LH1/n;->i(Ltb/f;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponseExtensionKt;->toLeasePlaybackResponse(Ltb/f;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    if-nez v9, :cond_4

    .line 107
    .line 108
    new-instance v10, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 109
    .line 110
    sget-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;->STATUS:Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;

    .line 111
    .line 112
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 113
    .line 114
    const-string v2, "Failed to parse lease response"

    .line 115
    .line 116
    invoke-direct {v1, v7, v0, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;-><init>(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const/16 v19, 0x0

    .line 120
    .line 121
    const/16 v21, 0x0

    .line 122
    .line 123
    const/16 v22, 0x2ff

    .line 124
    .line 125
    const/16 v23, 0x0

    .line 126
    .line 127
    const/4 v11, 0x0

    .line 128
    const/4 v12, 0x0

    .line 129
    const-wide/16 v13, 0x0

    .line 130
    .line 131
    const/4 v15, 0x0

    .line 132
    const/16 v16, 0x0

    .line 133
    .line 134
    const/16 v17, 0x0

    .line 135
    .line 136
    const/16 v18, 0x0

    .line 137
    .line 138
    move-object/from16 v20, v1

    .line 139
    .line 140
    invoke-direct/range {v10 .. v23}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 141
    .line 142
    .line 143
    return-object v10

    .line 144
    :cond_4
    sget-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;->Renew:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 145
    .line 146
    if-ne v0, v1, :cond_5

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_5
    const/4 v8, 0x0

    .line 150
    :goto_2
    invoke-static {v9, v8}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;->importSubKeyBagIfPresent(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Z)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v9}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getFailureType()Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-eqz v0, :cond_6

    .line 158
    .line 159
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 164
    .line 165
    sget-object v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;->STATUS:Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;

    .line 166
    .line 167
    const-string v3, ""

    .line 168
    .line 169
    invoke-direct {v1, v0, v2, v3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;-><init>(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :goto_3
    move-object/from16 v19, v1

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_6
    const/4 v1, 0x0

    .line 176
    goto :goto_3

    .line 177
    :goto_4
    if-nez v19, :cond_7

    .line 178
    .line 179
    return-object v9

    .line 180
    :cond_7
    const/16 v18, 0x0

    .line 181
    .line 182
    const/16 v20, 0x0

    .line 183
    .line 184
    const/16 v21, 0x2ff

    .line 185
    .line 186
    const/16 v22, 0x0

    .line 187
    .line 188
    const/4 v10, 0x0

    .line 189
    const/4 v11, 0x0

    .line 190
    const-wide/16 v12, 0x0

    .line 191
    .line 192
    const/4 v14, 0x0

    .line 193
    const/4 v15, 0x0

    .line 194
    const/16 v16, 0x0

    .line 195
    .line 196
    const/16 v17, 0x0

    .line 197
    .line 198
    invoke-static/range {v9 .. v22}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->copy$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 199
    .line 200
    .line 201
    move-result-object v0
    :try_end_1
    .catch Ltb/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch LR8/b; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 202
    return-object v0

    .line 203
    :catch_2
    move-exception v0

    .line 204
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    new-instance v11, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 208
    .line 209
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-nez v0, :cond_8

    .line 214
    .line 215
    const-string v0, "Unknown error"

    .line 216
    .line 217
    :cond_8
    move-object v4, v0

    .line 218
    const/4 v2, 0x0

    .line 219
    const/4 v3, 0x0

    .line 220
    const/4 v5, 0x2

    .line 221
    const/4 v6, 0x0

    .line 222
    move-object v1, v11

    .line 223
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;-><init>(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 224
    .line 225
    .line 226
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 227
    .line 228
    const/4 v10, 0x0

    .line 229
    const/4 v12, 0x0

    .line 230
    const/4 v2, 0x0

    .line 231
    const-wide/16 v4, 0x0

    .line 232
    .line 233
    const/4 v7, 0x0

    .line 234
    const/4 v8, 0x0

    .line 235
    const/4 v9, 0x0

    .line 236
    const/16 v13, 0x2ff

    .line 237
    .line 238
    const/4 v14, 0x0

    .line 239
    invoke-direct/range {v1 .. v14}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_7

    .line 243
    .line 244
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    new-instance v2, Ljava/lang/StringBuilder;

    .line 252
    .line 253
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    iget-object v3, v0, LR8/b;->b:Ljava/lang/Integer;

    .line 257
    .line 258
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    const-string v3, ", footHillError: "

    .line 262
    .line 263
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    iget-object v0, v0, LR8/b;->a:LR8/a;

    .line 267
    .line 268
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    sget-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;->FAIRPLAY:Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;

    .line 282
    .line 283
    new-instance v12, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 284
    .line 285
    const/4 v2, -0x3

    .line 286
    invoke-direct {v12, v2, v1, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;-><init>(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    new-instance v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 290
    .line 291
    const/4 v11, 0x0

    .line 292
    const/4 v13, 0x0

    .line 293
    const/4 v3, 0x0

    .line 294
    const/4 v4, 0x0

    .line 295
    const-wide/16 v5, 0x0

    .line 296
    .line 297
    const/4 v7, 0x0

    .line 298
    const/4 v8, 0x0

    .line 299
    const/4 v9, 0x0

    .line 300
    const/4 v10, 0x0

    .line 301
    const/16 v14, 0x2ff

    .line 302
    .line 303
    const/4 v15, 0x0

    .line 304
    invoke-direct/range {v2 .. v15}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 305
    .line 306
    .line 307
    move-object v1, v2

    .line 308
    goto :goto_7

    .line 309
    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    iget v1, v0, Ltb/g;->a:I

    .line 313
    .line 314
    if-nez v1, :cond_9

    .line 315
    .line 316
    const/4 v7, -0x1

    .line 317
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    new-instance v3, Ljava/lang/StringBuilder;

    .line 322
    .line 323
    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    const-string v1, ", body: "

    .line 336
    .line 337
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    iget-object v0, v0, Ltb/g;->c:Ljava/lang/String;

    .line 341
    .line 342
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    sget-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;->STATUS:Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;

    .line 350
    .line 351
    new-instance v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 352
    .line 353
    invoke-direct {v2, v7, v1, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;-><init>(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    new-instance v8, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 357
    .line 358
    const/16 v17, 0x0

    .line 359
    .line 360
    const/16 v19, 0x0

    .line 361
    .line 362
    const/4 v9, 0x0

    .line 363
    const/4 v10, 0x0

    .line 364
    const-wide/16 v11, 0x0

    .line 365
    .line 366
    const/4 v13, 0x0

    .line 367
    const/4 v14, 0x0

    .line 368
    const/4 v15, 0x0

    .line 369
    const/16 v16, 0x0

    .line 370
    .line 371
    const/16 v20, 0x2ff

    .line 372
    .line 373
    const/16 v21, 0x0

    .line 374
    .line 375
    move-object/from16 v18, v2

    .line 376
    .line 377
    invoke-direct/range {v8 .. v21}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;-><init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 378
    .line 379
    .line 380
    move-object v1, v8

    .line 381
    :goto_7
    return-object v1
.end method

.method public getSubscriptionStatus(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception p0

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :try_start_1
    sget-wide v4, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor;->SUBSCRIPTION_STATUS_TIMEOUT:J

    .line 55
    .line 56
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$2;

    .line 57
    .line 58
    invoke-direct {p0, v3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$2;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    iput v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/DefaultLeaseRequestExecutor$getSubscriptionStatus$1;->label:I

    .line 62
    .line 63
    invoke-static {v4, v5, p0, v0}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-ne p0, p1, :cond_3

    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/Integer;
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 71
    .line 72
    return-object p0

    .line 73
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    :catch_1
    return-object v3
.end method

.method public stopSubscriptionLease()V
    .locals 1

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object p0, p0, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->h()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    sget-object v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayStopSubscriptionLease(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-static {p0}, LH1/a;->n(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
