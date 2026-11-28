.class public Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public mAlbumArtistName:Ljava/lang/String;

.field public mAlbumCoverBitmap:Landroid/graphics/Bitmap;

.field public mAlbumCoverUrl:Ljava/lang/String;

.field public mAlbumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field public mAlbumName:Ljava/lang/String;

.field public mArtistName:Ljava/lang/String;

.field public mGenre:Ljava/lang/String;

.field public mIssueDate:Ljava/lang/String;

.field mUnknow:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 8

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p5

    move-object v7, p6

    .line 2
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->ensueUnknowString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    goto :goto_0

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->getUnknowString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumName:Ljava/lang/String;

    :goto_0
    if-eqz p2, :cond_1

    .line 6
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->ensueUnknowString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    goto :goto_1

    .line 7
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->getUnknowString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    :goto_1
    if-eqz p3, :cond_2

    .line 8
    invoke-direct {p0, p3}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->ensueUnknowString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mGenre:Ljava/lang/String;

    goto :goto_2

    .line 9
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->getUnknowString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mGenre:Ljava/lang/String;

    :goto_2
    if-eqz p4, :cond_3

    .line 10
    invoke-direct {p0, p4}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->ensueUnknowString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mIssueDate:Ljava/lang/String;

    goto :goto_3

    .line 11
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->getUnknowString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mIssueDate:Ljava/lang/String;

    :goto_3
    if-eqz p2, :cond_4

    .line 12
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    goto :goto_4

    .line 13
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->getUnknowString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mArtistName:Ljava/lang/String;

    .line 14
    :goto_4
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumCoverUrl:Ljava/lang/String;

    .line 15
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumCoverBitmap:Landroid/graphics/Bitmap;

    .line 16
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 8

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v7, p6

    .line 1
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    return-void
.end method

.method private ensueUnknowString(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->db_style_name:I

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_0

    .line 60
    .line 61
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->db_year_name:I

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_0

    .line 80
    .line 81
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_1

    .line 100
    .line 101
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->unknow_media_name:I

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    :cond_1
    return-object p1
.end method

.method private getUnknowString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mUnknow:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow_media_name:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mUnknow:Ljava/lang/String;

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mUnknow:Ljava/lang/String;

    .line 26
    .line 27
    return-object v0
.end method


# virtual methods
.method public getAlbumArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumArtistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAlbumArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->mAlbumArtistName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
