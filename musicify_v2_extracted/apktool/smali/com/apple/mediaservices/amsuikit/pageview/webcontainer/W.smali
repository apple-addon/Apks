.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/util/Stack;

.field public final synthetic b:LNj/G;

.field public final synthetic c:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/W;->a:Ljava/util/Stack;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/W;->b:LNj/G;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/W;->c:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/W;->c:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/W;->a:Ljava/util/Stack;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/W;->b:LNj/G;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewFactoryKt$makeTestNavView$1$Render$1;->a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/PageInfo;Ljava/util/Stack;LNj/G;)Lkotlin/Unit;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
