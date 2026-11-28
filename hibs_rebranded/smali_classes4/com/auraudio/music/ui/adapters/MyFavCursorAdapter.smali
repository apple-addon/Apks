.class public Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;
.super Landroidx/cursoradapter/widget/a;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;
.implements Landroid/widget/AdapterView$OnItemLongClickListener;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;,
        Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$GetA_P;
    }
.end annotation


# static fields
.field public static currentPlaylistname:Ljava/lang/String; = null

.field public static isListFragemnt:Z = false


# instance fields
.field private audioInfoList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field public isloadImage:Z

.field public itemsList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mAddToListBtn:Landroid/widget/ImageButton;

.field private mCancle:Landroid/widget/TextView;

.field public mContext:Landroid/app/Activity;

.field private mDeleteBtn:Landroid/widget/ImageButton;

.field mFrom:I

.field mIsChangeFrom:Z

.field mIsChangeTo:Z

.field private mResources:Landroid/content/res/Resources;

.field private mSelectAllBtn:Landroid/widget/ImageButton;

.field private mSelectedItem:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public mShowCheckBox:Z

.field private mSongFragment:Lcom/auraudio/music/ui/fragment/g1;

.field mTo:I

.field private mUpdataList:Lcom/auraudio/music/tools/UpdataList;

.field private mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

.field public myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field private progBarDialog:LP6/s1;

.field protected sContextMenu:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Landroid/database/Cursor;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/ui/fragment/g1;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/cursoradapter/widget/a;-><init>(Landroid/content/Context;Landroid/database/Cursor;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mShowCheckBox:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->isloadImage:Z

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->sContextMenu:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;

    .line 16
    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 23
    .line 24
    new-instance v1, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 30
    .line 31
    const/4 v1, -0x1

    .line 32
    iput v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mFrom:I

    .line 33
    .line 34
    iput v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mTo:I

    .line 35
    .line 36
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeFrom:Z

    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeTo:Z

    .line 39
    .line 40
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 41
    .line 42
    iput-object p2, p0, Landroidx/cursoradapter/widget/a;->mCursor:Landroid/database/Cursor;

    .line 43
    .line 44
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 45
    .line 46
    iput-object p4, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSongFragment:Lcom/auraudio/music/ui/fragment/g1;

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mResources:Landroid/content/res/Resources;

    .line 53
    .line 54
    return-void
.end method

.method private AddintoPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->audioInfoList:Ljava/util/List;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->audioInfoList:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->audioInfoList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 15
    .line 16
    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->audioInfoList:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 25
    .line 26
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->audioInfoList:Ljava/util/List;

    .line 27
    .line 28
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOption;->showPlaylistForAudioInfo(Landroid/content/Context;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-nez p2, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 41
    .line 42
    const p2, 0x7f130523

    .line 43
    .line 44
    .line 45
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    invoke-virtual {p0}, Landroidx/cursoradapter/widget/a;->getCursor()Landroid/database/Cursor;

    .line 54
    .line 55
    .line 56
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 57
    .line 58
    if-nez p2, :cond_3

    .line 59
    .line 60
    new-instance p2, LP6/s1;

    .line 61
    .line 62
    const v0, 0x7f140154

    .line 63
    .line 64
    .line 65
    invoke-direct {p2, p1, v0}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 66
    .line 67
    .line 68
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 69
    .line 70
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    if-eqz p2, :cond_4

    .line 86
    .line 87
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    check-cast p2, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->audioInfoList:Ljava/util/List;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 100
    .line 101
    invoke-virtual {v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->audioInfoList:Ljava/util/List;

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->showPlaylist(Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->cancelSelect()V

    .line 120
    .line 121
    .line 122
    :goto_1
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)LP6/s1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;LP6/s1;)LP6/s1;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Landroid/content/res/Resources;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mResources:Landroid/content/res/Resources;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->AddintoPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkIsSamePlaylist()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eq v0, v1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x1

    .line 37
    return v0

    .line 38
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 39
    return v0
.end method

.method private cleanMove()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mFrom:I

    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mTo:I

    .line 5
    .line 6
    return-void
.end method

.method private deleteCache(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mUpdataList:Lcom/auraudio/music/tools/UpdataList;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Lcom/auraudio/music/tools/UpdataList;->Updatalist()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private matchSonglistFragmentMenu()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/16 v1, 0xf

    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 20
    return v0
.end method

.method private moveCursorPosition(Landroid/database/Cursor;II)V
    .locals 1

    .line 1
    invoke-interface {p1}, Landroid/database/Cursor;->getPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne v0, p2, :cond_2

    .line 6
    .line 7
    invoke-interface {p1, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 8
    .line 9
    .line 10
    iget p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mFrom:I

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    if-ne p3, p1, :cond_0

    .line 14
    .line 15
    iput-boolean p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeFrom:Z

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mTo:I

    .line 19
    .line 20
    if-ne p3, p1, :cond_1

    .line 21
    .line 22
    iput-boolean p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeTo:Z

    .line 23
    .line 24
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeFrom:Z

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeTo:Z

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->cleanMove()V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method private playSamePosition()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$5;->$SwitchMap$com$hiby$music$sdk$MediaPlayer$PlayerState:[I

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    aget v1, v2, v1

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-eq v1, v2, :cond_1

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play()V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method private resetCursorPosition(Landroid/database/Cursor;I)V
    .locals 0

    .line 1
    invoke-interface {p1, p2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addPlayStateListener()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/R1;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, p0, v2}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroid/widget/BaseAdapter;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public bindView(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V
    .locals 5

    .line 1
    invoke-interface {p3}, Landroid/database/Cursor;->getPosition()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mFrom:I

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mTo:I

    .line 10
    .line 11
    invoke-direct {p0, p3, v0, v1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->moveCursorPosition(Landroid/database/Cursor;II)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mTo:I

    .line 16
    .line 17
    if-ne p2, v1, :cond_1

    .line 18
    .line 19
    invoke-direct {p0, p3, v1, v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->moveCursorPosition(Landroid/database/Cursor;II)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    const v0, 0x7f0a07e3

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroid/widget/ImageView;

    .line 30
    .line 31
    const v1, 0x7f0a06cc

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/ImageView;

    .line 39
    .line 40
    const v2, 0x7f0a04b3

    .line 41
    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Landroid/widget/CheckBox;

    .line 48
    .line 49
    const v3, 0x7f0a04b5

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 57
    .line 58
    invoke-static {v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 59
    .line 60
    .line 61
    const v3, 0x7f0a04b7

    .line 62
    .line 63
    .line 64
    invoke-static {p1, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Landroid/widget/TextView;

    .line 69
    .line 70
    const v3, 0x7f0a0222

    .line 71
    .line 72
    .line 73
    invoke-static {p1, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 78
    .line 79
    invoke-static {v3}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Landroid/widget/ImageView;

    .line 87
    .line 88
    const v0, 0x7f0a005d

    .line 89
    .line 90
    .line 91
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 96
    .line 97
    const v0, 0x7f0a04b4

    .line 98
    .line 99
    .line 100
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Landroid/widget/ImageView;

    .line 105
    .line 106
    invoke-interface {p3}, Landroid/database/Cursor;->getPosition()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {v2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mShowCheckBox:Z

    .line 118
    .line 119
    const/4 v0, 0x4

    .line 120
    const/4 v3, 0x0

    .line 121
    if-eqz p1, :cond_2

    .line 122
    .line 123
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_2
    new-instance p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$GetA_P;

    .line 131
    .line 132
    invoke-interface {p3}, Landroid/database/Cursor;->getPosition()I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    invoke-direct {p1, p0, v4}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$GetA_P;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->sContextMenu:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;

    .line 143
    .line 144
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 151
    .line 152
    .line 153
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 154
    .line 155
    invoke-interface {p3}, Landroid/database/Cursor;->getPosition()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_3

    .line 168
    .line 169
    const/4 p1, 0x1

    .line 170
    invoke-virtual {v2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_3
    invoke-virtual {v2, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 175
    .line 176
    .line 177
    :goto_2
    invoke-direct {p0, p3, p2}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->resetCursorPosition(Landroid/database/Cursor;I)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public cancelDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->progBarDialog:LP6/s1;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public cancelSelect()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mShowCheckBox:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public getCount()I
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/cursoradapter/widget/a;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSongFragment:Lcom/auraudio/music/ui/fragment/g1;

    .line 6
    .line 7
    iget v2, v1, Lcom/auraudio/music/ui/fragment/g1;->l:I

    .line 8
    .line 9
    if-eq v2, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/fragment/g1;->A1(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return v0
.end method

.method public isInSelectMode()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mShowCheckBox:Z

    .line 2
    .line 3
    return v0
.end method

.method public move(II)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mFrom:I

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mTo:I

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeFrom:Z

    .line 7
    .line 8
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mIsChangeTo:Z

    .line 9
    .line 10
    return-void
.end method

.method public newView(Landroid/content/Context;Landroid/database/Cursor;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d01e7

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mCancle:Landroid/widget/TextView;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->cancelSelect()V

    .line 6
    .line 7
    .line 8
    goto/16 :goto_1

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mAddToListBtn:Landroid/widget/ImageButton;

    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->AddintoPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_1

    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectAllBtn:Landroid/widget/ImageButton;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    if-ne p1, v0, :cond_4

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->isSelected()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    xor-int/2addr p1, v1

    .line 34
    invoke-virtual {v0, p1}, Landroid/view/View;->setSelected(Z)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectAllBtn:Landroid/widget/ImageButton;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->isSelected()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectAllBtn:Landroid/widget/ImageButton;

    .line 51
    .line 52
    const v0, 0x7f080391

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/cursoradapter/widget/a;->getCursor()Landroid/database/Cursor;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    const/4 v0, 0x0

    .line 67
    :goto_0
    if-ge v0, p1, :cond_2

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 70
    .line 71
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    add-int/lit8 v0, v0, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectAllBtn:Landroid/widget/ImageButton;

    .line 86
    .line 87
    const v0, 0x7f080390

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mDeleteBtn:Landroid/widget/ImageButton;

    .line 98
    .line 99
    if-ne p1, v0, :cond_6

    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_5

    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 110
    .line 111
    const v0, 0x7f130523

    .line 112
    .line 113
    .line 114
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_5
    new-instance p1, LP6/A;

    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 125
    .line 126
    const v2, 0x7f140154

    .line 127
    .line 128
    .line 129
    invoke-direct {p1, v0, v2}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 136
    .line 137
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 138
    .line 139
    const v2, 0x7f130263

    .line 140
    .line 141
    .line 142
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 150
    .line 151
    new-instance v1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;

    .line 152
    .line 153
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;LP6/A;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 157
    .line 158
    .line 159
    iget-object v0, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 160
    .line 161
    new-instance v1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$2;

    .line 162
    .line 163
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;LP6/A;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1}, LP6/A;->show()V

    .line 170
    .line 171
    .line 172
    :cond_6
    :goto_1
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->isInSelectMode()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->toggleCheckBox(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->checkIsSamePlaylist()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-ne p3, p1, :cond_1

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->playSamePosition()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playIndex(I)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 48
    .line 49
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->moveToPlayView(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    const/4 p1, 0x1

    return p1
.end method

.method public removePlayStateListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->e()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setUpdataList(Lcom/auraudio/music/tools/UpdataList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mUpdataList:Lcom/auraudio/music/tools/UpdataList;

    .line 2
    .line 3
    return-void
.end method

.method public showCheckBox(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mShowCheckBox:Z

    .line 2
    .line 3
    return-void
.end method

.method public showOptionMenu(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mResources:Landroid/content/res/Resources;

    .line 14
    .line 15
    const v2, 0x7f13005c

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mResources:Landroid/content/res/Resources;

    .line 28
    .line 29
    const v2, 0x7f1301ef

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mResources:Landroid/content/res/Resources;

    .line 42
    .line 43
    const v2, 0x7f1301ed

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mResources:Landroid/content/res/Resources;

    .line 56
    .line 57
    const v2, 0x7f130631

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    new-instance v0, LP6/A;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 70
    .line 71
    const v2, 0x7f140154

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x1

    .line 75
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0d00e4

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const v2, 0x7f0a0258

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Landroid/widget/ListView;

    .line 99
    .line 100
    iget-object v2, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 101
    .line 102
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 103
    .line 104
    new-instance v5, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$3;

    .line 105
    .line 106
    invoke-direct {v5, p0, v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$3;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;LP6/A;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/cursoradapter/widget/a;->getCursor()Landroid/database/Cursor;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-interface {v2, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 117
    .line 118
    .line 119
    const-string v5, "display_name"

    .line 120
    .line 121
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 130
    .line 131
    .line 132
    new-instance v2, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 133
    .line 134
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 135
    .line 136
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 137
    .line 138
    invoke-direct {v2, v4, v5}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 142
    .line 143
    .line 144
    new-instance v2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;

    .line 145
    .line 146
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;ILP6/A;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, LP6/A;->show()V

    .line 156
    .line 157
    .line 158
    return-void
.end method

.method public showPlaylist(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/AudioOption;->showPlaylistForAudioInfo(Landroid/content/Context;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public toggleCheckBox(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a04b3

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/widget/CheckBox;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mSelectedItem:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :goto_0
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public updateData(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0, v0, v0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Landroidx/cursoradapter/widget/a;->swapCursor(Landroid/database/Cursor;)Landroid/database/Cursor;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
