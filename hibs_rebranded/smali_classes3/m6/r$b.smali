.class public Lm6/r$b;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm6/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lm6/r;


# direct methods
.method public constructor <init>(Lm6/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/r$b;->a:Lm6/r;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lm6/r$b;->a:Lm6/r;

    .line 12
    .line 13
    invoke-static {v0}, Lm6/r;->c(Lm6/r;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;

    .line 22
    .line 23
    new-instance v9, Lp6/d;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getId()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getContentId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getCover()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->getDescription()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtistName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtistId()J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    long-to-int v8, v0

    .line 58
    const-string v1, "ALBUMS"

    .line 59
    .line 60
    move-object v0, v9

    .line 61
    invoke-direct/range {v0 .. v8}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lm6/r$b;->a:Lm6/r;

    .line 65
    .line 66
    invoke-static {p1}, Lm6/r;->d(Lm6/r;)Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, Landroid/content/Intent;

    .line 71
    .line 72
    iget-object v1, p0, Lm6/r$b;->a:Lm6/r;

    .line 73
    .line 74
    invoke-static {v1}, Lm6/r;->d(Lm6/r;)Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const-class v2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 79
    .line 80
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance v0, LH4/h;

    .line 91
    .line 92
    const/16 v1, 0x26

    .line 93
    .line 94
    const/16 v2, 0x27

    .line 95
    .line 96
    invoke-direct {v0, v1, v2, v9}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method
