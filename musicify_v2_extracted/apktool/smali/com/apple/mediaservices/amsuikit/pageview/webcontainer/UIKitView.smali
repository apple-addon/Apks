.class public Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IView;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;,
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;,
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;,
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0011\u0018\u0000 v2\u00020\u0001:\u0003wxvB\'\u0008\u0000\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0000H\u0004\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001aJ\'\u0010!\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001fH\u0007\u00a2\u0006\u0004\u0008!\u0010\"J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\u0018\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0015\u0010-\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0001\u00a2\u0006\u0004\u0008-\u0010%J\u001f\u00104\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0015\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u000005H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0013\u00108\u001a\u0008\u0012\u0004\u0012\u00020\u000005\u00a2\u0006\u0004\u00088\u00107R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u00109\u001a\u0004\u0008:\u0010;R\u001a\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\n0<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u001a\u0010@\u001a\u0008\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010>R\u001a\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u00020<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010>R\u001a\u0010C\u001a\u0008\u0012\u0004\u0012\u00020B0<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010>R\u001a\u0010F\u001a\u0008\u0012\u0004\u0012\u00020E0D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u001a\u0010I\u001a\u0008\u0012\u0004\u0012\u00020H0<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008I\u0010>R\"\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000<8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008J\u0010>\u001a\u0004\u0008K\u0010LR\u001a\u0010N\u001a\u0008\u0012\u0004\u0012\u00020\u00000M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010>R\u001a\u0010S\u001a\u00020R8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010VR\u0017\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020\u00000W8F\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010YR\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0[8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\\\u0010]R$\u0010c\u001a\u00020\n2\u0006\u0010_\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008`\u0010\u000c\"\u0004\u0008a\u0010bR$\u0010\u0003\u001a\u00020d2\u0006\u0010_\u001a\u00020d8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008e\u0010f\"\u0004\u0008g\u0010hR\u0011\u0010\u0005\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010jR0\u0010p\u001a\u0008\u0012\u0004\u0012\u00020E0k2\u000c\u0010_\u001a\u0008\u0012\u0004\u0012\u00020E0k8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008l\u0010m\"\u0004\u0008n\u0010oR$\u0010u\u001a\u00020H2\u0006\u0010_\u001a\u00020H8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008q\u0010r\"\u0004\u0008s\u0010t\u00a8\u0006y"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IView;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;",
        "backgroundColor",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;",
        "frame",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "events",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V",
        "",
        "debugDescription",
        "()Ljava/lang/String;",
        "toString",
        "",
        "fromRoot",
        "getViewHierarchyString",
        "(Z)Ljava/lang/String;",
        "getRoot",
        "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "",
        "depth",
        "buildTreeString",
        "(I)Ljava/lang/String;",
        "",
        "Render",
        "(Lz0/n;I)V",
        "RenderSubViews",
        "TrackLifecycle",
        "LO0/i;",
        "modifier",
        "Lkotlin/Function0;",
        "block",
        "RenderFrame",
        "(LO0/i;Loi/p;Lz0/n;II)V",
        "subview",
        "addSubview",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V",
        "removeFromSuperview",
        "()V",
        "animated",
        "present",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V",
        "dismiss",
        "(Z)V",
        "bringSubviewToFront",
        "",
        "alpha",
        "LHj/a;",
        "animationDuration",
        "setAlpha-HG0u8IE",
        "(DJ)V",
        "setAlpha",
        "LFj/i;",
        "children",
        "()LFj/i;",
        "iterateChildren",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "getEvents$AMSUIKit_release",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "Lz0/t0;",
        "_accessibilityIdentifier",
        "Lz0/t0;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;",
        "_alphaAnimation",
        "_backgroundColor",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;",
        "_frame",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
        "_edgesPropagatingSafeAreaInsetsToSubviews",
        "Ljava/util/Set;",
        "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;",
        "_userInterfaceStyle",
        "parent",
        "getParent$AMSUIKit_release",
        "()Lz0/t0;",
        "LM0/q;",
        "_subviews",
        "LM0/q;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;",
        "_presentedView",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;",
        "window",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWindow;",
        "getWindow",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;",
        "",
        "getSubviews",
        "()Ljava/util/List;",
        "subviews",
        "Lz0/D1;",
        "getPresentedView$AMSUIKit_release",
        "()Lz0/D1;",
        "presentedView",
        "value",
        "getAccessibilityIdentifier",
        "setAccessibilityIdentifier",
        "(Ljava/lang/String;)V",
        "accessibilityIdentifier",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "getBackgroundColor",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "setBackgroundColor",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V",
        "getFrame",
        "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;",
        "Ljava/util/EnumSet;",
        "getEdgesPropagatingSafeAreaInsetsToSubviews",
        "()Ljava/util/EnumSet;",
        "setEdgesPropagatingSafeAreaInsetsToSubviews",
        "(Ljava/util/EnumSet;)V",
        "edgesPropagatingSafeAreaInsetsToSubviews",
        "getUserInterfaceStyle",
        "()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;",
        "setUserInterfaceStyle",
        "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V",
        "userInterfaceStyle",
        "Companion",
        "AlphaAnimation",
        "PresentedView",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;


# instance fields
.field private final _accessibilityIdentifier:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _alphaAnimation:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;",
            ">;"
        }
    .end annotation
.end field

.field private final _backgroundColor:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;",
            ">;"
        }
    .end annotation
.end field

.field private final _edgesPropagatingSafeAreaInsetsToSubviews:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
            ">;"
        }
    .end annotation
.end field

.field private final _frame:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;",
            ">;"
        }
    .end annotation
.end field

.field private final _presentedView:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;",
            ">;"
        }
    .end annotation
.end field

.field private final _subviews:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;"
        }
    .end annotation
.end field

.field private final _userInterfaceStyle:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;",
            ">;"
        }
    .end annotation
.end field

.field private final events:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;

.field private final parent:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;"
        }
    .end annotation
.end field

.field private final window:Lcom/apple/mediaservices/amskit/webcontainers/IWindow;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V
    .locals 6

    const-string v0, "backgroundColor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "frame"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "events"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->events:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;

    .line 4
    const-string p3, ""

    invoke-static {p3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p3

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_accessibilityIdentifier:Lz0/t0;

    .line 5
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;

    sget p3, LHj/a;->d:I

    const/4 p3, 0x0

    sget-object v1, LHj/c;->MILLISECONDS:LHj/c;

    invoke-static {p3, v1}, LGj/a;->u(ILHj/c;)J

    move-result-wide v3

    const/4 v5, 0x0

    const-wide/high16 v1, 0x3ff0000000000000L    # 1.0

    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;-><init>(DJLkotlin/jvm/internal/g;)V

    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p3

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_alphaAnimation:Lz0/t0;

    .line 6
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_backgroundColor:Lz0/t0;

    .line 7
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;

    invoke-direct {p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_frame:Lz0/t0;

    .line 8
    sget-object p1, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Top:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 9
    sget-object p2, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Left:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 10
    sget-object p3, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Bottom:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 11
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;->Right:Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    filled-new-array {p1, p2, p3, v0}, [Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    move-result-object p1

    .line 12
    invoke-static {p1}, Lbi/L;->t([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_edgesPropagatingSafeAreaInsetsToSubviews:Ljava/util/Set;

    .line 13
    sget-object p1, Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;->Unspecified:Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_userInterfaceStyle:Lz0/t0;

    const/4 p1, 0x0

    .line 14
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 15
    new-instance p2, LM0/q;

    invoke-direct {p2}, LM0/q;-><init>()V

    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 17
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 18
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;

    invoke-direct {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWindow;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->window:Lcom/apple/mediaservices/amskit/webcontainers/IWindow;

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 19
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;

    sget p5, LV0/y;->j:I

    .line 20
    sget-wide v0, LV0/y;->h:J

    const/4 p5, 0x0

    .line 21
    invoke-direct {p1, v0, v1, p5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;-><init>(JLkotlin/jvm/internal/g;)V

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 22
    sget-object p2, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/webcontainers/ViewRect$Companion;->empty()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;

    move-result-object p2

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 23
    sget-object p3, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->None:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;

    .line 24
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V

    return-void
.end method

.method private static final RenderFrame$lambda$13(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderFrame(LO0/i;Loi/p;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final RenderSubViews$lambda$7(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final TrackLifecycle$lambda$10$lambda$9(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ZLz0/S;)Lz0/Q;
    .locals 1

    .line 1
    const-string v0, "$this$DisposableEffect"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->events:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;

    .line 7
    .line 8
    invoke-interface {p2, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->viewWillAppear(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->events:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;

    .line 12
    .line 13
    invoke-interface {p2, p1}, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->viewDidAppear(Z)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;

    .line 17
    .line 18
    invoke-direct {p2, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$lambda$10$lambda$9$$inlined$onDispose$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Z)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method private static final TrackLifecycle$lambda$12(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->TrackLifecycle(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(LO/g1;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->bringSubviewToFront$lambda$21(Loi/l;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$get_alphaAnimation$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_alphaAnimation:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_backgroundColor$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_backgroundColor:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_frame$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_frame:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_presentedView$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Lz0/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_subviews$p(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)LM0/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderFrame$lambda$13(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final bringSubviewToFront$lambda$20(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-ne p1, p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method private static final bringSubviewToFront$lambda$21(Loi/l;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final buildTreeString$lambda$4$lambda$2(ILcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 p0, p0, 0x1

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->buildTreeString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->removeFromSuperview$lambda$15(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews$lambda$7(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lz0/S;)Lz0/Q;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->TrackLifecycle$lambda$10$lambda$9(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ZLz0/S;)Lz0/Q;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static synthetic f(LK/n1;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->removeFromSuperview$lambda$16(Loi/l;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->bringSubviewToFront$lambda$20(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic h(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->TrackLifecycle$lambda$12(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(ILcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->buildTreeString$lambda$4$lambda$2(ILcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final removeFromSuperview$lambda$15(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)Z
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-ne p1, p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method private static final removeFromSuperview$lambda$16(Loi/l;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method


# virtual methods
.method public Render(Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x75660477

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Render$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Render$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    .line 10
    .line 11
    .line 12
    const v1, 0x1bfadba2

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-static {v1, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    shl-int/lit8 p2, p2, 0x6

    .line 21
    .line 22
    and-int/lit16 p2, p2, 0x380

    .line 23
    .line 24
    or-int/lit8 v7, p2, 0x30

    .line 25
    .line 26
    const/4 v8, 0x1

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v3, p0

    .line 29
    move-object v6, p1

    .line 30
    invoke-virtual/range {v3 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderFrame(LO0/i;Loi/p;Lz0/n;II)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v6}, Lz0/n;->J()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final RenderFrame(LO0/i;Loi/p;Lz0/n;II)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x43558688

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    and-int/lit8 p3, p5, 0x1

    .line 14
    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    or-int/lit8 v0, p4, 0x6

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    and-int/lit8 v0, p4, 0x6

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x2

    .line 33
    :goto_0
    or-int/2addr v0, p4

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move v0, p4

    .line 36
    :goto_1
    and-int/lit8 v1, p5, 0x2

    .line 37
    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    or-int/lit8 v0, v0, 0x30

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v1, p4, 0x30

    .line 44
    .line 45
    if-nez v1, :cond_5

    .line 46
    .line 47
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    const/16 v1, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v1, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v0, v1

    .line 59
    :cond_5
    :goto_3
    and-int/lit8 v1, p5, 0x4

    .line 60
    .line 61
    if-eqz v1, :cond_6

    .line 62
    .line 63
    or-int/lit16 v0, v0, 0x180

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v1, p4, 0x180

    .line 67
    .line 68
    if-nez v1, :cond_8

    .line 69
    .line 70
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_7

    .line 75
    .line 76
    const/16 v1, 0x100

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_7
    const/16 v1, 0x80

    .line 80
    .line 81
    :goto_4
    or-int/2addr v0, v1

    .line 82
    :cond_8
    :goto_5
    and-int/lit16 v1, v0, 0x93

    .line 83
    .line 84
    const/16 v2, 0x92

    .line 85
    .line 86
    if-ne v1, v2, :cond_a

    .line 87
    .line 88
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_9

    .line 93
    .line 94
    goto :goto_6

    .line 95
    :cond_9
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 96
    .line 97
    .line 98
    move-object p3, p2

    .line 99
    move-object p2, p1

    .line 100
    move-object p1, p0

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    :goto_6
    if-eqz p3, :cond_b

    .line 103
    .line 104
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 105
    .line 106
    :cond_b
    move-object v3, p1

    .line 107
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;

    .line 108
    .line 109
    shr-int/lit8 p1, v0, 0x6

    .line 110
    .line 111
    and-int/lit8 p1, p1, 0xe

    .line 112
    .line 113
    or-int/lit16 p1, p1, 0xc00

    .line 114
    .line 115
    shl-int/lit8 p3, v0, 0x3

    .line 116
    .line 117
    and-int/lit8 v0, p3, 0x70

    .line 118
    .line 119
    or-int/2addr p1, v0

    .line 120
    and-int/lit16 p3, p3, 0x380

    .line 121
    .line 122
    or-int v6, p1, p3

    .line 123
    .line 124
    move-object v2, p0

    .line 125
    move-object v4, p2

    .line 126
    invoke-virtual/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;->RenderFrame(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;Lz0/n;I)V

    .line 127
    .line 128
    .line 129
    move-object p1, v2

    .line 130
    move-object p3, v4

    .line 131
    move-object p2, v3

    .line 132
    :goto_7
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_c

    .line 137
    .line 138
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/G;

    .line 139
    .line 140
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/G;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;II)V

    .line 141
    .line 142
    .line 143
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 144
    .line 145
    :cond_c
    return-void
.end method

.method public final RenderSubViews(Lz0/n;I)V
    .locals 6

    .line 1
    const v0, -0x26169e77

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x6

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    or-int/2addr v0, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p2

    .line 25
    :goto_1
    and-int/lit8 v0, v0, 0x3

    .line 26
    .line 27
    if-ne v0, v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :cond_3
    :goto_2
    const v0, 0x5172966

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lz0/q;->P(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 48
    .line 49
    invoke-virtual {v0}, LM0/q;->listIterator()Ljava/util/ListIterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_3
    move-object v1, v0

    .line 54
    check-cast v1, LM0/u;

    .line 55
    .line 56
    invoke-virtual {v1}, LM0/u;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    const/4 v3, 0x0

    .line 61
    if-eqz v2, :cond_4

    .line 62
    .line 63
    invoke-virtual {v1}, LM0/u;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 68
    .line 69
    invoke-virtual {v1, p1, v3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->Render(Lz0/n;I)V

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    invoke-virtual {p1, v3}, Lz0/q;->Y(Z)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 77
    .line 78
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;

    .line 83
    .line 84
    if-nez v0, :cond_5

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_5
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->component1()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->component2()LI/b0;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget-object v2, v0, LI/b0;->b:Lz0/C0;

    .line 96
    .line 97
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const v4, -0x6815fd56

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v4}, Lz0/q;->P(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    invoke-virtual {p1, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    or-int/2addr v4, v5

    .line 116
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    or-int/2addr v4, v5

    .line 121
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    if-nez v4, :cond_6

    .line 126
    .line 127
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 128
    .line 129
    if-ne v5, v4, :cond_7

    .line 130
    .line 131
    :cond_6
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$1$1;

    .line 132
    .line 133
    const/4 v4, 0x0

    .line 134
    invoke-direct {v5, v0, v1, p0, v4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$1$1;-><init>(LI/b0;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    check-cast v5, Loi/p;

    .line 141
    .line 142
    invoke-virtual {p1, v3}, Lz0/q;->Y(Z)V

    .line 143
    .line 144
    .line 145
    invoke-static {v2, v5, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;

    .line 149
    .line 150
    invoke-direct {v2, v0, p0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$RenderSubViews$1$2;-><init>(LI/b0;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    .line 151
    .line 152
    .line 153
    const v1, 0x2199a257

    .line 154
    .line 155
    .line 156
    const/4 v3, 0x1

    .line 157
    invoke-static {v1, v3, v2, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    const/16 v2, 0x30

    .line 162
    .line 163
    invoke-static {v0, v1, p1, v2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->ModalDialogForBottomSheet(LI/b0;Loi/p;Lz0/n;I)V

    .line 164
    .line 165
    .line 166
    :goto_4
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    if-eqz p1, :cond_8

    .line 171
    .line 172
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/K;

    .line 173
    .line 174
    invoke-direct {v0, p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/K;-><init>(ILcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    .line 175
    .line 176
    .line 177
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 178
    .line 179
    :cond_8
    return-void
.end method

.method public final TrackLifecycle(Lz0/n;I)V
    .locals 6

    .line 1
    const v0, 0x2fbfc50e

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x6

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    or-int/2addr v0, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p2

    .line 25
    :goto_1
    and-int/lit8 v0, v0, 0x3

    .line 26
    .line 27
    if-ne v0, v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_3
    :goto_2
    const v0, -0x615d173a

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lz0/q;->P(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 55
    .line 56
    if-nez v0, :cond_4

    .line 57
    .line 58
    if-ne v1, v2, :cond_5

    .line 59
    .line 60
    :cond_4
    new-instance v1, LAa/a;

    .line 61
    .line 62
    const/16 v0, 0xc

    .line 63
    .line 64
    invoke-direct {v1, p0, v0}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_5
    check-cast v1, Loi/l;

    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    invoke-virtual {p1, v0}, Lz0/q;->Y(Z)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0, v1, p1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 77
    .line 78
    .line 79
    sget-object v1, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 80
    .line 81
    invoke-static {p1}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 86
    .line 87
    invoke-virtual {p1, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, LO1/c;

    .line 92
    .line 93
    const v4, -0x6815fd56

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v4}, Lz0/q;->P(I)V

    .line 97
    .line 98
    .line 99
    iget-object v1, v1, LS/w1;->l:LS/k1;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    invoke-virtual {p1, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    or-int/2addr v4, v5

    .line 110
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    or-int/2addr v4, v5

    .line 115
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    if-nez v4, :cond_6

    .line 120
    .line 121
    if-ne v5, v2, :cond_7

    .line 122
    .line 123
    :cond_6
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$2$1;

    .line 124
    .line 125
    const/4 v2, 0x0

    .line 126
    invoke-direct {v5, v1, v3, p0, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$2$1;-><init>(LS/t1;LO1/c;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_7
    check-cast v5, Loi/p;

    .line 133
    .line 134
    invoke-virtual {p1, v0}, Lz0/q;->Y(Z)V

    .line 135
    .line 136
    .line 137
    invoke-static {p0, v1, v3, v5, p1}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-eqz p1, :cond_8

    .line 145
    .line 146
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/I;

    .line 147
    .line 148
    invoke-direct {v0, p2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/I;-><init>(ILcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V

    .line 149
    .line 150
    .line 151
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 152
    .line 153
    :cond_8
    return-void
.end method

.method public final addSubview(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 24
    .line 25
    invoke-interface {p1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v0, "UIKitWebView only supports UIKitView subviews but found "

    .line 32
    .line 33
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 41
    .line 42
    invoke-static {v0, p1, p0}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public final bringSubviewToFront(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V
    .locals 3

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 11
    .line 12
    new-instance v1, LO/g1;

    .line 13
    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    invoke-direct {v1, p1, v2}, LO/g1;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/H;

    .line 20
    .line 21
    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/H;-><init>(LO/g1;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v2}, Ljava/util/Collection;->removeIf(Ljava/util/function/Predicate;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void

    .line 36
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v0, "UIKitWebView only supports UIKitView subviews but found "

    .line 39
    .line 40
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 48
    .line 49
    invoke-static {v0, p1, p0}, LJ3/c;->c(Lkotlin/jvm/internal/H;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public buildTreeString(I)Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/utils/StringUtilsKt;->indent(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 29
    .line 30
    invoke-virtual {v1}, LM0/q;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const-string v2, "\n"

    .line 35
    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v3, p1, 0x1

    .line 44
    .line 45
    invoke-static {v3}, Lcom/apple/mediaservices/amsuikit/utils/StringUtilsKt;->indent(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v3, "[subviews]\n"

    .line 53
    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 65
    .line 66
    new-instance v7, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/J;

    .line 67
    .line 68
    invoke-direct {v7, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/J;-><init>(I)V

    .line 69
    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    const/4 v6, 0x0

    .line 73
    const-string v4, "\n"

    .line 74
    .line 75
    const/16 v8, 0x1e

    .line 76
    .line 77
    invoke-static/range {v3 .. v8}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    :cond_0
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getPresentedView$AMSUIKit_release()Lz0/D1;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;

    .line 93
    .line 94
    if-eqz p0, :cond_1

    .line 95
    .line 96
    new-instance v1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    add-int/lit8 p1, p1, 0x1

    .line 102
    .line 103
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/utils/StringUtilsKt;->indent(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, "[presented]\n"

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->getView()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->buildTreeString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0
.end method

.method public children()LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$children$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LFj/l;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LFj/l;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public debugDescription()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 24
    .line 25
    invoke-virtual {v4, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Lvi/d;->i()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 v3, 0x40

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getUserInterfaceStyle()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    aget p0, v0, p0

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    if-eq p0, v0, :cond_2

    .line 65
    .line 66
    const/4 v0, 0x2

    .line 67
    if-eq p0, v0, :cond_1

    .line 68
    .line 69
    const/4 v0, 0x3

    .line 70
    if-ne p0, v0, :cond_0

    .line 71
    .line 72
    const-string p0, "(dark)"

    .line 73
    .line 74
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    new-instance p0, Lai/n;

    .line 79
    .line 80
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_1
    const-string p0, "(light)"

    .line 85
    .line 86
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    :goto_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method public dismiss(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 5
    .line 6
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 14
    .line 15
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->getState()LI/b0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, LI/b0;->I(Ljava/lang/Boolean;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->getView()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object p1, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-interface {p1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 47
    .line 48
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final getAccessibilityIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_accessibilityIdentifier:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getBackgroundColor()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_backgroundColor:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getEdgesPropagatingSafeAreaInsetsToSubviews()Ljava/util/EnumSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/EnumSet<",
            "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_edgesPropagatingSafeAreaInsetsToSubviews:Ljava/util/Set;

    .line 8
    .line 9
    check-cast p0, Ljava/util/Collection;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final getEvents$AMSUIKit_release()Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->events:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFrame()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_frame:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;->toViewRect()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getParent$AMSUIKit_release()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPresentedView$AMSUIKit_release()Lz0/D1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/D1<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRoot()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
    .locals 1

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    move-object p0, v0

    .line 13
    goto :goto_0
.end method

.method public final getSubviews()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final getUserInterfaceStyle()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_userInterfaceStyle:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    .line 8
    .line 9
    return-object p0
.end method

.method public getViewHierarchyString(Z)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getRoot()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->buildTreeString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "<this>"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 22
    .line 23
    if-ltz v0, :cond_3

    .line 24
    .line 25
    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 26
    .line 27
    invoke-interface {p0, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-static {v2}, LGj/a;->q(C)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    invoke-interface {p0, p1, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    if-gez v1, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move v0, v1

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    :goto_1
    const-string p0, ""

    .line 50
    .line 51
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public getWindow()Lcom/apple/mediaservices/amskit/webcontainers/IWindow;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->window:Lcom/apple/mediaservices/amskit/webcontainers/IWindow;

    .line 2
    .line 3
    return-object p0
.end method

.method public final iterateChildren()LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$iterateChildren$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$iterateChildren$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LFj/l;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LFj/l;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public present(Lcom/apple/mediaservices/amskit/webcontainers/IView;Z)V
    .locals 1

    .line 1
    const-string v0, "subview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v0, LI/b0;

    .line 17
    .line 18
    xor-int/lit8 p2, p2, 0x1

    .line 19
    .line 20
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-direct {v0, p2}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v0, p2}, LI/b0;->I(Ljava/lang/Boolean;)V

    .line 30
    .line 31
    .line 32
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 33
    .line 34
    iget-object p2, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 35
    .line 36
    invoke-interface {p2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_presentedView:Lz0/t0;

    .line 40
    .line 41
    new-instance p2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;

    .line 42
    .line 43
    invoke-direct {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LI/b0;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p0, p2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    const-string p1, "Failed requirement."

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0
.end method

.method public final removeFromSuperview()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_subviews:LM0/q;

    .line 19
    .line 20
    new-instance v1, LK/n1;

    .line 21
    .line 22
    const/4 v2, 0x7

    .line 23
    invoke-direct {v1, p0, v2}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/L;

    .line 27
    .line 28
    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/L;-><init>(LK/n1;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v2}, Ljava/util/Collection;->removeIf(Ljava/util/function/Predicate;)Z

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->parent:Lz0/t0;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final setAccessibilityIdentifier(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_accessibilityIdentifier:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setAlpha-HG0u8IE(DJ)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p3, p4}, LHj/a;->u(J)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_alphaAnimation:Lz0/t0;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    move-wide v1, p1

    .line 13
    move-wide v3, p3

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$AlphaAnimation;-><init>(DJLkotlin/jvm/internal/g;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setBackgroundColor(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_backgroundColor:Lz0/t0;

    .line 11
    .line 12
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p1, "UIKitColor expected"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public final setEdgesPropagatingSafeAreaInsetsToSubviews(Ljava/util/EnumSet;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/apple/mediaservices/amskit/webcontainers/ViewRectEdges;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_edgesPropagatingSafeAreaInsetsToSubviews:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_edgesPropagatingSafeAreaInsetsToSubviews:Ljava/util/Set;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setUserInterfaceStyle(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->_userInterfaceStyle:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->debugDescription()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
