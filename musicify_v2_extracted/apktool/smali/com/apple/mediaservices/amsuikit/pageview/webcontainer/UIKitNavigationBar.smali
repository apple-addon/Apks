.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;,
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001SB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00062\u0010\u0010\u0008\u001a\u000c\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00062\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0017\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J+\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u0019H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u001cR(\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u001f\u0010!\"\u0004\u0008\"\u0010#R(\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010 \u001a\u0004\u0008%\u0010!\"\u0004\u0008&\u0010#R(\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\'0\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010 \u001a\u0004\u0008)\u0010!\"\u0004\u0008*\u0010#R(\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010 \u001a\u0004\u0008+\u0010!\"\u0004\u0008,\u0010#R(\u0010.\u001a\u0008\u0012\u0004\u0012\u00020-0\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010 \u001a\u0004\u0008/\u0010!\"\u0004\u00080\u0010#R+\u00103\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00082\u0010 \u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R+\u0010:\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00087\u0010 \u001a\u0004\u00088\u00104\"\u0004\u00089\u00106R+\u0010@\u001a\u00020\'2\u0006\u00101\u001a\u00020\'8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008;\u0010 \u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R+\u0010B\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008A\u0010 \u001a\u0004\u0008B\u00104\"\u0004\u0008C\u00106R+\u0010I\u001a\u00020-2\u0006\u00101\u001a\u00020-8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008D\u0010 \u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR#\u0010K\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020J0\u000b0\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008K\u0010 \u001a\u0004\u0008L\u0010!R#\u0010M\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020J0\u000b0\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008M\u0010 \u001a\u0004\u0008N\u0010!R+\u0010O\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00070\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008O\u0010 \u001a\u0004\u0008P\u0010!R\u001a\u0010R\u001a\u0008\u0012\u0004\u0012\u00020Q0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010 \u00a8\u0006T"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;",
        "<init>",
        "()V",
        "Lkotlin/Function0;",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;",
        "action",
        "setBackAction",
        "(Loi/a;)V",
        "",
        "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
        "items",
        "updateLeftBarButtonItems",
        "(Ljava/util/List;)V",
        "updateRightBarButtonItems",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;",
        "animation",
        "swapTo",
        "(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V",
        "Render",
        "(Lz0/n;I)V",
        "Lz0/W;",
        "scrolly",
        "Lkotlin/Function1;",
        "",
        "onHeightChange",
        "(Lz0/W;Loi/l;Lz0/n;I)V",
        "Lz0/t0;",
        "",
        "isHiddenState",
        "Lz0/t0;",
        "()Lz0/t0;",
        "setHiddenState",
        "(Lz0/t0;)V",
        "prefersLargeTitlesState",
        "getPrefersLargeTitlesState",
        "setPrefersLargeTitlesState",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "styleState",
        "getStyleState",
        "setStyleState",
        "isVisualEffectViewHiddenState",
        "setVisualEffectViewHiddenState",
        "",
        "titleState",
        "getTitleState",
        "setTitleState",
        "<set-?>",
        "isHidden$delegate",
        "isHidden",
        "()Z",
        "setHidden",
        "(Z)V",
        "prefersLargeTitles$delegate",
        "getPrefersLargeTitles",
        "setPrefersLargeTitles",
        "prefersLargeTitles",
        "style$delegate",
        "getStyle",
        "()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "setStyle",
        "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V",
        "style",
        "isVisualEffectViewHidden$delegate",
        "isVisualEffectViewHidden",
        "setVisualEffectViewHidden",
        "title$delegate",
        "getTitle",
        "()Ljava/lang/String;",
        "setTitle",
        "(Ljava/lang/String;)V",
        "title",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
        "leftItems",
        "getLeftItems",
        "rightItems",
        "getRightItems",
        "backAction",
        "getBackAction",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;",
        "navigationItemState",
        "NavigationItemState",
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
.field private final backAction:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field private final isHidden$delegate:Lz0/t0;

.field private isHiddenState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isVisualEffectViewHidden$delegate:Lz0/t0;

.field private isVisualEffectViewHiddenState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final leftItems:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;>;"
        }
    .end annotation
.end field

.field private final navigationItemState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;",
            ">;"
        }
    .end annotation
.end field

.field private final prefersLargeTitles$delegate:Lz0/t0;

.field private prefersLargeTitlesState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final rightItems:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;>;"
        }
    .end annotation
.end field

.field private final style$delegate:Lz0/t0;

.field private styleState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
            ">;"
        }
    .end annotation
.end field

.field private final title$delegate:Lz0/t0;

.field private titleState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v3, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v4, 0x7

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHiddenState:Lz0/t0;

    .line 17
    .line 18
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->prefersLargeTitlesState:Lz0/t0;

    .line 23
    .line 24
    sget-object v1, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->RoundedButtons:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 25
    .line 26
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->styleState:Lz0/t0;

    .line 31
    .line 32
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHiddenState:Lz0/t0;

    .line 37
    .line 38
    const-string p0, ""

    .line 39
    .line 40
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->titleState:Lz0/t0;

    .line 45
    .line 46
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHiddenState:Lz0/t0;

    .line 47
    .line 48
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHidden$delegate:Lz0/t0;

    .line 49
    .line 50
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->prefersLargeTitlesState:Lz0/t0;

    .line 51
    .line 52
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->prefersLargeTitles$delegate:Lz0/t0;

    .line 53
    .line 54
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->styleState:Lz0/t0;

    .line 55
    .line 56
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->style$delegate:Lz0/t0;

    .line 57
    .line 58
    iget-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHiddenState:Lz0/t0;

    .line 59
    .line 60
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHidden$delegate:Lz0/t0;

    .line 61
    .line 62
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->title$delegate:Lz0/t0;

    .line 63
    .line 64
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 65
    .line 66
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iput-object v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->leftItems:Lz0/t0;

    .line 71
    .line 72
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->rightItems:Lz0/t0;

    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->backAction:Lz0/t0;

    .line 84
    .line 85
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;

    .line 86
    .line 87
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;

    .line 88
    .line 89
    invoke-direct {v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    sget-object v2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;

    .line 97
    .line 98
    invoke-direct {p0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;-><init>(Lz0/t0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)V

    .line 99
    .line 100
    .line 101
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    iput-object p0, v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->navigationItemState:Lz0/t0;

    .line 106
    .line 107
    return-void
.end method

.method private static final Render$lambda$4$lambda$3(I)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final Render$lambda$5(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;ILz0/n;I)Lkotlin/Unit;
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
    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final Render$lambda$6(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    invoke-virtual {p0, p1, p2, p4, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render(Lz0/W;Loi/l;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final Render$lambda$7(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    invoke-virtual {p0, p1, p2, p4, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render(Lz0/W;Loi/l;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render$lambda$7(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render$lambda$4$lambda$3(I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render$lambda$5(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render$lambda$6(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final Render(Lz0/W;Loi/l;Lz0/n;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/W;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string v0, "scrolly"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onHeightChange"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x95e0061

    .line 18
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object p3

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual {p3}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    .line 19
    :cond_6
    invoke-virtual {p3}, Lz0/q;->I()V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move p0, p4

    goto :goto_5

    :cond_7
    :goto_4
    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0xe

    .line 20
    invoke-virtual {p0, p3, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->TrackLifecycle(Lz0/n;I)V

    .line 21
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHidden()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    move-result-object p3

    if-eqz p3, :cond_9

    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V

    .line 22
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    return-void

    :cond_8
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move p0, p4

    .line 23
    iget-object p1, v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->navigationItemState:Lz0/t0;

    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;

    .line 24
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;->getAnimationSpec()Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    move-result-object v4

    .line 25
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;->getInternalState()Lz0/t0;

    move-result-object p1

    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    .line 26
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getUserInterfaceStyle()Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    move-result-object p2

    move-object v6, v1

    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;

    move-object v5, v3

    move-object v3, v2

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$Render$5;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;Lz0/W;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V

    move-object p1, v1

    move-object v2, v3

    move-object v3, v5

    move-object v1, v6

    const p4, 0x37021b2c

    const/4 v0, 0x1

    invoke-static {p4, v0, p1, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object p1

    const/16 p4, 0x30

    invoke-static {p2, p1, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->WebContainerViewTheme(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V

    :goto_5
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    move-result-object p1

    if-eqz p1, :cond_9

    new-instance p2, LW/J;

    invoke-direct {p2, v1, v2, v3, p0}, LW/J;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;I)V

    .line 27
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    :cond_9
    return-void
.end method

.method public Render(Lz0/n;I)V
    .locals 5

    const v0, 0x4699255f

    .line 1
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object p1

    and-int/lit8 v0, p2, 0x6

    const/4 v1, 0x2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p2

    goto :goto_1

    :cond_1
    move v0, p2

    :goto_1
    and-int/lit8 v2, v0, 0x3

    if-ne v2, v1, :cond_3

    invoke-virtual {p1}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    .line 2
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    goto :goto_3

    :cond_3
    :goto_2
    const v1, 0x6e3c21fe

    invoke-virtual {p1, v1}, Lz0/q;->P(I)V

    .line 3
    invoke-virtual {p1}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v2

    .line 4
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, v3, :cond_4

    .line 5
    new-instance v2, Lz0/z0;

    const/4 v4, 0x0

    invoke-direct {v2, v4}, Lz0/z0;-><init>(F)V

    .line 6
    invoke-virtual {p1, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 7
    :cond_4
    check-cast v2, Lz0/q0;

    const/4 v4, 0x0

    .line 8
    invoke-static {v1, p1, v4}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_5

    .line 9
    new-instance v1, LSa/C;

    const/4 v3, 0x6

    invoke-direct {v1, v3}, LSa/C;-><init>(I)V

    .line 10
    invoke-virtual {p1, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 11
    :cond_5
    check-cast v1, Loi/l;

    .line 12
    invoke-virtual {p1, v4}, Lz0/q;->Y(Z)V

    shl-int/lit8 v0, v0, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x36

    .line 13
    invoke-virtual {p0, v2, v1, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->Render(Lz0/W;Loi/l;Lz0/n;I)V

    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    move-result-object p1

    if-eqz p1, :cond_6

    new-instance v0, LSb/C1;

    invoke-direct {v0, p0, p2}, LSb/C1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;I)V

    .line 14
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    :cond_6
    return-void
.end method

.method public final getBackAction()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->backAction:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLeftItems()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->leftItems:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPrefersLargeTitles()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->prefersLargeTitles$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getPrefersLargeTitlesState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->prefersLargeTitlesState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRightItems()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->rightItems:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStyle()Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->style$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getStyleState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->styleState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->title$delegate:Lz0/t0;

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

.method public final getTitleState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->titleState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public isHidden()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHidden$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isHiddenState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHiddenState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public isVisualEffectViewHidden()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHidden$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final isVisualEffectViewHiddenState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHiddenState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public setBackAction(Loi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->backAction:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setHidden(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHidden$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setHiddenState(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isHiddenState:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method

.method public setPrefersLargeTitles(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->prefersLargeTitles$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setPrefersLargeTitlesState(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->prefersLargeTitlesState:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method

.method public setStyle(Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->style$delegate:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setStyleState(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->styleState:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->title$delegate:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTitleState(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->titleState:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method

.method public setVisualEffectViewHidden(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHidden$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setVisualEffectViewHiddenState(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->isVisualEffectViewHiddenState:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method

.method public swapTo(Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;)V
    .locals 3

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    aget p1, v0, p1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p1, v0, :cond_2

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    if-ne p1, v0, :cond_0

    .line 25
    .line 26
    sget-object p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p0, Lai/n;

    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    sget-object p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    sget-object p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;

    .line 39
    .line 40
    :goto_0
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->navigationItemState:Lz0/t0;

    .line 41
    .line 42
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;->getInternalState()Lz0/t0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->navigationItemState:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;->getInternalState()Lz0/t0;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;

    .line 69
    .line 70
    invoke-interface {v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState;->freeze()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Frozen;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->navigationItemState:Lz0/t0;

    .line 78
    .line 79
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;

    .line 80
    .line 81
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;

    .line 82
    .line 83
    invoke-direct {v2, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarInternalState$Live;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-direct {v1, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar$NavigationItemState;-><init>(Lz0/t0;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public updateLeftBarButtonItems(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    const/16 v1, 0xa

    .line 11
    .line 12
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;

    .line 34
    .line 35
    const-string v2, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem"

    .line 36
    .line 37
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    .line 41
    .line 42
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->leftItems:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public updateRightBarButtonItems(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    const/16 v1, 0xa

    .line 11
    .line 12
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/apple/mediaservices/amskit/webcontainers/IBarButtonItem;

    .line 34
    .line 35
    const-string v2, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitBarButtonItem"

    .line 36
    .line 37
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    .line 41
    .line 42
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->rightItems:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
