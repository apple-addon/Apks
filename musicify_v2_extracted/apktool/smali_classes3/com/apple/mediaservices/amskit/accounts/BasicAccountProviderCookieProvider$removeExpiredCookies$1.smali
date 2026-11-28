.class final Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->removeExpiredCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.accounts.BasicAccountProviderCookieProvider"
    f = "BasicAccountProvider.kt"
    l = {
        0x172,
        0x175
    }
    m = "removeExpiredCookies"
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
.field J$0:J

.field L$0:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->this$0:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;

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
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->this$0:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;

    .line 11
    .line 12
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->access$removeExpiredCookies(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
