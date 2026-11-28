.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;,
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0005R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u001d\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;",
        "",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
        "initialPage",
        "<init>",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V",
        "page",
        "",
        "updateDisplayPage",
        "Lz0/t0;",
        "_displayPage",
        "Lz0/t0;",
        "Lz0/D1;",
        "displayPage",
        "Lz0/D1;",
        "getDisplayPage",
        "()Lz0/D1;",
        "Companion",
        "DisplayPage",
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

.field public static final Companion:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;


# instance fields
.field private final _displayPage:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
            ">;"
        }
    .end annotation
.end field

.field private final displayPage:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V
    .locals 1

    .line 1
    const-string v0, "initialPage"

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
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->_displayPage:Lz0/t0;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->displayPage:Lz0/D1;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final getDisplayPage()Lz0/D1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/D1<",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->displayPage:Lz0/D1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final updateDisplayPage(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V
    .locals 1

    .line 1
    const-string v0, "page"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->getCause()Ljava/lang/Throwable;

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    :goto_0
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;->_displayPage:Lz0/t0;

    .line 24
    .line 25
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
