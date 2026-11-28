.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ%\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;",
        "viewFactory",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;",
        "makeDefault",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;",
        "makeTableView",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final makeDefault(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;
    .locals 0

    .line 1
    const-string p0, "viewFactory"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "amsKit"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "scope"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, p2, p3}, Lcom/apple/mediaservices/amskit/webcontainers/IViewFactoryKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->makeDefault(Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string p1, "makeDefault(...)"

    .line 25
    .line 26
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearanceKt;->wrap(Lcom/apple/mediaservices/amskit/bindings/WebAppearance;)Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final makeTableView(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;
    .locals 0

    .line 1
    const-string p0, "viewFactory"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "amsKit"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "scope"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, p2, p3}, Lcom/apple/mediaservices/amskit/webcontainers/IViewFactoryKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->makeTableView(Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string p1, "makeTableView(...)"

    .line 25
    .line 26
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearanceKt;->wrap(Lcom/apple/mediaservices/amskit/bindings/WebAppearance;)Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
