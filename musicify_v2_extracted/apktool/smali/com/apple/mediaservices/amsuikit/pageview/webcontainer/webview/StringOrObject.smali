.class public abstract Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$Companion;,
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;,
        Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0011B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u001b\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0002\u0010\u0008J\'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u0082\u0001\u0002\u0014\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;Lek/b;Ldk/e;)V",
        "Companion",
        "StringValue",
        "ObjectValue",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;",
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
.field private static final $cachedSerializer$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final $stable:I

.field public static final Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$Companion;

    .line 8
    .line 9
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 10
    .line 11
    new-instance v1, LRb/f;

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    invoke-direct {v1, v2}, LRb/f;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;->$cachedSerializer$delegate:Lai/k;

    .line 22
    .line 23
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILfk/k0;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;-><init>()V

    return-void
.end method

.method private static final _init_$_anonymous_()Lbk/c;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    new-instance v3, Lbk/g;

    .line 5
    .line 6
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 7
    .line 8
    const-class v5, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;

    .line 9
    .line 10
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    const-class v6, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;

    .line 15
    .line 16
    invoke-virtual {v4, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    const-class v7, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue;

    .line 21
    .line 22
    invoke-virtual {v4, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    new-array v7, v1, [Lvi/d;

    .line 27
    .line 28
    aput-object v6, v7, v2

    .line 29
    .line 30
    aput-object v4, v7, v0

    .line 31
    .line 32
    new-array v1, v1, [Lbk/c;

    .line 33
    .line 34
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue$$serializer;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue$$serializer;

    .line 35
    .line 36
    aput-object v4, v1, v2

    .line 37
    .line 38
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue$$serializer;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$StringValue$$serializer;

    .line 39
    .line 40
    aput-object v4, v1, v0

    .line 41
    .line 42
    new-array v0, v2, [Ljava/lang/annotation/Annotation;

    .line 43
    .line 44
    invoke-direct {v3, v5, v7, v1, v0}, Lbk/g;-><init>(Lvi/d;[Lvi/d;[Lbk/c;[Ljava/lang/annotation/Annotation;)V

    .line 45
    .line 46
    .line 47
    return-object v3
.end method

.method public static synthetic a()Lbk/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;->_init_$_anonymous_()Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$get$cachedSerializer$delegate$cp()Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;->$cachedSerializer$delegate:Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;Lek/b;Ldk/e;)V
    .locals 0

    .line 1
    return-void
.end method
