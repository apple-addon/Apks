.class public final Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000c\u0010\u0008\"\u0004\u0008\r\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001b\u0010\u001d\"\u0004\u0008\u001e\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;",
        "",
        "<init>",
        "()V",
        "collaborators",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getCollaborators",
        "()Ljava/util/List;",
        "setCollaborators",
        "(Ljava/util/List;)V",
        "pendingInvitees",
        "getPendingInvitees",
        "setPendingInvitees",
        "collabUrl",
        "",
        "getCollabUrl",
        "()Ljava/lang/String;",
        "setCollabUrl",
        "(Ljava/lang/String;)V",
        "playlistPid",
        "",
        "getPlaylistPid",
        "()Ljava/lang/Long;",
        "setPlaylistPid",
        "(Ljava/lang/Long;)V",
        "Ljava/lang/Long;",
        "isWaitingToJoin",
        "",
        "()Z",
        "setWaitingToJoin",
        "(Z)V",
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
.field private collabUrl:Ljava/lang/String;

.field private collaborators:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private isWaitingToJoin:Z

.field private pendingInvitees:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private playlistPid:Ljava/lang/Long;


# direct methods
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
.method public final getCollabUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->collabUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCollaborators()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->collaborators:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPendingInvitees()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->pendingInvitees:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistPid()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->playlistPid:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isWaitingToJoin()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->isWaitingToJoin:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setCollabUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->collabUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setCollaborators(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->collaborators:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setPendingInvitees(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->pendingInvitees:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistPid(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->playlistPid:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setWaitingToJoin(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;->isWaitingToJoin:Z

    .line 2
    .line 3
    return-void
.end method
