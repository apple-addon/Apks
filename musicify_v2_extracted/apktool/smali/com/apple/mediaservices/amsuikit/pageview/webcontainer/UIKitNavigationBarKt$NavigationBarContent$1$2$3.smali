.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$3;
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
        "Lkotlin/Pair<",
        "+",
        "Ljava/lang/String;",
        "+",
        "Ljava/lang/Boolean;",
        ">;",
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

.field final synthetic $scrollPx:Lz0/W;


# direct methods
.method public constructor <init>(Lz0/W;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$3;->$scrollPx:Lz0/W;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$3;->$isScrolledDown:Z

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
    check-cast p1, Lkotlin/Pair;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$3;->invoke(Lkotlin/Pair;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lkotlin/Pair;Lz0/n;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string v0, "$destruct$"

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
    and-int/lit8 p3, p3, 0x13

    const/16 v0, 0x12

    if-ne p3, v0, :cond_3

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result p3

    if-nez p3, :cond_2

    goto :goto_1

    .line 2
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_4

    return-void

    .line 4
    :cond_4
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$3;->$scrollPx:Lz0/W;

    iget-boolean p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$NavigationBarContent$1$2$3;->$isScrolledDown:Z

    xor-int/lit8 p0, p0, 0x1

    const/4 v0, 0x0

    invoke-static {p3, p1, p0, p2, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->access$LargeTitle(Ljava/lang/String;Lz0/W;ZLz0/n;I)V

    return-void
.end method
