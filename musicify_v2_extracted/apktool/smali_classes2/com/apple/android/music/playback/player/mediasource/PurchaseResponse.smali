.class public final Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;,
        Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;,
        Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 #2\u00020\u0001:\u0003#$%B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0007J\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0012J\u0006\u0010\u001a\u001a\u00020\u0007J\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u001cJ\u0006\u0010\u001d\u001a\u00020\u000cJ\u0006\u0010\u001e\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bJ\u0016\u0010 \u001a\u0004\u0018\u00010!2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001cR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000cX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;",
        "",
        "<init>",
        "()V",
        "_error",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;",
        "_cancelsPurchaseBatch",
        "",
        "_isPartial",
        "_invalidateURLBags",
        "_metrics",
        "",
        "",
        "_items",
        "",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;",
        "_itemErrors",
        "",
        "",
        "_didRequestPermission",
        "_permissionRequestIdentifier",
        "cancelsPurchaseBatch",
        "didRequestPermission",
        "error",
        "errorForItemIdentifier",
        "itemIdentifier",
        "isPartial",
        "items",
        "",
        "permissionRequestIdentifier",
        "shouldInvalidateURLBags",
        "metrics",
        "assetForFlavor",
        "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;",
        "desiredFlavorTypes",
        "Companion",
        "ErrorCode",
        "StoreErrorCondition",
        "SV_MediaPlayback_fuseRelease"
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
.field public static final Companion:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

.field private static final TAG:Ljava/lang/String; = "PurchaseResponse"


# instance fields
.field private _cancelsPurchaseBatch:Z

.field private _didRequestPermission:Z

.field private _error:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

.field private _invalidateURLBags:Z

.field private _isPartial:Z

.field private final _itemErrors:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;",
            ">;"
        }
    .end annotation
.end field

.field private final _items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;",
            ">;"
        }
    .end annotation
.end field

.field private _metrics:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private _permissionRequestIdentifier:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->Companion:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_items:Ljava/util/List;

    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_itemErrors:Ljava/util/Map;

    .line 5
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_permissionRequestIdentifier:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;-><init>()V

    return-void
.end method

.method public static final synthetic access$get_cancelsPurchaseBatch$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_cancelsPurchaseBatch:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$get_items$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_items:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$set_cancelsPurchaseBatch$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_cancelsPurchaseBatch:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$set_didRequestPermission$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_didRequestPermission:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$set_error$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_error:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$set_invalidateURLBags$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_invalidateURLBags:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$set_isPartial$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_isPartial:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$set_metrics$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Ljava/util/Map;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_metrics:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$set_permissionRequestIdentifier$p(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_permissionRequestIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final assetForFlavor(Ljava/util/List;)Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;"
        }
    .end annotation

    .line 1
    const-string v0, "desiredFlavorTypes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_items:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->assetForFlavor(Ljava/lang/String;)Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->assets()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 50
    .line 51
    return-object p0
.end method

.method public final cancelsPurchaseBatch()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_cancelsPurchaseBatch:Z

    .line 2
    .line 3
    return p0
.end method

.method public final didRequestPermission()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_didRequestPermission:Z

    .line 2
    .line 3
    return p0
.end method

.method public final error()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_error:Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 2
    .line 3
    return-object p0
.end method

.method public final errorForItemIdentifier(J)Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_itemErrors:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;

    .line 12
    .line 13
    return-object p0
.end method

.method public final isPartial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_isPartial:Z

    .line 2
    .line 3
    return p0
.end method

.method public final items()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_items:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final metrics()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_metrics:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final permissionRequestIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_permissionRequestIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final shouldInvalidateURLBags()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;->_invalidateURLBags:Z

    .line 2
    .line 3
    return p0
.end method
