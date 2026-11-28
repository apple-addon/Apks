.class Lcom/auraudio/music/tools/AudioOptionTool$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool;

.field final synthetic val$from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

.field final synthetic val$indexes:Ljava/util/List;

.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$orgList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field final synthetic val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$indexes:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$orgList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$mContext:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public callback(Landroid/util/SparseArray;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$indexes:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 33
    .line 34
    if-nez v3, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {v3}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->isOnlineSourcePlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$indexes:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {p1, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$orgList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 59
    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-lez p1, :cond_3

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$orgList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 75
    .line 76
    iget-object v2, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$indexes:Ljava/util/List;

    .line 77
    .line 78
    new-instance v3, Lcom/auraudio/music/tools/AudioOptionTool$8$1;

    .line 79
    .line 80
    new-instance v4, Ljava/lang/ref/WeakReference;

    .line 81
    .line 82
    iget-object v5, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$mContext:Landroid/content/Context;

    .line 83
    .line 84
    check-cast v5, Landroid/app/Activity;

    .line 85
    .line 86
    invoke-direct {v4, v5}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v5, p0, Lcom/auraudio/music/tools/AudioOptionTool$8;->val$from:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 90
    .line 91
    invoke-direct {v3, p0, v4, v5}, Lcom/auraudio/music/tools/AudioOptionTool$8$1;-><init>(Lcom/auraudio/music/tools/AudioOptionTool$8;Ljava/lang/ref/WeakReference;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p1, v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    return-void
.end method
