.class public Lcom/auraudio/music/smartplayer/model/ItemModel;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ALBUM:I = 0x1

.field public static final ALBUMARTIST:I = 0x21

.field public static final ALBUM_INFO:I = 0x17

.field public static final ALL:I = -0x1

.field public static final ALLSONG:I = 0x4

.field public static final ARTIST:I = 0x0

.field public static final ARTIST_INFO:I = 0x18

.field public static final AUDIO_PLAY:I = 0x1e

.field public static final AUDIO_PLAY_LYRIC:I = 0x1f

.field public static final Audio:I = 0x8

.field public static final Audio2:I = 0x15

.field public static final Audio_list:I = 0xe

.field public static final Bcs:I = 0xc

.field public static final DLNA:I = 0xa

.field public static final Download:I = 0x1d

.field public static final DropBox:I = 0xb

.field public static final FAV:I = 0xf

.field public static final FILE:I = 0x5

.field public static final FILE_EXPLORER:I = 0x1a

.field public static final HIBYLINK:I = 0x16

.field public static final HIBY_SERVER_LINK:I = 0x20

.field public static final LAN:I = 0x7

.field public static final NETDISK:I = 0x13

.field public static final NO_SONG_LAYOUT:I = 0x9

.field public static final OFTEN_PLAY:I = 0x10

.field public static final ONLINE:I = 0x12

.field public static final PLAYLIST_INFO:I = 0x1b

.field public static final RECENT_PLAY:I = 0x11

.field public static final SEARCH_SONG:I = 0xd

.field public static final SETTING:I = 0x1c

.field public static final SHARE:I = 0x14

.field public static final SONGLIST:I = 0x3

.field public static final STYLE:I = 0x2

.field public static final STYLE_INFO:I = 0x19

.field public static final UPDATE_SONG_AND_TITLE:I = 0x6

.field public static mCommonString:Ljava/lang/String;

.field private static mContext:Landroid/content/Context;

.field public static mDefaultAlbumArtistString:Ljava/lang/String;

.field public static mDefaultAlbumString:Ljava/lang/String;

.field public static mDefaultArtistString:Ljava/lang/String;

.field public static mDefaultStyleString:Ljava/lang/String;

.field public static mUnknownString:Ljava/lang/String;


# instance fields
.field public isDir:Z

.field public isExist:Z

.field public mAlbum:Ljava/lang/String;

.field public mAliaName:Ljava/lang/String;

.field public mArtist:Ljava/lang/String;

.field public mArtistId:J

.field public mContentId:Ljava/lang/String;

.field public mDescription:Ljava/lang/String;

.field public mFromeWhere:Ljava/lang/String;

.field public mId:J

.field public mImageUrl:Ljava/lang/String;

.field public mIsMmq:Z

.field public mIssueDate:Ljava/lang/String;

.field public mLength:I

.field public mName:Ljava/lang/String;

.field public mPath:Ljava/lang/String;

.field public mPlayCount:I

.field public mQuality:I

.field public mSampleRate:J

.field public mSampleSize:I

.field public mSongCount:I

.field public mStyle:Ljava/lang/String;

.field public mUuid:Ljava/lang/String;

.field public mYear:Ljava/lang/String;

.field public startLocation:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultArtistString:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultAlbumString:Ljava/lang/String;

    .line 24
    .line 25
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultStyleString:Ljava/lang/String;

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContext:Landroid/content/Context;

    .line 36
    .line 37
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumArtistDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 38
    .line 39
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultAlbumArtistString:Ljava/lang/String;

    .line 44
    .line 45
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 58
    .line 59
    const-string v0, "[common]"

    .line 60
    .line 61
    sput-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mCommonString:Ljava/lang/String;

    .line 62
    .line 63
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V
    .locals 1

    .line 96
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 97
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 98
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 99
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 100
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 101
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioCount()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 1

    const/4 v0, 0x0

    .line 73
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ILjava/lang/String;)V
    .locals 2

    .line 75
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 76
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 77
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 78
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAliaName:Ljava/lang/String;

    .line 79
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getAlbumName(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 80
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    .line 81
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 82
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->artist()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    goto :goto_0

    .line 83
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->artist()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    :goto_0
    const/4 v0, 0x2

    if-ne p2, v0, :cond_2

    .line 84
    sget-object p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContext:Landroid/content/Context;

    invoke-static {p2, v0, p3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 85
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getAlbumCoverPathByStlye(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    goto :goto_1

    :cond_2
    if-nez p2, :cond_4

    .line 86
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 87
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 88
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p3, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getAlbumCoverPath(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    goto :goto_1

    :cond_4
    const/16 v0, 0x21

    if-ne p2, v0, :cond_5

    .line 89
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p3, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getAlbumCoverPath(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    :cond_5
    :goto_1
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 74
    invoke-direct {p0, p1, v0, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;ILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;)V
    .locals 1

    .line 90
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 91
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 92
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 93
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 94
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 95
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->audioCount()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 3

    .line 128
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 129
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 130
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 131
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 132
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    move-result v0

    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    if-eqz v0, :cond_1

    .line 133
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    goto :goto_0

    .line 134
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 135
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 136
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 137
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->Data()J

    move-result-wide v1

    invoke-direct {p0, v0, v1, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->checkMediaisMmqMusic(Ljava/lang/String;J)Z

    move-result p1

    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIsMmq:Z

    :cond_2
    const/4 p1, 0x0

    .line 138
    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPlayCount:I

    const/4 p1, -0x1

    .line 139
    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 140
    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    const-wide/16 v0, -0x1

    .line 141
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)V
    .locals 3

    .line 115
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 116
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 117
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 118
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    move-result v1

    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    if-eqz v1, :cond_1

    .line 120
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    goto :goto_0

    .line 121
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 122
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    const/4 p1, -0x1

    .line 123
    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 124
    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    const-wide/16 v1, -0x1

    .line 125
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    if-eqz p2, :cond_3

    .line 126
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    move-result p1

    if-ne p1, v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIsMmq:Z

    .line 127
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->playCount()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPlayCount:I

    :cond_3
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-eqz p1, :cond_1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->setData(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 10
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initImageUrl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initSongId(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void

    .line 12
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 1

    .line 102
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 103
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 104
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 105
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 106
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioCount()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->setData(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V
    .locals 3

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 16
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    if-eqz p2, :cond_b

    if-eqz v1, :cond_b

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object p2

    if-eqz p2, :cond_7

    .line 18
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object p2

    if-eqz p2, :cond_7

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 20
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-eq v1, v2, :cond_1

    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-ne v1, v2, :cond_2

    .line 21
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    goto :goto_0

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    const-string v2, "sonyselect.com.cn"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 27
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 29
    :cond_4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 31
    :cond_5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_6

    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    .line 33
    :cond_6
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 34
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 35
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 36
    :goto_0
    iget v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    iput v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 37
    iget v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    iput v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 38
    iget-wide v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 39
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    iput p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    goto :goto_1

    :cond_7
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_a

    .line 41
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 42
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getMetaFromDb(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    move-result-object p2

    if-eqz p2, :cond_a

    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-result-object v0

    .line 44
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-eq v0, v1, :cond_9

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-ne v0, v1, :cond_8

    goto :goto_2

    .line 45
    :cond_8
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 46
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 47
    iget-object v0, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    goto :goto_3

    .line 48
    :cond_9
    :goto_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 51
    :goto_3
    iget v0, p2, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 52
    iget v0, p2, Lcom/hiby/music/sdk/MediaInfo;->length:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 53
    iget-wide v0, p2, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 54
    iget p2, p2, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    iput p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    goto :goto_4

    :cond_a
    if-nez v0, :cond_d

    .line 56
    :cond_b
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNameString(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->aliaName()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAliaName:Ljava/lang/String;

    if-eqz p2, :cond_c

    .line 58
    const-string v0, ""

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_c

    .line 59
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAliaName:Ljava/lang/String;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 60
    :cond_c
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 62
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    move-result p2

    iput p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 63
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getDuration(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    move-result p2

    iput p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 64
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    move-result p2

    iput p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 67
    :cond_d
    :goto_4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-result-object p2

    if-eqz p2, :cond_e

    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mFromeWhere:Ljava/lang/String;

    .line 69
    :cond_e
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_YEAR:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mYear:Ljava/lang/String;

    .line 70
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_STYLE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mStyle:Ljava/lang/String;

    .line 71
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initImageUrl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 72
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initSongId(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;)V
    .locals 1

    .line 107
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 108
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    if-nez p1, :cond_0

    .line 109
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initDefault()V

    return-void

    .line 110
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 111
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 112
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mGenre:Ljava/lang/String;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mStyle:Ljava/lang/String;

    .line 113
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mIssueDate:Ljava/lang/String;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIssueDate:Ljava/lang/String;

    .line 114
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mYear:Ljava/lang/String;

    return-void
.end method

.method private checkMediaisMmqMusic(Ljava/lang/String;J)Z
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "."

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getMmqFlag()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const-wide/16 v0, 0x50

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    cmp-long p1, p2, v0

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    if-gez p1, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    cmp-long p1, p2, v0

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v2, 0x0

    .line 45
    :goto_0
    return v2
.end method

.method public static create(Lcom/auraudio/music/online/onlinesource/a;)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 5

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 28
    .line 29
    :try_start_0
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 34
    .line 35
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    nop

    .line 43
    :goto_0
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistId()J

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtistId:J

    .line 48
    .line 49
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getDescription()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDescription:Ljava/lang/String;

    .line 54
    .line 55
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getAudioQuality()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_3

    .line 64
    .line 65
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getAudioQuality()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    const/4 v2, 0x2

    .line 77
    const/4 v3, 0x1

    .line 78
    const/4 v4, -0x1

    .line 79
    sparse-switch v1, :sswitch_data_0

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :sswitch_0
    const-string v1, "HI_RES"

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_0

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_0
    const/4 v4, 0x2

    .line 93
    goto :goto_1

    .line 94
    :sswitch_1
    const-string v1, "HIGH"

    .line 95
    .line 96
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-nez p0, :cond_1

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_1
    const/4 v4, 0x1

    .line 104
    goto :goto_1

    .line 105
    :sswitch_2
    const-string v1, "LOSSLESS"

    .line 106
    .line 107
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-nez p0, :cond_2

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    const/4 v4, 0x0

    .line 115
    :goto_1
    packed-switch v4, :pswitch_data_0

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :pswitch_0
    const/4 p0, 0x3

    .line 120
    iput p0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :pswitch_1
    iput v3, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :pswitch_2
    iput v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 127
    .line 128
    :cond_3
    :goto_2
    return-object v0

    .line 129
    :sswitch_data_0
    .sparse-switch
        -0x43c2f0c4 -> :sswitch_2
        0x21d5a2 -> :sswitch_1
        0x7f0e0c42 -> :sswitch_0
    .end sparse-switch

    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static createForSearchAlbum(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 5
    .line 6
    .line 7
    :try_start_0
    const-string v1, "name"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v1

    .line 17
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    :try_start_1
    const-string v1, "artistname"

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :catch_1
    move-exception v1

    .line 30
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :goto_1
    :try_start_2
    const-string v1, "imgurl"

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :catch_2
    move-exception v1

    .line 43
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :goto_2
    :try_start_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v2, "contentid"

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, ""

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :catch_3
    move-exception v1

    .line 73
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_3
    :try_start_4
    const-string v1, "artistid"

    .line 77
    .line 78
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 79
    .line 80
    .line 81
    move-result-wide v1

    .line 82
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtistId:J
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_4

    .line 83
    .line 84
    :catch_4
    return-object v0
.end method

.method public static createForSearchArtist(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 5
    .line 6
    .line 7
    :try_start_0
    const-string v1, "name"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v1

    .line 17
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 21
    .line 22
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 23
    .line 24
    :try_start_1
    const-string v1, "imgurl"

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :catch_1
    move-exception v1

    .line 34
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :goto_1
    :try_start_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v2, "contentid"

    .line 43
    .line 44
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, ""

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :catch_2
    move-exception v1

    .line 64
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    :try_start_3
    const-string v1, "artistid"

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 70
    .line 71
    .line 72
    move-result-wide v1

    .line 73
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtistId:J
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3

    .line 74
    .line 75
    :catch_3
    return-object v0
.end method

.method public static date2millisecond(Ljava/lang/String;)I
    .locals 9

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    :try_start_0
    const-string v0, ":"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    :try_start_1
    array-length v2, p0

    .line 17
    if-ge v1, v2, :cond_2

    .line 18
    .line 19
    array-length v2, p0

    .line 20
    sub-int/2addr v2, v1

    .line 21
    add-int/lit8 v2, v2, -0x1

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    aget-object v2, p0, v1

    .line 26
    .line 27
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    goto :goto_1

    .line 32
    :catch_0
    move v1, v0

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    aget-object v3, p0, v1

    .line 35
    .line 36
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    int-to-double v3, v3

    .line 41
    const-wide/high16 v5, 0x404e000000000000L    # 60.0

    .line 42
    .line 43
    int-to-double v7, v2

    .line 44
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 45
    .line 46
    .line 47
    move-result-wide v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 48
    mul-double v3, v3, v5

    .line 49
    .line 50
    double-to-int v2, v3

    .line 51
    :goto_1
    add-int/2addr v0, v2

    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    mul-int/lit16 v0, v0, 0x3e8

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :catch_1
    :goto_2
    move v0, v1

    .line 59
    :goto_3
    return v0
.end method

.method private static delString(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "\\."

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    array-length v1, v0

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "."

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    array-length v2, v0

    .line 31
    add-int/lit8 v2, v2, -0x1

    .line 32
    .line 33
    aget-object v0, v0, v2

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, ""

    .line 43
    .line 44
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method private getAlbumCount(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method private getAlbumCoverPath(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    const-string p1, "SmartLink"

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const/16 v2, 0x21

    .line 13
    .line 14
    if-ne p3, v2, :cond_1

    .line 15
    .line 16
    const-string p3, "AlbumArtist"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string p3, "Artist"

    .line 20
    .line 21
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/Album;->getAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/Album;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, ""

    .line 26
    .line 27
    if-eqz v2, :cond_5

    .line 28
    .line 29
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v4, p1}, Lcom/hiby/music/sdk/DatabaseImpl;->selectConfigPath(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    if-nez v5, :cond_2

    .line 42
    .line 43
    move-object v3, v4

    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception v4

    .line 46
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    const-string v5, "audio-meta-file://"

    .line 54
    .line 55
    if-eqz v4, :cond_4

    .line 56
    .line 57
    new-instance v4, Lcom/activeandroid/query/Select;

    .line 58
    .line 59
    invoke-direct {v4}, Lcom/activeandroid/query/Select;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    const-class v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 67
    .line 68
    invoke-virtual {v4, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    new-instance v6, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p3, "=? AND "

    .line 81
    .line 82
    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string p3, "Album"

    .line 86
    .line 87
    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string p3, "=?"

    .line 91
    .line 92
    invoke-virtual {v6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p3

    .line 99
    const/4 v6, 0x2

    .line 100
    new-array v6, v6, [Ljava/lang/Object;

    .line 101
    .line 102
    aput-object p2, v6, v1

    .line 103
    .line 104
    aput-object p1, v6, v0

    .line 105
    .line 106
    invoke-virtual {v4, p3, v6}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string p2, "disk_no,track_no,Ascii_Name ASC"

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1, v0}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_4

    .line 125
    .line 126
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    if-lez p2, :cond_4

    .line 131
    .line 132
    new-instance p2, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p3

    .line 144
    check-cast p3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 145
    .line 146
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    check-cast p3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 160
    .line 161
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 162
    .line 163
    iget-object v0, v2, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p3

    .line 169
    if-nez p3, :cond_3

    .line 170
    .line 171
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 176
    .line 177
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 178
    .line 179
    iput-object p1, v2, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 182
    .line 183
    .line 184
    new-instance p1, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 187
    .line 188
    .line 189
    const-string p3, "###\u4fdd\u5b58\u4e13\u8f91\u5c01\u9762\u6b4c\u66f2\u8def\u5f84 album:"

    .line 190
    .line 191
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    iget-object p3, v2, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    :cond_3
    move-object v3, p2

    .line 207
    :cond_4
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    if-eqz p1, :cond_5

    .line 212
    .line 213
    iget-object p1, v2, Lcom/auraudio/music/smartplayer/meta/Album;->currentAudiopaths:Ljava/lang/String;

    .line 214
    .line 215
    if-eqz p1, :cond_5

    .line 216
    .line 217
    new-instance p1, Ljava/lang/StringBuilder;

    .line 218
    .line 219
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    iget-object p2, v2, Lcom/auraudio/music/smartplayer/meta/Album;->currentAudiopaths:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    :cond_5
    return-object v3
.end method

.method private getAlbumCoverPathByStlye(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    const-string p1, "SmartLink"

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/Album;->getAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/Album;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, ""

    .line 17
    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {v4, p1}, Lcom/hiby/music/sdk/DatabaseImpl;->selectConfigPath(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    if-nez v5, :cond_1

    .line 33
    .line 34
    move-object v3, v4

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v4

    .line 37
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    const-string v5, "audio-meta-file://"

    .line 45
    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    new-instance v4, Lcom/activeandroid/query/Select;

    .line 49
    .line 50
    invoke-direct {v4}, Lcom/activeandroid/query/Select;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const-class v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 58
    .line 59
    invoke-virtual {v4, v6}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const-string v6, "Style=? AND Album=?"

    .line 64
    .line 65
    const/4 v7, 0x2

    .line 66
    new-array v7, v7, [Ljava/lang/Object;

    .line 67
    .line 68
    aput-object p2, v7, v1

    .line 69
    .line 70
    aput-object p1, v7, v0

    .line 71
    .line 72
    invoke-virtual {v4, v6, v7}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string p2, "disk_no,track_no,Ascii_Name ASC"

    .line 77
    .line 78
    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, v0}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_2

    .line 91
    .line 92
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    if-lez p2, :cond_2

    .line 97
    .line 98
    new-instance p2, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 111
    .line 112
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    move-object v3, p1

    .line 122
    :cond_2
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_3

    .line 127
    .line 128
    iget-object p1, v2, Lcom/auraudio/music/smartplayer/meta/Album;->currentAudiopaths:Ljava/lang/String;

    .line 129
    .line 130
    if-eqz p1, :cond_3

    .line 131
    .line 132
    new-instance p1, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    iget-object p2, v2, Lcom/auraudio/music/smartplayer/meta/Album;->currentAudiopaths:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    :cond_3
    return-object v3
.end method

.method private getAlbumName(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public static getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 8
    .line 9
    :cond_0
    sget-object p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_4

    .line 16
    .line 17
    if-eqz p1, :cond_3

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    if-eq p1, p0, :cond_2

    .line 21
    .line 22
    const/4 p0, 0x2

    .line 23
    if-eq p1, p0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultStyleString:Ljava/lang/String;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    sget-object p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultAlbumString:Ljava/lang/String;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    sget-object p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultArtistString:Ljava/lang/String;

    .line 33
    .line 34
    :cond_4
    :goto_0
    return-object p2
.end method

.method public static getDuration(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v0

    .line 15
    :try_start_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Long;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 27
    long-to-int v0, v0

    .line 28
    goto :goto_0

    .line 29
    :catch_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    :goto_0
    if-gtz v0, :cond_0

    .line 34
    .line 35
    instance-of v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 40
    .line 41
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->totaltime:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->date2millisecond(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    :cond_0
    return v0
.end method

.method private getMetaFromDb(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/meta/MetaGetter;->getInstance()Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter;->getCachedMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/DatabaseImpl;->getInstance()Lcom/hiby/music/sdk/DatabaseImpl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/DatabaseImpl;->getMetaMediaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method private static getPathInHiByLink(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;
    .locals 4

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    const-string v0, "<path>"

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-ltz v2, :cond_1

    .line 25
    .line 26
    const-string v2, "<cue_id>"

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-lez v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    add-int/lit8 v0, v0, 0x6

    .line 39
    .line 40
    invoke-virtual {p0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    :cond_1
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    return-object v1

    .line 55
    :cond_2
    const-string v0, "[uri="

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-ltz v2, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    add-int/lit8 v0, v0, 0x5

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const-string v0, "]["

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-lez v2, :cond_3

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :cond_3
    return-object v1
.end method

.method private initDefault()V
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mStyle:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIssueDate:Ljava/lang/String;

    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    iput v3, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 21
    .line 22
    iput v3, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 23
    .line 24
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 25
    .line 26
    iput v3, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 27
    .line 28
    iput v3, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    .line 29
    .line 30
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isDir:Z

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mFromeWhere:Ljava/lang/String;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mYear:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 37
    .line 38
    const-string v0, ""

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDescription:Ljava/lang/String;

    .line 41
    .line 42
    return-void
.end method

.method private initImageUrl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-object v0, p1

    .line 17
    :goto_0
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumimg:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 29
    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->albumImage:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 40
    .line 41
    if-eqz v1, :cond_4

    .line 42
    .line 43
    check-cast v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_4
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 51
    .line 52
    if-eqz v1, :cond_5

    .line 53
    .line 54
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->coverUrl:Ljava/lang/String;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_5
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 62
    .line 63
    if-eqz v1, :cond_6

    .line 64
    .line 65
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 66
    .line 67
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 70
    .line 71
    :cond_6
    :goto_1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 72
    .line 73
    if-eqz v0, :cond_7

    .line 74
    .line 75
    :try_start_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catch_0
    move-exception p1

    .line 91
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :cond_7
    :goto_2
    return-void
.end method

.method private initSongId(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-object v0, p1

    .line 17
    :goto_0
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 22
    .line 23
    iget-wide v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 24
    .line 25
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 26
    .line 27
    :cond_2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    move-object v0, p1

    .line 32
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 33
    .line 34
    iget-wide v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 35
    .line 36
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 37
    .line 38
    :cond_3
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 39
    .line 40
    if-eqz v0, :cond_4

    .line 41
    .line 42
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 43
    .line 44
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 51
    .line 52
    :cond_4
    return-void
.end method

.method private setData(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNameString(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->aliaName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAliaName:Ljava/lang/String;

    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAliaName:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 26
    .line 27
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 48
    .line 49
    sget-object v2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getPathInHiByLink(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 66
    .line 67
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iput v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mQuality:I

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->getDuration(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iput v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 90
    .line 91
    .line 92
    move-result-wide v2

    .line 93
    iput-wide v2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleRate:J

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    iput v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSampleSize:I

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    const/4 v2, 0x1

    .line 112
    if-ne v0, v2, :cond_3

    .line 113
    .line 114
    const/4 v0, 0x1

    .line 115
    goto :goto_0

    .line 116
    :cond_3
    const/4 v0, 0x0

    .line 117
    :goto_0
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIsMmq:Z

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->playCount()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    iput v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPlayCount:I

    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 126
    .line 127
    if-eqz v0, :cond_4

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_4

    .line 134
    .line 135
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 136
    .line 137
    const-string v1, "/"

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_4

    .line 144
    .line 145
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_4
    iput-boolean v2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->isExist:Z

    .line 149
    .line 150
    :goto_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mFromeWhere:Ljava/lang/String;

    .line 163
    .line 164
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->ALIA_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 165
    .line 166
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_YEAR:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 167
    .line 168
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mYear:Ljava/lang/String;

    .line 179
    .line 180
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initImageUrl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 181
    .line 182
    .line 183
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->initSongId(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 195
    .line 196
    :try_start_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 197
    .line 198
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    check-cast p1, Ljava/lang/Integer;

    .line 203
    .line 204
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    iput p1, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->startLocation:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :catchall_0
    move-exception p1

    .line 212
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 213
    .line 214
    .line 215
    :goto_2
    return-void
.end method

.method private static toNoNameString(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_3

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 22
    .line 23
    if-ne v0, v1, :cond_2

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;->path()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    sget-object p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 49
    .line 50
    :goto_0
    move-object v0, p0

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->delString(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 58
    .line 59
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static toNoNullString(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :cond_0
    sget-object p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 14
    .line 15
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultAlbumString:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultArtistString:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultStyleString:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    sget-object v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDefaultAlbumArtistString:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :cond_2
    sget-object p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUnknownString:Ljava/lang/String;

    .line 52
    .line 53
    :cond_3
    return-object p0
.end method


# virtual methods
.method public initId()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    const-string v3, "[pathbase]"

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    const-string v2, "startLocation=(\\d+)"

    .line 16
    .line 17
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    :try_start_0
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v2

    .line 43
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 44
    .line 45
    .line 46
    :cond_0
    const/4 v2, 0x0

    .line 47
    :goto_0
    new-instance v3, Lcom/activeandroid/query/Select;

    .line 48
    .line 49
    invoke-direct {v3}, Lcom/activeandroid/query/Select;-><init>()V

    .line 50
    .line 51
    .line 52
    const-class v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const/4 v5, 0x2

    .line 65
    new-array v5, v5, [Ljava/lang/Object;

    .line 66
    .line 67
    aput-object v4, v5, v0

    .line 68
    .line 69
    aput-object v2, v5, v1

    .line 70
    .line 71
    const-string v0, "Path=? AND StartLocation=?"

    .line 72
    .line 73
    invoke-virtual {v3, v0, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 82
    .line 83
    if-eqz v0, :cond_1

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/activeandroid/Model;->getId()Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 94
    .line 95
    :cond_1
    return-void
.end method

.method public isMmqMusic()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mIsMmq:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method
