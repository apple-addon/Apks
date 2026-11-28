.class final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls6/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->acknowledgePendingPurchases-V6noIYI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lcom/android/billingclient/api/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/j<",
            "-",
            "Lcom/android/billingclient/api/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1;->$continuation:LNj/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V
    .locals 1

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1;->$continuation:LNj/j;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
