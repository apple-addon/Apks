.class final Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt;->AuthenticationDialogAms(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Loi/a;Lz0/n;II)V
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
.field final synthetic $authViewModel:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

.field final synthetic $onDismiss:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$authViewModel:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$onDismiss:Loi/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;->userClosedPageView()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 6

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 2
    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$state:Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    const p2, -0x562a614b

    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    iget-object p2, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$authViewModel:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result p2

    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$onDismiss:Loi/a;

    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr p2, v1

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$authViewModel:Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;

    iget-object p0, p0, Lcom/apple/mediaservices/amsfacade/AuthenticationDialogAmsKt$AuthenticationDialogAms$3$1;->$onDismiss:Loi/a;

    .line 6
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez p2, :cond_2

    .line 7
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, p2, :cond_3

    .line 8
    :cond_2
    new-instance v2, Lcom/apple/mediaservices/amsfacade/c;

    invoke-direct {v2, v1, p0}, Lcom/apple/mediaservices/amsfacade/c;-><init>(Lcom/apple/mediaservices/amsfacade/AmsAuthViewModel;Loi/a;)V

    .line 9
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 10
    :cond_3
    move-object v1, v2

    check-cast v1, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    sget v4, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->$stable:I

    const/4 v5, 0x4

    const/4 v2, 0x0

    move-object v3, p1

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->PageView(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;Lz0/n;II)V

    return-void
.end method
