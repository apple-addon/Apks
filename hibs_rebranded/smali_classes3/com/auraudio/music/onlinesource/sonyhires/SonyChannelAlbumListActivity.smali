.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$i;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$h;
    }
.end annotation


# static fields
.field public static final K:Lorg/apache/log4j/Logger;

.field public static final L:Ljava/lang/String; = "requestDatasOnline"


# instance fields
.field public C:Ljava/lang/String;

.field public D:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$h;",
            ">;"
        }
    .end annotation
.end field

.field public E:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$h;",
            ">;"
        }
    .end annotation
.end field

.field public H:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;>;"
        }
    .end annotation
.end field

.field public I:Landroid/widget/RelativeLayout;

.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$i;

.field public c:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;

.field public d:Landroid/widget/ProgressBar;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ImageButton;

.field public h:Z

.field public i:I

.field public j:Lcom/auraudio/music/widget/m;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:I

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;"
        }
    .end annotation
.end field

.field public p:Landroid/content/Context;

.field public q:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

.field public r:Landroidx/drawerlayout/widget/DrawerLayout;

.field public s:Landroid/widget/LinearLayout;

.field public t:Landroid/widget/GridView;

.field public u:Landroid/widget/GridView;

.field public v:I

.field public w:I

.field public x:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

.field public y:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

.field public z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->K:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->h:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->i:I

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->k:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->l:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->m:Ljava/lang/String;

    .line 16
    .line 17
    const/16 v1, 0x1e

    .line 18
    .line 19
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->n:I

    .line 20
    .line 21
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->o:Ljava/util/List;

    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->z:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->C:Ljava/lang/String;

    .line 31
    .line 32
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->H:Ljava/util/Map;

    .line 38
    .line 39
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->D:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->D:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->p:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->V3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->o:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->requestDatasOnline(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->n:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->i:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic R3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->H:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method private S3()I
    .locals 1

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method private T3()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->getDeviceWightForCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->w:I

    .line 6
    .line 7
    const v0, 0x7f0a028d

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->r:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 17
    .line 18
    const v0, 0x7f0a028c

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/LinearLayout;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    const v0, 0x7f0a028b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/Button;

    .line 37
    .line 38
    const v1, 0x7f0a028a

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Landroid/widget/Button;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/4 v3, 0x1

    .line 58
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 66
    .line 67
    .line 68
    const v0, 0x7f0a06b2

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/GridView;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->t:Landroid/widget/GridView;

    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->E:Ljava/util/List;

    .line 80
    .line 81
    if-nez v0, :cond_0

    .line 82
    .line 83
    new-instance v0, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->E:Ljava/util/List;

    .line 89
    .line 90
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const v1, 0x7f03000d

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->E:Ljava/util/List;

    .line 102
    .line 103
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$h;

    .line 104
    .line 105
    aget-object v3, v0, v3

    .line 106
    .line 107
    const/16 v4, 0xc8

    .line 108
    .line 109
    invoke-direct {v2, p0, v4, v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;ILjava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->E:Ljava/util/List;

    .line 116
    .line 117
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$h;

    .line 118
    .line 119
    const/4 v3, 0x2

    .line 120
    aget-object v0, v0, v3

    .line 121
    .line 122
    const/16 v3, 0x12c

    .line 123
    .line 124
    invoke-direct {v2, p0, v3, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 131
    .line 132
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 133
    .line 134
    .line 135
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 136
    .line 137
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->E:Ljava/util/List;

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;->c(Ljava/util/List;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->t:Landroid/widget/GridView;

    .line 143
    .line 144
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->t:Landroid/widget/GridView;

    .line 150
    .line 151
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->w:I

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->t:Landroid/widget/GridView;

    .line 157
    .line 158
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$b;

    .line 159
    .line 160
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 164
    .line 165
    .line 166
    const v0, 0x7f0a0099

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Landroid/widget/GridView;

    .line 174
    .line 175
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->u:Landroid/widget/GridView;

    .line 176
    .line 177
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 178
    .line 179
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 180
    .line 181
    .line 182
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 183
    .line 184
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->u:Landroid/widget/GridView;

    .line 185
    .line 186
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 187
    .line 188
    .line 189
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->u:Landroid/widget/GridView;

    .line 190
    .line 191
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->w:I

    .line 192
    .line 193
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->u:Landroid/widget/GridView;

    .line 197
    .line 198
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$c;

    .line 199
    .line 200
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method private U3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$e;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "top"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestAlbumCategoryList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private W3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->getDeviceWightForCount()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->w:I

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->S3()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    mul-int/lit8 v1, v1, 0x8

    .line 18
    .line 19
    div-int/lit8 v1, v1, 0xa

    .line 20
    .line 21
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->t:Landroid/widget/GridView;

    .line 29
    .line 30
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->w:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->u:Landroid/widget/GridView;

    .line 36
    .line 37
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->w:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->p:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object v1, LO2/c;->f:LO2/c;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$f;

    .line 27
    .line 28
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Landroid/widget/ImageView;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f08048f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private getDeviceWightForCount()I
    .locals 2

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    div-int/lit16 v0, v0, 0x190

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    if-ge v0, v1, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    :cond_0
    return v0
.end method

.method private initBottom()V
    .locals 2

    .line 1
    const v0, 0x7f0a054e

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->I:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->I:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initListener(Landroid/content/Intent;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$i;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->a:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->a:Landroid/widget/ListView;

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->g:Landroid/widget/ImageButton;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    const-string v0, "channelId"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->k:Ljava/lang/String;

    .line 35
    .line 36
    const-string v0, "name"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->e:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->updateDatas()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d027e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a07d2

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 15
    .line 16
    new-instance v1, Lh6/f;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lh6/f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x7f0a07bf

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/ListView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->a:Landroid/widget/ListView;

    .line 34
    .line 35
    const v0, 0x7f0a07c0

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/ProgressBar;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a094a

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/TextView;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->e:Landroid/widget/TextView;

    .line 65
    .line 66
    const v0, 0x7f0a03e9

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/ImageButton;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->g:Landroid/widget/ImageButton;

    .line 76
    .line 77
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->a:Landroid/widget/ListView;

    .line 85
    .line 86
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 87
    .line 88
    .line 89
    const v0, 0x7f0a0814

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroid/widget/LinearLayout;

    .line 97
    .line 98
    const v1, 0x7f0a0815

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Landroid/widget/TextView;

    .line 106
    .line 107
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->f:Landroid/widget/TextView;

    .line 108
    .line 109
    const v1, 0x7f0a0338

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Landroid/widget/LinearLayout;

    .line 117
    .line 118
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    .line 123
    .line 124
    const-string v0, ""

    .line 125
    .line 126
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->l:Ljava/lang/String;

    .line 127
    .line 128
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->m:Ljava/lang/String;

    .line 129
    .line 130
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->T3()V

    .line 131
    .line 132
    .line 133
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->W3()V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method private synthetic lambda$initView$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private onRequestFailed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->h:Z

    .line 15
    .line 16
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;->a(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$k;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->a:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->h:Z

    .line 20
    .line 21
    return-void
.end method

.method private requestDatasOnline(Z)V
    .locals 11

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->i:I

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->H:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->k:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->l:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->m:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->z:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->C:Ljava/lang/String;

    .line 30
    .line 31
    iget v8, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->i:I

    .line 32
    .line 33
    iget v9, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->n:I

    .line 34
    .line 35
    new-instance v10, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$d;

    .line 36
    .line 37
    invoke-direct {v10, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 38
    .line 39
    .line 40
    const-string v5, "album"

    .line 41
    .line 42
    invoke-virtual/range {v1 .. v10}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestChannelResourceList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->requestDatasOnline(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->I:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->q:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->q:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final V3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "id"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    const-string v1, "icon"

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    const-string p1, "resourceType"

    .line 27
    .line 28
    const-string v1, "album"

    .line 29
    .line 30
    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    sparse-switch p1, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->p:Landroid/content/Context;

    .line 17
    .line 18
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$g;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/d;->J(Landroid/content/Context;ILcom/auraudio/music/onlinesource/sonyhires/d$r;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :sswitch_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :sswitch_2
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->h:Z

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->r:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->s:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroidx/drawerlayout/widget/DrawerLayout;->M(Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;->d(I)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;->d(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->x:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;->b()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->z:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->y:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity$j;->b()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->C:Ljava/lang/String;

    .line 72
    .line 73
    const/4 p1, 0x1

    .line 74
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->requestDatasOnline(Z)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->r:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 78
    .line 79
    invoke-virtual {p1}, Landroidx/drawerlayout/widget/DrawerLayout;->h()V

    .line 80
    .line 81
    .line 82
    :goto_0
    return-void

    .line 83
    :sswitch_data_0
    .sparse-switch
        0x7f0a028a -> :sswitch_4
        0x7f0a028b -> :sswitch_3
        0x7f0a0338 -> :sswitch_2
        0x7f0a03e9 -> :sswitch_1
        0x7f0a0814 -> :sswitch_0
    .end sparse-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->v:I

    .line 5
    .line 6
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->W3()V

    .line 11
    .line 12
    .line 13
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->v:I

    .line 16
    .line 17
    :cond_0
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->updatePlayBar(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iput-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->p:Landroid/content/Context;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->initView()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->initListener(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->initBottom()V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->U3()V

    .line 23
    .line 24
    .line 25
    const p1, 0x7f0a01ec

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
