.class final Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->signOut(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2"
    f = "AmsApiImpl.kt"
    l = {
        0x74,
        0x7b,
        0x7e
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v0, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->label:I

    .line 6
    .line 7
    const/4 v7, 0x3

    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    if-eq v0, v2, :cond_2

    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    if-ne v0, v7, :cond_0

    .line 17
    .line 18
    iget-object v0, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->L$0:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 21
    .line 22
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    iget-object v0, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->L$1:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 38
    .line 39
    iget-object v1, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->L$0:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 42
    .line 43
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    move-object v8, v0

    .line 47
    move-object/from16 v0, p1

    .line 48
    .line 49
    goto/16 :goto_1

    .line 50
    .line 51
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move-object/from16 v0, p1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAccountManager(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput v2, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->label:I

    .line 67
    .line 68
    invoke-virtual {v0, v5}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-ne v0, v6, :cond_4

    .line 73
    .line 74
    goto/16 :goto_2

    .line 75
    .line 76
    :cond_4
    :goto_0
    move-object v4, v0

    .line 77
    check-cast v4, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 78
    .line 79
    if-nez v4, :cond_5

    .line 80
    .line 81
    new-instance v8, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 82
    .line 83
    sget-object v9, Lcom/apple/mediaservices/amsfacade/Error;->Success:Lcom/apple/mediaservices/amsfacade/Error;

    .line 84
    .line 85
    const/4 v10, 0x0

    .line 86
    const/4 v11, 0x0

    .line 87
    const/4 v12, 0x6

    .line 88
    const/4 v13, 0x0

    .line 89
    invoke-direct/range {v8 .. v13}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 90
    .line 91
    .line 92
    return-object v8

    .line 93
    :cond_5
    new-instance v8, Lkotlin/jvm/internal/F;

    .line 94
    .line 95
    invoke-direct {v8}, Lkotlin/jvm/internal/F;-><init>()V

    .line 96
    .line 97
    .line 98
    new-instance v9, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 99
    .line 100
    sget-object v10, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 101
    .line 102
    const/4 v11, 0x0

    .line 103
    const/4 v12, 0x0

    .line 104
    const/4 v13, 0x6

    .line 105
    const/4 v14, 0x0

    .line 106
    invoke-direct/range {v9 .. v14}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 107
    .line 108
    .line 109
    iput-object v9, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 110
    .line 111
    sget-object v10, Lcom/apple/mediaservices/amskit/bag/BagService;->Companion:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 112
    .line 113
    iget-object v0, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 114
    .line 115
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 116
    .line 117
    .line 118
    move-result-object v11

    .line 119
    iget-object v0, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 120
    .line 121
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    const/4 v15, 0x0

    .line 126
    const/4 v13, 0x0

    .line 127
    const/4 v14, 0x4

    .line 128
    invoke-static/range {v10 .. v15}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iget-object v0, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 133
    .line 134
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    const/4 v3, 0x0

    .line 146
    invoke-virtual {v4, v3, v0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->setIsActive(ZLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 147
    .line 148
    .line 149
    sget-object v0, Lcom/apple/mediaservices/amskit/accounts/SignOutTask;->INSTANCE:Lcom/apple/mediaservices/amskit/accounts/SignOutTask;

    .line 150
    .line 151
    iget-object v3, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 152
    .line 153
    invoke-static {v3}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    iget-object v9, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 158
    .line 159
    invoke-static {v9}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getIdMSBagService(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    iput-object v4, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->L$0:Ljava/lang/Object;

    .line 164
    .line 165
    iput-object v8, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->L$1:Ljava/lang/Object;

    .line 166
    .line 167
    iput v1, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->label:I

    .line 168
    .line 169
    move-object v1, v3

    .line 170
    move-object v3, v9

    .line 171
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/accounts/SignOutTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-ne v0, v6, :cond_6

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    move-object v1, v4

    .line 179
    :goto_1
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 180
    .line 181
    iget-object v2, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 182
    .line 183
    instance-of v3, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 184
    .line 185
    if-eqz v3, :cond_8

    .line 186
    .line 187
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 188
    .line 189
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    check-cast v0, Lkotlin/Unit;

    .line 194
    .line 195
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->reset()V

    .line 196
    .line 197
    .line 198
    invoke-static {v2}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAccountManager(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iput-object v8, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->L$0:Ljava/lang/Object;

    .line 203
    .line 204
    const/4 v2, 0x0

    .line 205
    iput-object v2, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->L$1:Ljava/lang/Object;

    .line 206
    .line 207
    iput v7, v5, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$signOut$2;->label:I

    .line 208
    .line 209
    invoke-virtual {v0, v1, v5}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->removeAccount$app_fuseRelease(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-ne v0, v6, :cond_7

    .line 214
    .line 215
    :goto_2
    return-object v6

    .line 216
    :cond_7
    move-object v0, v8

    .line 217
    :goto_3
    new-instance v1, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 218
    .line 219
    sget-object v2, Lcom/apple/mediaservices/amsfacade/Error;->Success:Lcom/apple/mediaservices/amsfacade/Error;

    .line 220
    .line 221
    const/4 v3, 0x0

    .line 222
    const/4 v4, 0x0

    .line 223
    const/4 v5, 0x6

    .line 224
    const/4 v6, 0x0

    .line 225
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 226
    .line 227
    .line 228
    iput-object v1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 229
    .line 230
    move-object v8, v0

    .line 231
    goto :goto_4

    .line 232
    :cond_8
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 233
    .line 234
    if-eqz v1, :cond_9

    .line 235
    .line 236
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 237
    .line 238
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    const-string v1, "AmsApiImpl"

    .line 243
    .line 244
    const-string v2, "ams signOut: failure"

    .line 245
    .line 246
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    invoke-static {v0}, LNj/K;->c(I)V

    .line 251
    .line 252
    .line 253
    :goto_4
    iget-object v0, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 254
    .line 255
    return-object v0

    .line 256
    :cond_9
    new-instance v0, Lai/n;

    .line 257
    .line 258
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 259
    .line 260
    .line 261
    throw v0
.end method
