.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/N;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/N;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;

    .line 2
    .line 3
    check-cast p1, LO1/c;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion$RenderFrame$1;->b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;LO1/c;)LO1/j;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
