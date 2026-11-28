.class public final Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0013\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B%\u0008\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\nJ\'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0003\u0010\u0014\u0012\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0005\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;",
        "Ljava/io/Serializable;",
        "Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;",
        "shareAsset",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/internals/ShareAsset;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;",
        "getShareAsset",
        "()Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;",
        "setShareAsset",
        "getShareAsset$annotations",
        "()V",
        "Companion",
        "$serializer",
        "SV_MediaApi_release"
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$Companion;


# instance fields
.field private shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->Companion:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;-><init>(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/internals/ShareAsset;Lfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    return-void

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;-><init>(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;)V

    return-void
.end method

.method public static synthetic getShareAsset$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/ShareAsset$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset$$serializer;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method


# virtual methods
.method public final getShareAsset()Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setShareAsset(Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;->shareAsset:Lcom/apple/android/music/mediaapi/models/internals/ShareAsset;

    .line 2
    .line 3
    return-void
.end method
