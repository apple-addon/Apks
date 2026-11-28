.class public Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;
    }
.end annotation


# static fields
.field public static final StartUri:Ljava/lang/String; = "[SmartLink]"

.field public static final albumChildUri:Ljava/lang/String; = "2#1@[05]"

.field public static final albumUri:Ljava/lang/String; = "1#0@[05]"

.field public static final allsongUri:Ljava/lang/String; = "1#1@[01]"

.field public static final artistAlbumUri:Ljava/lang/String; = "3#0@[03]"

.field public static final artistChildAlbumUri:Ljava/lang/String; = "4#1@[03]"

.field public static final artistChildUri:Ljava/lang/String; = "2#1@[03]"

.field public static final artistUri:Ljava/lang/String; = "1#0@[03]"

.field public static final curSongUri:Ljava/lang/String; = "1#1@[00]"

.field public static final filelistUri:Ljava/lang/String; = "2#0@[06]"

.field public static final innerAlbumUri:Ljava/lang/String; = "@[05]"

.field public static final innerAllSongUri:Ljava/lang/String; = "@[01]"

.field public static final innerArtistUri:Ljava/lang/String; = "@[03]"

.field public static final innerStyleUri:Ljava/lang/String; = "@[04]"

.field public static final myfavUri:Ljava/lang/String; = "1#1@[08]"

.field public static final playlistChildUri:Ljava/lang/String; = "2#1@[02]"

.field public static final playlistUri:Ljava/lang/String; = "1#0@[02]"

.field public static final recentUri:Ljava/lang/String; = "1#1@[09]"

.field public static final recentaddUri:Ljava/lang/String; = "1#1@[07]"

.field public static final searchAllSongUri:Ljava/lang/String; = "3#1@[07]"

.field public static final searchTypeUri:Ljava/lang/String; = "3#0@[07]"

.field public static final searchUri:Ljava/lang/String; = "2#1@[07]"

.field public static final statisticsUri:Ljava/lang/String; = "1#1@[10]"

.field public static final styleAlbumUri:Ljava/lang/String; = "3#0@[04]"

.field public static final styleChildAlbumUri:Ljava/lang/String; = "4#1@[04]"

.field public static final styleChildUri:Ljava/lang/String; = "2#1@[04]"

.field public static final styleUri:Ljava/lang/String; = "1#0@[04]"


# instance fields
.field private mAddToPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

.field private mContext:Landroid/content/Context;

.field private mCreatePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

.field private mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

.field private mDeleteFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

.field private mDeletePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;

.field private mName2MultiFileImpl:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;",
            ">;"
        }
    .end annotation
.end field

.field private mName2MultiPlaylistImpl:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;",
            ">;"
        }
    .end annotation
.end field

.field private mName2createForAdd:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mReNamePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

.field private mRemoveFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;

.field private mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

.field private mSdcard2MemoryPath:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;"
        }
    .end annotation
.end field

.field private mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;",
            ">;"
        }
    .end annotation
.end field

.field private mSearchText:Ljava/lang/String;

.field private mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

.field private mTrackInfoCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 24
    .line 25
    new-instance v0, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSdcard2MemoryPath:Ljava/util/HashMap;

    .line 31
    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2createForAdd:Ljava/util/HashMap;

    .line 38
    .line 39
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$4;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 47
    .line 48
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 49
    .line 50
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;-><init>(Landroid/content/Context;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSdcard2MemoryPath:Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 68
    .line 69
    .line 70
    const/4 p1, 0x0

    .line 71
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->updateFilelist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->resetLocalAudioData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mRemoveFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mRemoveFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mDeleteFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1202(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mDeleteFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mCreatePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1302(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mCreatePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mDeletePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mReNamePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1502(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mReNamePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->resetAll()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSdcard2MemoryPath:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->updateSearchList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->updatePlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mTrackInfoCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mTrackInfoCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2createForAdd:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mAddToPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mAddToPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;ZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->resetFileData(ZLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkLastSearch(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v0, "3#1@[07]"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, "@[01]"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v1, "[SmartLink]"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->delete()V

    .line 59
    .line 60
    .line 61
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method

.method private checkTagWithName(ILjava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_17

    if-eq p1, v1, :cond_14

    const/4 v3, 0x2

    if-eq p1, v3, :cond_11

    const/4 v4, 0x3

    if-eq p1, v4, :cond_e

    const/4 v4, 0x4

    if-eq p1, v4, :cond_d

    const/4 v4, 0x5

    .line 1
    const-string v5, "2#0@[06]"

    if-eq p1, v4, :cond_a

    const/16 v4, 0xd

    const-string v6, "@[05]"

    if-eq p1, v4, :cond_5

    const/16 v4, 0xf

    if-eq p1, v4, :cond_4

    const/16 v4, 0x11

    if-eq p1, v4, :cond_3

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_9

    :pswitch_0
    if-eqz p2, :cond_19

    .line 2
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_19

    .line 3
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_19

    .line 4
    const-string p2, ""

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_19

    .line 5
    invoke-virtual {p1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 6
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    :goto_0
    move-object p2, p1

    move-object p1, v2

    goto/16 :goto_b

    .line 7
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "[SmartLink]"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    :goto_1
    move-object p2, v2

    move-object v2, p1

    move-object p1, p2

    goto/16 :goto_b

    :pswitch_1
    if-eqz p2, :cond_1

    .line 8
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_1

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "3#0@[04]"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    :goto_2
    move-object p2, v2

    goto/16 :goto_b

    :cond_1
    if-eqz p2, :cond_19

    .line 10
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v3, :cond_19

    .line 11
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto :goto_1

    :pswitch_2
    if-eqz p2, :cond_2

    .line 12
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_2

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "3#0@[03]"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    goto :goto_2

    :cond_2
    if-eqz p2, :cond_19

    .line 14
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v3, :cond_19

    .line 15
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    .line 16
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getRecentlyPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    .line 17
    :cond_4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    .line 18
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    if-eqz p1, :cond_19

    if-eqz p2, :cond_19

    .line 19
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_19

    .line 20
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "3#0@[07]"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 22
    const-string v0, "4"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getSearchAllSongPlaylistName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    move-object p2, v2

    goto :goto_4

    .line 24
    :cond_6
    const-string v0, "1"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 25
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 26
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    :goto_3
    move-object p2, p1

    move-object p1, v2

    goto :goto_4

    .line 27
    :cond_7
    const-string v0, "0"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 28
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "@[03]"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 29
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    goto :goto_3

    .line 30
    :cond_8
    const-string v0, "2"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    .line 31
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "@[04]"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 32
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    goto :goto_3

    :cond_9
    move-object p1, v2

    move-object p2, p1

    :goto_4
    move-object v7, v2

    move-object v2, p1

    move-object p1, p2

    move-object p2, v7

    goto/16 :goto_b

    :cond_a
    if-eqz p2, :cond_c

    .line 33
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_b

    goto :goto_5

    .line 34
    :cond_b
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_19

    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    goto/16 :goto_0

    .line 36
    :cond_c
    :goto_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    const-string p2, "2#0@[06]\\"

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    goto/16 :goto_0

    .line 37
    :cond_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getAllSongPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    :cond_e
    if-eqz p2, :cond_10

    .line 38
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_f

    goto :goto_6

    .line 39
    :cond_f
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_19

    .line 40
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "2#1@[02]"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    .line 41
    :cond_10
    :goto_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    const-string p2, "1#0@[02]"

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    goto/16 :goto_2

    :cond_11
    if-eqz p2, :cond_13

    .line 42
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_12

    goto :goto_7

    .line 43
    :cond_12
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_19

    .line 44
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistForStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    .line 45
    :cond_13
    :goto_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    const-string p2, "1#0@[04]"

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    goto/16 :goto_2

    :cond_14
    if-eqz p2, :cond_16

    .line 46
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_15

    goto :goto_8

    .line 47
    :cond_15
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_19

    .line 48
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistForAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    .line 49
    :cond_16
    :goto_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    const-string p2, "1#0@[05]"

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    goto/16 :goto_2

    :cond_17
    if-eqz p2, :cond_1a

    .line 50
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_18

    goto :goto_a

    .line 51
    :cond_18
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v1, :cond_19

    .line 52
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistForArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    goto/16 :goto_1

    :cond_19
    :goto_9
    move-object p1, v2

    move-object p2, p1

    goto :goto_b

    .line 53
    :cond_1a
    :goto_a
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    const-string p2, "1#0@[03]"

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    goto/16 :goto_2

    :goto_b
    if-eqz v2, :cond_1b

    .line 54
    invoke-interface {p3, v2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;->OnSongList(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    :cond_1b
    if-eqz p1, :cond_1c

    .line 55
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;->OnPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    :cond_1c
    if-eqz p2, :cond_1d

    .line 56
    invoke-interface {p3, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;->OnFileList(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    :cond_1d
    return-void

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "4#1@[03]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "@[05]"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 4
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "4#1@[04]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "@[05]"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 4
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static getAllSongPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 3
    const-string v0, "1#1@[01]"

    .line 4
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    return-object v0
.end method

.method private getArtistNameInAlbum(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "@[05]"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :cond_0
    return-object p1
.end method

.method public static getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[SmartLink]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->createSmartLink(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    return-object v0
.end method

.method public static getPlaylistForAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "2#1@[05]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static getPlaylistForArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "2#1@[03]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static getPlaylistForStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "2#1@[04]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static getRecentlyAddFilePlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 3
    const-string v0, "1#1@[07]"

    .line 4
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    return-object v0
.end method

.method public static getRecentlyPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 3
    const-string v0, "1#1@[09]"

    .line 4
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    return-object v0
.end method

.method private getSearchAllSongPlaylistName()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "3#1@[07]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "@[01]"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public static getSongListPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "2#1@[02]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 8
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public static getStatisticsPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    const-string v0, "1#1@[10]"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private getStyleNameInAlbum(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "@[05]"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :cond_0
    return-object p1
.end method

.method private pausedAllFileList()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->pauseGetItems()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method private resetAll()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->resetLocalAudioData()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->resetListAudioData()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->resetFileData(ZLjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private resetFileData(ZLjava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSdcard2MemoryPath:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 11
    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    if-nez p2, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_5

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/String;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->name()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->reset()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->name()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_4

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->delete()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->name()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->name()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {p2, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_2

    .line 99
    .line 100
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->reset()V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-eqz p2, :cond_6

    .line 113
    .line 114
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    check-cast p2, Ljava/lang/String;

    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 121
    .line 122
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    :goto_2
    return-void
.end method

.method private resetListAudioData()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getRecentlyPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 20
    .line 21
    const-string v1, "1#0@[02]"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method private resetLocalAudioData()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getAllSongPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_5

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    const-string v2, "1#0@[02]"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 48
    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    const-string v3, "3#0@[03]"

    .line 52
    .line 53
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_4

    .line 58
    .line 59
    const-string v3, "3#0@[04]"

    .line 60
    .line 61
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_4
    :goto_1
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->delete()V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    .line 77
    .line 78
    if-eqz v0, :cond_8

    .line 79
    .line 80
    new-instance v0, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v1, "[SmartLink]"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getSearchAllSongPlaylistName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-eqz v0, :cond_6

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 108
    .line 109
    .line 110
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    :cond_7
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_8

    .line 125
    .line 126
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Ljava/lang/String;

    .line 131
    .line 132
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 133
    .line 134
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 139
    .line 140
    if-eqz v1, :cond_7

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_8
    return-void
.end method

.method private updateFilelist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->getCallBack()Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private updatePlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getCallBack()Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private updateSearchList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getCallBack()Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public OnClear(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$2;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->checkTagWithName(ILjava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OnClearAll()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearAllSmartLink()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSdcard2MemoryPath:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public OnDestory()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->OnClearAll()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->onDestory()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSmartLinkListener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public OnPauseAll()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAllSmartLink()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->pauseGetItems()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/lang/String;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 56
    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->pauseGetItems()V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_5

    .line 78
    .line 79
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Ljava/lang/String;

    .line 84
    .line 85
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 92
    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->pauseGetItems()V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    :cond_6
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_7

    .line 114
    .line 115
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Ljava/lang/String;

    .line 120
    .line 121
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 122
    .line 123
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 128
    .line 129
    if-eqz v1, :cond_6

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->pauseGetItems()V

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_7
    return-void
.end method

.method public OnResume(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$1;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->checkTagWithName(ILjava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 6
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

    const/4 v0, -0x1

    if-eqz p1, :cond_11

    if-eqz p2, :cond_11

    if-eqz p3, :cond_11

    .line 6
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_6

    .line 7
    :cond_0
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mAddToPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v1

    .line 9
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p2

    .line 10
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    instance-of v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    if-eqz v3, :cond_9

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->name()Ljava/lang/String;

    move-result-object p4

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->isSongList()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 16
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 17
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    if-eqz v1, :cond_1

    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->uuid()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 19
    :cond_2
    invoke-static {p4, p2, p3, v2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    goto/16 :goto_5

    .line 20
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->isFileList()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->getFileAudioList()Ljava/util/List;

    move-result-object p1

    .line 22
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 23
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_4

    .line 24
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    if-eqz v1, :cond_4

    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v3

    if-nez v3, :cond_4

    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 27
    :cond_5
    invoke-static {p4, p2, p3, v2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    goto/16 :goto_5

    .line 28
    :cond_6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->getMultiPlaylist()Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    move-result-object p1

    .line 29
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_7
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getSize()I

    move-result v3

    if-ge v1, v3, :cond_7

    .line 31
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->getPlaylist(I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v1

    if-eqz v1, :cond_7

    .line 32
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "tag-s id : "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 34
    :cond_8
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "tag-s fromName : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", toName : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", size : "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 35
    invoke-static {p4, p2, p3, v2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    goto/16 :goto_5

    .line 36
    :cond_9
    instance-of v3, v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    if-eqz v3, :cond_d

    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQueryResult;->getMultiFileImpl()Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    move-result-object p1

    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->name()Ljava/lang/String;

    move-result-object v0

    .line 40
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_a
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    .line 41
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->getMediaPath(I)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    if-eqz v3, :cond_a

    .line 42
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v4

    if-nez v4, :cond_a

    .line 43
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 44
    :cond_b
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_c

    const/4 p1, -0x2

    .line 45
    invoke-interface {p4, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    goto :goto_5

    .line 46
    :cond_c
    invoke-static {v0, p2, p3, v2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    goto :goto_5

    .line 47
    :cond_d
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;

    if-eqz v1, :cond_10

    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->getFilePath()Ljava/lang/String;

    move-result-object p4

    .line 50
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_e
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 51
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryAudioQueryResult;->get(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    move-result-object v1

    if-eqz v1, :cond_e

    .line 52
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->uuid()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 53
    :cond_f
    invoke-static {p4, p2, p3, v2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    goto :goto_5

    .line 54
    :cond_10
    invoke-interface {p4, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    :goto_5
    return-void

    .line 55
    :cond_11
    :goto_6
    invoke-interface {p4, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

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

    .line 56
    invoke-virtual {p0, p1, p2, p3, p6}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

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
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mAddToPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    .line 2
    new-instance p4, Ljava/util/ArrayList;

    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 3
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p4, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p2

    const/4 p3, 0x0

    invoke-static {p1, p2, p3, p4}, Lcom/hiby/music/smartlink/controller/MediaControlService;->addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    return-void

    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 5
    invoke-interface {p4, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    return-void
.end method

.method public createPlaylist(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;)V
    .locals 1

    .line 1
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mCreatePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;

    .line 2
    .line 3
    new-instance p3, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v0, "2#1@[02]"

    .line 9
    .line 10
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2createForAdd:Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p3, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/MediaControlService;->createPlaylist(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public createPlaylistName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "1#0@[02]"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance p1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v0, "2#1@[02]"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    const-string v0, "1#0@[03]"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-string v1, "2#1@[03]"

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    new-instance p1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_1
    const-string v0, "1#0@[04]"

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const-string v2, "2#1@[04]"

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    new-instance p1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_2
    const-string v0, "1#0@[05]"

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const-string v3, "2#1@[05]"

    .line 86
    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    new-instance p1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1

    .line 105
    :cond_3
    const-string v0, "3#0@[03]"

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    const-string v4, "@[05]"

    .line 112
    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    new-instance v0, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v1, "4#1@[03]"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getArtistNameInAlbum(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    return-object p1

    .line 143
    :cond_4
    const-string v0, "3#0@[04]"

    .line 144
    .line 145
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_5

    .line 150
    .line 151
    new-instance v0, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    const-string v1, "4#1@[04]"

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getStyleNameInAlbum(Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    return-object p1

    .line 179
    :cond_5
    const-string v0, "2#0@[06]"

    .line 180
    .line 181
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_7

    .line 186
    .line 187
    const/16 v0, 0x8

    .line 188
    .line 189
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    const-string v0, "\\"

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-nez v1, :cond_6

    .line 200
    .line 201
    new-instance v1, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    return-object p1

    .line 232
    :cond_7
    const-string v0, "3#0@[07]"

    .line 233
    .line 234
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_a

    .line 239
    .line 240
    const-string v0, "@"

    .line 241
    .line 242
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    const/4 v5, -0x1

    .line 247
    if-eq v0, v5, :cond_a

    .line 248
    .line 249
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_8

    .line 258
    .line 259
    new-instance p1, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    return-object p1

    .line 275
    :cond_8
    const-string v0, "@[03]"

    .line 276
    .line 277
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_9

    .line 282
    .line 283
    new-instance p1, Ljava/lang/StringBuilder;

    .line 284
    .line 285
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    return-object p1

    .line 299
    :cond_9
    const-string v0, "@[04]"

    .line 300
    .line 301
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result p1

    .line 305
    if-eqz p1, :cond_a

    .line 306
    .line 307
    new-instance p1, Ljava/lang/StringBuilder;

    .line 308
    .line 309
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    return-object p1

    .line 323
    :cond_a
    return-object p2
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

    .line 1
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mDeleteFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-static {p1, p3, p2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public deletePlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mDeletePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_3

    .line 12
    .line 13
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 29
    .line 30
    new-instance p2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v1, "2#1@[05]"

    .line 36
    .line 37
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 53
    .line 54
    if-eqz p2, :cond_2

    .line 55
    .line 56
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 57
    .line 58
    new-instance p2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v1, "2#1@[04]"

    .line 64
    .line 65
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 81
    .line 82
    if-eqz p2, :cond_3

    .line 83
    .line 84
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 85
    .line 86
    new-instance p2, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v1, "2#1@[03]"

    .line 92
    .line 93
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    goto :goto_0

    .line 108
    :cond_3
    const/4 p1, 0x0

    .line 109
    :goto_0
    if-eqz p1, :cond_4

    .line 110
    .line 111
    new-instance p2, Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    invoke-static {p2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->deletePlaylist(Ljava/util/List;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 124
    .line 125
    invoke-interface {p3, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_5
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 130
    .line 131
    invoke-interface {p3, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 132
    .line 133
    .line 134
    :goto_1
    return-void
.end method

.method public deletePlaylists(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V
    .locals 3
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

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    if-eqz p2, :cond_5

    .line 4
    .line 5
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_5

    .line 10
    .line 11
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mDeletePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;

    .line 12
    .line 13
    new-instance p3, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 59
    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 63
    .line 64
    new-instance v1, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v2, "2#1@[05]"

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 94
    .line 95
    new-instance v1, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v2, "2#1@[04]"

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 121
    .line 122
    if-eqz v1, :cond_0

    .line 123
    .line 124
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 125
    .line 126
    new-instance v1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    const-string v2, "2#1@[03]"

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_4
    invoke-static {p3}, Lcom/hiby/music/smartlink/controller/MediaControlService;->deletePlaylist(Ljava/util/List;)Z

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_5
    const-string p1, ""

    .line 157
    .line 158
    sget-object p2, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 159
    .line 160
    invoke-interface {p3, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 161
    .line 162
    .line 163
    :goto_1
    return-void
.end method

.method public getAlbumPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistForAlbum(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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

.method public getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 2
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 2
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public getAlbumPlaylistListForArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "3#0@[03]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, "@[05]"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public getAlbumPlaylistListForStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "3#0@[04]"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, "@[05]"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public getAllAlbumPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    const-string v0, "1#0@[05]"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getAllArtistPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    const-string v0, "1#0@[03]"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getAllPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    const-string v0, "1#0@[02]"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getAllSongPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getAllSongPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    .line 2
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public getAllStylePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    const-string v0, "1#0@[04]"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getArtistPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistForArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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

.method public getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    const-string v0, "1#1@[08]"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getFavPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "1#1@[08]"

    .line 2
    .line 3
    return-object v0
.end method

.method public getFavPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getFileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->pausedAllFileList()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "2#0@[06]"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "\\"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 55
    .line 56
    if-nez v1, :cond_1

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;

    .line 59
    .line 60
    invoke-direct {v1, v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiFileImpl:Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-virtual {v1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->setCallBack(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public getFileTrackList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mTrackInfoCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v1, "2#0@[06]"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->index()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p2, v0, p1}, Lcom/hiby/music/smartlink/controller/MediaListInfoService;->getTrackInfoFromRemote(Ljava/lang/String;ILjava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 p1, 0x0

    .line 51
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;->callback(Ljava/util/List;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    return-void
.end method

.method public getListMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/ListMenuSettingsTool;->getHibyLinkListMenuList(Landroid/content/Context;)Ljava/util/List;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getScanInfo()Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/ScanInfo;->getScanCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-gtz v0, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LocalAudioMenuSettingsTool;->getHibyLinkAudioMenuList(Landroid/content/Context;Z)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public getOnlineSourceMenuDefaultList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/OnlineSourceMenuListSettingsTool;->getHibyLinkDefaultMenuSettingsList()Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/OnlineSourceMenuListSettingsTool;->getHibyLinkMenuList(Landroid/content/Context;)Ljava/util/List;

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
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const-string v0, "1"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    const-string v0, "3"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string v0, "2"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    const-string v0, "4"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    :cond_1
    const-string v0, "@["

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/4 v1, -0x1

    .line 43
    if-eq v0, v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-ge v0, v2, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v2, "]"

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eq v2, v1, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-ge v2, v1, :cond_2

    .line 68
    .line 69
    add-int/lit8 v2, v2, 0x1

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :cond_2
    :goto_0
    return-object p1
.end method

.method public getPlaylistImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->setCallBack(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public getPlaylistNameForList(Ljava/util/List;)Ljava/util/List;
    .locals 0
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
    new-instance p1, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/PluginMenuSettingsTool;->getHibyLinkListMenuList(Landroid/content/Context;)Ljava/util/List;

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
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSdcard2MemoryPath:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    return-object v0
.end method

.method public getRecentPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "1#1@[09]"

    .line 2
    .line 3
    return-object v0
.end method

.method public getRecentlyAddFilePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getRecentlyAddFilePlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    .line 2
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public getRecentlyAddFilePlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "1#1@[07]"

    .line 2
    .line 3
    return-object v0
.end method

.method public getRecentlyPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getRecentlyPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    .line 2
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public getRootStoragePath(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "meta_path"

    .line 7
    .line 8
    const-string v2, "\\"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "meta_name"

    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "meta_is_directory"

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$3;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$3;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getFileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/SmartLinkScanFile;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mScanFile:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 15
    .line 16
    return-object v0
.end method

.method public getSearchImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->setCallBack(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public getSongListPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getFavPlaylistName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getFavPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getRecentPlaylistName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getRecentlyPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    goto :goto_0

    .line 5
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getSongListPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    .line 6
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    :goto_0
    return-void
.end method

.method public getStatisticsPlayList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getStatisticsPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getStatisticsPlayListName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "1#1@[10]"

    .line 2
    .line 3
    return-object v0
.end method

.method public getStylePlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylistForStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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

    .line 1
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mRemoveFromPlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-static {p1, p3, p2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->removeFromPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public renamePlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mReNamePlaylistCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/controller/MediaControlService;->renamePlaylist(Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 14
    .line 15
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public resetAllPlaylist()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mName2MultiPlaylistImpl:Ljava/util/HashMap;

    .line 2
    .line 3
    const-string v1, "1#0@[02]"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->reset()V

    .line 14
    .line 15
    .line 16
    :cond_0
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/ListMenuSettingsTool;->saveHibyLinkListMenuList(Landroid/content/Context;Ljava/util/List;)V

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LocalAudioMenuSettingsTool;->saveHibyLinkAudioMenuList(Landroid/content/Context;Ljava/util/List;)V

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/OnlineSourceMenuListSettingsTool;->saveHibyLinkMenuList(Landroid/content/Context;Ljava/util/List;)V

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/PluginMenuSettingsTool;->saveHibyLinkListMenuList(Landroid/content/Context;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public savePositionCacheForStorage(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSdcard2MemoryPath:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public searchAllSongPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->checkLastSearch(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getSearchAllSongPlaylistName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public searchTypePlaylist(Ljava/lang/String;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->checkLastSearch(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->mSearchText:Ljava/lang/String;

    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "3#0@[07]"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    if-eq p2, v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x2

    .line 29
    if-eq p2, v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, "@[04]"

    .line 41
    .line 42
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p1, "@[05]"

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p1, "@[03]"

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    :goto_0
    invoke-virtual {p0, p1, p3}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->getSearchImpl(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method
