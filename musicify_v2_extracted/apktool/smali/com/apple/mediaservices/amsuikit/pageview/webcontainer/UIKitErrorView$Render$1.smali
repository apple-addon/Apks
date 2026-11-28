.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;->Render(Lz0/n;I)V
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
.field final synthetic this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;->invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;->access$get_buttonAction$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Loi/a;

    .line 10
    .line 11
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 7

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

    .line 3
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;

    invoke-static {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;->access$get_message$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Lz0/t0;

    move-result-object p2

    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p2

    move-object v0, p2

    check-cast v0, Ljava/lang/String;

    .line 4
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;

    invoke-static {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;->access$get_buttonTitle$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Lz0/t0;

    move-result-object p2

    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p2

    move-object v1, p2

    check-cast v1, Ljava/lang/String;

    const p2, 0x4c5de2

    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;

    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result p2

    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView$Render$1;->this$0:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;

    .line 6
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez p2, :cond_2

    .line 7
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, p2, :cond_3

    .line 8
    :cond_2
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/r;

    invoke-direct {v2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/r;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)V

    .line 9
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 10
    :cond_3
    move-object v3, v2

    check-cast v3, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v6, 0x4

    const/4 v2, 0x0

    const/4 v5, 0x0

    move-object v4, p1

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorViewContents(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V

    return-void
.end method
