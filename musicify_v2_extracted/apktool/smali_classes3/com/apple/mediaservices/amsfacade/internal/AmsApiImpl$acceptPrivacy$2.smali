.class final Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->acceptPrivacy(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2"
    f = "AmsApiImpl.kt"
    l = {
        0x8e,
        0x97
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
            "Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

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
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAccountManager(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput v3, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->label:I

    .line 40
    .line 41
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    :goto_0
    move-object v6, p1

    .line 49
    check-cast v6, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 50
    .line 51
    if-nez v6, :cond_4

    .line 52
    .line 53
    new-instance v7, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 54
    .line 55
    sget-object v8, Lcom/apple/mediaservices/amsfacade/Error;->AuthFailed:Lcom/apple/mediaservices/amsfacade/Error;

    .line 56
    .line 57
    const-string v9, "No active account"

    .line 58
    .line 59
    const/4 v10, 0x0

    .line 60
    const/4 v11, 0x4

    .line 61
    const/4 v12, 0x0

    .line 62
    invoke-direct/range {v7 .. v12}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 63
    .line 64
    .line 65
    return-object v7

    .line 66
    :cond_4
    sget-object v8, Lcom/apple/mediaservices/amskit/bag/BagService;->Companion:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 67
    .line 68
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 69
    .line 70
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    iget-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getBundleInfo$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    const/4 v13, 0x0

    .line 81
    const/4 v11, 0x0

    .line 82
    const/4 v12, 0x4

    .line 83
    invoke-static/range {v8 .. v13}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    sget-object v1, Lcom/apple/applemediaservices/onboardingkit/OnBoardingKit;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/OnBoardingKit;

    .line 88
    .line 89
    sget-object v3, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->Companion:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle$Companion;

    .line 90
    .line 91
    invoke-virtual {v3}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle$Companion;->getMusic()Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 96
    .line 97
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v1, v3, v4}, Lcom/apple/applemediaservices/onboardingkit/OnBoardingKit;->getPrivacyContentVersion(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Landroid/content/Context;)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    sget-object v3, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;->INSTANCE:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;

    .line 106
    .line 107
    iget-object v4, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 108
    .line 109
    invoke-static {v4}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    sget-object v5, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;->INSTANCE:Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier;

    .line 114
    .line 115
    new-instance v7, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;

    .line 116
    .line 117
    invoke-direct {v7, p1}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions$Sync;-><init>(Lcom/apple/mediaservices/amskit/bag/BagService;)V

    .line 118
    .line 119
    .line 120
    new-instance v8, Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;

    .line 121
    .line 122
    int-to-long v9, v1

    .line 123
    new-instance p1, Lai/z;

    .line 124
    .line 125
    invoke-direct {p1, v9, v10}, Lai/z;-><init>(J)V

    .line 126
    .line 127
    .line 128
    new-instance v1, Lkotlin/Pair;

    .line 129
    .line 130
    invoke-direct {v1, v5, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-static {v1}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-direct {v8, p1}, Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;-><init>(Ljava/util/Map;)V

    .line 138
    .line 139
    .line 140
    iput v2, p0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl$acceptPrivacy$2;->label:I

    .line 141
    .line 142
    move-object v9, p0

    .line 143
    invoke-virtual/range {v3 .. v9}, Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask;->accept(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$SyncOptions;Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    if-ne p1, v0, :cond_5

    .line 148
    .line 149
    :goto_1
    return-object v0

    .line 150
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 151
    .line 152
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 153
    .line 154
    if-eqz p0, :cond_6

    .line 155
    .line 156
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 157
    .line 158
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    check-cast p0, Lkotlin/Unit;

    .line 163
    .line 164
    new-instance v0, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 165
    .line 166
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->Success:Lcom/apple/mediaservices/amsfacade/Error;

    .line 167
    .line 168
    const/4 v2, 0x0

    .line 169
    const/4 v3, 0x0

    .line 170
    const/4 v4, 0x6

    .line 171
    const/4 v5, 0x0

    .line 172
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 173
    .line 174
    .line 175
    return-object v0

    .line 176
    :cond_6
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 177
    .line 178
    if-eqz p0, :cond_7

    .line 179
    .line 180
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->mapAmsException(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    return-object p0

    .line 191
    :cond_7
    new-instance p0, Lai/n;

    .line 192
    .line 193
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 194
    .line 195
    .line 196
    throw p0
.end method
