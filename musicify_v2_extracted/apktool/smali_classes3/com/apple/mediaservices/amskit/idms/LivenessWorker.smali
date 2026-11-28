.class public abstract Lcom/apple/mediaservices/amskit/idms/LivenessWorker;
.super Landroidx/work/CoroutineWorker;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/idms/LivenessWorker$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008&\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00000\u0008H&\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;",
        "Landroidx/work/CoroutineWorker;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "params",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "Ljava/lang/Class;",
        "getSelf",
        "()Ljava/lang/Class;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "getAMSKit",
        "()Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "getIdMSBagService",
        "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "getBagService",
        "()Lcom/apple/mediaservices/amskit/bag/BagService;",
        "Landroidx/work/c$a;",
        "doWork",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/idms/LivenessWorker$Companion;

.field private static final TAG:Ljava/lang/String; = "LivenessWorker"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;->Companion:Lcom/apple/mediaservices/amskit/idms/LivenessWorker$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "params"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static doWork$suspendImpl(Lcom/apple/mediaservices/amskit/idms/LivenessWorker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/c$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;-><init>(Lcom/apple/mediaservices/amskit/idms/LivenessWorker;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p1, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->label:I

    .line 32
    .line 33
    const/4 v7, 0x3

    .line 34
    const/4 v2, 0x1

    .line 35
    const/4 v3, 0x2

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    if-eq v1, v2, :cond_3

    .line 39
    .line 40
    if-eq v1, v3, :cond_2

    .line 41
    .line 42
    if-ne v1, v7, :cond_1

    .line 43
    .line 44
    iget-object p0, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    iget-object p0, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$1:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSKit;

    .line 64
    .line 65
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v1, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;

    .line 68
    .line 69
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 70
    .line 71
    .line 72
    goto/16 :goto_3

    .line 73
    .line 74
    :cond_3
    iget-object p0, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$1:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSKit;

    .line 77
    .line 78
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$0:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v1, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;

    .line 81
    .line 82
    :try_start_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 83
    .line 84
    .line 85
    move-object v2, p0

    .line 86
    move-object p0, v1

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :try_start_3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;->getAMSKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    new-instance v1, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;

    .line 96
    .line 97
    invoke-direct {v1, p1}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-interface {v4}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getAccountClientIdentifier()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    const-string v5, "getAccountClientIdentifier(...)"

    .line 109
    .line 110
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iput-object p0, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$0:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object p1, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$1:Ljava/lang/Object;

    .line 116
    .line 117
    iput v2, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->label:I

    .line 118
    .line 119
    invoke-virtual {v1, v4, v6}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getActiveMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-ne v1, v0, :cond_5

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_5
    move-object v2, p1

    .line 127
    move-object p1, v1

    .line 128
    :goto_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 129
    .line 130
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    move-object v5, p1

    .line 135
    check-cast v5, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 136
    .line 137
    if-nez v5, :cond_6

    .line 138
    .line 139
    new-instance p0, Landroidx/work/c$a$a;

    .line 140
    .line 141
    invoke-direct {p0}, Landroidx/work/c$a$a;-><init>()V

    .line 142
    .line 143
    .line 144
    return-object p0

    .line 145
    :cond_6
    const-string p1, "com.apple.gs.idms.hb"

    .line 146
    .line 147
    invoke-virtual {v5, p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getProperty(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    new-instance v1, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 152
    .line 153
    invoke-direct {v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_8

    .line 161
    .line 162
    sget-object v1, Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;->INSTANCE:Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;

    .line 163
    .line 164
    move p1, v3

    .line 165
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;->getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    iput-object p0, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$0:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v2, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$1:Ljava/lang/Object;

    .line 176
    .line 177
    iput p1, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->label:I

    .line 178
    .line 179
    invoke-virtual/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/authentication/bootstrap/BootstrapAuthenticateTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-ne p1, v0, :cond_7

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_7
    move-object v1, p0

    .line 187
    move-object p0, v2

    .line 188
    :goto_3
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 189
    .line 190
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;

    .line 195
    .line 196
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    move-object v2, p0

    .line 201
    move-object p0, v1

    .line 202
    :cond_8
    sget-object p1, Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;->INSTANCE:Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;

    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    iput-object p0, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$0:Ljava/lang/Object;

    .line 209
    .line 210
    const/4 v3, 0x0

    .line 211
    iput-object v3, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->L$1:Ljava/lang/Object;

    .line 212
    .line 213
    iput v7, v6, Lcom/apple/mediaservices/amskit/idms/LivenessWorker$doWork$1;->label:I

    .line 214
    .line 215
    invoke-virtual {p1, v2, v1, v5, v6}, Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    if-ne p1, v0, :cond_9

    .line 220
    .line 221
    :goto_4
    return-object v0

    .line 222
    :cond_9
    :goto_5
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 223
    .line 224
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 229
    .line 230
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;->getSelf()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {p0}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    const-string v1, "getApplicationContext(...)"

    .line 239
    .line 240
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-static {v0, p0, p1}, Lcom/apple/mediaservices/amskit/idms/LivenessWorkerKt;->scheduleNextLiveness(Ljava/lang/Class;Landroid/content/Context;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V

    .line 244
    .line 245
    .line 246
    new-instance p0, Landroidx/work/c$a$c;

    .line 247
    .line 248
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 249
    .line 250
    .line 251
    return-object p0

    .line 252
    :catch_0
    new-instance p0, Landroidx/work/c$a$b;

    .line 253
    .line 254
    invoke-direct {p0}, Landroidx/work/c$a$b;-><init>()V

    .line 255
    .line 256
    .line 257
    return-object p0

    .line 258
    :catch_1
    move-exception v0

    .line 259
    move-object p0, v0

    .line 260
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSException;->errorChain:Ljava/lang/String;

    .line 261
    .line 262
    const/4 p1, 0x0

    .line 263
    const-string v0, "301_401"

    .line 264
    .line 265
    invoke-static {p0, v0, p1}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 266
    .line 267
    .line 268
    move-result p0

    .line 269
    if-eqz p0, :cond_a

    .line 270
    .line 271
    new-instance p0, Landroidx/work/c$a$a;

    .line 272
    .line 273
    invoke-direct {p0}, Landroidx/work/c$a$a;-><init>()V

    .line 274
    .line 275
    .line 276
    return-object p0

    .line 277
    :cond_a
    new-instance p0, Landroidx/work/c$a$b;

    .line 278
    .line 279
    invoke-direct {p0}, Landroidx/work/c$a$b;-><init>()V

    .line 280
    .line 281
    .line 282
    return-object p0
.end method


# virtual methods
.method public doWork(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/c$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/idms/LivenessWorker;->doWork$suspendImpl(Lcom/apple/mediaservices/amskit/idms/LivenessWorker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public abstract getAMSKit()Lcom/apple/mediaservices/amskit/AMSKit;
.end method

.method public abstract getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;
.end method

.method public abstract getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;
.end method

.method public abstract getSelf()Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;",
            ">;"
        }
    .end annotation
.end method
