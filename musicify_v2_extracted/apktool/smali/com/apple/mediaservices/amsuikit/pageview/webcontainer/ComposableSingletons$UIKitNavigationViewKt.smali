.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;

.field private static lambda$61065285:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt$lambda$61065285$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt$lambda$61065285$1;

    .line 9
    .line 10
    new-instance v1, LH0/h;

    .line 11
    .line 12
    const v2, 0x3a3c845

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;->lambda$61065285:Loi/q;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getLambda$61065285$AMSUIKit_release()Loi/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/q<",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$ViewState;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationViewKt;->lambda$61065285:Loi/q;

    .line 2
    .line 3
    return-object p0
.end method
