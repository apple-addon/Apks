.class public final Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0008\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0008J \u0010\u000b\u001a\u00020\u00002\u0010\u0008\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000cJ\u0013\u0010\r\u001a\u00020\u000e2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;",
        "",
        "assets",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;",
        "<init>",
        "([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)V",
        "getAssets",
        "()[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;",
        "[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;",
        "component1",
        "copy",
        "([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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


# instance fields
.field private final assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;-><init>([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    return-void
.end method

.method public synthetic constructor <init>([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;-><init>([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->copy([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;-><init>([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final getAssets()[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;->assets:[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "PlayAssetResult(assets="

    .line 8
    .line 9
    const-string v1, ")"

    .line 10
    .line 11
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
