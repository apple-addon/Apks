.class public final Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001BS\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00088\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;",
        "",
        "cloudAlbumId",
        "",
        "cloudPlaylistId",
        "cloudLibraryUniversalId",
        "playlistGlobalId",
        "isSmartPlaylist",
        "",
        "containerStoreId",
        "contentType",
        "",
        "playlistVersionHash",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;)V",
        "app_fuseRelease"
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
.field public static final $stable:I


# instance fields
.field public final cloudAlbumId:Ljava/lang/String;

.field public final cloudLibraryUniversalId:Ljava/lang/String;

.field public final cloudPlaylistId:Ljava/lang/String;

.field public final containerStoreId:Ljava/lang/String;

.field public final contentType:I

.field public final isSmartPlaylist:Z

.field public final playlistGlobalId:Ljava/lang/String;

.field public final playlistVersionHash:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->cloudAlbumId:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->cloudPlaylistId:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->playlistGlobalId:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->isSmartPlaylist:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->containerStoreId:Ljava/lang/String;

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->contentType:I

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/playback/queue/LibraryContainerItemInfo;->playlistVersionHash:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method
