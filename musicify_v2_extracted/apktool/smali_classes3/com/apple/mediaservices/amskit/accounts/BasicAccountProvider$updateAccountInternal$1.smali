.class final Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->updateAccountInternal(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.accounts.BasicAccountProvider"
    f = "BasicAccountProvider.kt"
    l = {
        0x1ae,
        0xe8,
        0xfb,
        0x124,
        0x132,
        0x133
    }
    m = "updateAccountInternal"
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
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->this$0:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->label:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$updateAccountInternal$1;->this$0:Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;->access$updateAccountInternal(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
