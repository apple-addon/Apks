.class public final Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;
.super Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\t\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "reaction",
        "Lcom/apple/android/music/model/Reaction;",
        "<init>",
        "(Lcom/apple/android/music/model/Reaction;)V",
        "personPersistentId",
        "",
        "getPersonPersistentId",
        "()J",
        "personCloudIdentifier",
        "",
        "getPersonCloudIdentifier",
        "()Ljava/lang/String;",
        "personArtworkURL",
        "getPersonArtworkURL",
        "playlistItemPersistentId",
        "getPlaylistItemPersistentId",
        "playlistPersistentId",
        "getPlaylistPersistentId",
        "reactionDate",
        "getReactionDate",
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
.field private final personArtworkURL:Ljava/lang/String;

.field private final personCloudIdentifier:Ljava/lang/String;

.field private final personPersistentId:J

.field private final playlistItemPersistentId:J

.field private final playlistPersistentId:J

.field private final reactionDate:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/Reaction;)V
    .locals 2

    .line 1
    const-string v0, "reaction"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->getPersistentId()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(J)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/model/Reaction;->getPersonPersistentID()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->personPersistentId:J

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/model/Reaction;->getPersonCloudIdentifier()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->personCloudIdentifier:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/model/Reaction;->getPersonArtworkURL()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->personArtworkURL:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/model/Reaction;->getPlaylistItemPersistentID()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    iput-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->playlistItemPersistentId:J

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/model/Reaction;->getPlaylistPersistentID()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iput-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->playlistPersistentId:J

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/model/Reaction;->getReactionDate()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    iput-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->reactionDate:J

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final getPersonArtworkURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->personArtworkURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonCloudIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->personCloudIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->personPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistItemPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->playlistItemPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->playlistPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getReactionDate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->reactionDate:J

    .line 2
    .line 3
    return-wide v0
.end method
