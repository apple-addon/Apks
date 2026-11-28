.class final Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->performCredentialsAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask"
    f = "UICredentialsAuthenticationTask.kt"
    l = {
        0xaf
    }
    m = "performCredentialsAuthentication"
.end annotation

.annotation runtime Lkotlin/Metadata;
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

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->label:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$performCredentialsAuthentication$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;->access$performCredentialsAuthentication(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
