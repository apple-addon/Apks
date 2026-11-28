.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/c$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isLogin()V
    .locals 4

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
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;

    .line 8
    .line 9
    iget-object v2, v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 10
    .line 11
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ge v1, v2, :cond_0

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;

    .line 22
    .line 23
    iget-object v2, v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 24
    .line 25
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getTrackList()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;

    .line 34
    .line 35
    iget-object v3, v3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 36
    .line 37
    invoke-static {v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 56
    .line 57
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 64
    .line 65
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;

    .line 66
    .line 67
    iget-object v2, v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 68
    .line 69
    const-class v3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 70
    .line 71
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 72
    .line 73
    .line 74
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;

    .line 75
    .line 76
    iget-object v2, v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity$k;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 77
    .line 78
    invoke-virtual {v2, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v2, Lj6/j;

    .line 86
    .line 87
    sget v3, Lj6/j;->c:I

    .line 88
    .line 89
    invoke-direct {v2, v0, v3}, Lj6/j;-><init>(Ljava/lang/Object;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v2}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
