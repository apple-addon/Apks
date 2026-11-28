.class public abstract Lcom/apple/android/music/storeapi/model/content/ContentItem;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0008\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\u0007R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u0007R\u0014\u0010\u000c\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u0007R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/content/ContentItem;",
        "",
        "<init>",
        "()V",
        "id",
        "",
        "getId",
        "()Ljava/lang/String;",
        "kind",
        "getKind",
        "name",
        "getName",
        "url",
        "getUrl",
        "artwork",
        "Lcom/apple/android/music/storeapi/model/content/Artwork;",
        "getArtwork",
        "()Lcom/apple/android/music/storeapi/model/content/Artwork;",
        "Lcom/apple/android/music/storeapi/model/content/AlbumItem;",
        "Lcom/apple/android/music/storeapi/model/content/PlaylistItem;",
        "Lcom/apple/android/music/storeapi/model/content/RadioStationItem;",
        "Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;",
        "Lcom/apple/android/music/storeapi/model/content/UnknownContentItem;",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/content/ContentItem;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract getArtwork()Lcom/apple/android/music/storeapi/model/content/Artwork;
.end method

.method public abstract getId()Ljava/lang/String;
.end method

.method public abstract getKind()Ljava/lang/String;
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract getUrl()Ljava/lang/String;
.end method
