.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "WebContainerRoot"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
        "owner",
        "",
        "view",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "<init>",
        "(Ljava/lang/Object;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V",
        "getOwner",
        "()Ljava/lang/Object;",
        "getView",
        "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final owner:Ljava/lang/Object;

.field private final view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V
    .locals 1

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;->owner:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;->view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getOwner()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;->owner:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getView()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;->view:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 2
    .line 3
    return-object p0
.end method
