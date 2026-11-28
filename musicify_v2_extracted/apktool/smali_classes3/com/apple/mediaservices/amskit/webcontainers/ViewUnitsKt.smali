.class public final Lcom/apple/mediaservices/amskit/webcontainers/ViewUnitsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u001a\u000c\u0010\u0008\u001a\u00020\t*\u00020\nH\u0000\u001a\u000c\u0010\u0008\u001a\u00020\u000b*\u00020\u000cH\u0000\u001a\u000c\u0010\u0008\u001a\u00020\r*\u00020\u000eH\u0000\u001a\u000c\u0010\u000f\u001a\u00020\n*\u00020\tH\u0000\u001a\u000c\u0010\u000f\u001a\u00020\u000c*\u00020\u000bH\u0000\u001a\u000c\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000*\n\u0010\u0000\"\u00020\u00012\u00020\u0001*\n\u0010\u0002\"\u00020\u00032\u00020\u0003\u00a8\u0006\u0010"
    }
    d2 = {
        "ViewIndex",
        "",
        "ViewOffset",
        "",
        "toByte",
        "",
        "Ljava/util/EnumSet;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
        "nativeWrapper",
        "Lcom/apple/mediaservices/amskit/bindings/ViewRect;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;",
        "Lcom/apple/mediaservices/amskit/bindings/ViewSize;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;",
        "Lcom/apple/mediaservices/amskit/bindings/ViewPoint;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;",
        "unwrap",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;)Lcom/apple/mediaservices/amskit/bindings/ViewPoint;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ViewPoint;

    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ViewPoint;-><init>()V

    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;->getX()D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/ViewPoint;->x(D)Lcom/apple/mediaservices/amskit/bindings/ViewPoint;

    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;->getY()D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/ViewPoint;->y(D)Lcom/apple/mediaservices/amskit/bindings/ViewPoint;

    return-object v0
.end method

.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)Lcom/apple/mediaservices/amskit/bindings/ViewRect;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ViewRect;

    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ViewRect;-><init>()V

    .line 2
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;->getSize()Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;

    move-result-object v1

    invoke-static {v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewUnitsKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;)Lcom/apple/mediaservices/amskit/bindings/ViewSize;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/ViewRect;->size(Lcom/apple/mediaservices/amskit/bindings/ViewSize;)Lcom/apple/mediaservices/amskit/bindings/ViewRect;

    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;->getOrigin()Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;

    move-result-object p0

    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewUnitsKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;)Lcom/apple/mediaservices/amskit/bindings/ViewPoint;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/ViewRect;->origin(Lcom/apple/mediaservices/amskit/bindings/ViewPoint;)Lcom/apple/mediaservices/amskit/bindings/ViewRect;

    return-object v0
.end method

.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;)Lcom/apple/mediaservices/amskit/bindings/ViewSize;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ViewSize;

    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ViewSize;-><init>()V

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;->getWidth()D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/ViewSize;->width(D)Lcom/apple/mediaservices/amskit/bindings/ViewSize;

    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;->getHeight()D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/ViewSize;->height(D)Lcom/apple/mediaservices/amskit/bindings/ViewSize;

    return-object v0
.end method

.method public static final toByte(Ljava/util/EnumSet;)B
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
            ">;)B"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->none:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;

    .line 7
    .line 8
    iget-byte v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;->value:B

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->getValue$AMSKit_fullRelease()B

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    or-int/2addr v0, v1

    .line 31
    int-to-byte v0, v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return v0
.end method

.method public static final unwrap(Lcom/apple/mediaservices/amskit/bindings/ViewPoint;)Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewPoint;->x()D

    move-result-wide v1

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewPoint;->y()D

    move-result-wide v3

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;-><init>(DD)V

    return-object v0
.end method

.method public static final unwrap(Lcom/apple/mediaservices/amskit/bindings/ViewRect;)Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewRect;->origin()Lcom/apple/mediaservices/amskit/bindings/ViewPoint;

    move-result-object v1

    const-string v2, "origin(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewUnitsKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/ViewPoint;)Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;

    move-result-object v1

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewRect;->size()Lcom/apple/mediaservices/amskit/bindings/ViewSize;

    move-result-object p0

    const-string v2, "size(...)"

    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewUnitsKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/ViewSize;)Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;

    move-result-object p0

    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;)V

    return-object v0
.end method

.method public static final unwrap(Lcom/apple/mediaservices/amskit/bindings/ViewSize;)Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;
    .locals 4

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewSize;->height()D

    move-result-wide v0

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ViewSize;->width()D

    move-result-wide v2

    new-instance p0, Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;

    invoke-direct {p0, v2, v3, v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/ViewSize;-><init>(DD)V

    return-object p0
.end method
