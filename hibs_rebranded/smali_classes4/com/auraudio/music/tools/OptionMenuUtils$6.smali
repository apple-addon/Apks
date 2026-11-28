.class Lcom/auraudio/music/tools/OptionMenuUtils$6;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->initMediaListInPlaylistInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field final synthetic val$playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$6;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$6;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$6;->val$playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$100()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$6;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$200(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "tag-d  optionMenuUtils 1-18 create the relative M3u Playlist file songpath conut: "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$6;->val$context:Landroid/content/Context;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$6;->val$playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$300(Landroid/content/Context;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    invoke-static {p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$102(Z)Z

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method
