.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;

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

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;->invoke$lambda$1$lambda$0()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final invoke$lambda$1$lambda$0()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitBarButtonItemKt$lambda$-81179766$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 9

    and-int/lit8 p0, p2, 0x3

    const/4 p2, 0x2

    if-ne p0, p2, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v4, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Default:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 4
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

    sget-object p0, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->INSTANCE:Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;->getXmark()I

    move-result p0

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;-><init>(I)V

    const p0, 0x6e3c21fe

    .line 5
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 6
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object p0

    .line 7
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne p0, p2, :cond_2

    .line 8
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-interface {p1, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 10
    :cond_2
    move-object v6, p0

    check-cast v6, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v3, 0x1

    .line 11
    const-string v5, ""

    const-string v1, "Close"

    const/4 v2, 0x0

    const v8, 0x1b6db0

    move-object v7, p1

    invoke-static/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->access$BarButtonItemContent(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;Lz0/n;I)V

    return-void
.end method
