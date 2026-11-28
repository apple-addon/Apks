.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->TestLargeTitleFunctionality(Lz0/n;I)V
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


# instance fields
.field final synthetic $root:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$1;->$root:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 13

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    sget-object p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    const/4 v0, 0x6

    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    move-result-object p2

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundPrimary-0d7_KjU()J

    move-result-wide v2

    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$1$1;

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$1;->$root:Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;

    invoke-direct {p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$1$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;)V

    const p0, -0x6bb1bf65

    const/4 v0, 0x1

    invoke-static {p0, v0, p2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v9

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/high16 v11, 0xc00000

    const/16 v12, 0x7b

    move-object v10, p1

    invoke-static/range {v0 .. v12}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    return-void
.end method
