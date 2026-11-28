.class final Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0008\u000c\u0008\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0017\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "Lkotlin/Function1;",
        "",
        "",
        "onClose",
        "<init>",
        "(Loi/l;)V",
        "animated",
        "dismiss",
        "(Z)V",
        "Render",
        "(Lz0/n;I)V",
        "Loi/l;",
        "getOnClose",
        "()Loi/l;",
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


# instance fields
.field private final onClose:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onClose"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x7

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v1, p0

    .line 12
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v1, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;->onClose:Loi/l;

    .line 16
    .line 17
    return-void
.end method

.method private static final Render$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;ILz0/n;I)Lkotlin/Unit;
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
    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;->Render(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;->Render$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public Render(Lz0/n;I)V
    .locals 2

    .line 1
    const v0, -0x48db1545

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
    goto :goto_4

    .line 40
    :cond_3
    :goto_2
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getPresentedView$AMSUIKit_release()Lz0/D1;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$PresentedView;->getView()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_3

    .line 57
    :cond_4
    const/4 v0, 0x0

    .line 58
    :goto_3
    if-nez v0, :cond_5

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_5
    const/4 v1, 0x0

    .line 62
    invoke-virtual {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->Render(Lz0/n;I)V

    .line 63
    .line 64
    .line 65
    :goto_4
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_6

    .line 70
    .line 71
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/a;

    .line 72
    .line 73
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/a;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;I)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 77
    .line 78
    :cond_6
    return-void
.end method

.method public dismiss(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;->onClose:Loi/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final getOnClose()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;->onClose:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method
