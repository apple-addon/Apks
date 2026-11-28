.class final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls6/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->getProductDetails-7I980sI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/e;",
            ">;>;"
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
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/e;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1;->$continuation:LNj/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "queryProductDetailsResult"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1;->$continuation:LNj/j;

    .line 12
    .line 13
    iget-object p2, p2, Ls6/o;->a:Ljava/util/AbstractCollection;

    .line 14
    .line 15
    const-string v0, "queryProductDetailsAsync"

    .line 16
    .line 17
    invoke-static {p0, p1, v0, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->access$resumeWithBillingErrorCheck(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
