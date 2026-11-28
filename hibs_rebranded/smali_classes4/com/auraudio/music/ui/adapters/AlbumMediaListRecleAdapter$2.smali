.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->checkIsAllMusicIsMmq(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field final synthetic val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field final synthetic val$audioInfoMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field final synthetic val$vh:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$audioInfoMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$vh:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4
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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$audioInfoMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    :goto_0
    const/4 v2, 0x0

    .line 15
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$audioInfoMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-ge v2, v3, :cond_2

    .line 22
    .line 23
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$audioInfoMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-ne v3, v1, :cond_1

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    const/4 p1, 0x0

    .line 41
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    if-eqz p1, :cond_3

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$vh:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 47
    .line 48
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$vh:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 57
    .line 58
    const/16 v1, 0x8

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$audioInfoMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 64
    .line 65
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShow(Z)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$albumInfo:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 74
    .line 75
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShowLoadAt(J)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$2;->val$vh:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$AlbumViewHolder;->mGridview_item_mmqshow:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
