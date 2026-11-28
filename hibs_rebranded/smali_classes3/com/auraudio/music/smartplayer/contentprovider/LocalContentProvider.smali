.class public Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;


# static fields
.field public static final ALBUM:I = 0x1

.field public static final ALLSONG:I = 0x4

.field public static final ARTIST:I = 0x0

.field public static final ARTIST_ALBUM:I = 0x15

.field public static final Audio:I = 0x8

.field public static final Audio_list:I = 0xe

.field public static final Bcs:I = 0xc

.field public static final DLNA:I = 0xa

.field public static final DropBox:I = 0xb

.field public static final FAV:I = 0xf

.field public static final FILE:I = 0x5

.field public static final LAN:I = 0x7

.field public static final NETDISK:I = 0x13

.field public static final NO_SONG_LAYOUT:I = 0x9

.field public static final OFTEN_PLAY:I = 0x10

.field public static final ONLINE:I = 0x12

.field public static final PLAYLIST_SEARCH:Ljava/lang/String; = "SearchSong"

.field public static final RECENT_FILE:I = 0x18

.field public static final RECENT_PLAY:I = 0x11

.field public static final SEARCH_SONG:I = 0xd

.field public static final SHARE:I = 0x14

.field public static final SONGLIST:I = 0x3

.field public static final STYLE:I = 0x2

.field public static final STYLE_ALBUM:I = 0x16

.field public static final UPDATE_SONG_AND_TITLE:I = 0x6

.field public static final WAIT_PLAYSONG_LIST:I = 0x17

.field public static albumUri:Landroid/net/Uri;

.field public static artistUri:Landroid/net/Uri;

.field public static audioUri:Landroid/net/Uri;

.field static list_DefaultUnknownName:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static newplaylistUri:Landroid/net/Uri;

.field public static styleUri:Landroid/net/Uri;

.field public static unknowName:Ljava/lang/String;


# instance fields
.field private mContext:Landroid/content/Context;

.field private mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "content://com.auraudio.music/audioitem"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->audioUri:Landroid/net/Uri;

    .line 8
    .line 9
    const-string v0, "content://com.auraudio.music/album"

    .line 10
    .line 11
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->albumUri:Landroid/net/Uri;

    .line 16
    .line 17
    const-string v0, "content://com.auraudio.music/artist"

    .line 18
    .line 19
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->artistUri:Landroid/net/Uri;

    .line 24
    .line 25
    const-string v0, "content://com.auraudio.music/newplaylist"

    .line 26
    .line 27
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->newplaylistUri:Landroid/net/Uri;

    .line 32
    .line 33
    const-string v0, "content://com.auraudio.music/style"

    .line 34
    .line 35
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->styleUri:Landroid/net/Uri;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sput-object p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->unknowName:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->lambda$checkAddToPlaylist$1(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;Ljava/lang/Integer;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->checkAddToPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addToPlaylistBatch(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    if-eqz p3, :cond_3

    .line 6
    .line 7
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/16 v1, 0x7530

    .line 20
    .line 21
    if-ge v0, v1, :cond_2

    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2, p6}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 26
    .line 27
    .line 28
    if-nez p4, :cond_1

    .line 29
    .line 30
    if-nez p5, :cond_1

    .line 31
    .line 32
    invoke-static {p1, p3, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {p1, p3, p4, p5, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    add-int/lit16 v0, v0, 0x1387

    .line 45
    .line 46
    div-int/lit16 v0, v0, 0x1388

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-static {v1, v0}, Lja/B;->range(II)Lja/B;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v2, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$7;

    .line 54
    .line 55
    invoke-direct {v2, p0, p3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$7;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v8, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;

    .line 63
    .line 64
    move-object v2, v8

    .line 65
    move-object v3, p0

    .line 66
    move-object v4, p2

    .line 67
    move-object v5, p4

    .line 68
    move-object v6, p5

    .line 69
    move-object v7, p1

    .line 70
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$6;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v8}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    new-instance p4, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$5;

    .line 82
    .line 83
    invoke-direct {p4, p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$5;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, p2, p4}, Lja/B;->scan(Ljava/lang/Object;Lra/c;)Lja/B;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    new-instance p2, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$4;

    .line 107
    .line 108
    invoke-direct {p2, p0, p6, p3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$4;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;Ljava/util/List;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p2}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const/4 p2, 0x1

    .line 116
    invoke-virtual {p1, p2}, Lja/B;->takeLast(I)Lja/B;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    new-instance p2, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$2;

    .line 121
    .line 122
    invoke-direct {p2, p0, p6}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$2;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 123
    .line 124
    .line 125
    new-instance p3, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$3;

    .line 126
    .line 127
    invoke-direct {p3, p0, p6}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$3;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p2, p3}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 131
    .line 132
    .line 133
    :goto_0
    return-void

    .line 134
    :cond_3
    :goto_1
    const/4 p1, -0x1

    .line 135
    invoke-interface {p6, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Ljava/lang/Integer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->lambda$checkAddToPlaylist$0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method private checkAddToPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/b;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/b;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Lcom/auraudio/music/smartplayer/contentprovider/c;

    .line 40
    .line 41
    invoke-direct {p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/c;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    :goto_0
    const/4 p1, -0x2

    .line 49
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public static checkIsDefaultUnknownName(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getDefaultUnknownName(Landroid/content/Context;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method private createAllSongPlaylist(Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getDefaultPlaylistName(I)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createPath(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    return-object v1
.end method

.method private static getAlbumListForArtsit(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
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
    filled-new-array {p1}, [Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->audioUri:Landroid/net/Uri;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const-string v4, "Artist=?COLLATE NOCASE  group by Album COLLATE NOCASE"

    .line 18
    .line 19
    const-string v6, "disk_no,track_no,Path,Ascii_FileName"

    .line 20
    .line 21
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->isAfterLast()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    const-string p1, "Album"

    .line 35
    .line 36
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-object v0
.end method

.method private static getAlbumListForStyle(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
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
    filled-new-array {p1}, [Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->audioUri:Landroid/net/Uri;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const-string v4, "Style=?COLLATE NOCASE  group by Album COLLATE NOCASE"

    .line 18
    .line 19
    const-string v6, "disk_no,track_no,Path,Ascii_FileName"

    .line 20
    .line 21
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->isAfterLast()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    const-string p1, "Album"

    .line 35
    .line 36
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-object v0
.end method

.method public static getAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 3
    const-string v0, "Album"

    const/4 v1, 0x1

    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getSingleTypePlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method private getAllAudioCursorInfo()Lcom/auraudio/music/smartplayer/utils/CursorInfo;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->audioUri:Landroid/net/Uri;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_uri(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "Ascii_Name ASC"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_sortOrder(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method private getAllPlaylistPersist(Landroid/content/Context;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAllPersist()Ljava/util/List;

    move-result-object p1

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getFavPlaylistName()Ljava/lang/String;

    move-result-object v1

    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v3

    const-string v4, "|.JiShiHouBo.|"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    .line 11
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public static getArtistAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 6

    .line 1
    const-string v3, "Artist"

    .line 2
    .line 3
    const-string v5, "Album"

    .line 4
    .line 5
    const/16 v1, 0x15

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v4, p2

    .line 10
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getTwoTypePlaylist(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static getArtistPlaylist(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 3
    const-string v0, "Artist"

    const/4 v1, 0x0

    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getSingleTypePlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static getDefaultPlaylistName(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/16 v0, 0xd

    .line 5
    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    const-string p0, ""

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v0, "SearchSong"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->audioUri:Landroid/net/Uri;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    :goto_0
    return-object p0
.end method

.method public static getDefaultUnknownName(Landroid/content/Context;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->list_DefaultUnknownName:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->list_DefaultUnknownName:Ljava/util/List;

    .line 11
    .line 12
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 13
    .line 14
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->list_DefaultUnknownName:Ljava/util/List;

    .line 22
    .line 23
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 24
    .line 25
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->list_DefaultUnknownName:Ljava/util/List;

    .line 33
    .line 34
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 35
    .line 36
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->list_DefaultUnknownName:Ljava/util/List;

    .line 44
    .line 45
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 46
    .line 47
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :cond_0
    sget-object p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->list_DefaultUnknownName:Ljava/util/List;

    .line 55
    .line 56
    return-object p0
.end method

.method private getMultiTypePlaylist(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/net/Uri;",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getTypeName(Landroid/content/Context;Landroid/net/Uri;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p1, v1, p3, p4}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getSingleTypePlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-object v0
.end method

.method public static getPlaylistName(ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getPlaylistName(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getSingleTypePlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    invoke-static {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getPlaylistName(ILjava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    new-instance p3, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p2, "=? COLLATE NOCASE"

    .line 20
    .line 21
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    sget-object p3, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->audioUri:Landroid/net/Uri;

    .line 29
    .line 30
    filled-new-array {p1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 35
    .line 36
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    invoke-virtual {v0, p3}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_uri(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_selection(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_selectionArgs([Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string p1, "Ascii_Name"

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_sortOrder(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createPath(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    :cond_0
    return-object p3
.end method

.method public static getStyleAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 6

    .line 1
    const-string v3, "Style"

    .line 2
    .line 3
    const-string v5, "Album"

    .line 4
    .line 5
    const/16 v1, 0x16

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v4, p2

    .line 10
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getTwoTypePlaylist(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static getStylePlaylist(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 3
    const-string v0, "Style"

    const/4 v1, 0x2

    invoke-static {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getSingleTypePlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static getTwoTypePlaylist(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p3, "=? and "

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p3, "=? COLLATE NOCASE"

    .line 18
    .line 19
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sget-object p3, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->audioUri:Landroid/net/Uri;

    .line 27
    .line 28
    filled-new-array {p2, p4}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p5

    .line 32
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 33
    .line 34
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-virtual {v0, p3}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_uri(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_selection(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p5}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_selectionArgs([Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string p0, "Ascii_Name"

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;->setCursor_sortOrder(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1, p2, p4}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getPlaylistName(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createPath(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method private static getTypeName(Landroid/content/Context;Landroid/net/Uri;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/net/Uri;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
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
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v5, 0x0

    .line 11
    const-string v6, "Ascii_Name"

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    move-object v2, p1

    .line 16
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->isAfterLast()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    const-string p1, "Name"

    .line 30
    .line 31
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method private static synthetic lambda$checkAddToPlaylist$0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Ljava/lang/Integer;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfoList(Ljava/util/List;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static synthetic lambda$checkAddToPlaylist$1(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OnClear(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    return-void
.end method

.method public OnClearAll()V
    .locals 1

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LS7/e;->f()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OnDestory()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->OnClearAll()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->onDestory()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public OnPauseAll()V
    .locals 0

    return-void
.end method

.method public OnResume(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    return-void
.end method

.method public addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;",
            ")V"
        }
    .end annotation

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v6, p4

    .line 5
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->addToPlaylistBatch(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    return-void
.end method

.method public addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 6
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->addToPlaylistBatch(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    return-void
.end method

.method public addToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 0

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    if-nez p3, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    invoke-direct {p0, p3, p1, p4}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->checkAddToPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    return-void

    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 4
    invoke-interface {p4, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    return-void
.end method

.method public createPlaylist(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->PlaylistExist:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 8
    .line 9
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->save()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;->onSuccess(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;",
            ")V"
        }
    .end annotation

    return-void
.end method

.method public deletePlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v1, 0x0

    .line 42
    :goto_0
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-interface {p3, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onSuccess(Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 53
    .line 54
    invoke-interface {p3, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 59
    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 69
    .line 70
    if-eqz p1, :cond_4

    .line 71
    .line 72
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    instance-of p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 79
    .line 80
    if-eqz p1, :cond_6

    .line 81
    .line 82
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_5
    const-string p1, ""

    .line 89
    .line 90
    sget-object p2, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 91
    .line 92
    invoke-interface {p3, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 93
    .line 94
    .line 95
    :cond_6
    :goto_1
    return-void
.end method

.method public deletePlaylists(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;",
            ")V"
        }
    .end annotation

    return-void
.end method

.method public getAlbumPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 2
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getArtistAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getStyleAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getAlbumPlaylistListForArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getAlbumListForArtsit(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_0

    .line 18
    .line 19
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Ljava/lang/String;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v4, p1, v3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getArtistAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const/16 v2, 0x15

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-direct {p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addAllItems(Ljava/util/List;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public getAlbumPlaylistListForStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getAlbumListForStyle(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_0

    .line 18
    .line 19
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Ljava/lang/String;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v4, p1, v3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getStyleAlbumPlaylist(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const/16 v2, 0x16

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-direct {p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addAllItems(Ljava/util/List;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public getAllAlbumPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->albumUri:Landroid/net/Uri;

    .line 4
    .line 5
    const-string v2, "Album"

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {p0, v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getMultiTypePlaylist(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;I)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addAllItems(Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public getAllArtistPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->artistUri:Landroid/net/Uri;

    .line 4
    .line 5
    const-string v2, "Artist"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {p0, v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getMultiTypePlaylist(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;I)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addAllItems(Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public getAllPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getAllPlaylistPersist(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 3
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v3, 0x3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addAllItems(Ljava/util/List;)V

    .line 5
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    return-void
.end method

.method public getAllSongPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getAllAudioCursorInfo()Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->createAllSongPlaylist(Lcom/auraudio/music/smartplayer/utils/CursorInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public getAllStylePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->styleUri:Landroid/net/Uri;

    .line 4
    .line 5
    const-string v2, "Style"

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-direct {p0, v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getMultiTypePlaylist(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;I)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->addAllItems(Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public getArtistPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getArtistPlaylist(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 2
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getFavPlaylistName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getFavPlaylistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->myfavourite:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->myfavourite:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public getFavPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getFavPlaylistName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public getFileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V
    .locals 0

    return-void
.end method

.method public getFileTrackList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;)V
    .locals 0

    return-void
.end method

.method public getListMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/ListMenuSettingsTool;->getLocalListMenuList(Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getLocalAudioMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LocalAudioMenuSettingsTool;->getLocalAudioMenuList(Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getOnlineSourceMenuDefaultList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/OnlineSourceMenuListSettingsTool;->getDefaultMenuSettingsList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getOnlineSourceMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/OnlineSourceMenuListSettingsTool;->getMenuList(Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->unknowName:Ljava/lang/String;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, -0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/2addr v0, v1

    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, ""

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->checkIsDefaultUnknownName(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    :cond_2
    sget-object p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->unknowName:Ljava/lang/String;

    .line 42
    .line 43
    :cond_3
    return-object p1
.end method

.method public getPlaylistNameForList(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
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
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/PluginMenuSettingsTool;->getLocalListMenuList(Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getPositionCacheForStorage(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0, p1, v1, p1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object p1, v0

    .line 36
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 37
    .line 38
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method

.method public getRecentPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "|.RecentlyPlaylist.|"

    .line 2
    .line 3
    return-object v0
.end method

.method public getRecentlyAddFilePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getRecentlyAddFilePlaylistName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public getRecentlyAddFilePlaylistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->recently_add_file:I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public getRecentlyPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    return-void
.end method

.method public getRootStoragePath(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/io/File;

    .line 40
    .line 41
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-direct {v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_0

    .line 62
    .line 63
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const/4 v0, 0x0

    .line 76
    invoke-interface {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;->callback(Ljava/util/List;Ljava/util/List;Z)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 15
    .line 16
    return-object v0
.end method

.method public getSongListPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getStatisticsPlayList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    return-void
.end method

.method public getStatisticsPlayListName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "|.StatisticsPlayList.|"

    .line 2
    .line 3
    return-object v0
.end method

.method public getStylePlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->getStylePlaylist(Landroid/content/Context;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 2
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public removeFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;",
            ")V"
        }
    .end annotation

    return-void
.end method

.method public renamePlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->PlaylistExist:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 10
    .line 11
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->rename(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p3, v0, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onSuccess(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 39
    .line 40
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 45
    .line 46
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public resetAllPlaylist()V
    .locals 0

    return-void
.end method

.method public saveListMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/ListMenuSettingsTool;->saveLocalListMenuList(Landroid/content/Context;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public saveLocalAudioMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LocalAudioMenuSettingsTool;->saveLocalAudioMenuList(Landroid/content/Context;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public saveOnlieSrouceMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/OnlineSourceMenuListSettingsTool;->saveMenuList(Landroid/content/Context;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public savePluginMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/PluginMenuSettingsTool;->saveLocalListMenuList(Landroid/content/Context;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public savePositionCacheForStorage(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void
.end method

.method public searchAllSongPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    return-void
.end method

.method public searchTypePlaylist(Ljava/lang/String;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 0

    return-void
.end method
