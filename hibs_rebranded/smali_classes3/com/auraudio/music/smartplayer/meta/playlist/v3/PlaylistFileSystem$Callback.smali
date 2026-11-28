.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Callback"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;-><init>()V

    return-void
.end method


# virtual methods
.method public fileClosed(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->access$200()Ljava/util/HashMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method
