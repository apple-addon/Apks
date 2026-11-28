.class public final Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;,
        Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B!\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tB\u0019\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0008\u0010\u000bJ\u001e\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;",
        "",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "provider",
        "Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bindings/BagService;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;Lcom/apple/mediaservices/amskit/bindings/BagService;)V",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;)V",
        "load",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;",
        "options",
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;",
        "(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "OptionsBuilder",
        "Options",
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


# instance fields
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final bag:Lcom/apple/mediaservices/amskit/bindings/BagService;

.field private final provider:Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;)V
    .locals 2

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bag"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object v0

    .line 6
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CachedTokenProvider;->make(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;

    move-result-object v0

    .line 8
    const-string v1, "make(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    move-result-object p2

    .line 10
    invoke-direct {p0, p1, v0, p2}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;Lcom/apple/mediaservices/amskit/bindings/BagService;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;Lcom/apple/mediaservices/amskit/bindings/BagService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->provider:Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;

    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->bag:Lcom/apple/mediaservices/amskit/bindings/BagService;

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;Lcom/apple/mediaservices/amskit/bindings/MediaToken;)Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->load$lambda$0(Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;Lcom/apple/mediaservices/amskit/bindings/MediaToken;)Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic load$default(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;->Companion:Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;->invoke()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->load(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final load$lambda$0(Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;Lcom/apple/mediaservices/amskit/bindings/MediaToken;)Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, p1, p0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;-><init>(Lcom/apple/mediaservices/amskit/bindings/MediaToken;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public final load(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;-><init>(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v6, :cond_3

    .line 38
    .line 39
    if-eq v2, v5, :cond_2

    .line 40
    .line 41
    if-ne v2, v4, :cond_1

    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->L$0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 46
    .line 47
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;

    .line 67
    .line 68
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance p2, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 78
    .line 79
    invoke-direct {p2, v2}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 83
    .line 84
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-interface {v2}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getIdentifier()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    const-string v7, "getIdentifier(...)"

    .line 93
    .line 94
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->L$0:Ljava/lang/Object;

    .line 98
    .line 99
    iput v6, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->label:I

    .line 100
    .line 101
    invoke-virtual {p2, v2, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getLocalMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    if-ne p2, v1, :cond_5

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_5
    :goto_1
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 109
    .line 110
    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    check-cast p2, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 115
    .line 116
    if-nez p2, :cond_6

    .line 117
    .line 118
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 119
    .line 120
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 121
    .line 122
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->noAccount:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 123
    .line 124
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 125
    .line 126
    const/4 v5, 0x0

    .line 127
    const/4 v6, 0x0

    .line 128
    const-string v3, "no account found"

    .line 129
    .line 130
    const/4 v4, 0x0

    .line 131
    const/16 v7, 0x38

    .line 132
    .line 133
    const/4 v8, 0x0

    .line 134
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0

    .line 142
    :cond_6
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->provider:Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;

    .line 143
    .line 144
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {v2, p2, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;->load(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenTask;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->provider:Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;

    .line 157
    .line 158
    iput-object v3, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->L$0:Ljava/lang/Object;

    .line 159
    .line 160
    iput v5, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->label:I

    .line 161
    .line 162
    invoke-virtual {p1, p2, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    if-ne p2, v1, :cond_7

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_7
    :goto_2
    move-object p1, p2

    .line 170
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 171
    .line 172
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;->bag:Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 173
    .line 174
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->make(Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->L$0:Ljava/lang/Object;

    .line 179
    .line 180
    iput v4, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$load$1;->label:I

    .line 181
    .line 182
    invoke-virtual {p0, v3, v0}, Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    if-ne p2, v1, :cond_8

    .line 187
    .line 188
    :goto_3
    return-object v1

    .line 189
    :cond_8
    move-object p0, p1

    .line 190
    :goto_4
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;

    .line 191
    .line 192
    new-instance p1, LSb/j0;

    .line 193
    .line 194
    const/4 v0, 0x6

    .line 195
    invoke-direct {p1, p2, v0}, LSb/j0;-><init>(Ljava/lang/Object;I)V

    .line 196
    .line 197
    .line 198
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0
.end method
