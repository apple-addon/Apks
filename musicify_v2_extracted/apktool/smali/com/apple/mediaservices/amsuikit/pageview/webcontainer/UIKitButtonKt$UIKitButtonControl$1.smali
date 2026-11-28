.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt;->UIKitButtonControl(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V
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
.field final synthetic $buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

.field final synthetic $enabled:Z

.field final synthetic $isLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

.field final synthetic $modifier:LO0/i;

.field final synthetic $onClick:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $subline:Ljava/lang/String;

.field final synthetic $uiKitButton:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;",
            "LO0/i;",
            "Ljava/lang/String;",
            "Z",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$uiKitButton:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$modifier:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$subline:Ljava/lang/String;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$enabled:Z

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$isLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$onClick:Loi/a;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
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

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 10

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
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$uiKitButton:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;->getTitle()Ljava/lang/String;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$modifier:LO0/i;

    .line 5
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$subline:Ljava/lang/String;

    .line 6
    iget-boolean v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$enabled:Z

    .line 7
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$buttonStyle:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 8
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$isLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 9
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$onClick:Loi/a;

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v7, p1

    .line 10
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt$UIKitButtonControl$1;->$uiKitButton:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;

    const/4 p1, 0x0

    invoke-virtual {p0, v7, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    return-void
.end method
