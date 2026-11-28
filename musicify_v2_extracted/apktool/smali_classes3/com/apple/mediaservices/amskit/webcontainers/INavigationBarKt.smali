.class public final Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0002\u001a\u000c\u0010\u0000\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\u000c\u0010\u0006\u001a\u00020\u0007*\u00020\u0004H\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "unwrap",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;",
        "nativeWrapper",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;",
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
.method public static final synthetic access$unwrap(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationBar;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBarWrapper;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final unwrap(Lcom/apple/mediaservices/amskit/bindings/INavigationBar;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->Companion:Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;->getInternalView(Lcom/apple/mediaservices/amskit/bindings/INavigationBar;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;

    move-result-object p0

    return-object p0
.end method

.method private static final unwrap(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;->size()J

    move-result-wide v0

    invoke-static {v0, v1}, Lui/j;->o(J)Lui/i;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    invoke-virtual {v0}, Lui/g;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    move-object v2, v0

    check-cast v2, Lui/h;

    .line 4
    iget-boolean v2, v2, Lui/h;->c:Z

    if-eqz v2, :cond_0

    .line 5
    move-object v2, v0

    check-cast v2, Lbi/E;

    invoke-virtual {v2}, Lbi/E;->a()J

    move-result-wide v2

    .line 6
    invoke-virtual {p0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;

    move-result-object v2

    const-string v3, "get(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItemKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;)Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;

    move-result-object v2

    .line 7
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method
