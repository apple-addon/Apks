.class public Lcom/auraudio/music/Cayin/MainCayinLanActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;
    }
.end annotation


# static fields
.field public static final q:Ljava/lang/String; = "MainCayinLanActivity"


# instance fields
.field public a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/widget/RelativeLayout;",
            ">;"
        }
    .end annotation
.end field

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/ImageButton;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/ImageButton;

.field public i:Z

.field public j:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field public k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

.field public l:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation
.end field

.field public m:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

.field public n:Loa/c;

.field public o:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

.field public p:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->i:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->n:Loa/c;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->W3(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a4(Z)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->r4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->c4(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->t4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic T3()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setHibySpdifDevice()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic X3(Lja/D;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->isFavorite()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/IsFavoriteEvent;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/tools/IsFavoriteEvent;-><init>(ZLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v1}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0}, Lja/k;->onComplete()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private i4()V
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

.method private initBottomPlayBar()V
    .locals 3

    .line 1
    const v0, 0x7f0a0692

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a0695

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->c:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a03e8

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/ImageButton;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->d:Landroid/widget/ImageButton;

    .line 33
    .line 34
    const v0, 0x7f0a03e0

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/ImageButton;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->e:Landroid/widget/ImageButton;

    .line 44
    .line 45
    const v0, 0x7f0a03e4

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/ImageButton;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->f:Landroid/widget/ImageButton;

    .line 55
    .line 56
    const v0, 0x7f0a03e3

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/ImageButton;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->g:Landroid/widget/ImageButton;

    .line 66
    .line 67
    const v0, 0x7f0a03e2

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroid/widget/ImageButton;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->h:Landroid/widget/ImageButton;

    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->d:Landroid/widget/ImageButton;

    .line 79
    .line 80
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->e:Landroid/widget/ImageButton;

    .line 84
    .line 85
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->f:Landroid/widget/ImageButton;

    .line 89
    .line 90
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->g:Landroid/widget/ImageButton;

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->h:Landroid/widget/ImageButton;

    .line 99
    .line 100
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 101
    .line 102
    .line 103
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->f:Landroid/widget/ImageButton;

    .line 108
    .line 109
    const v2, 0x7f0804ba

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->h:Landroid/widget/ImageButton;

    .line 120
    .line 121
    const v2, 0x7f0804ae

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->g:Landroid/widget/ImageButton;

    .line 132
    .line 133
    const v2, 0x7f0804b1

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->I3()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->updateUI()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->Q3()V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method private initUI()V
    .locals 9
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    const v0, 0x7f0a0700

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    const v1, 0x7f0a0706

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    const v2, 0x7f0a0709

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 27
    .line 28
    const v3, 0x7f0a0710

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    const v4, 0x7f0a070e

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Landroid/widget/RelativeLayout;

    .line 45
    .line 46
    const v5, 0x7f0a070a

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v5}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 54
    .line 55
    const v6, 0x7f0a06ff

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v6}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 63
    .line 64
    const v7, 0x7f0a0712

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v7}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    check-cast v7, Landroid/widget/RelativeLayout;

    .line 72
    .line 73
    new-instance v8, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v8, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 94
    .line 95
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    const v0, 0x7f0a0695

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    const v0, 0x7f0a0692

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_0

    .line 149
    .line 150
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 155
    .line 156
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-eqz v1, :cond_1

    .line 171
    .line 172
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 177
    .line 178
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_1
    return-void
.end method

.method private p4()V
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

.method private q4()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-ge v3, v4, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v5, v4}, Lcom/auraudio/music/skinloader/a;->a(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v4, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v3, v3, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->r4()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method private t4()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->s4(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->Z3()V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->V3()V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/tools/IsFavoriteEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->Y3(Lcom/auraudio/music/tools/IsFavoriteEvent;)V

    return-void
.end method

.method public static synthetic x3(Lja/D;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->X3(Lja/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->U3(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic z3()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->T3()V

    return-void
.end method


# virtual methods
.method public final I3()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final J3(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getFavPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-ltz v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 34
    .line 35
    .line 36
    const p1, 0x7f130588

    .line 37
    .line 38
    .line 39
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToFav(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public final K3()Lja/I;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->j:Lja/I;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity$e;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->j:Lja/I;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->j:Lja/I;

    .line 13
    .line 14
    return-object v0
.end method

.method public L3()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f080492

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public final M3()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->p:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity$d;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->p:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->p:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 13
    .line 14
    return-object v0
.end method

.method public N0(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->d:Landroid/widget/ImageButton;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const v1, 0x7f0801ce

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const v1, 0x7f0801ca

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->d:Landroid/widget/ImageButton;

    .line 26
    .line 27
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/skinloader/a;->b(Landroid/widget/ImageButton;Z)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->d:Landroid/widget/ImageButton;

    .line 41
    .line 42
    const/16 v0, 0x8

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->d:Landroid/widget/ImageButton;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    :goto_1
    return-void
.end method

.method public N3(Landroid/content/Context;)I
    .locals 14

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/16 v2, 0x400

    .line 6
    .line 7
    if-lt v0, v1, :cond_10

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v1, "spdif"

    .line 14
    .line 15
    const/4 v3, 0x4

    .line 16
    if-nez v0, :cond_b

    .line 17
    .line 18
    const-string v0, "audio"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/media/AudioManager;

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    invoke-static {v0, v4}, LC4/n;->a(Landroid/media/AudioManager;I)[Landroid/media/AudioDeviceInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    array-length v5, v0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/16 v8, 0x400

    .line 35
    .line 36
    :goto_0
    if-ge v7, v5, :cond_c

    .line 37
    .line 38
    aget-object v9, v0, v7

    .line 39
    .line 40
    invoke-static {v9}, LC4/o;->a(Landroid/media/AudioDeviceInfo;)I

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    const/4 v11, 0x3

    .line 45
    if-eq v10, v11, :cond_0

    .line 46
    .line 47
    if-eq v10, v3, :cond_0

    .line 48
    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_0
    invoke-static {v9}, LC4/p;->a(Landroid/media/AudioDeviceInfo;)Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    invoke-interface {v9}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkISsupportIISForCayin()Z

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    const/high16 v12, 0x20000

    .line 68
    .line 69
    if-eqz v10, :cond_2

    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    const-string v10, "vendor.audio.hiby.hw.iisspdif"

    .line 76
    .line 77
    invoke-static {v8, v10}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    const-string v10, "iis"

    .line 82
    .line 83
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_1

    .line 88
    .line 89
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-eqz v8, :cond_1

    .line 94
    .line 95
    const/high16 v8, 0x20000

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    const/16 v8, 0x400

    .line 99
    .line 100
    :cond_2
    :goto_1
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-nez v10, :cond_a

    .line 105
    .line 106
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 107
    .line 108
    .line 109
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    const/4 v13, -0x1

    .line 114
    sparse-switch v10, :sswitch_data_0

    .line 115
    .line 116
    .line 117
    :goto_2
    const/4 v11, -0x1

    .line 118
    goto :goto_3

    .line 119
    :sswitch_0
    const-string v10, "balance_lo"

    .line 120
    .line 121
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    if-nez v9, :cond_3

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_3
    const/4 v11, 0x6

    .line 129
    goto :goto_3

    .line 130
    :sswitch_1
    const-string v10, "balancelo"

    .line 131
    .line 132
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    if-nez v9, :cond_4

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_4
    const/4 v11, 0x5

    .line 140
    goto :goto_3

    .line 141
    :sswitch_2
    const-string v10, "lineout"

    .line 142
    .line 143
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    if-nez v9, :cond_5

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_5
    const/4 v11, 0x4

    .line 151
    goto :goto_3

    .line 152
    :sswitch_3
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v9

    .line 156
    if-nez v9, :cond_9

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :sswitch_4
    const-string v10, "h2w"

    .line 160
    .line 161
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v9

    .line 165
    if-nez v9, :cond_6

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_6
    const/4 v11, 0x2

    .line 169
    goto :goto_3

    .line 170
    :sswitch_5
    const-string v10, "headphone"

    .line 171
    .line 172
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v9

    .line 176
    if-nez v9, :cond_7

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_7
    const/4 v11, 0x1

    .line 180
    goto :goto_3

    .line 181
    :sswitch_6
    const-string v10, "balance"

    .line 182
    .line 183
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    if-nez v9, :cond_8

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_8
    const/4 v11, 0x0

    .line 191
    :cond_9
    :goto_3
    packed-switch v11, :pswitch_data_0

    .line 192
    .line 193
    .line 194
    goto :goto_4

    .line 195
    :pswitch_0
    const/high16 v8, 0x20000

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :pswitch_1
    const/16 v8, 0x400

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :pswitch_2
    const/4 v8, 0x4

    .line 202
    goto :goto_4

    .line 203
    :pswitch_3
    const/16 v8, 0x8

    .line 204
    .line 205
    :cond_a
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_b
    const/16 v8, 0x400

    .line 210
    .line 211
    :cond_c
    if-ne v8, v2, :cond_f

    .line 212
    .line 213
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-nez v0, :cond_d

    .line 218
    .line 219
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkDeviceIsProductR6()Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-eqz v0, :cond_f

    .line 224
    .line 225
    :cond_d
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    const-string v4, "sys.audio.hw.output"

    .line 230
    .line 231
    invoke-static {v0, v4}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    if-nez v4, :cond_e

    .line 240
    .line 241
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-nez v0, :cond_e

    .line 246
    .line 247
    const/4 v2, 0x4

    .line 248
    goto :goto_5

    .line 249
    :cond_e
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    const-string v0, "outputDevice"

    .line 254
    .line 255
    invoke-static {p1, v0, v2}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    goto :goto_5

    .line 260
    :cond_f
    move v2, v8

    .line 261
    :cond_10
    :goto_5
    return v2

    .line 262
    nop

    .line 263
    :sswitch_data_0
    .sparse-switch
        -0x14379124 -> :sswitch_6
        -0xc1fe472 -> :sswitch_5
        0x18ced -> :sswitch_4
        0x688fd04 -> :sswitch_3
        0xa8b8ada -> :sswitch_2
        0x1b68355f -> :sswitch_1
        0x519e45c6 -> :sswitch_0
    .end sparse-switch

    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final O3()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->o:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$c;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity$c;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->o:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->o:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 13
    .line 14
    return-object v0
.end method

.method public final P3()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->isInit()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0}, Lcom/auraudio/music/tools/APPSettingTool;->init(Landroid/media/browse/MediaBrowser;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/ErrorReporter;->getInstance()Lcom/auraudio/music/tools/ErrorReporter;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, LE6/b;->i(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, LG5/a;->w(Landroid/content/Context;)LG5/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, LG5/a;->G()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final Q3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getFavPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->l:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->M3()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->m:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity$b;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->m:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 32
    .line 33
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->m:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final R3()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->P3()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k4()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    new-instance v2, LC4/w;

    .line 16
    .line 17
    invoke-direct {v2}, LC4/w;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer;->initRender(ZLcom/hiby/music/sdk/MediaPlayer$RenderInitListener;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public S3()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v0, "Roonplayconfig"

    .line 9
    .line 10
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v2, "isRoonFocusPlay"

    .line 15
    .line 16
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    :cond_0
    return v1
.end method

.method public final synthetic U3(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic V3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->n4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic W3(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->i:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->i:Z

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b:Landroid/widget/ImageView;

    .line 23
    .line 24
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ImageTransitionTool;->startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b:Landroid/widget/ImageView;

    .line 33
    .line 34
    const v1, 0x7f080492

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public final synthetic Y3(Lcom/auraudio/music/tools/IsFavoriteEvent;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/tools/IsFavoriteEvent;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-boolean p1, p1, Lcom/auraudio/music/tools/IsFavoriteEvent;->isFavorite:Z

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->N0(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final synthetic Z3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->n:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->n:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->n:Loa/c;

    .line 18
    .line 19
    :cond_0
    new-instance v0, LC4/t;

    .line 20
    .line 21
    invoke-direct {v0}, LC4/t;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {}, LNa/b;->f()Lja/J;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, LC4/u;

    .line 45
    .line 46
    invoke-direct {v1, p0}, LC4/u;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->n:Loa/c;

    .line 54
    .line 55
    return-void
.end method

.method public final synthetic a4(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->g:Landroid/widget/ImageButton;

    .line 8
    .line 9
    const v1, 0x7f0804af

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->g:Landroid/widget/ImageButton;

    .line 21
    .line 22
    const v1, 0x7f0804b1

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public b1()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->s4(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final b4(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x32

    .line 2
    .line 3
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->K3()Lja/I;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final c4(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0, p0, p1, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadOnlineImageCover(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, LO2/c;->e:LO2/c;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const v2, 0x7f080492

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b:Landroid/widget/ImageView;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final d4()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final e4()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playNext()Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final f4()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playPrevious()Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final g4()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->playpause()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->O3()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b1()V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public final h4()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsPrivateCloud(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const v0, 0x7f130048

    .line 19
    .line 20
    .line 21
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->J3(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final j4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->k:Lcom/auraudio/music/Cayin/MainCayinLanActivity$g;

    .line 26
    .line 27
    return-void
.end method

.method public k4()V
    .locals 3

    .line 1
    invoke-virtual {p0, p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->N3(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->S3()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/hiby/music/roon/RoonServer;->updateSingepath()V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->setSpdifDevice(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final l4(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LC4/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LC4/s;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public m4()V
    .locals 1

    .line 1
    new-instance v0, LC4/r;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LC4/r;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final n4()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->L3()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b:Landroid/widget/ImageView;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->c:Landroid/widget/TextView;

    .line 13
    .line 14
    const v1, 0x7f13019f

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public o4(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    new-instance v0, LC4/v;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LC4/v;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0700

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/content/Intent;

    .line 11
    .line 12
    const-class v0, Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 13
    .line 14
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :cond_0
    const v0, 0x7f0a0706

    .line 23
    .line 24
    .line 25
    if-ne p1, v0, :cond_1

    .line 26
    .line 27
    new-instance p1, Landroid/content/Intent;

    .line 28
    .line 29
    const-class v0, Lcom/auraudio/music/Cayin/LocalMusicActivity;

    .line 30
    .line 31
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_1
    const v0, 0x7f0a0709

    .line 40
    .line 41
    .line 42
    if-ne p1, v0, :cond_2

    .line 43
    .line 44
    new-instance p1, Landroid/content/Intent;

    .line 45
    .line 46
    const-class v0, Lcom/auraudio/music/Cayin/NetWorkActivity;

    .line 47
    .line 48
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :cond_2
    const v0, 0x7f0a0710

    .line 57
    .line 58
    .line 59
    if-ne p1, v0, :cond_3

    .line 60
    .line 61
    new-instance p1, Landroid/content/Intent;

    .line 62
    .line 63
    const-class v0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;

    .line 64
    .line 65
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :cond_3
    const v0, 0x7f0a070a

    .line 74
    .line 75
    .line 76
    if-ne p1, v0, :cond_4

    .line 77
    .line 78
    new-instance p1, Landroid/content/Intent;

    .line 79
    .line 80
    const-class v0, Lcom/auraudio/music/Cayin/OutputSwitchActivity;

    .line 81
    .line 82
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_0

    .line 89
    .line 90
    :cond_4
    const v0, 0x7f0a070e

    .line 91
    .line 92
    .line 93
    if-ne p1, v0, :cond_5

    .line 94
    .line 95
    new-instance p1, Landroid/content/Intent;

    .line 96
    .line 97
    const-class v0, Lcom/auraudio/music/Cayin/PlayListCayinActivity;

    .line 98
    .line 99
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_5
    const v0, 0x7f0a06ff

    .line 107
    .line 108
    .line 109
    if-ne p1, v0, :cond_6

    .line 110
    .line 111
    new-instance p1, Landroid/content/Intent;

    .line 112
    .line 113
    const-string v0, "android.settings.AUDIO_SETTINGS"

    .line 114
    .line 115
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_6
    const v0, 0x7f0a0712

    .line 123
    .line 124
    .line 125
    if-ne p1, v0, :cond_7

    .line 126
    .line 127
    new-instance p1, Landroid/content/Intent;

    .line 128
    .line 129
    const-string v0, "android.settings.SETTINGS"

    .line 130
    .line 131
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_7
    const v0, 0x7f0a03e8

    .line 139
    .line 140
    .line 141
    if-ne p1, v0, :cond_8

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->h4()V

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_8
    const v0, 0x7f0a03e0

    .line 148
    .line 149
    .line 150
    if-ne p1, v0, :cond_9

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->d4()V

    .line 153
    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_9
    const v0, 0x7f0a03e4

    .line 157
    .line 158
    .line 159
    if-ne p1, v0, :cond_a

    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->f4()V

    .line 162
    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_a
    const v0, 0x7f0a03e3

    .line 166
    .line 167
    .line 168
    if-ne p1, v0, :cond_b

    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->g4()V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_b
    const v0, 0x7f0a03e2

    .line 175
    .line 176
    .line 177
    if-ne p1, v0, :cond_c

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->e4()V

    .line 180
    .line 181
    .line 182
    goto :goto_0

    .line 183
    :cond_c
    const v0, 0x7f0a0695

    .line 184
    .line 185
    .line 186
    if-eq p1, v0, :cond_d

    .line 187
    .line 188
    const v0, 0x7f0a0692

    .line 189
    .line 190
    .line 191
    if-ne p1, v0, :cond_e

    .line 192
    .line 193
    :cond_d
    new-instance p1, Landroid/content/Intent;

    .line 194
    .line 195
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 196
    .line 197
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 201
    .line 202
    .line 203
    :cond_e
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d01f5

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->R3()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->initBottomPlayBar()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->i4()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->p4()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->j4()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    const-string p1, "MainCayinLanActivity"

    .line 2
    .line 3
    const-string v0, "onEvent: ChangeThemeMessage"

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->q4()V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1

    .line 6
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->q4()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->updateStatusBar(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge p2, v2, :cond_3

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Landroid/view/View;->isEnabled()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    if-ne v0, p2, :cond_3

    .line 35
    .line 36
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 37
    .line 38
    const/4 p2, 0x0

    .line 39
    :goto_1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ge p2, v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 56
    .line 57
    .line 58
    :cond_2
    add-int/lit8 p2, p2, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    return v1
.end method

.method public final r4()V
    .locals 1

    .line 1
    new-instance v0, LC4/q;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LC4/q;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public s4(Z)V
    .locals 1

    .line 1
    new-instance v0, LC4/x;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LC4/x;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public u4(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity$a;-><init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public updateUI()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->m4()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-direct {v2, v1, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 23
    .line 24
    .line 25
    iget-object v1, v2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->l4(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v3, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 35
    .line 36
    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentCover()Landroid/graphics/Bitmap;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->o4(Landroid/graphics/Bitmap;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->b4(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->s4(Z)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->u4(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonImageAndLengResouce()V

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void
.end method
