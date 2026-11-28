.class public final Lcom/apple/android/music/model/Reaction;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010%\u001a\u00020&H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000b\u0010\u0007\"\u0004\u0008\u000c\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\u0007\"\u0004\u0008\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0011\u0010\u0007\"\u0004\u0008\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0014\u0010\u0007\"\u0004\u0008\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001d\u0010\u0019\"\u0004\u0008\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008 \u0010\u0019\"\u0004\u0008!\u0010\u001bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008#\u0010\u0019\"\u0004\u0008$\u0010\u001b\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/model/Reaction;",
        "Lcom/apple/android/music/model/BaseCollectionItemView;",
        "<init>",
        "()V",
        "persistentID",
        "",
        "getPersistentID",
        "()J",
        "setPersistentID",
        "(J)V",
        "playlistItemPersistentID",
        "getPlaylistItemPersistentID",
        "setPlaylistItemPersistentID",
        "personPersistentID",
        "getPersonPersistentID",
        "setPersonPersistentID",
        "reactionDate",
        "getReactionDate",
        "setReactionDate",
        "playlistPersistentID",
        "getPlaylistPersistentID",
        "setPlaylistPersistentID",
        "reaction",
        "",
        "getReaction",
        "()Ljava/lang/String;",
        "setReaction",
        "(Ljava/lang/String;)V",
        "personName",
        "getPersonName",
        "setPersonName",
        "personCloudIdentifier",
        "getPersonCloudIdentifier",
        "setPersonCloudIdentifier",
        "personArtworkURL",
        "getPersonArtworkURL",
        "setPersonArtworkURL",
        "getContentType",
        "",
        "SV_DataModel_release"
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
.field private persistentID:J

.field private personArtworkURL:Ljava/lang/String;

.field private personCloudIdentifier:Ljava/lang/String;

.field private personName:Ljava/lang/String;

.field private personPersistentID:J

.field private playlistItemPersistentID:J

.field private playlistPersistentID:J

.field private reaction:Ljava/lang/String;

.field private reactionDate:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x35

    .line 2
    .line 3
    return p0
.end method

.method public final getPersistentID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/Reaction;->persistentID:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPersonArtworkURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Reaction;->personArtworkURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonCloudIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Reaction;->personCloudIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Reaction;->personName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonPersistentID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/Reaction;->personPersistentID:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistItemPersistentID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/Reaction;->playlistItemPersistentID:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistPersistentID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/Reaction;->playlistPersistentID:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getReaction()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Reaction;->reaction:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReactionDate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/Reaction;->reactionDate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final setPersistentID(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/Reaction;->persistentID:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPersonArtworkURL(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Reaction;->personArtworkURL:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPersonCloudIdentifier(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Reaction;->personCloudIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPersonName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Reaction;->personName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPersonPersistentID(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/Reaction;->personPersistentID:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistItemPersistentID(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/Reaction;->playlistItemPersistentID:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistPersistentID(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/Reaction;->playlistPersistentID:J

    .line 2
    .line 3
    return-void
.end method

.method public final setReaction(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Reaction;->reaction:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setReactionDate(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/Reaction;->reactionDate:J

    .line 2
    .line 3
    return-void
.end method
