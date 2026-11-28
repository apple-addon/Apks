.class public final Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/models/RecordLabel;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\'\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\u0010\u0005\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u00030\u0006\"\u0004\u0018\u00010\u0003H\u0016\u00a2\u0006\u0002\u0010\u0007J\n\u0010\u0008\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016J\u0008\u0010\u000b\u001a\u00020\u000cH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016\u00a8\u0006\u000e"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1",
        "Lcom/apple/android/music/model/BaseCollectionItemView;",
        "getTitle",
        "",
        "getImageUrlWithEditorialType",
        "types",
        "",
        "([Ljava/lang/String;)Ljava/lang/String;",
        "getImageUrl",
        "getSubTitle",
        "getId",
        "getContentType",
        "",
        "getUrl",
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
.field final synthetic $entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/RecordLabel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x2d

    .line 2
    .line 3
    return p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public varargs getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "types"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 7
    .line 8
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->BANNER_UBER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {p0, p1, v2, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/RecordLabel;->getSubtitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel$toCollectionItemView$1;->$entity:Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
