.class public Lcom/auraudio/music/ui/fragment/Z$b;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z;->g2(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

.field public final synthetic c:Ljava/lang/Runnable;

.field public final synthetic d:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->d:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$b;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/ui/fragment/Z$b;->c:Ljava/lang/Runnable;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Z$b;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/Z$b;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$b;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShow(Z)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 55
    .line 56
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShowLoadAt(J)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/meta/Album;->isAllMmq:Ljava/lang/Integer;

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->c:Ljava/lang/Runnable;

    .line 93
    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 97
    .line 98
    .line 99
    :cond_4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShow(Z)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->setMmqShowLoadAt(J)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;->isAllMmq:Ljava/lang/Integer;

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->b:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/Album;->save()Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$b;->c:Ljava/lang/Runnable;

    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method
