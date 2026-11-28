.class final Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->performUIAuth(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$WhenMappings;
    }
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
    c = "com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2"
    f = "UIAuthCoordinator.kt"
    l = {
        0x48,
        0xc1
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
.field final synthetic $authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

.field final synthetic $context:Landroid/content/Context;

.field final synthetic $onPageViewState:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $scope:LNj/G;

.field final synthetic $signInBundle:Landroid/os/Bundle;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;Landroid/content/Context;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;LNj/G;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;",
            "Landroid/content/Context;",
            "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
            "Landroid/os/Bundle;",
            "LNj/G;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$signInBundle:Landroid/os/Bundle;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$scope:LNj/G;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$onPageViewState:Loi/l;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic c(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->invokeSuspend$lambda$0(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$0(Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$context:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$signInBundle:Landroid/os/Bundle;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$scope:LNj/G;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$onPageViewState:Loi/l;

    .line 14
    .line 15
    move-object v7, p1

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;-><init>(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;Landroid/content/Context;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;LNj/G;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->label:I

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v2, :cond_2

    .line 10
    .line 11
    if-eq v2, v4, :cond_1

    .line 12
    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 18
    .line 19
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    move-object v2, v0

    .line 23
    move-object/from16 v0, p1

    .line 24
    .line 25
    goto/16 :goto_5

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
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move-object/from16 v2, p1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 45
    .line 46
    invoke-static {v2}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->access$getAccountManager$p(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iput v4, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->label:I

    .line 51
    .line 52
    invoke-virtual {v2, v0}, Lcom/apple/mediaservices/amsfacade/internal/AccountManager;->getActiveAccount$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-ne v2, v1, :cond_3

    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_3
    :goto_0
    move-object v11, v2

    .line 61
    check-cast v11, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 62
    .line 63
    iget-object v2, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$context:Landroid/content/Context;

    .line 64
    .line 65
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iget-object v5, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$context:Landroid/content/Context;

    .line 70
    .line 71
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const-string v6, "isTablet"

    .line 76
    .line 77
    const-string v7, "bool"

    .line 78
    .line 79
    invoke-virtual {v2, v6, v7, v5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_4

    .line 84
    .line 85
    iget-object v5, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$context:Landroid/content/Context;

    .line 86
    .line 87
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {v5, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_4

    .line 96
    .line 97
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/Platform;->Tablet:Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 98
    .line 99
    :goto_1
    move-object v12, v2

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/Platform;->Phone:Lcom/apple/mediaservices/amsuikit/pageview/Platform;

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :goto_2
    iget-object v2, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 105
    .line 106
    invoke-static {v2}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->access$getGetEnvironment$p(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Loi/a;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    check-cast v2, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 115
    .line 116
    sget-object v5, Lcom/apple/mediaservices/amskit/bag/BagService;->Companion:Lcom/apple/mediaservices/amskit/bag/BagService$Companion;

    .line 117
    .line 118
    iget-object v6, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 119
    .line 120
    invoke-static {v6}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v8, 0x0

    .line 126
    const/4 v9, 0x6

    .line 127
    const/4 v10, 0x0

    .line 128
    invoke-static/range {v5 .. v10}, Lcom/apple/mediaservices/amskit/bag/BagService$Companion;->invoke$default(Lcom/apple/mediaservices/amskit/bag/BagService$Companion;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/bag/BagService$AccountSource;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    iget-object v5, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$authType:Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;

    .line 133
    .line 134
    sget-object v6, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 135
    .line 136
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    aget v5, v6, v5

    .line 141
    .line 142
    if-eq v5, v4, :cond_7

    .line 143
    .line 144
    if-eq v5, v3, :cond_6

    .line 145
    .line 146
    const/4 v4, 0x3

    .line 147
    if-ne v5, v4, :cond_5

    .line 148
    .line 149
    sget-object v4, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Interactive:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_5
    new-instance v0, Lai/n;

    .line 153
    .line 154
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 155
    .line 156
    .line 157
    throw v0

    .line 158
    :cond_6
    sget-object v4, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->SilentPreferred:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_7
    sget-object v4, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Silent:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 162
    .line 163
    :goto_3
    iget-object v5, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 164
    .line 165
    iget-object v6, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$signInBundle:Landroid/os/Bundle;

    .line 166
    .line 167
    invoke-static {v5, v6}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->access$authContextFrom(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 168
    .line 169
    .line 170
    move-result-object v18

    .line 171
    iget-object v5, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 172
    .line 173
    invoke-static {v5}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->access$getAmsKit$p(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 174
    .line 175
    .line 176
    move-result-object v8

    .line 177
    iget-object v5, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->this$0:Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 178
    .line 179
    invoke-static {v5}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->access$getIdMSBagService(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    new-instance v13, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;

    .line 184
    .line 185
    invoke-direct {v13, v9}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1;-><init>(Lcom/apple/mediaservices/amskit/bag/BagService;)V

    .line 186
    .line 187
    .line 188
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;

    .line 189
    .line 190
    iget-object v6, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$context:Landroid/content/Context;

    .line 191
    .line 192
    iget-object v7, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$scope:LNj/G;

    .line 193
    .line 194
    const/16 v19, 0x0

    .line 195
    .line 196
    const/16 v20, 0x0

    .line 197
    .line 198
    const/4 v14, 0x0

    .line 199
    const/4 v15, 0x0

    .line 200
    const/16 v16, 0x0

    .line 201
    .line 202
    const/16 v17, 0x0

    .line 203
    .line 204
    const/16 v21, 0x6f00

    .line 205
    .line 206
    const/16 v22, 0x0

    .line 207
    .line 208
    invoke-direct/range {v5 .. v22}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;-><init>(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;LFj/i;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/authentication/AuthContext;ZLjava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 209
    .line 210
    .line 211
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 221
    .line 222
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 223
    .line 224
    .line 225
    new-instance v6, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 226
    .line 227
    sget-object v7, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 228
    .line 229
    const/4 v8, 0x0

    .line 230
    const/4 v9, 0x0

    .line 231
    const/4 v10, 0x6

    .line 232
    const/4 v11, 0x0

    .line 233
    invoke-direct/range {v6 .. v11}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 234
    .line 235
    .line 236
    iput-object v6, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 237
    .line 238
    sget-object v6, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;

    .line 239
    .line 240
    iget-object v7, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->$onPageViewState:Loi/l;

    .line 241
    .line 242
    new-instance v8, Lcom/apple/mediaservices/amsfacade/internal/a;

    .line 243
    .line 244
    invoke-direct {v8, v7}, Lcom/apple/mediaservices/amsfacade/internal/a;-><init>(Loi/l;)V

    .line 245
    .line 246
    .line 247
    iput-object v2, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->L$0:Ljava/lang/Object;

    .line 248
    .line 249
    iput v3, v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2;->label:I

    .line 250
    .line 251
    invoke-virtual {v6, v5, v4, v8, v0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->perform(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    if-ne v0, v1, :cond_8

    .line 256
    .line 257
    :goto_4
    return-object v1

    .line 258
    :cond_8
    :goto_5
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 259
    .line 260
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 261
    .line 262
    if-eqz v1, :cond_9

    .line 263
    .line 264
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 265
    .line 266
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 271
    .line 272
    new-instance v3, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 273
    .line 274
    sget-object v4, Lcom/apple/mediaservices/amsfacade/Error;->Success:Lcom/apple/mediaservices/amsfacade/Error;

    .line 275
    .line 276
    const/4 v5, 0x0

    .line 277
    const/4 v6, 0x0

    .line 278
    const/4 v7, 0x6

    .line 279
    const/4 v8, 0x0

    .line 280
    invoke-direct/range {v3 .. v8}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 281
    .line 282
    .line 283
    iput-object v3, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_9
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 287
    .line 288
    if-eqz v1, :cond_a

    .line 289
    .line 290
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 291
    .line 292
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->mapAmsException(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    iput-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 301
    .line 302
    :goto_6
    iget-object v0, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 303
    .line 304
    return-object v0

    .line 305
    :cond_a
    new-instance v0, Lai/n;

    .line 306
    .line 307
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 308
    .line 309
    .line 310
    throw v0
.end method
