.class public final Lcom/apple/android/music/mediaapi/models/internals/ComposerLibraryAttributes;
.super Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\n \u0008*\u0004\u0018\u00010\u00070\u0007\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/ComposerLibraryAttributes;",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "composer",
        "Lcom/apple/android/music/model/Composer;",
        "<init>",
        "(Lcom/apple/android/music/model/Composer;)V",
        "shareUrl",
        "",
        "kotlin.jvm.PlatformType",
        "getShareUrl",
        "()Ljava/lang/String;",
        "Ljava/lang/String;",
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
.field private final shareUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/Composer;)V
    .locals 23

    .line 1
    const-string v0, "composer"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 13
    .line 14
    .line 15
    move-result v7

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 17
    .line 18
    .line 19
    move-result v8

    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->getFileSize()J

    .line 21
    .line 22
    .line 23
    move-result-wide v9

    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getLikeState()I

    .line 25
    .line 26
    .line 27
    move-result v11

    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v13

    .line 32
    const/16 v21, 0x7e00

    .line 33
    .line 34
    const/16 v22, 0x0

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v12, 0x0

    .line 39
    const/4 v14, 0x0

    .line 40
    const/4 v15, 0x0

    .line 41
    const/16 v16, 0x0

    .line 42
    .line 43
    const/16 v17, 0x0

    .line 44
    .line 45
    const/16 v18, 0x0

    .line 46
    .line 47
    const-wide/16 v19, 0x0

    .line 48
    .line 49
    move-object/from16 v2, p0

    .line 50
    .line 51
    invoke-direct/range {v2 .. v22}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(JLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDILkotlin/jvm/internal/g;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getUrl()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, v2, Lcom/apple/android/music/mediaapi/models/internals/ComposerLibraryAttributes;->shareUrl:Ljava/lang/String;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final getShareUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ComposerLibraryAttributes;->shareUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
