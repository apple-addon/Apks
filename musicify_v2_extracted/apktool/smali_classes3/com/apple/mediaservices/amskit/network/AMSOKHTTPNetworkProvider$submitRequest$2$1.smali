.class final Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;->submitRequest$suspendImpl(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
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
.field final synthetic $call:Ljk/e;


# direct methods
.method public constructor <init>(Ljk/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$1;->$call:Ljk/e;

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
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$1;->invoke(Ljava/lang/Throwable;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPNetworkProvider$submitRequest$2$1;->$call:Ljk/e;

    invoke-interface {p0}, Ljk/e;->cancel()V

    return-void
.end method
