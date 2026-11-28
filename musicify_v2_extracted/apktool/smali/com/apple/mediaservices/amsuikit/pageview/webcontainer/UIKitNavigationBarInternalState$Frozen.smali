.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Frozen"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u001f\u001a\u00020\u0000H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000cR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000cR\u0014\u0010\u0013\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u000cR\u001a\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001cX\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;",
        "bar",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V",
        "title",
        "",
        "getTitle",
        "()Ljava/lang/String;",
        "isVisualEffectViewHidden",
        "",
        "()Z",
        "style",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "getStyle",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "prefersLargeTitles",
        "getPrefersLargeTitles",
        "isHidden",
        "leftItems",
        "",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
        "getLeftItems",
        "()Ljava/util/List;",
        "rightItems",
        "getRightItems",
        "backgroundColor",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;",
        "getBackgroundColor",
        "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;",
        "freeze",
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
.field private final backgroundColor:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

.field private final isHidden:Z

.field private final isVisualEffectViewHidden:Z

.field private final leftItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation
.end field

.field private final prefersLargeTitles:Z

.field private final rightItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation
.end field

.field private final style:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

.field private final title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V
    .locals 1

    .line 1
    const-string v0, "bar"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getTitle()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->title:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHidden()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->isVisualEffectViewHidden:Z

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getStyle()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->style:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getPrefersLargeTitles()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->prefersLargeTitles:Z

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHidden()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->isHidden:Z

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getLeftItems()Lz0/t0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/util/List;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->leftItems:Ljava/util/List;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->getRightItems()Lz0/t0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/util/List;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->rightItems:Ljava/util/List;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getBackgroundColor()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitColor"

    .line 68
    .line 69
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

    .line 73
    .line 74
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->backgroundColor:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

    .line 75
    .line 76
    return-void
.end method


# virtual methods
.method public freeze()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;
    .locals 0

    .line 1
    return-object p0
.end method

.method public getBackgroundColor()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->backgroundColor:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLeftItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->leftItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPrefersLargeTitles()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->prefersLargeTitles:Z

    .line 2
    .line 3
    return p0
.end method

.method public getRightItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->rightItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStyle()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->style:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isHidden()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->isHidden:Z

    .line 2
    .line 3
    return p0
.end method

.method public isVisualEffectViewHidden()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;->isVisualEffectViewHidden:Z

    .line 2
    .line 3
    return p0
.end method
