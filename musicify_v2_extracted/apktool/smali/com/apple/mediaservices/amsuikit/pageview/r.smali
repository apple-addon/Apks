.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/r;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/r;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/r;->c:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/r;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/r;->b:Loi/l;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/r;->c:Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewStateKt;->a(Ljava/util/concurrent/atomic/AtomicBoolean;Loi/l;Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
