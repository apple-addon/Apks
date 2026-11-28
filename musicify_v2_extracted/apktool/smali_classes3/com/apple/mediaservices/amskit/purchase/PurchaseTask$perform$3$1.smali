.class final Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$perform$3$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;",
        ">;"
    }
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$perform$3$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$perform$3$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$perform$3$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$perform$3$1;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$perform$3$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final invoke(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;
    .locals 0

    .line 2
    new-instance p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;

    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;-><init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;)V

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$perform$3$1;->invoke(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;

    move-result-object p0

    return-object p0
.end method
