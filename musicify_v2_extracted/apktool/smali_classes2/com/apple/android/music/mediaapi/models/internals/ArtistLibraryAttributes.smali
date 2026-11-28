.class public final Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;
.super Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\n \u0008*\u0004\u0018\u00010\u00070\u0007\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u000c\u001a\u00020\r\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\r\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u0015\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u0017\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "artist",
        "Lcom/apple/android/music/model/ArtistCollectionItem;",
        "<init>",
        "(Lcom/apple/android/music/model/ArtistCollectionItem;)V",
        "shareUrl",
        "",
        "kotlin.jvm.PlatformType",
        "getShareUrl",
        "()Ljava/lang/String;",
        "Ljava/lang/String;",
        "latestItemDateAdded",
        "",
        "getLatestItemDateAdded",
        "()J",
        "latestItemDatePlayed",
        "getLatestItemDatePlayed",
        "itemPlayCount",
        "getItemPlayCount",
        "itemCount",
        "",
        "getItemCount",
        "()I",
        "latestItemDateDownloaded",
        "getLatestItemDateDownloaded",
        "libraryItemCount",
        "getLibraryItemCount",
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
.field private final itemCount:I

.field private final itemPlayCount:J

.field private final latestItemDateAdded:J

.field private final latestItemDateDownloaded:J

.field private final latestItemDatePlayed:J

.field private final libraryItemCount:I

.field private final shareUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/ArtistCollectionItem;)V
    .locals 21

    .line 1
    const-string v0, "artist"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getCloudId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->isInLibrary()Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->isDownloaded()Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getFileSize()J

    .line 25
    .line 26
    .line 27
    move-result-wide v7

    .line 28
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getLikeState()I

    .line 29
    .line 30
    .line 31
    move-result v9

    .line 32
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getPinAction()I

    .line 33
    .line 34
    .line 35
    move-result v10

    .line 36
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v11

    .line 40
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/BaseContentItem;->getAllArtworkTokens()Ljava/util/Map;

    .line 41
    .line 42
    .line 43
    move-result-object v12

    .line 44
    const-string v0, "getAllArtworkTokens(...)"

    .line 45
    .line 46
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const/16 v19, 0x7c00

    .line 50
    .line 51
    const/16 v20, 0x0

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v13, 0x0

    .line 55
    const/4 v14, 0x0

    .line 56
    const/4 v15, 0x0

    .line 57
    const/16 v16, 0x0

    .line 58
    .line 59
    const-wide/16 v17, 0x0

    .line 60
    .line 61
    move-object/from16 v0, p0

    .line 62
    .line 63
    invoke-direct/range {v0 .. v20}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDILkotlin/jvm/internal/g;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/BaseContentItem;->getUrl()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iput-object v1, v0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->shareUrl:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getLatestItemDateAdded()Ljava/util/Date;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const-wide/16 v2, 0x0

    .line 77
    .line 78
    if-eqz v1, :cond_0

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    goto :goto_0

    .line 85
    :cond_0
    move-wide v4, v2

    .line 86
    :goto_0
    iput-wide v4, v0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->latestItemDateAdded:J

    .line 87
    .line 88
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getLatestItemDatePlayed()Ljava/util/Date;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_1

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move-wide v4, v2

    .line 100
    :goto_1
    iput-wide v4, v0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->latestItemDatePlayed:J

    .line 101
    .line 102
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getItemPlayCount()J

    .line 103
    .line 104
    .line 105
    move-result-wide v4

    .line 106
    iput-wide v4, v0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->itemPlayCount:J

    .line 107
    .line 108
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    iput v1, v0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->itemCount:I

    .line 113
    .line 114
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getLatestItemDateDownloaded()Ljava/util/Date;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_2

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 121
    .line 122
    .line 123
    move-result-wide v2

    .line 124
    :cond_2
    iput-wide v2, v0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->latestItemDateDownloaded:J

    .line 125
    .line 126
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/model/BaseContentItem;->getLibraryItemCount()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    iput v1, v0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->libraryItemCount:I

    .line 131
    .line 132
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->itemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getItemPlayCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->itemPlayCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getLatestItemDateAdded()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->latestItemDateAdded:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getLatestItemDateDownloaded()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->latestItemDateDownloaded:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getLatestItemDatePlayed()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->latestItemDatePlayed:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getLibraryItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->libraryItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getShareUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->shareUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
