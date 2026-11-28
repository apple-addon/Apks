.class final Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$dialog$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler;->handleDialog(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lcom/apple/mediaservices/amskit/bindings/Expected<",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        ">;",
        "Lkotlin/Unit;",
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


# instance fields
.field final synthetic $continuation:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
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
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$dialog$1;->$continuation:LNj/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$dialog$1;->invoke(Lcom/apple/mediaservices/amskit/bindings/Expected;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/bindings/Expected;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
            ">;)V"
        }
    .end annotation

    const-string v0, "result"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/authentication/CheckAgeMismatchHandler$handleDialog$2$dialog$1;->$continuation:LNj/j;

    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/ContinuationExtensionsKt;->resumeIfActive(LNj/j;Ljava/lang/Object;)V

    return-void
.end method
