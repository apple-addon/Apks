.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$k;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;
    }
.end annotation


# static fields
.field public static final Q:Lorg/apache/log4j/Logger;


# instance fields
.field public C:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

.field public D:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

.field public E:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

.field public H:Ljava/lang/String;

.field public I:Ljava/lang/String;

.field public K:Ljava/lang/String;

.field public L:Ljava/lang/String;

.field public M:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;",
            ">;"
        }
    .end annotation
.end field

.field public O:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;",
            ">;"
        }
    .end annotation
.end field

.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$k;

.field public c:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;

.field public d:Landroid/widget/ProgressBar;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ImageButton;

.field public h:Z

.field public i:I

.field public j:Lcom/auraudio/music/widget/m;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:I

.field public n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public o:Landroid/content/Context;

.field public p:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

.field public q:Landroidx/drawerlayout/widget/DrawerLayout;

.field public r:Landroid/widget/LinearLayout;

.field public s:Landroid/widget/GridView;

.field public t:Landroid/widget/GridView;

.field public u:Landroid/widget/GridView;

.field public v:Landroid/widget/GridView;

.field public w:Ljava/lang/String;

.field public x:Landroid/widget/TextView;

.field public y:Z

.field public z:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->Q:Lorg/apache/log4j/Logger;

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
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->h:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->i:I

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->k:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->l:Ljava/lang/String;

    .line 14
    .line 15
    const/16 v1, 0x14

    .line 16
    .line 17
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->m:I

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->H:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->I:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->K:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->L:Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->p:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->M:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->M:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->y:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->o:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->U3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->requestDatasOnline(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Landroid/widget/LinearLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->r:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Landroidx/drawerlayout/widget/DrawerLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->q:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->E:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic R3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 2
    .line 3
    return-object p0
.end method

.method private S3()V
    .locals 9

    .line 1
    const v0, 0x7f0a028d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->q:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 11
    .line 12
    const v0, 0x7f0a028c

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->r:Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const v0, 0x7f0a028b

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/Button;

    .line 31
    .line 32
    const v1, 0x7f0a028a

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Landroid/widget/Button;

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/4 v3, 0x1

    .line 46
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    const v0, 0x7f0a06b2

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroid/widget/GridView;

    .line 70
    .line 71
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->s:Landroid/widget/GridView;

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->O:Ljava/util/List;

    .line 74
    .line 75
    if-nez v0, :cond_0

    .line 76
    .line 77
    new-instance v0, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->O:Ljava/util/List;

    .line 83
    .line 84
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const v1, 0x7f03000d

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->O:Ljava/util/List;

    .line 96
    .line 97
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 98
    .line 99
    const-string v4, "0"

    .line 100
    .line 101
    const-string v5, "\u5168\u90e8"

    .line 102
    .line 103
    invoke-direct {v2, p0, v4, v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->O:Ljava/util/List;

    .line 110
    .line 111
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 112
    .line 113
    aget-object v3, v0, v3

    .line 114
    .line 115
    const-string v4, "200"

    .line 116
    .line 117
    invoke-direct {v2, p0, v4, v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->O:Ljava/util/List;

    .line 124
    .line 125
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 126
    .line 127
    const/4 v3, 0x2

    .line 128
    aget-object v0, v0, v3

    .line 129
    .line 130
    const-string v3, "300"

    .line 131
    .line 132
    invoke-direct {v2, p0, v3, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 139
    .line 140
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 141
    .line 142
    .line 143
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 144
    .line 145
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->O:Ljava/util/List;

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->c(Ljava/util/List;)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->s:Landroid/widget/GridView;

    .line 151
    .line 152
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->s:Landroid/widget/GridView;

    .line 158
    .line 159
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$c;

    .line 160
    .line 161
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 165
    .line 166
    .line 167
    const v0, 0x7f0a0099

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Landroid/widget/GridView;

    .line 175
    .line 176
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->t:Landroid/widget/GridView;

    .line 177
    .line 178
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 179
    .line 180
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 181
    .line 182
    .line 183
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 184
    .line 185
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->t:Landroid/widget/GridView;

    .line 186
    .line 187
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 188
    .line 189
    .line 190
    new-instance v0, Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    const v2, 0x7f030007

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 208
    .line 209
    .line 210
    new-instance v1, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    const v3, 0x7f030008

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 228
    .line 229
    .line 230
    new-instance v2, Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 233
    .line 234
    .line 235
    iput-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->M:Ljava/util/List;

    .line 236
    .line 237
    const/4 v2, 0x0

    .line 238
    const/4 v3, 0x0

    .line 239
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    if-ge v3, v4, :cond_1

    .line 244
    .line 245
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->M:Ljava/util/List;

    .line 246
    .line 247
    new-instance v6, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 248
    .line 249
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    check-cast v7, Ljava/lang/String;

    .line 254
    .line 255
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    check-cast v8, Ljava/lang/String;

    .line 260
    .line 261
    invoke-direct {v6, p0, v7, v8}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    add-int/lit8 v3, v3, 0x1

    .line 268
    .line 269
    goto :goto_0

    .line 270
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 271
    .line 272
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->M:Ljava/util/List;

    .line 273
    .line 274
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->c(Ljava/util/List;)V

    .line 275
    .line 276
    .line 277
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->t:Landroid/widget/GridView;

    .line 278
    .line 279
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$d;

    .line 280
    .line 281
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 285
    .line 286
    .line 287
    const v0, 0x7f0a06e0

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    check-cast v0, Landroid/widget/GridView;

    .line 295
    .line 296
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->u:Landroid/widget/GridView;

    .line 297
    .line 298
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 299
    .line 300
    .line 301
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 302
    .line 303
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 304
    .line 305
    .line 306
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->E:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 307
    .line 308
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->u:Landroid/widget/GridView;

    .line 309
    .line 310
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 311
    .line 312
    .line 313
    new-instance v0, Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    const v3, 0x7f030009

    .line 320
    .line 321
    .line 322
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 331
    .line 332
    .line 333
    new-instance v1, Ljava/util/ArrayList;

    .line 334
    .line 335
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    const v4, 0x7f03000a

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 351
    .line 352
    .line 353
    new-instance v3, Ljava/util/ArrayList;

    .line 354
    .line 355
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 356
    .line 357
    .line 358
    const/4 v4, 0x0

    .line 359
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 360
    .line 361
    .line 362
    move-result v6

    .line 363
    if-ge v4, v6, :cond_2

    .line 364
    .line 365
    new-instance v6, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 366
    .line 367
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v7

    .line 371
    check-cast v7, Ljava/lang/String;

    .line 372
    .line 373
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v8

    .line 377
    check-cast v8, Ljava/lang/String;

    .line 378
    .line 379
    invoke-direct {v6, p0, v7, v8}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    add-int/lit8 v4, v4, 0x1

    .line 386
    .line 387
    goto :goto_1

    .line 388
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->E:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 389
    .line 390
    invoke-virtual {v0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->c(Ljava/util/List;)V

    .line 391
    .line 392
    .line 393
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->u:Landroid/widget/GridView;

    .line 394
    .line 395
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$e;

    .line 396
    .line 397
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 401
    .line 402
    .line 403
    const v0, 0x7f0a0378

    .line 404
    .line 405
    .line 406
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    check-cast v0, Landroid/widget/GridView;

    .line 411
    .line 412
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->v:Landroid/widget/GridView;

    .line 413
    .line 414
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 415
    .line 416
    .line 417
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 418
    .line 419
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 420
    .line 421
    .line 422
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 423
    .line 424
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->v:Landroid/widget/GridView;

    .line 425
    .line 426
    invoke-virtual {v1, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 427
    .line 428
    .line 429
    new-instance v0, Ljava/util/ArrayList;

    .line 430
    .line 431
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 432
    .line 433
    .line 434
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 435
    .line 436
    const-string v2, ""

    .line 437
    .line 438
    invoke-direct {v1, p0, v2, v5}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;

    .line 445
    .line 446
    const-string v2, "FLAC"

    .line 447
    .line 448
    invoke-direct {v1, p0, v2, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 455
    .line 456
    invoke-virtual {v1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->c(Ljava/util/List;)V

    .line 457
    .line 458
    .line 459
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->v:Landroid/widget/GridView;

    .line 460
    .line 461
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$f;

    .line 462
    .line 463
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 467
    .line 468
    .line 469
    return-void
.end method

.method private downLoadIcon(Ljava/lang/String;)Landroid/widget/ImageView;
    .locals 2

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->o:Landroid/content/Context;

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
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$i;

    .line 27
    .line 28
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Landroid/widget/ImageView;)V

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
    new-instance v1, Lcom/auraudio/music/widget/m;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    :cond_0
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method private initListener(Landroid/content/Intent;)V
    .locals 1

    .line 1
    new-instance p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$k;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$k;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$k;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->a:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->a:Landroid/widget/ListView;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$a;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->g:Landroid/widget/ImageButton;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->x:Landroid/widget/TextView;

    .line 29
    .line 30
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$b;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->y:Z

    .line 39
    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->x:Landroid/widget/TextView;

    .line 43
    .line 44
    const/16 v0, 0x8

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v0, "ARTISTS"

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->w:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->e:Landroid/widget/TextView;

    .line 64
    .line 65
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->updateDatas()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private initView()V
    .locals 2

    .line 1
    const v0, 0x7f0d028d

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
    new-instance v1, Lh6/e;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lh6/e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->a:Landroid/widget/ListView;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->d:Landroid/widget/ProgressBar;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->e:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->g:Landroid/widget/ImageButton;

    .line 76
    .line 77
    const v1, 0x7f1300fa

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;

    .line 88
    .line 89
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;

    .line 93
    .line 94
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->a:Landroid/widget/ListView;

    .line 95
    .line 96
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 97
    .line 98
    .line 99
    const v0, 0x7f0a0815

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Landroid/widget/TextView;

    .line 107
    .line 108
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->f:Landroid/widget/TextView;

    .line 109
    .line 110
    const v0, 0x7f0a0340

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroid/widget/TextView;

    .line 118
    .line 119
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->x:Landroid/widget/TextView;

    .line 120
    .line 121
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->S3()V

    .line 122
    .line 123
    .line 124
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->a:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->h:Z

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
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;->a(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$m;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->a:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->d:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->h:Z

    .line 20
    .line 21
    return-void
.end method

.method private requestDatasOnline(Z)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->i:I

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->i:I

    .line 8
    .line 9
    add-int/2addr p1, v0

    .line 10
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->i:I

    .line 11
    .line 12
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->w:Ljava/lang/String;

    .line 17
    .line 18
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->y:Z

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    const-string p1, "S"

    .line 23
    .line 24
    :goto_1
    move-object v2, p1

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    const-string p1, "D"

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :goto_2
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->I:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->H:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->K:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->L:Ljava/lang/String;

    .line 36
    .line 37
    new-instance v7, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;

    .line 38
    .line 39
    invoke-direct {v7, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getAlbumByArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->e:Landroid/widget/TextView;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->requestDatasOnline(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->p:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final T3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V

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

.method public final U3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getAccessType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "D"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Landroid/content/Intent;

    .line 18
    .line 19
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    .line 20
    .line 21
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    const-class v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 28
    .line 29
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    const-string v1, "id"

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumInfoBean;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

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
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->d(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->d(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->d(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->E:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->d(I)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->z:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->b()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->H:Ljava/lang/String;

    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->C:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->b()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->I:Ljava/lang/String;

    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->D:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->b()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->K:Ljava/lang/String;

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->E:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$l;->b()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->L:Ljava/lang/String;

    .line 73
    .line 74
    const/4 p1, 0x1

    .line 75
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->requestDatasOnline(Z)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->q:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 79
    .line 80
    invoke-virtual {p1}, Landroidx/drawerlayout/widget/DrawerLayout;->h()V

    .line 81
    .line 82
    .line 83
    :goto_0
    return-void

    .line 84
    nop

    .line 85
    :sswitch_data_0
    .sparse-switch
        0x7f0a028a -> :sswitch_2
        0x7f0a028b -> :sswitch_1
        0x7f0a03e9 -> :sswitch_0
    .end sparse-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iput-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->o:Landroid/content/Context;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "isStream"

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->y:Z

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->initView()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->initListener(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->initBottom()V

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->T3()V

    .line 36
    .line 37
    .line 38
    const p1, 0x7f0a01ec

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->j:Lcom/auraudio/music/widget/m;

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
