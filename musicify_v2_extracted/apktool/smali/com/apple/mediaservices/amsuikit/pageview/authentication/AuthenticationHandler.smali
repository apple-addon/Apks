.class public final Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001e\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u000c2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;",
        "Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;",
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
        "options",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "",
        "onNeedPageView",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;)V",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
        "request",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "handleDialog",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Ljava/net/URL;",
        "url",
        "handleOpenUrl",
        "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
        "Loi/l;",
        "AMSUIKit_release"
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
.field public static final $stable:I = 0x8


# instance fields
.field private final onNeedPageView:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "options"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onNeedPageView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->onNeedPageView:Loi/l;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getOnNeedPageView$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Loi/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->onNeedPageView:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public handleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->label:I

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
    iput v3, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->label:I

    .line 22
    .line 23
    move-object/from16 v3, p0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;

    .line 27
    .line 28
    move-object/from16 v3, p0

    .line 29
    .line 30
    invoke-direct {v2, v3, v1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v1, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 36
    .line 37
    iget v5, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->label:I

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-ne v5, v6, :cond_1

    .line 43
    .line 44
    iget-object v0, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->L$2:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;

    .line 47
    .line 48
    iget-object v0, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->L$1:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v3, v0

    .line 51
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 52
    .line 53
    iget-object v0, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->L$0:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 56
    .line 57
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :catchall_0
    move-exception v0

    .line 63
    move-object v7, v0

    .line 64
    move-object v1, v3

    .line 65
    goto/16 :goto_2

    .line 66
    .line 67
    :catch_0
    move-exception v0

    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 73
    .line 74
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 85
    .line 86
    :try_start_1
    iput-object v0, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->L$0:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object v1, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->L$1:Ljava/lang/Object;

    .line 89
    .line 90
    iput-object v2, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->L$2:Ljava/lang/Object;

    .line 91
    .line 92
    iput v6, v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$1;->label:I

    .line 93
    .line 94
    new-instance v5, LNj/l;

    .line 95
    .line 96
    invoke-static {v2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-direct {v5, v6, v2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5}, LNj/l;->s()V

    .line 104
    .line 105
    .line 106
    new-instance v8, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;

    .line 107
    .line 108
    invoke-direct {v8, v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;-><init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getScope()LNj/G;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAmsKit()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getBag()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 140
    .line 141
    .line 142
    move-result-object v12

    .line 143
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getIdMSBagService()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 148
    .line 149
    .line 150
    move-result-object v13

    .line 151
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 156
    .line 157
    .line 158
    move-result-object v14

    .line 159
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getPlatform()Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 164
    .line 165
    .line 166
    move-result-object v16

    .line 167
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOptions$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getPageViewStateHandler()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;

    .line 172
    .line 173
    .line 174
    move-result-object v19

    .line 175
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;

    .line 176
    .line 177
    const/4 v2, 0x3

    .line 178
    const/4 v6, 0x0

    .line 179
    invoke-direct {v0, v6, v6, v2, v6}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 180
    .line 181
    .line 182
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 183
    .line 184
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;

    .line 185
    .line 186
    invoke-direct {v2, v5}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleDialog$2$dialogResult$1$pageViewState$1;-><init>(LNj/j;)V

    .line 187
    .line 188
    .line 189
    const v25, 0x13080

    .line 190
    .line 191
    .line 192
    const/16 v26, 0x0

    .line 193
    .line 194
    const/4 v15, 0x0

    .line 195
    const/16 v18, 0x0

    .line 196
    .line 197
    const/16 v20, 0x0

    .line 198
    .line 199
    const/16 v21, 0x0

    .line 200
    .line 201
    const/16 v22, 0x1

    .line 202
    .line 203
    const/16 v24, 0x0

    .line 204
    .line 205
    move-object/from16 v23, v0

    .line 206
    .line 207
    move-object/from16 v17, v2

    .line 208
    .line 209
    invoke-direct/range {v7 .. v26}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;ILkotlin/jvm/internal/g;)V

    .line 210
    .line 211
    .line 212
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->access$getOnNeedPageView$p(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;)Loi/l;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-interface {v0, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v5}, LNj/l;->r()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v0
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 223
    if-ne v0, v4, :cond_3

    .line 224
    .line 225
    return-object v4

    .line 226
    :cond_3
    move-object v3, v1

    .line 227
    move-object v1, v0

    .line 228
    :goto_1
    :try_start_2
    check-cast v1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;

    .line 229
    .line 230
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 231
    .line 232
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 233
    .line 234
    .line 235
    move-result-object v0
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 236
    return-object v0

    .line 237
    :catchall_1
    move-exception v0

    .line 238
    move-object v7, v0

    .line 239
    goto :goto_2

    .line 240
    :catch_1
    move-exception v0

    .line 241
    move-object v3, v1

    .line 242
    goto :goto_3

    .line 243
    :goto_2
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 244
    .line 245
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 246
    .line 247
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 248
    .line 249
    const/16 v9, 0x28

    .line 250
    .line 251
    const/4 v10, 0x0

    .line 252
    const-string v5, "unknown jni error"

    .line 253
    .line 254
    const/4 v6, 0x0

    .line 255
    const/4 v8, 0x0

    .line 256
    invoke-direct/range {v2 .. v10}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    goto :goto_4

    .line 264
    :goto_3
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    :goto_4
    return-object v0
.end method

.method public handleOpenUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler;->options:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;->getPageViewStateHandler()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    iput v3, v0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/AuthenticationHandler$handleOpenUrl$1;->label:I

    .line 61
    .line 62
    invoke-interface {p0, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;->handleOpenUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-ne p0, v1, :cond_3

    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_3
    :goto_1
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 70
    .line 71
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method
