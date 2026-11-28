.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0001\u0010\u0002\" \u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\"/\u0010\u0011\u001a\u00020\u0004*\u00020\t2\u0006\u0010\n\u001a\u00020\u00048@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000e*\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "",
        "TAG",
        "Ljava/lang/String;",
        "Lw1/K;",
        "LV0/y;",
        "AMSViewBackgroundColorKey",
        "Lw1/K;",
        "getAMSViewBackgroundColorKey",
        "()Lw1/K;",
        "Lw1/L;",
        "<set-?>",
        "getAmsViewBackgroundColor",
        "(Lw1/L;)J",
        "setAmsViewBackgroundColor-4WTKRHQ",
        "(Lw1/L;J)V",
        "getAmsViewBackgroundColor$delegate",
        "(Lw1/L;)Ljava/lang/Object;",
        "amsViewBackgroundColor",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field static final synthetic $$delegatedProperties:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final AMSViewBackgroundColorKey:Lw1/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw1/K<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "UIKitView"


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/r;

    .line 2
    .line 3
    const-class v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;

    .line 4
    .line 5
    const-string v2, "amsViewBackgroundColor"

    .line 6
    .line 7
    const-string v3, "getAmsViewBackgroundColor(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J"

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/r;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->e(Lkotlin/jvm/internal/q;)Lvi/j;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-array v1, v4, [Lvi/l;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    aput-object v0, v1, v2

    .line 23
    .line 24
    sput-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->$$delegatedProperties:[Lvi/l;

    .line 25
    .line 26
    new-instance v0, Lw1/K;

    .line 27
    .line 28
    const-string v1, "AMSBackgroundColor"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Lw1/K;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->AMSViewBackgroundColorKey:Lw1/K;

    .line 34
    .line 35
    return-void
.end method

.method public static final getAMSViewBackgroundColorKey()Lw1/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw1/K<",
            "LV0/y;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->AMSViewBackgroundColorKey:Lw1/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getAmsViewBackgroundColor(Lw1/L;)J
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->AMSViewBackgroundColorKey:Lw1/K;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->$$delegatedProperties:[Lvi/l;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    aget-object v0, v0, v1

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object p0, Lw1/H;->a:[Lvi/l;

    .line 17
    .line 18
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    .line 20
    const-string v0, "You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead"

    .line 21
    .line 22
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method private static getAmsViewBackgroundColor$delegate(Lw1/L;)Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->AMSViewBackgroundColorKey:Lw1/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final setAmsViewBackgroundColor-4WTKRHQ(Lw1/L;J)V
    .locals 3

    .line 1
    const-string v0, "$this$amsViewBackgroundColor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->AMSViewBackgroundColorKey:Lw1/K;

    .line 7
    .line 8
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitViewKt;->$$delegatedProperties:[Lvi/l;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aget-object v1, v1, v2

    .line 12
    .line 13
    new-instance v1, LV0/y;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2}, LV0/y;-><init>(J)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, v0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
