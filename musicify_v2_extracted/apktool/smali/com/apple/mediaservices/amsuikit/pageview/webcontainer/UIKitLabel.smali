.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/ILabel;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u001a\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000bR+\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012*\u0004\u0008\u0013\u0010\u0014R+\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c8V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019*\u0004\u0008\u001a\u0010\u0014\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;",
        "<init>",
        "()V",
        "",
        "Render",
        "(Lz0/n;I)V",
        "Lz0/t0;",
        "",
        "_text",
        "Lz0/t0;",
        "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
        "_textAlignment",
        "<set-?>",
        "getText",
        "()Ljava/lang/String;",
        "setText",
        "(Ljava/lang/String;)V",
        "getText$delegate",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;)Ljava/lang/Object;",
        "text",
        "getTextAlignment",
        "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
        "setTextAlignment",
        "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V",
        "getTextAlignment$delegate",
        "textAlignment",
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
.field private final _text:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _textAlignment:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitControl;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_text:Lz0/t0;

    .line 11
    .line 12
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;->Natural:Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 13
    .line 14
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_textAlignment:Lz0/t0;

    .line 19
    .line 20
    return-void
.end method

.method private static final Render$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;ILz0/n;I)Lkotlin/Unit;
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
    invoke-virtual {p0, p2, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->Render(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static getText$delegate(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_text:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method private static getTextAlignment$delegate(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_textAlignment:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->Render$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;ILz0/n;I)Lkotlin/Unit;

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
    const v0, -0x50b1af81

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
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel$Render$1;

    .line 42
    .line 43
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel$Render$1;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;)V

    .line 44
    .line 45
    .line 46
    const v1, 0x40a08ea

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
    new-instance p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/u;

    .line 73
    .line 74
    invoke-direct {p1, v1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/u;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;I)V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 78
    .line 79
    :cond_4
    return-void
.end method

.method public getText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_text:Lz0/t0;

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

.method public getTextAlignment()Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_textAlignment:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;

    .line 8
    .line 9
    return-object p0
.end method

.method public setText(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_text:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setTextAlignment(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;->_textAlignment:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
