.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ILcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/I;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 5
    .line 6
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/I;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/I;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 10
    .line 11
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/I;->b:I

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->h(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ILz0/n;I)Lkotlin/Unit;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
