.class public final Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "com/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1",
        "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;",
        "handleOpenUrl",
        "",
        "url",
        "Ljava/net/URL;",
        "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "presentPrivacySplash",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;",
        "privacyIdentifier",
        "",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "app_fuseRelease"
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
.field final synthetic $bagService:Lcom/apple/mediaservices/amskit/bag/BagService;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bag/BagService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;->$bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleAuthentication(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler$DefaultImpls;->handleAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public handleOpenUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;-><init>(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->label:I

    .line 32
    .line 33
    const/4 v8, 0x2

    .line 34
    const/4 v9, 0x1

    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    if-eq v1, v9, :cond_2

    .line 38
    .line 39
    if-ne v1, v8, :cond_1

    .line 40
    .line 41
    iget-object p0, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$1:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    iget-object p0, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$0:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Ljava/net/URL;

    .line 48
    .line 49
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object p0, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$2:Ljava/lang/Object;

    .line 63
    .line 64
    move-object p1, p0

    .line 65
    check-cast p1, Ljava/net/URL;

    .line 66
    .line 67
    iget-object p0, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$1:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;

    .line 70
    .line 71
    iget-object v1, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$0:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Ljava/net/URL;

    .line 74
    .line 75
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    sget-object p2, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->INSTANCE:Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;

    .line 86
    .line 87
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;->$bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 88
    .line 89
    iput-object p1, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$0:Ljava/lang/Object;

    .line 90
    .line 91
    iput-object p2, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$1:Ljava/lang/Object;

    .line 92
    .line 93
    iput-object p1, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$2:Ljava/lang/Object;

    .line 94
    .line 95
    iput v9, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->label:I

    .line 96
    .line 97
    const/4 v6, 0x7

    .line 98
    const/4 v7, 0x0

    .line 99
    const/4 v2, 0x0

    .line 100
    const/4 v3, 0x0

    .line 101
    const/4 v4, 0x0

    .line 102
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-ne p0, v0, :cond_4

    .line 107
    .line 108
    goto/16 :goto_3

    .line 109
    .line 110
    :cond_4
    move-object v1, p2

    .line 111
    move-object p2, p0

    .line 112
    move-object p0, v1

    .line 113
    move-object v1, p1

    .line 114
    :goto_2
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 115
    .line 116
    invoke-interface {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 121
    .line 122
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher;->match(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 131
    .line 132
    sget-object p1, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 133
    .line 134
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    aget p0, p1, p0

    .line 139
    .line 140
    if-eq p0, v9, :cond_9

    .line 141
    .line 142
    if-eq p0, v8, :cond_9

    .line 143
    .line 144
    const/4 p1, 0x3

    .line 145
    if-ne p0, p1, :cond_8

    .line 146
    .line 147
    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    const-string p1, "toString(...)"

    .line 152
    .line 153
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    const-string p2, "action"

    .line 168
    .line 169
    invoke-virtual {p0, p2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    const-string v2, "account"

    .line 174
    .line 175
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    if-eqz p2, :cond_5

    .line 180
    .line 181
    const-string p1, "url"

    .line 182
    .line 183
    invoke-virtual {p0, p1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    :cond_5
    if-nez p1, :cond_6

    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 193
    .line 194
    return-object p0

    .line 195
    :cond_6
    iput-object v1, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$0:Ljava/lang/Object;

    .line 196
    .line 197
    iput-object p1, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$1:Ljava/lang/Object;

    .line 198
    .line 199
    const/4 p0, 0x0

    .line 200
    iput-object p0, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->L$2:Ljava/lang/Object;

    .line 201
    .line 202
    iput v8, v5, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1;->label:I

    .line 203
    .line 204
    new-instance p0, LNj/l;

    .line 205
    .line 206
    invoke-static {v5}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-direct {p0, v9, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0}, LNj/l;->s()V

    .line 214
    .line 215
    .line 216
    sget-object p2, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$1;->INSTANCE:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$1;

    .line 217
    .line 218
    invoke-virtual {p0, p2}, LNj/l;->u(Loi/l;)V

    .line 219
    .line 220
    .line 221
    sget-object p2, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 222
    .line 223
    new-instance p2, Lcom/apple/android/music/utils/S;

    .line 224
    .line 225
    new-instance v2, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;

    .line 226
    .line 227
    invoke-direct {v2, v1, p0}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2;-><init>(Ljava/net/URL;LNj/j;)V

    .line 228
    .line 229
    .line 230
    invoke-direct {p2, p1, v2}, Lcom/apple/android/music/utils/S;-><init>(Ljava/lang/String;Loi/l;)V

    .line 231
    .line 232
    .line 233
    invoke-static {p2}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0}, LNj/l;->r()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    if-ne p0, v0, :cond_7

    .line 241
    .line 242
    :goto_3
    return-object v0

    .line 243
    :cond_7
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 244
    .line 245
    return-object p0

    .line 246
    :cond_8
    new-instance p0, Lai/n;

    .line 247
    .line 248
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 249
    .line 250
    .line 251
    throw p0

    .line 252
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 253
    .line 254
    return-object p0
.end method

.method public presentPrivacySplash(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string p0, "com.apple.onboarding.appleid"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 12
    .line 13
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->notSupported:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 14
    .line 15
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 16
    .line 17
    const-string p2, "Privacy splash not yet supported for identifier = "

    .line 18
    .line 19
    invoke-static {p2, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/16 v7, 0x38

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_0
    new-instance p0, LNj/l;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const/4 v0, 0x1

    .line 44
    invoke-direct {p0, v0, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LNj/l;->s()V

    .line 48
    .line 49
    .line 50
    sget-object p2, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;->INSTANCE:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1;

    .line 51
    .line 52
    invoke-virtual {p0, p2}, LNj/l;->u(Loi/l;)V

    .line 53
    .line 54
    .line 55
    sget-object p2, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 56
    .line 57
    new-instance p2, Lcom/apple/android/music/utils/U;

    .line 58
    .line 59
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$2;

    .line 60
    .line 61
    invoke-direct {v0, p1, p0}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$2;-><init>(Ljava/lang/String;LNj/j;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p2, v0}, Lcom/apple/android/music/utils/U;-><init>(Loi/l;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p2}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, LNj/l;->r()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 75
    .line 76
    return-object p0
.end method
