.class final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$2$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls6/m;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->queryPurchases(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
            "+",
            "Ls6/k;",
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
            "+",
            "Ls6/k;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$2$1$1;->$continuation:LNj/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onQueryPurchasesResponse(Lcom/android/billingclient/api/d;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/d;",
            "Ljava/util/List<",
            "Ls6/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchases"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$2$1$1;->$continuation:LNj/j;

    .line 12
    .line 13
    const-string v0, "queryPurchasesAsync"

    .line 14
    .line 15
    invoke-static {p0, p1, v0, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->access$resumeWithBillingErrorCheck(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
