.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$1$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->NavigationBarContent-ikp_DcA(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;JLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Ljava/lang/String;",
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
.field final synthetic $isScrolledDown:Z

.field final synthetic $prefersLargeTitles:Z


# direct methods
.method public constructor <init>(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$1$2;->$prefersLargeTitles:Z

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$1$2;->$isScrolledDown:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$1$2;->invoke(Ljava/lang/String;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Ljava/lang/String;Lz0/n;I)V
    .locals 6

    const-string v0, "state"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 v0, p3, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_3

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    .line 2
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_1
    iget-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$1$2;->$prefersLargeTitles:Z

    if-eqz v0, :cond_5

    iget-boolean p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$1$2;->$isScrolledDown:Z

    if-eqz p0, :cond_4

    goto :goto_3

    :cond_4
    const/4 p0, 0x0

    :goto_2
    move v1, p0

    goto :goto_4

    :cond_5
    :goto_3
    const/4 p0, 0x1

    goto :goto_2

    :goto_4
    and-int/lit8 v4, p3, 0xe

    const/4 v5, 0x4

    const/4 v2, 0x0

    move-object v0, p1

    move-object v3, p2

    .line 4
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->access$SmallTitle(Ljava/lang/String;ZLO0/i;Lz0/n;II)V

    return-void
.end method
