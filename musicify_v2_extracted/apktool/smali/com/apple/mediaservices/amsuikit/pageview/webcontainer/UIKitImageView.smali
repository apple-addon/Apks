.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B!\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "LV0/O;",
        "bitmap",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;",
        "backgroundColor",
        "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;",
        "frame",
        "<init>",
        "(LV0/O;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V",
        "",
        "Render",
        "(Lz0/n;I)V",
        "LV0/O;",
        "getBitmap",
        "()LV0/O;",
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
.field private final bitmap:LV0/O;


# direct methods
.method public constructor <init>(LV0/O;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V
    .locals 7

    .line 1
    const-string v0, "backgroundColor"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "frame"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-object v2, p2

    .line 16
    move-object v3, p3

    .line 17
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;->bitmap:LV0/O;

    .line 21
    .line 22
    return-void
.end method

.method private static final Render$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;ILz0/n;I)Lkotlin/Unit;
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
    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;->Render(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;->Render$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public Render(Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x2ba15481

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    and-int/lit8 p1, p2, 0x6

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p1, v0

    .line 22
    :goto_0
    or-int/2addr p1, p2

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move p1, p2

    .line 25
    :goto_1
    and-int/lit8 v1, p1, 0x3

    .line 26
    .line 27
    if-ne v1, v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v4}, Lz0/q;->j()Z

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
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    move-object v1, p0

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    :goto_2
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;

    .line 42
    .line 43
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView$Render$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V

    .line 44
    .line 45
    .line 46
    const v1, 0x667cc8ea

    .line 47
    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    invoke-static {v1, v2, v0, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    shl-int/lit8 p1, p1, 0x6

    .line 55
    .line 56
    and-int/lit16 p1, p1, 0x380

    .line 57
    .line 58
    or-int/lit8 v5, p1, 0x30

    .line 59
    .line 60
    const/4 v6, 0x1

    .line 61
    const/4 v2, 0x0

    .line 62
    move-object v1, p0

    .line 63
    invoke-virtual/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderFrame(LO0/i;Loi/p;Lz0/n;II)V

    .line 64
    .line 65
    .line 66
    :goto_3
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-eqz p0, :cond_4

    .line 71
    .line 72
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/t;

    .line 73
    .line 74
    invoke-direct {p1, v1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/t;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;I)V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 78
    .line 79
    :cond_4
    return-void
.end method

.method public final getBitmap()LV0/O;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;->bitmap:LV0/O;

    .line 2
    .line 3
    return-object p0
.end method
