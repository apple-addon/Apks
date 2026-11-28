.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumGroupActivity;
.super Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public F3(Lp6/b;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Landroid/content/Intent;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 6
    .line 7
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->k:Ln6/a;

    .line 14
    .line 15
    instance-of v1, v1, Lg6/c;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    new-instance v1, Lp6/d;

    .line 20
    .line 21
    invoke-virtual/range {p1 .. p1}, Lp6/b;->a()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual/range {p1 .. p1}, Lp6/b;->d()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-virtual/range {p1 .. p1}, Lp6/b;->c()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-virtual/range {p1 .. p1}, Lp6/b;->e()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    const/4 v10, 0x0

    .line 38
    const-string v3, "ALBUMS"

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    const-string v8, ""

    .line 42
    .line 43
    move-object v2, v1

    .line 44
    invoke-direct/range {v2 .. v10}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    new-instance v1, Lp6/d;

    .line 49
    .line 50
    invoke-virtual/range {p1 .. p1}, Lp6/b;->a()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v14

    .line 54
    invoke-virtual/range {p1 .. p1}, Lp6/b;->d()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v15

    .line 58
    invoke-virtual/range {p1 .. p1}, Lp6/b;->c()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v16

    .line 62
    invoke-virtual/range {p1 .. p1}, Lp6/b;->e()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v18

    .line 66
    const/16 v19, 0x0

    .line 67
    .line 68
    const-string v12, "PLAYLISTS"

    .line 69
    .line 70
    const/4 v13, 0x0

    .line 71
    const-string v17, ""

    .line 72
    .line 73
    move-object v11, v1

    .line 74
    invoke-direct/range {v11 .. v19}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    new-instance v3, LH4/h;

    .line 82
    .line 83
    const/16 v4, 0x2e

    .line 84
    .line 85
    const/16 v5, 0x2d

    .line 86
    .line 87
    invoke-direct {v3, v4, v5, v1}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v3}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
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

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x2e

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ln6/a;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->k:Ln6/a;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/OnlineSourceAlbumGroupActivity;->updateDatas()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
