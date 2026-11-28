.class public Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/e;


# static fields
.field public static final DeleteAudioAction:Ljava/lang/String; = "DeleteAudioAction"

.field public static final DeleteAudioRequestCode:I = 0x270f


# instance fields
.field private isShowOptionDialog:Z

.field private mActivity:Landroid/app/Activity;

.field private mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

.field private mComeFrom:I

.field private mContext:Landroid/content/Context;

.field private mDatasTransferMessage:LH4/h;

.field private mDeleteIntent:Landroid/content/Intent;

.field mImageLoadingListener:LY7/a;

.field private mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

.field private mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field mOptions:LS7/c;

.field private mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

.field private mRefreshAfterOnPause:Z

.field private mView:Lt5/e$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mComeFrom:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mRefreshAfterOnPause:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->isShowOptionDialog:Z

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic A(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$addProviderEventListener$0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    return-void
.end method

.method public static synthetic B(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$12(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic C(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$11(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic D(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$13(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic E(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$updateYearAndDateDelay$2(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    return-void
.end method

.method public static synthetic F(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$6(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic G(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$4(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic H(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$7(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    return-void
.end method

.method public static synthetic I(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$3(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public static synthetic J(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$14(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic K(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$15(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)Lt5/e$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 2
    .line 3
    return-object p0
.end method

.method private addProviderEventListener()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/t;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/t;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const v0, 0x7f130739

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_4

    .line 13
    .line 14
    if-eqz p2, :cond_3

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    if-eq p2, v0, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    if-eq p2, v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0x30

    .line 23
    .line 24
    if-eq p2, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const p2, 0x7f1301d6

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const p2, 0x7f1301d9

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const p2, 0x7f1301d7

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    const p2, 0x7f1301d8

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    :cond_4
    :goto_0
    return-object p3
.end method

.method private initMediaListInAlbumInfo(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->removeMediaListOnChangeListener()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne p2, v1, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 9
    .line 10
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mGenre:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-direct {p0, v2, v1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioListFromStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-direct {p0, v2, v1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 37
    .line 38
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 39
    .line 40
    invoke-direct {p0, v1, v0, v2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setStyleAlbumThirdLevelPosition(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_0
    if-nez p2, :cond_1

    .line 50
    .line 51
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 54
    .line 55
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-direct {p0, p2, v2, v1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioListFromArtsit(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 75
    .line 76
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    .line 77
    .line 78
    invoke-direct {p0, p2, v2, v1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 83
    .line 84
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 85
    .line 86
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 87
    .line 88
    invoke-direct {p0, v1, v0, v2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setArtistAlbumThirdLevelPosition(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    const/16 v1, 0x30

    .line 97
    .line 98
    if-ne p2, v1, :cond_2

    .line 99
    .line 100
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 101
    .line 102
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 103
    .line 104
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->getAlbumArtist()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-direct {p0, p2, v1, v2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioListFromAlbumArtsit(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 117
    .line 118
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 123
    .line 124
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->getAlbumArtist()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-direct {p0, p2, v1, v2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 135
    .line 136
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 137
    .line 138
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 139
    .line 140
    invoke-direct {p0, v1, v0, v2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setAlbumArtistAlbumThirdLevelPosition(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 153
    .line 154
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 159
    .line 160
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 161
    .line 162
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 163
    .line 164
    invoke-direct {p0, p2, v0, v1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getDBSearchkName(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setAlbumSecondLevelPosition(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    :goto_0
    new-instance p1, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$3;

    .line 172
    .line 173
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V

    .line 174
    .line 175
    .line 176
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 177
    .line 178
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 179
    .line 180
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method private synthetic lambda$addProviderEventListener$0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$10(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showDeletedAudio(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$11(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->checkArtistInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$12(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    check-cast p0, Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->shareToWifi(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$showOptionMenu$13(Ljava/lang/String;)V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, La5/b;->c()La5/b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, La5/b;->b(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Z

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 18
    .line 19
    .line 20
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "Name=?"

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    new-array v2, v2, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    aput-object p1, v2, v3

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    const-string v0, ""

    .line 47
    .line 48
    iput-object v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 61
    .line 62
    const v1, 0x7f130162

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateUI()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 89
    .line 90
    const v3, 0x7f130160

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :goto_2
    return-void
.end method

.method private synthetic lambda$showOptionMenu$14(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, La5/b;->c()La5/b;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, La5/b;->b(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Z

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 18
    .line 19
    .line 20
    const-class v1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "Name=?"

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    new-array v2, v2, [Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    aput-object p1, v2, v3

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    const-string v1, ""

    .line 47
    .line 48
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/Album;->coverAudioPath:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 63
    .line 64
    new-instance p3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 65
    .line 66
    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 76
    .line 77
    if-eq v1, v2, :cond_1

    .line 78
    .line 79
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 84
    .line 85
    if-ne p2, v1, :cond_2

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :catchall_1
    move-exception p1

    .line 89
    goto :goto_2

    .line 90
    :cond_1
    :goto_1
    invoke-static {p3}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    :cond_2
    new-instance p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 99
    .line 100
    invoke-direct {p2}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object p1, p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 104
    .line 105
    iput-object v0, p2, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {}, La5/b;->c()La5/b;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1, p2}, La5/b;->e(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 119
    .line 120
    const p3, 0x7f1305fd

    .line 121
    .line 122
    .line 123
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateUI()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    new-instance p3, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 147
    .line 148
    const v1, 0x7f1305fc

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :goto_3
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$15(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LJ6/b;

    .line 6
    .line 7
    invoke-virtual {p0}, LJ6/b;->a()Ljava/lang/Runnable;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private synthetic lambda$showOptionMenu$3(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->isShowOptionDialog:Z

    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$4(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->insertNextPlayToWaitPlaySongList(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$5(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/v;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/Presenter/v;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$6(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->addToWaitPlaySongList(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$7(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/u;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/Presenter/u;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$8(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->addToPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$9(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    const/16 v0, 0x13

    .line 2
    .line 3
    invoke-static {v0, p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showSongInfo(ILandroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$updateYearAndDateDelay$1(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mStyle:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mYear:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Lt5/e$a;->e2(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$updateYearAndDateDelay$2(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 8
    .line 9
    iget-object p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mGenre:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p1, p2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mIssueDate:Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 20
    .line 21
    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    new-instance p3, Lcom/auraudio/music/Presenter/p;

    .line 27
    .line 28
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/Presenter/p;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private removeMediaListOnChangeListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private removeProviderEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private setDeleteIntent(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mDeleteIntent:Landroid/content/Intent;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mDeleteIntent:Landroid/content/Intent;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mDeleteIntent:Landroid/content/Intent;

    .line 13
    .line 14
    const-string v1, "DeleteAudioAction"

    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    const/4 v0, -0x1

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mDeleteIntent:Landroid/content/Intent;

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private updateAlbumInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    if-eqz p1, :cond_4

    .line 19
    .line 20
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateYearAndDateDelay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    :try_start_0
    new-instance p1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 43
    .line 44
    invoke-direct {p1}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 48
    .line 49
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 52
    .line 53
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const v4, 0x7f130737

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_1

    .line 69
    .line 70
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 71
    .line 72
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    const v3, 0x7f1301d7

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    goto :goto_1

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto :goto_2

    .line 86
    :cond_1
    :goto_1
    iput-object v2, p1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {}, La5/b;->c()La5/b;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2, p1}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_3

    .line 97
    .line 98
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    iget-object v3, p1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v2, v3}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-eqz v2, :cond_2

    .line 109
    .line 110
    move-object v1, v2

    .line 111
    goto :goto_3

    .line 112
    :cond_2
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 113
    .line 114
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 115
    .line 116
    .line 117
    const-class v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 118
    .line 119
    invoke-virtual {v2, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    const-string v3, "Path=?"

    .line 124
    .line 125
    const/4 v4, 0x1

    .line 126
    new-array v5, v4, [Ljava/lang/Object;

    .line 127
    .line 128
    iget-object p1, p1, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 129
    .line 130
    aput-object p1, v5, v0

    .line 131
    .line 132
    invoke-virtual {v2, v3, v5}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1, v4}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-eqz p1, :cond_3

    .line 145
    .line 146
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-nez v2, :cond_3

    .line 151
    .line 152
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 153
    .line 154
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 159
    .line 160
    invoke-direct {v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 161
    .line 162
    .line 163
    new-instance p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 164
    .line 165
    invoke-direct {p1, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 166
    .line 167
    .line 168
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 169
    .line 170
    .line 171
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    goto :goto_3

    .line 173
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    :cond_3
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 177
    .line 178
    invoke-interface {p1, v1}, Lt5/e$a;->u(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 179
    .line 180
    .line 181
    :cond_4
    return-void
.end method

.method private updateYearAndDateDelay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/w;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic v(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$updateYearAndDateDelay$1(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    return-void
.end method

.method public static synthetic w(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$5(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    return-void
.end method

.method public static synthetic x(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$9(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic y(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$10(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic z(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->lambda$showOptionMenu$8(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method


# virtual methods
.method public getIamgeLoaderListener()LY7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mImageLoadingListener:LY7/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mImageLoadingListener:LY7/a;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mImageLoadingListener:LY7/a;

    .line 13
    .line 14
    return-object v0
.end method

.method public getImageLoaderOptions()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mOptions:LS7/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LS7/c$b;

    .line 6
    .line 7
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f08048f

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, LT7/d;->e:LT7/d;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, LW7/e;

    .line 39
    .line 40
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Landroid/os/Handler;

    .line 48
    .line 49
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mOptions:LS7/c;

    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mOptions:LS7/c;

    .line 63
    .line 64
    return-object v0
.end method

.method public getView(Lt5/e$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->addProviderEventListener()V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->setDeleteIntent(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->k(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->closeBatchModeWithNoRefreshUI()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 10
    .line 11
    invoke-interface {v3}, Lt5/e$a;->e()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v4, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 16
    .line 17
    invoke-interface {v4}, Lt5/e$a;->g()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    new-instance v5, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$2;

    .line 22
    .line 23
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V

    .line 24
    .line 25
    .line 26
    sget-object v6, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 27
    .line 28
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 32
    .line 33
    invoke-interface {v0}, Lt5/e$a;->updateUI()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onClickChangeSortButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Click change show button!"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, p2, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickPlayRandomButton()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->removeProviderEventListener()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 17
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/e$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    move-result v0

    const/16 v1, 0x17

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 3
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 4
    invoke-virtual {p1}, LH4/f;->a()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mComeFrom:I

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateDatas()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 12
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 14
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateDatas()V

    const/4 p1, 0x1

    .line 15
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->setDeleteIntent(Z)V

    .line 16
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LH4/D;

    sget-object v1, LH4/D;->c:Ljava/lang/String;

    const/4 v2, -0x1

    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_1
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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p3}, Lcom/auraudio/music/tools/BatchModeTool;->toggleBatchSelec(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 26
    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    const-string p1, "###audioinfo must not be null###"

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string p2, "audio is null"

    .line 39
    .line 40
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const-string p2, "2#1@[05]"

    .line 45
    .line 46
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->setPlaylistName(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    new-instance p1, Landroid/content/Intent;

    .line 59
    .line 60
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 61
    .line 62
    const-class p3, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 63
    .line 64
    invoke-direct {p1, p2, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 65
    .line 66
    .line 67
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 68
    .line 69
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, p2, p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mRefreshAfterOnPause:Z

    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mRefreshAfterOnPause:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateAlbumInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mRefreshAfterOnPause:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->restoreModel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->removeUpdateUICallback()Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->saveModel()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public restoreModel()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ArsstinfoActivity_AlbumInfoModel"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getModel(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "ArsstinfoActivity_mComeFrom"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getModel(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 26
    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    check-cast v0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateDatas()V

    .line 34
    .line 35
    .line 36
    :cond_0
    instance-of v0, v1, Ljava/lang/Integer;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mComeFrom:I

    .line 41
    .line 42
    const/4 v2, -0x1

    .line 43
    if-ne v0, v2, :cond_1

    .line 44
    .line 45
    check-cast v1, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mComeFrom:I

    .line 52
    .line 53
    :cond_1
    return-void
.end method

.method public saveModel()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ArsstinfoActivity_AlbumInfoModel"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->saveModel(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mComeFrom:I

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "ArsstinfoActivity_mComeFrom"

    .line 23
    .line 24
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->saveModel(Ljava/lang/String;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V
    .locals 11

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->isShowOptionDialog:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->isShowOptionDialog:Z

    .line 19
    .line 20
    const v1, 0x7f130737

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const p4, 0x7f1301d7

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    :cond_2
    new-instance v1, LP6/A;

    .line 41
    .line 42
    const v2, 0x7f14016a

    .line 43
    .line 44
    .line 45
    const/16 v3, 0x62

    .line 46
    .line 47
    invoke-direct {v1, p1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 51
    .line 52
    .line 53
    const v2, 0x7f0d00e5

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, LP6/A;->m(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 60
    .line 61
    .line 62
    new-instance v2, Lcom/auraudio/music/Presenter/x;

    .line 63
    .line 64
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/x;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 68
    .line 69
    .line 70
    new-instance v2, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v3}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    const/4 v5, 0x0

    .line 92
    if-eqz v4, :cond_3

    .line 93
    .line 94
    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    sget-object v6, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 99
    .line 100
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-eqz v4, :cond_3

    .line 105
    .line 106
    const/4 v4, 0x1

    .line 107
    goto :goto_0

    .line 108
    :cond_3
    const/4 v4, 0x0

    .line 109
    :goto_0
    if-nez v4, :cond_4

    .line 110
    .line 111
    new-instance v6, LJ6/b;

    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    const v8, 0x7f130054

    .line 118
    .line 119
    .line 120
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    new-instance v8, Lcom/auraudio/music/Presenter/z;

    .line 125
    .line 126
    invoke-direct {v8, p2, p3, p1}, Lcom/auraudio/music/Presenter/z;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    .line 127
    .line 128
    .line 129
    const v9, 0x7f0803f0

    .line 130
    .line 131
    .line 132
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    new-instance v6, LJ6/b;

    .line 139
    .line 140
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    const v8, 0x7f13005a

    .line 145
    .line 146
    .line 147
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    new-instance v8, Lcom/auraudio/music/Presenter/A;

    .line 152
    .line 153
    invoke-direct {v8, p2, p3, p1}, Lcom/auraudio/music/Presenter/A;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    .line 154
    .line 155
    .line 156
    const v9, 0x7f0803d5

    .line 157
    .line 158
    .line 159
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    :cond_4
    new-instance v6, LJ6/b;

    .line 166
    .line 167
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    const v8, 0x7f130057

    .line 172
    .line 173
    .line 174
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    new-instance v8, Lcom/auraudio/music/Presenter/B;

    .line 179
    .line 180
    invoke-direct {v8, p1, p2, p3}, Lcom/auraudio/music/Presenter/B;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 181
    .line 182
    .line 183
    const v9, 0x7f0803d4

    .line 184
    .line 185
    .line 186
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    new-instance v6, LJ6/b;

    .line 193
    .line 194
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    const v8, 0x7f130631

    .line 199
    .line 200
    .line 201
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    new-instance v8, Lcom/auraudio/music/Presenter/C;

    .line 206
    .line 207
    invoke-direct {v8, p1, p2, p3}, Lcom/auraudio/music/Presenter/C;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 208
    .line 209
    .line 210
    const v9, 0x7f0803fe

    .line 211
    .line 212
    .line 213
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    if-nez v3, :cond_5

    .line 220
    .line 221
    if-nez v4, :cond_5

    .line 222
    .line 223
    new-instance v3, LJ6/b;

    .line 224
    .line 225
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    const v7, 0x7f1301e5

    .line 230
    .line 231
    .line 232
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    new-instance v7, Lcom/auraudio/music/Presenter/D;

    .line 237
    .line 238
    invoke-direct {v7, p1, p2, p3}, Lcom/auraudio/music/Presenter/D;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 239
    .line 240
    .line 241
    const v8, 0x7f0803e5

    .line 242
    .line 243
    .line 244
    invoke-direct {v3, v6, v8, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 245
    .line 246
    .line 247
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    :cond_5
    if-nez v4, :cond_a

    .line 251
    .line 252
    new-instance v3, LJ6/b;

    .line 253
    .line 254
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    const v6, 0x7f13060c

    .line 259
    .line 260
    .line 261
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    new-instance v6, Lcom/auraudio/music/Presenter/E;

    .line 266
    .line 267
    invoke-direct {v6, p1, p2, p3}, Lcom/auraudio/music/Presenter/E;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 268
    .line 269
    .line 270
    const v7, 0x7f0803dd

    .line 271
    .line 272
    .line 273
    invoke-direct {v3, v4, v7, v6}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 274
    .line 275
    .line 276
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 280
    .line 281
    .line 282
    move-result v3

    .line 283
    const v4, 0x7f0803fc

    .line 284
    .line 285
    .line 286
    if-nez v3, :cond_6

    .line 287
    .line 288
    new-instance v3, LJ6/b;

    .line 289
    .line 290
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 291
    .line 292
    .line 293
    move-result-object v6

    .line 294
    const v7, 0x7f1305f3

    .line 295
    .line 296
    .line 297
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    new-instance v7, Lcom/auraudio/music/Presenter/q;

    .line 302
    .line 303
    invoke-direct {v7, p1, p2, p3}, Lcom/auraudio/music/Presenter/q;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 304
    .line 305
    .line 306
    invoke-direct {v3, v6, v4, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 307
    .line 308
    .line 309
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    :cond_6
    :try_start_0
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 317
    .line 318
    new-instance v6, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 319
    .line 320
    invoke-direct {v6, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 321
    .line 322
    .line 323
    new-instance v7, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 324
    .line 325
    invoke-direct {v7}, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;-><init>()V

    .line 326
    .line 327
    .line 328
    iput-object p4, v7, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->name:Ljava/lang/String;

    .line 329
    .line 330
    iget-object v8, v6, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 331
    .line 332
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 333
    .line 334
    .line 335
    move-result-object v9

    .line 336
    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 337
    .line 338
    if-eq v9, v10, :cond_7

    .line 339
    .line 340
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    sget-object v9, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 345
    .line 346
    if-ne v3, v9, :cond_8

    .line 347
    .line 348
    goto :goto_1

    .line 349
    :catchall_0
    move-exception v3

    .line 350
    goto :goto_2

    .line 351
    :cond_7
    :goto_1
    invoke-static {v6}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-virtual {v3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v8

    .line 359
    :cond_8
    iput-object v8, v7, Lcom/auraudio/music/database/entity/local/AlbumConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 360
    .line 361
    invoke-static {}, La5/b;->c()La5/b;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    invoke-virtual {v3, v7}, La5/b;->f(Lcom/auraudio/music/database/entity/local/AlbumConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumConfigModel;

    .line 366
    .line 367
    .line 368
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 369
    if-eqz v3, :cond_9

    .line 370
    .line 371
    new-instance v3, LJ6/b;

    .line 372
    .line 373
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 374
    .line 375
    const v7, 0x7f13073b

    .line 376
    .line 377
    .line 378
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    new-instance v7, Lcom/auraudio/music/Presenter/r;

    .line 383
    .line 384
    invoke-direct {v7, p0, p4}, Lcom/auraudio/music/Presenter/r;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    invoke-direct {v3, v6, v4, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    goto :goto_3

    .line 394
    :goto_2
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 395
    .line 396
    .line 397
    :cond_9
    new-instance v3, LJ6/b;

    .line 398
    .line 399
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 400
    .line 401
    const v7, 0x7f1305f9

    .line 402
    .line 403
    .line 404
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    new-instance v7, Lcom/auraudio/music/Presenter/s;

    .line 409
    .line 410
    invoke-direct {v7, p0, p4, p2, p3}, Lcom/auraudio/music/Presenter/s;-><init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 411
    .line 412
    .line 413
    invoke-direct {v3, v6, v4, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 414
    .line 415
    .line 416
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    :cond_a
    :goto_3
    invoke-virtual {v1}, LP6/A;->s()Landroid/view/View;

    .line 420
    .line 421
    .line 422
    move-result-object p4

    .line 423
    const v3, 0x7f0a0258

    .line 424
    .line 425
    .line 426
    invoke-virtual {p4, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 427
    .line 428
    .line 429
    move-result-object p4

    .line 430
    check-cast p4, Landroid/widget/ListView;

    .line 431
    .line 432
    iget-object v3, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 433
    .line 434
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 435
    .line 436
    .line 437
    move-result-object p2

    .line 438
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 439
    .line 440
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object p2

    .line 444
    new-instance p3, Ljava/lang/StringBuilder;

    .line 445
    .line 446
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 447
    .line 448
    .line 449
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 450
    .line 451
    .line 452
    move-result-object v4

    .line 453
    const v6, 0x7f130635

    .line 454
    .line 455
    .line 456
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 461
    .line 462
    .line 463
    const-string v4, " : "

    .line 464
    .line 465
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 466
    .line 467
    .line 468
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object p2

    .line 475
    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 476
    .line 477
    .line 478
    new-instance p2, LJ6/a;

    .line 479
    .line 480
    invoke-direct {p2, p1, v2, v5, v0}, LJ6/a;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {p4, p2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 484
    .line 485
    .line 486
    new-instance p1, Lcom/auraudio/music/Presenter/y;

    .line 487
    .line 488
    invoke-direct {p1, v2, v1}, Lcom/auraudio/music/Presenter/y;-><init>(Ljava/util/List;LP6/A;)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {p4, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v1}, LP6/A;->show()V

    .line 495
    .line 496
    .line 497
    return-void
.end method

.method public updateDatas()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 7
    .line 8
    iget v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mComeFrom:I

    .line 9
    .line 10
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->initMediaListInAlbumInfo(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 16
    .line 17
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 24
    .line 25
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    invoke-interface {v0, v1, v2, v3}, Lt5/e$a;->r(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public updateUI()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mAlbumInfoModel:Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mView:Lt5/e$a;

    .line 14
    .line 15
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, v3}, Lt5/e$a;->r(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->mMyList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->updateAlbumInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
