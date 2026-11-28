.class public Lm6/t$a;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm6/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lm6/t;


# direct methods
.method public constructor <init>(Lm6/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/t$a;->a:Lm6/t;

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
    iget-object v0, p0, Lm6/t$a;->a:Lm6/t;

    .line 12
    .line 13
    invoke-static {v0}, Lm6/t;->c(Lm6/t;)Ljava/util/List;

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
    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 22
    .line 23
    new-instance v9, Lp6/d;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getContentId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getCover()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getDescription()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getArtistName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getArtistId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    long-to-int v8, v0

    .line 54
    const-string v1, "PLAYLISTS"

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    move-object v0, v9

    .line 58
    invoke-direct/range {v0 .. v8}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lm6/t$a;->a:Lm6/t;

    .line 62
    .line 63
    invoke-static {p1}, Lm6/t;->d(Lm6/t;)Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v0, Landroid/content/Intent;

    .line 68
    .line 69
    iget-object v1, p0, Lm6/t$a;->a:Lm6/t;

    .line 70
    .line 71
    invoke-static {v1}, Lm6/t;->d(Lm6/t;)Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-class v2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 76
    .line 77
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    new-instance v0, LH4/h;

    .line 88
    .line 89
    const/16 v1, 0x26

    .line 90
    .line 91
    const/16 v2, 0x27

    .line 92
    .line 93
    invoke-direct {v0, v1, v2, v9}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    return-void
.end method
