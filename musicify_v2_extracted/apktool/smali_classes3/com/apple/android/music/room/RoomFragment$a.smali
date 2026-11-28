.class public final Lcom/apple/android/music/room/RoomFragment$a;
.super Lq8/W2;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/RoomFragment;->s1()Lq8/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/room/RoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/RoomFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/RoomFragment$a;->b:Lcom/apple/android/music/room/RoomFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/RoomFragment$a;->b:Lcom/apple/android/music/room/RoomFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/room/BaseRoomFragment;->g:Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 4
    .line 5
    iget-boolean v0, v0, Lcom/apple/android/music/room/BaseRoomViewModel;->isFromCache:Z

    .line 6
    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0xe

    .line 14
    .line 15
    const/4 v2, -0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    move-object v0, p2

    .line 19
    check-cast v0, Lcom/apple/android/music/model/UploadedVideo;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/model/UploadedVideo;->getPlaybackDuration()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    :goto_0
    long-to-int v0, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/16 v1, 0x1e

    .line 28
    .line 29
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    move-object v0, p2

    .line 32
    check-cast v0, Lcom/apple/android/music/model/Movie;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/16 v1, 0x21

    .line 40
    .line 41
    if-ne v0, v1, :cond_2

    .line 42
    .line 43
    move-object v0, p2

    .line 44
    check-cast v0, Lcom/apple/android/music/model/Show;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/16 v1, 0x1b

    .line 52
    .line 53
    if-ne v0, v1, :cond_3

    .line 54
    .line 55
    move-object v0, p2

    .line 56
    check-cast v0, Lcom/apple/android/music/model/TvEpisode;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackDuration()J

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    move v0, v2

    .line 64
    :goto_1
    if-ne v0, v2, :cond_4

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {v0, v1}, LBj/a;->d(ILjava/lang/StringBuilder;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :goto_2
    if-nez v0, :cond_5

    .line 78
    .line 79
    invoke-super {p0, p1, p2, p3}, Lq8/W2;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_5
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_6
    invoke-super {p0, p1, p2, p3}, Lq8/W2;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final f(Landroid/content/Context;LZ6/f;)Lcom/apple/android/music/common/R0;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/RoomFragment$a;->b:Lcom/apple/android/music/room/RoomFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/room/RoomFragment;->k:Lcom/apple/android/music/common/C0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, v0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 8
    .line 9
    if-ne v1, p2, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/C0;

    .line 13
    .line 14
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/room/RoomFragment;->k:Lcom/apple/android/music/common/C0;

    .line 18
    .line 19
    return-object v0
.end method

.method public final u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const v0, 0x7f07013a

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    float-to-int p3, p3

    .line 27
    int-to-float v3, p3

    .line 28
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move v2, p2

    .line 31
    move-object v4, p4

    .line 32
    move v5, p5

    .line 33
    invoke-super/range {v0 .. v5}, Lq8/W2;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-super/range {p0 .. p5}, Lq8/W2;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final z()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
