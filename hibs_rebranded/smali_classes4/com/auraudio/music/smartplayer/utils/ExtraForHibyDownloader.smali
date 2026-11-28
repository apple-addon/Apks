.class public Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mDefaultImageRes:I

.field private mFromAlbum:Z


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->mFromAlbum:Z

    .line 3
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->mDefaultImageRes:I

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput p1, p0, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->mDefaultImageRes:I

    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->mFromAlbum:Z

    return-void
.end method


# virtual methods
.method public getDefaultImageRes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->mDefaultImageRes:I

    .line 2
    .line 3
    return v0
.end method

.method public getIsFromAlbum()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;->mFromAlbum:Z

    .line 2
    .line 3
    return v0
.end method
