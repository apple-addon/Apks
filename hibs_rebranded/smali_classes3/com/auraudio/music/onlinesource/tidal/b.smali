.class public Lcom/auraudio/music/onlinesource/tidal/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/tidal/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/tidal/b$c;,
        Lcom/auraudio/music/onlinesource/tidal/b$b;
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/String; = "ArtistId"

.field public static final i:Ljava/lang/String; = "Name"

.field public static final j:Ljava/lang/String; = "CoverUrl"

.field public static final k:Ljava/lang/String; = "ClassifyName"


# instance fields
.field public a:Lcom/auraudio/music/onlinesource/tidal/a$a;

.field public b:Landroid/app/Activity;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public e:LH4/h;

.field public f:I

.field public g:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->f:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/onlinesource/tidal/b;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/b;->d(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Lcom/auraudio/music/onlinesource/tidal/b;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/b;->i(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private d(Ljava/lang/String;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->c:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->c:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Ljava/lang/Integer;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    return v0

    .line 35
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p1, -0x1

    .line 39
    return p1
.end method

.method private e()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "ArtistId"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lm6/f;

    .line 19
    .line 20
    const-string v3, "tracks"

    .line 21
    .line 22
    invoke-direct {v2, v3, v0}, Lm6/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    new-instance v2, Lm6/f;

    .line 29
    .line 30
    const-string v3, "albums"

    .line 31
    .line 32
    invoke-direct {v2, v3, v0}, Lm6/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    new-instance v2, Lm6/f;

    .line 39
    .line 40
    const-string v3, "artists"

    .line 41
    .line 42
    invoke-direct {v2, v3, v0}, Lm6/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    return-object v1
.end method

.method private f()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f1306e5

    .line 7
    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    const v1, 0x7f130065

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    const v1, 0x7f130610

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method private g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/onlinesource/tidal/a$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/b$c;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/tidal/b$c;-><init>(Lcom/auraudio/music/onlinesource/tidal/b;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private h(I)V
    .locals 5

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-ne p1, v0, :cond_3

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/auraudio/music/onlinesource/tidal/a$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 17
    .line 18
    new-instance v3, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v4, "tag-n debug 3-23 notifyFragmentHidden list size()"

    .line 24
    .line 25
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-ge v0, v3, :cond_2

    .line 52
    .line 53
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-nez v3, :cond_0

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_0
    if-ne v0, p1, :cond_1

    .line 63
    .line 64
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Landroidx/fragment/app/Fragment;

    .line 71
    .line 72
    invoke-virtual {v3, v2}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Landroidx/fragment/app/Fragment;

    .line 83
    .line 84
    invoke-virtual {v3, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 85
    .line 86
    .line 87
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->f:I

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 94
    .line 95
    iget v3, p0, Lcom/auraudio/music/onlinesource/tidal/b;->f:I

    .line 96
    .line 97
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 107
    .line 108
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 113
    .line 114
    invoke-virtual {p1, v2}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 115
    .line 116
    .line 117
    :goto_2
    return-void
.end method

.method private i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/onlinesource/tidal/a$a;->updateSelectPosition(I)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/b;->h(I)V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->f:I

    .line 10
    .line 11
    return-void
.end method

.method private j()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->g:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/b$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/b$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/b;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->g:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->g:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private p()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private q()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->g:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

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
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->g:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/onlinesource/tidal/a$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->g()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->updateDatas()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->j()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->k()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public initMenuListener(Ljava/util/HashMap;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    const v1, 0x7f1306e5

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x7f130065

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const v3, 0x7f130633

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 37
    .line 38
    const v4, 0x7f130610

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 56
    .line 57
    new-instance v5, Lcom/auraudio/music/onlinesource/tidal/b$b;

    .line 58
    .line 59
    invoke-direct {v5, p0, v0}, Lcom/auraudio/music/onlinesource/tidal/b$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/b;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 76
    .line 77
    new-instance v4, Lcom/auraudio/music/onlinesource/tidal/b$b;

    .line 78
    .line 79
    invoke-direct {v4, p0, v1}, Lcom/auraudio/music/onlinesource/tidal/b$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/b;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_2

    .line 90
    .line 91
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 96
    .line 97
    new-instance v1, Lcom/auraudio/music/onlinesource/tidal/b$b;

    .line 98
    .line 99
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/onlinesource/tidal/b$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/b;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 116
    .line 117
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/b$b;

    .line 118
    .line 119
    invoke-direct {v0, p0, v3}, Lcom/auraudio/music/onlinesource/tidal/b$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/b;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    :cond_3
    return-void
.end method

.method public l(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f1306e5

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const v0, 0x7f130065

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const v0, 0x7f130610

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 81
    .line 82
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const v0, 0x7f130633

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_3

    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 111
    .line 112
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    goto :goto_0

    .line 121
    :cond_3
    const/4 p1, 0x0

    .line 122
    :goto_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/b;->d(Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 127
    .line 128
    invoke-interface {p2}, Lcom/auraudio/music/onlinesource/tidal/a$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p2, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public m(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f1306e5

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v2, 0x7f130633

    .line 19
    .line 20
    .line 21
    const v3, 0x7f130610

    .line 22
    .line 23
    .line 24
    const v4, 0x7f130065

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    const/4 v6, 0x0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 46
    .line 47
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 48
    .line 49
    .line 50
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 65
    .line 66
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 67
    .line 68
    .line 69
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 70
    .line 71
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 84
    .line 85
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 86
    .line 87
    .line 88
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 89
    .line 90
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 103
    .line 104
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 110
    .line 111
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_1

    .line 124
    .line 125
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 126
    .line 127
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 140
    .line 141
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 142
    .line 143
    .line 144
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 145
    .line 146
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 159
    .line 160
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 161
    .line 162
    .line 163
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 164
    .line 165
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 178
    .line 179
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 180
    .line 181
    .line 182
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 183
    .line 184
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 197
    .line 198
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 204
    .line 205
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_2

    .line 218
    .line 219
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 220
    .line 221
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 234
    .line 235
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 236
    .line 237
    .line 238
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 239
    .line 240
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 253
    .line 254
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 255
    .line 256
    .line 257
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 258
    .line 259
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 260
    .line 261
    .line 262
    move-result-object p2

    .line 263
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p2

    .line 267
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 272
    .line 273
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 274
    .line 275
    .line 276
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 277
    .line 278
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 291
    .line 292
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 293
    .line 294
    .line 295
    goto :goto_0

    .line 296
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 297
    .line 298
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result p2

    .line 310
    if-eqz p2, :cond_3

    .line 311
    .line 312
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 313
    .line 314
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 315
    .line 316
    .line 317
    move-result-object p2

    .line 318
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p2

    .line 322
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object p2

    .line 326
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 327
    .line 328
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 329
    .line 330
    .line 331
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 332
    .line 333
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 334
    .line 335
    .line 336
    move-result-object p2

    .line 337
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 346
    .line 347
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 348
    .line 349
    .line 350
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 351
    .line 352
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 353
    .line 354
    .line 355
    move-result-object p2

    .line 356
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p2

    .line 360
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 365
    .line 366
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 367
    .line 368
    .line 369
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 370
    .line 371
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 372
    .line 373
    .line 374
    move-result-object p2

    .line 375
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object p2

    .line 379
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 384
    .line 385
    invoke-virtual {p1, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 386
    .line 387
    .line 388
    :cond_3
    :goto_0
    return-void
.end method

.method public n(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f1306e5

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v2, 0x7f130633

    .line 19
    .line 20
    .line 21
    const v3, 0x7f130610

    .line 22
    .line 23
    .line 24
    const v4, 0x7f130065

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    const/4 v6, 0x0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 46
    .line 47
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 48
    .line 49
    .line 50
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 65
    .line 66
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 67
    .line 68
    .line 69
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 70
    .line 71
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 84
    .line 85
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 86
    .line 87
    .line 88
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 89
    .line 90
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 103
    .line 104
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 110
    .line 111
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_1

    .line 124
    .line 125
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 126
    .line 127
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 140
    .line 141
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 142
    .line 143
    .line 144
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 145
    .line 146
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 159
    .line 160
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 161
    .line 162
    .line 163
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 164
    .line 165
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 178
    .line 179
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 180
    .line 181
    .line 182
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 183
    .line 184
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 197
    .line 198
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 204
    .line 205
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_2

    .line 218
    .line 219
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 220
    .line 221
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 234
    .line 235
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 236
    .line 237
    .line 238
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 239
    .line 240
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 253
    .line 254
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 255
    .line 256
    .line 257
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 258
    .line 259
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 260
    .line 261
    .line 262
    move-result-object p2

    .line 263
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p2

    .line 267
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 272
    .line 273
    invoke-virtual {p2, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 274
    .line 275
    .line 276
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 277
    .line 278
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 291
    .line 292
    invoke-virtual {p1, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 293
    .line 294
    .line 295
    goto :goto_0

    .line 296
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 297
    .line 298
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result p2

    .line 310
    if-eqz p2, :cond_3

    .line 311
    .line 312
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 313
    .line 314
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 315
    .line 316
    .line 317
    move-result-object p2

    .line 318
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object p2

    .line 322
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object p2

    .line 326
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 327
    .line 328
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 329
    .line 330
    .line 331
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 332
    .line 333
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 334
    .line 335
    .line 336
    move-result-object p2

    .line 337
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 346
    .line 347
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 348
    .line 349
    .line 350
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 351
    .line 352
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 353
    .line 354
    .line 355
    move-result-object p2

    .line 356
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p2

    .line 360
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 365
    .line 366
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 367
    .line 368
    .line 369
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 370
    .line 371
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 372
    .line 373
    .line 374
    move-result-object p2

    .line 375
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object p2

    .line 379
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 384
    .line 385
    invoke-virtual {p1, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 386
    .line 387
    .line 388
    :cond_3
    :goto_0
    return-void
.end method

.method public o(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "AllSongPlaylistFragment"

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0x7f130633

    .line 8
    .line 9
    .line 10
    const v2, 0x7f130610

    .line 11
    .line 12
    .line 13
    const v3, 0x7f130065

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    const v5, 0x7f1306e5

    .line 18
    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 38
    .line 39
    invoke-virtual {p2, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 40
    .line 41
    .line 42
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 57
    .line 58
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 62
    .line 63
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 76
    .line 77
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 78
    .line 79
    .line 80
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 81
    .line 82
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 95
    .line 96
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 97
    .line 98
    .line 99
    goto/16 :goto_0

    .line 100
    .line 101
    :cond_0
    const-string v0, "ArtistPlaylistFragment"

    .line 102
    .line 103
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_1

    .line 108
    .line 109
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 110
    .line 111
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 124
    .line 125
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 126
    .line 127
    .line 128
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 129
    .line 130
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 143
    .line 144
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 145
    .line 146
    .line 147
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 148
    .line 149
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 162
    .line 163
    invoke-virtual {p2, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 164
    .line 165
    .line 166
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 167
    .line 168
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 181
    .line 182
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 183
    .line 184
    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :cond_1
    const-string v0, "StylePlaylistFragment"

    .line 188
    .line 189
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-eqz v0, :cond_2

    .line 194
    .line 195
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 196
    .line 197
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 210
    .line 211
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 212
    .line 213
    .line 214
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 215
    .line 216
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 229
    .line 230
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 231
    .line 232
    .line 233
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 234
    .line 235
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 248
    .line 249
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 250
    .line 251
    .line 252
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 253
    .line 254
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 267
    .line 268
    invoke-virtual {p1, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 269
    .line 270
    .line 271
    goto :goto_0

    .line 272
    :cond_2
    const-string v0, "AlbumPlaylistFragment"

    .line 273
    .line 274
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result p2

    .line 278
    if-eqz p2, :cond_3

    .line 279
    .line 280
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 281
    .line 282
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object p2

    .line 294
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 295
    .line 296
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 297
    .line 298
    .line 299
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 300
    .line 301
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object p2

    .line 313
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 314
    .line 315
    invoke-virtual {p2, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 316
    .line 317
    .line 318
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 319
    .line 320
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 321
    .line 322
    .line 323
    move-result-object p2

    .line 324
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p2

    .line 328
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object p2

    .line 332
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 333
    .line 334
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 335
    .line 336
    .line 337
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 338
    .line 339
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object p2

    .line 347
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 352
    .line 353
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 354
    .line 355
    .line 356
    :cond_3
    :goto_0
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->e:LH4/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->e:LH4/h;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->e:LH4/h;

    .line 16
    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->p()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->q()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/onlinesource/tidal/a$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/onlinesource/tidal/a$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->f:I

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public updateDatas()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->f()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->c:Ljava/util/List;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lcom/auraudio/music/onlinesource/tidal/a$a;->updateMenuView(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b;->e()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->d:Ljava/util/List;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 19
    .line 20
    invoke-interface {v1, v0}, Lcom/auraudio/music/onlinesource/tidal/a$a;->updateFragmentDatas(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "Name"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const-string v2, "ArtistId"

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v3, "CoverUrl"

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const-string v4, "ClassifyName"

    .line 48
    .line 49
    invoke-virtual {v0, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/tidal/b;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 54
    .line 55
    invoke-interface {v4, v1, v3, v0}, Lcom/auraudio/music/onlinesource/tidal/a$a;->s1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->f:I

    .line 59
    .line 60
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/tidal/b;->h(I)V

    .line 61
    .line 62
    .line 63
    new-instance v0, LH4/h;

    .line 64
    .line 65
    const/16 v1, 0x2a

    .line 66
    .line 67
    invoke-direct {v0, v1, v1, v2}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b;->e:LH4/h;

    .line 71
    .line 72
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/b;->e:LH4/h;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
