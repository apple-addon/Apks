.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/F$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$m;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$l;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$r;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$o;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;,
        Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$p;
    }
.end annotation


# static fields
.field public static final k1:Lorg/apache/log4j/Logger;

.field public static final p1:Ljava/lang/String; = "CayinLocaActivity"


# instance fields
.field public C:Landroid/widget/FrameLayout;

.field public D:Landroid/widget/FrameLayout;

.field public E:Landroid/widget/RelativeLayout;

.field public H:Landroid/widget/ImageView;

.field public I:Landroid/widget/ImageView;

.field public K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public L:I

.field public M:Landroid/widget/RelativeLayout;

.field public O:Landroid/graphics/drawable/BitmapDrawable;

.field public Q:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;

.field public T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

.field public X:Landroid/widget/LinearLayout;

.field public Y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public Z:Ljava/lang/String;

.field public a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public b:Lcom/auraudio/music/ui/adapters3/v;

.field public b1:F

.field public c:Lcom/auraudio/music/ui/adapters3/v;

.field public d:Landroid/widget/ImageView;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/ImageView;

.field public g1:I

.field public h:Landroid/widget/ImageView;

.field public h1:LS7/c;

.field public i:Landroid/widget/ImageView;

.field public j:Landroid/widget/ImageView;

.field public k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

.field public k0:Landroid/view/View;

.field public l:LP6/F1;

.field public m:Landroid/widget/RelativeLayout;

.field public n:Landroid/widget/ImageView;

.field public o:Lcom/auraudio/music/widget/m;

.field public p:Z

.field public q:[I

.field public r:Lt5/F;

.field public s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

.field public t:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;

.field public u:Landroid/os/Handler;

.field public v:LP6/A;

.field public w:Landroid/widget/LinearLayout;

.field public x:I

.field public y:J

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k1:Lorg/apache/log4j/Logger;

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
    iput-boolean v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->p:Z

    .line 6
    .line 7
    const/16 v1, 0xb

    .line 8
    .line 9
    new-array v1, v1, [I

    .line 10
    .line 11
    fill-array-data v1, :array_0

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->q:[I

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->x:I

    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    iput-wide v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->y:J

    .line 21
    .line 22
    iput-wide v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z:J

    .line 23
    .line 24
    const-string v0, "def"

    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Z:Ljava/lang/String;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b1:F

    .line 30
    .line 31
    const/4 v0, -0x1

    .line 32
    iput v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g1:I

    .line 33
    .line 34
    return-void

    .line 35
    :array_0
    .array-data 4
        0x7f080094
        0x7f080095
        0x7f080097
        0x7f080098
        0x7f080099
        0x7f08009a
        0x7f08009b
        0x7f08009c
        0x7f08009d
        0x7f08009e
        0x7f080096
    .end array-data
.end method

.method public static synthetic A3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->p:Z

    .line 2
    .line 3
    return p0
.end method

.method private A4(I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f0603d8

    .line 3
    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq p1, v2, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C4(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->e:Landroid/widget/ImageView;

    .line 23
    .line 24
    invoke-virtual {p1, v2, v1}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->e:Landroid/widget/ImageView;

    .line 32
    .line 33
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->d:Landroid/widget/ImageView;

    .line 42
    .line 43
    invoke-virtual {p1, v2, v1}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->d:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->p:Z

    .line 2
    .line 3
    return p1
.end method

.method private B4()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    const v3, 0x7f0603d8

    .line 21
    .line 22
    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 30
    .line 31
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 70
    .line 71
    const v2, 0x7f0603d7

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 83
    .line 84
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 92
    .line 93
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 94
    .line 95
    .line 96
    :goto_1
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->q:[I

    .line 2
    .line 3
    return-object p0
.end method

.method private C4(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const v2, 0x7f0603d8

    .line 9
    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 18
    .line 19
    invoke-virtual {p1, v0, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 58
    .line 59
    const v1, 0x7f0603d7

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 71
    .line 72
    invoke-virtual {p1, v0, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 80
    .line 81
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 82
    .line 83
    .line 84
    :goto_1
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)LP6/F1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 2
    .line 3
    return-object p0
.end method

.method private D4()V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Z:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Z:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->isDarkStatusText(Landroid/app/Activity;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v0, p0}, Lcom/auraudio/music/tools/StatusBarUtil;->setStatusTextColor(ZLandroid/app/Activity;)V

    .line 20
    .line 21
    .line 22
    iget v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g1:I

    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->A4(I)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->E4()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->o:Lcom/auraudio/music/widget/m;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->F0()V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Lcom/auraudio/music/skinloader/a;->p()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v4(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private E4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Z:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "custom"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/F1;->L()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method private F4(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    xor-int/lit8 v1, p1, 0x1

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setPagingEnabled(Z)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 19
    .line 20
    xor-int/lit8 v1, p1, 0x1

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;->setPagingEnabled(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->m4()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H:Landroid/widget/ImageView;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->I:Landroid/widget/ImageView;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    xor-int/lit8 v1, p1, 0x1

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->I:Landroid/widget/ImageView;

    .line 45
    .line 46
    xor-int/lit8 p1, p1, 0x1

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lt5/F;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->y4(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->t4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->j:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->O3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->B4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private O3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const v3, 0x7f130301

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v1, p0, v3, v2}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    new-instance v0, Ljava/lang/Thread;

    .line 24
    .line 25
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$e;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$e;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private P3()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->m4()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->removeBottomPlayBar()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private Q3()V
    .locals 11

    .line 1
    const v0, 0x7f130550

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/16 v4, 0x50

    .line 14
    .line 15
    const/16 v5, 0xaa

    .line 16
    .line 17
    invoke-virtual {v2, v4, v1, v5}, Landroid/widget/Toast;->setGravity(III)V

    .line 18
    .line 19
    .line 20
    new-instance v4, Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-direct {v4, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(I)V

    .line 26
    .line 27
    .line 28
    const/16 v0, 0xff

    .line 29
    .line 30
    invoke-static {v0, v0, v0}, Landroid/graphics/Color;->rgb(III)I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v4}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v1}, Landroid/widget/Toast;->setDuration(I)V

    .line 41
    .line 42
    .line 43
    iget v4, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->x:I

    .line 44
    .line 45
    const/4 v5, 0x1

    .line 46
    add-int/2addr v4, v5

    .line 47
    iput v4, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->x:I

    .line 48
    .line 49
    if-ne v4, v5, :cond_0

    .line 50
    .line 51
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    iput-wide v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->y:J

    .line 56
    .line 57
    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 v5, 0x2

    .line 62
    if-ne v4, v5, :cond_3

    .line 63
    .line 64
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    iput-wide v4, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z:J

    .line 69
    .line 70
    iget-wide v6, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->y:J

    .line 71
    .line 72
    sub-long/2addr v4, v6

    .line 73
    const-wide/32 v6, 0xf4240

    .line 74
    .line 75
    .line 76
    div-long/2addr v4, v6

    .line 77
    const-wide/16 v6, 0x7d0

    .line 78
    .line 79
    const-wide/16 v8, 0x0

    .line 80
    .line 81
    cmp-long v10, v4, v6

    .line 82
    .line 83
    if-lez v10, :cond_1

    .line 84
    .line 85
    iput v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->x:I

    .line 86
    .line 87
    iput-wide v8, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->y:J

    .line 88
    .line 89
    iput-wide v8, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z:J

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_2

    .line 97
    .line 98
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v4}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->disconnect()Z

    .line 103
    .line 104
    .line 105
    :cond_2
    new-instance v4, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g;

    .line 106
    .line 107
    invoke-direct {v4, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$g;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 108
    .line 109
    .line 110
    new-instance v5, Ljava/util/Timer;

    .line 111
    .line 112
    invoke-direct {v5}, Ljava/util/Timer;-><init>()V

    .line 113
    .line 114
    .line 115
    const-wide/16 v6, 0x5dc

    .line 116
    .line 117
    invoke-virtual {v5, v4, v6, v7}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Landroid/widget/Toast;->cancel()V

    .line 121
    .line 122
    .line 123
    new-instance v2, Landroid/widget/TextView;

    .line 124
    .line 125
    invoke-direct {v2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 126
    .line 127
    .line 128
    const v4, 0x7f1302f5

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(I)V

    .line 132
    .line 133
    .line 134
    invoke-static {v0, v0, v0}, Landroid/graphics/Color;->rgb(III)I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v3, v2}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3}, Landroid/widget/Toast;->show()V

    .line 145
    .line 146
    .line 147
    iput v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->x:I

    .line 148
    .line 149
    iput-wide v8, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->y:J

    .line 150
    .line 151
    iput-wide v8, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z:J

    .line 152
    .line 153
    :cond_3
    :goto_0
    return-void
.end method

.method private R3()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->h1:LS7/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LS7/c$b;

    .line 6
    .line 7
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f080304

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, LT7/d;->e:LT7/d;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, LW7/e;

    .line 34
    .line 35
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Landroid/os/Handler;

    .line 43
    .line 44
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->h1:LS7/c;

    .line 56
    .line 57
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->h1:LS7/c;

    .line 58
    .line 59
    return-object v0
.end method

.method private X3()I
    .locals 4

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
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    int-to-float v2, v1

    .line 26
    int-to-float v3, v0

    .line 27
    div-float/2addr v2, v3

    .line 28
    const/high16 v3, 0x40000000    # 2.0f

    .line 29
    .line 30
    cmpg-float v2, v2, v3

    .line 31
    .line 32
    if-gez v2, :cond_0

    .line 33
    .line 34
    div-int/lit8 v1, v1, 0x2

    .line 35
    .line 36
    return v1

    .line 37
    :cond_0
    return v0
.end method

.method private Y3()F
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Z3()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    int-to-float v0, v0

    .line 12
    const v1, 0x3ea8f5c3    # 0.33f

    .line 13
    .line 14
    .line 15
    :goto_0
    mul-float v0, v0, v1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    int-to-float v0, v0

    .line 25
    const v1, 0x3e99999a    # 0.3f

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    int-to-float v0, v0

    .line 36
    const v1, 0x3f4ccccd    # 0.8f

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    int-to-float v0, v0

    .line 41
    const v1, 0x3f333333    # 0.7f

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :goto_1
    return v0
.end method

.method private Z3()I
    .locals 5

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
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    sget-object v2, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k1:Lorg/apache/log4j/Logger;

    .line 26
    .line 27
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v4, "width="

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v4, " height="

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    :cond_0
    return v1
.end method

.method private a4()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getWindowManager()Landroid/view/WindowManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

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

.method private b4()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->m4()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0d0048

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v0, 0x7f0d0047

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    const v0, 0x7f0a03a4

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/16 v1, 0x1e

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;I)V

    .line 30
    .line 31
    .line 32
    const v0, 0x7f0a09f6

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f4()V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->i4()V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->initBottomPlayBar()V

    .line 50
    .line 51
    .line 52
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->e4()V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->u:Landroid/os/Handler;

    .line 56
    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$m;

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-direct {v0, v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$m;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$a;)V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->u:Landroid/os/Handler;

    .line 66
    .line 67
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 68
    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    new-instance v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 72
    .line 73
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 77
    .line 78
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 79
    .line 80
    invoke-interface {v0, p0, p0}, Lt5/F;->getView(Lt5/F$a;Landroid/app/Activity;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k4()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->m4()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->j4()V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l4()V

    .line 96
    .line 97
    .line 98
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->c4()V

    .line 99
    .line 100
    .line 101
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->registerBroadcast()V

    .line 102
    .line 103
    .line 104
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g4()V

    .line 105
    .line 106
    .line 107
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->d4()V

    .line 108
    .line 109
    .line 110
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->registerEventBus()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->h4()V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method private c4()V
    .locals 3

    .line 1
    const v0, 0x7f0a09f7

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 20
    .line 21
    invoke-interface {v0}, Lt5/F;->getPlayViewDatas()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/auraudio/music/ui/adapters3/v;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-direct {v1, v2, v0}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->c:Lcom/auraudio/music/ui/adapters3/v;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->K:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private d4()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/TransitionBetweenSongsSettingActivity;->N3(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private e4()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongViewCast"
        }
    .end annotation

    .line 1
    const v0, 0x7f0a01f7

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 18
    .line 19
    invoke-virtual {v1, p0, v0, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initFootButtonSelectorListener(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private f4()V
    .locals 4

    .line 1
    const v0, 0x7f0a0522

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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->j:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a01ff

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k0:Landroid/view/View;

    .line 20
    .line 21
    const v0, 0x7f0a0521

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/ImageView;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->d:Landroid/widget/ImageView;

    .line 31
    .line 32
    const v0, 0x7f0a0520

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/widget/ImageView;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->e:Landroid/widget/ImageView;

    .line 42
    .line 43
    const v0, 0x7f0a0523

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroid/widget/ImageView;

    .line 51
    .line 52
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->h:Landroid/widget/ImageView;

    .line 53
    .line 54
    const v1, 0x7f0a051f

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Landroid/widget/ImageView;

    .line 62
    .line 63
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->f:Landroid/widget/ImageView;

    .line 64
    .line 65
    const v1, 0x7f0a0524

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Landroid/widget/ImageView;

    .line 73
    .line 74
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->i:Landroid/widget/ImageView;

    .line 75
    .line 76
    const v1, 0x7f0a051d

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 84
    .line 85
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->m:Landroid/widget/RelativeLayout;

    .line 86
    .line 87
    const v1, 0x7f0a051e

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Landroid/widget/ImageView;

    .line 95
    .line 96
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->n:Landroid/widget/ImageView;

    .line 97
    .line 98
    const/16 v2, 0x8

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    const v1, 0x7f0a0525

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Landroid/widget/ImageView;

    .line 111
    .line 112
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g:Landroid/widget/ImageView;

    .line 113
    .line 114
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 115
    .line 116
    if-nez v1, :cond_0

    .line 117
    .line 118
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 119
    .line 120
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 121
    .line 122
    .line 123
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 124
    .line 125
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Q:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;

    .line 126
    .line 127
    if-nez v1, :cond_1

    .line 128
    .line 129
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;

    .line 130
    .line 131
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 132
    .line 133
    .line 134
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Q:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;

    .line 135
    .line 136
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k0:Landroid/view/View;

    .line 137
    .line 138
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->d:Landroid/widget/ImageView;

    .line 144
    .line 145
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 146
    .line 147
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 148
    .line 149
    .line 150
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->e:Landroid/widget/ImageView;

    .line 151
    .line 152
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 153
    .line 154
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 155
    .line 156
    .line 157
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->h:Landroid/widget/ImageView;

    .line 158
    .line 159
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 162
    .line 163
    .line 164
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->h:Landroid/widget/ImageView;

    .line 165
    .line 166
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Q:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$j;

    .line 167
    .line 168
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 169
    .line 170
    .line 171
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->m:Landroid/widget/RelativeLayout;

    .line 172
    .line 173
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 174
    .line 175
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 176
    .line 177
    .line 178
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->i:Landroid/widget/ImageView;

    .line 179
    .line 180
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 181
    .line 182
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 183
    .line 184
    .line 185
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g:Landroid/widget/ImageView;

    .line 186
    .line 187
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->X1()V

    .line 193
    .line 194
    .line 195
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    const/4 v2, 0x0

    .line 200
    if-nez v1, :cond_2

    .line 201
    .line 202
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_2

    .line 207
    .line 208
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasTidalMusic()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-eqz v1, :cond_3

    .line 213
    .line 214
    :cond_2
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 219
    .line 220
    .line 221
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-static {v0}, Lcom/auraudio/music/tools/NotchScreenUtils;->isAllScreenDevice(Landroid/content/Context;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-eqz v0, :cond_5

    .line 230
    .line 231
    iget v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->L:I

    .line 232
    .line 233
    const/4 v1, 0x2

    .line 234
    if-eq v0, v1, :cond_5

    .line 235
    .line 236
    const v0, 0x7f0a01e0

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    check-cast v0, Landroid/widget/LinearLayout;

    .line 244
    .line 245
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->X:Landroid/widget/LinearLayout;

    .line 246
    .line 247
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    instance-of v3, v0, Landroid/widget/RelativeLayout$LayoutParams;

    .line 252
    .line 253
    if-eqz v3, :cond_5

    .line 254
    .line 255
    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    .line 256
    .line 257
    invoke-static {p0}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-lez v3, :cond_4

    .line 262
    .line 263
    div-int/2addr v3, v1

    .line 264
    invoke-virtual {v0, v2, v3, v2, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 265
    .line 266
    .line 267
    :cond_4
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->X:Landroid/widget/LinearLayout;

    .line 268
    .line 269
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 270
    .line 271
    .line 272
    :cond_5
    return-void
.end method

.method private g4()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->u:Landroid/os/Handler;

    .line 22
    .line 23
    new-instance v1, LC4/i;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LC4/i;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 26
    .line 27
    .line 28
    const-wide/16 v2, 0x3e8

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private i4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setMode(I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setTouchModeAbove(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 25
    .line 26
    const v2, 0x7f07040e

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setShadowWidthRes(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 33
    .line 34
    const v2, 0x7f08046c

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setShadowDrawable(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 41
    .line 42
    const v2, 0x3eb33333    # 0.35f

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setFadeDegree(F)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 49
    .line 50
    const v2, 0x7f070412

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindOffsetRes(I)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y3()F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b1:F

    .line 61
    .line 62
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 63
    .line 64
    float-to-int v0, v0

    .line 65
    invoke-virtual {v2, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindWidth(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 69
    .line 70
    invoke-virtual {v0, p0, v1, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->f(Landroid/app/Activity;IZ)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 74
    .line 75
    if-nez v0, :cond_1

    .line 76
    .line 77
    new-instance v0, LP6/F1;

    .line 78
    .line 79
    invoke-direct {v0, p0}, LP6/F1;-><init>(Landroid/content/Context;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 83
    .line 84
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 85
    .line 86
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$a;

    .line 87
    .line 88
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$a;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, LP6/F1;->C(LP6/F1$t;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 97
    .line 98
    invoke-virtual {v1}, LP6/F1;->r()Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setMenu(Landroid/view/View;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 106
    .line 107
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$b;

    .line 108
    .line 109
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$b;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnOpenListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$g;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 116
    .line 117
    new-instance v1, LC4/f;

    .line 118
    .line 119
    invoke-direct {v1, p0}, LC4/f;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnOpenedListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$h;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 126
    .line 127
    new-instance v1, LC4/g;

    .line 128
    .line 129
    invoke-direct {v1, p0}, LC4/g;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnClosedListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$e;)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 136
    .line 137
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$c;

    .line 138
    .line 139
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$c;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnCloseListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$d;)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 146
    .line 147
    new-instance v1, LC4/h;

    .line 148
    .line 149
    invoke-direct {v1}, LC4/h;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setOnErrorListener(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$f;)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->o:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01c8

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->o:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private j4()V
    .locals 2

    .line 1
    const v0, 0x7f0a01cf

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/FrameLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    const v0, 0x7f0a06e5

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->E:Landroid/widget/RelativeLayout;

    .line 22
    .line 23
    const v0, 0x7f0a0194

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/ImageView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H:Landroid/widget/ImageView;

    .line 33
    .line 34
    const v0, 0x7f0a0195

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/ImageView;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->I:Landroid/widget/ImageView;

    .line 44
    .line 45
    const v0, 0x7f0a01ce

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/FrameLayout;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C:Landroid/widget/FrameLayout;

    .line 55
    .line 56
    const v0, 0x7f0a037a

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->M:Landroid/widget/RelativeLayout;

    .line 66
    .line 67
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H:Landroid/widget/ImageView;

    .line 68
    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->I:Landroid/widget/ImageView;

    .line 77
    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$i;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void
.end method

.method private k4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/F;->getDatas()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/ui/adapters3/v;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b:Lcom/auraudio/music/ui/adapters3/v;

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 29
    .line 30
    const/4 v1, 0x4

    .line 31
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 36
    .line 37
    const/4 v1, 0x3

    .line 38
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b:Lcom/auraudio/music/ui/adapters3/v;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private l4()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Z3()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C:Landroid/widget/FrameLayout;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->X3()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iput v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 19
    .line 20
    iget-object v3, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C:Landroid/widget/FrameLayout;

    .line 21
    .line 22
    invoke-virtual {v3, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D:Landroid/widget/FrameLayout;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sub-int/2addr v0, v2

    .line 32
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D:Landroid/widget/FrameLayout;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static synthetic r4()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->closeAllActivity()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private registerBroadcast()V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "scanfile_broadcast"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "viewpager_broadcast"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LP6/F1;->J:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, LP6/F1;->L:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "JNIManager.hi.server.connect"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v1, "JNIManager.hi.server.disconnect"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "JNIManager.hi.song.list.update"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->t:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;

    .line 42
    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;

    .line 46
    .line 47
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 48
    .line 49
    .line 50
    iput-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->t:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;

    .line 51
    .line 52
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method

.method private registerEventBus()V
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

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->o:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->o:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private s4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/F1;->z()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private t4()V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "com.auraudio.music.Activity.SettingActivity.HibyLink_DisConnect_Filter"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->o4()V

    return-void
.end method

.method private u4()V
    .locals 3

    .line 1
    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2, v0, v2, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private unregisterEventBus()V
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

.method public static synthetic v3()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r4()V

    return-void
.end method

.method private v4(Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 2
    .line 3
    const-wide/16 v1, 0x2710

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 14
    .line 15
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 29
    .line 30
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 42
    .line 43
    invoke-virtual {p1, v1, v2}, LP6/A;->Q(J)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const v3, 0x7f0d025f

    .line 52
    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-virtual {v0, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const v3, 0x7f0a06b6

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Landroid/widget/ProgressBar;

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4, v3}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 73
    .line 74
    .line 75
    new-instance v3, LP6/A;

    .line 76
    .line 77
    const v4, 0x7f140154

    .line 78
    .line 79
    .line 80
    const/16 v5, 0x5f

    .line 81
    .line 82
    invoke-direct {v3, p0, v4, v5}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 83
    .line 84
    .line 85
    iput-object v3, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    invoke-virtual {v3, v4}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 92
    .line 93
    iget-object v3, v3, LP6/A;->f:Landroid/widget/TextView;

    .line 94
    .line 95
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 99
    .line 100
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 104
    .line 105
    new-instance v0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$f;

    .line 106
    .line 107
    invoke-direct {v0, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$f;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_2

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->v:LP6/A;

    .line 120
    .line 121
    invoke-virtual {p1, v1, v2}, LP6/A;->Q(J)V

    .line 122
    .line 123
    .line 124
    :cond_2
    :goto_0
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->p4()V

    return-void
.end method

.method private w4(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H:Landroid/widget/ImageView;

    .line 8
    .line 9
    const v2, 0x7f08012d

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H:Landroid/widget/ImageView;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H:Landroid/widget/ImageView;

    .line 27
    .line 28
    const v2, 0x7f0803ba

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->H:Landroid/widget/ImageView;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 42
    .line 43
    invoke-interface {v0, p1}, Lt5/F;->updataAlbumBackground(Z)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->q4()V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->F4(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private y4(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Z3()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    int-to-float v2, v2

    .line 17
    const v3, 0x3f4ccccd    # 0.8f

    .line 18
    .line 19
    .line 20
    mul-float v2, v2, v3

    .line 21
    .line 22
    float-to-int v2, v2

    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a4()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->X3()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    sub-int/2addr v3, v4

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    iput v3, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    if-ge v1, v2, :cond_2

    .line 38
    .line 39
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iput v3, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D:Landroid/widget/FrameLayout;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 47
    .line 48
    .line 49
    iget p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 50
    .line 51
    if-ne p1, v2, :cond_3

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 p1, 0x0

    .line 56
    :goto_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->w4(Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->n:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method private z4(I)V
    .locals 2

    .line 1
    const v0, 0x7f0603d7

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-eq p1, v1, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->C4(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->e:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->d:Landroid/widget/ImageView;

    .line 32
    .line 33
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method


# virtual methods
.method public C1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {v0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setTouchModeAbove(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    invoke-virtual {v0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setTouchModeAbove(I)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public E1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->u:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v1, p0, v2, v3}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OnEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->r:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->s:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    invoke-interface {p1}, Lt5/F;->onClickHibyLinkButton()V

    goto :goto_0

    .line 6
    :cond_1
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v0, LH4/D;->t:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    invoke-interface {p1}, Lt5/F;->onClickLocalMusicButton()V

    :cond_2
    :goto_0
    return-void
.end method

.method public OnEvent(Ln5/b;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->ASYNC:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    invoke-virtual {p1}, Ln5/b;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "album"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p1}, Ln5/b;->c()Z

    move-result v0

    const-string v1, "id"

    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Landroid/content/Intent;

    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 11
    invoke-virtual {p1}, Ln5/b;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Landroid/content/Intent;

    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumMallActivity;

    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    invoke-virtual {p1}, Ln5/b;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 14
    :goto_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 15
    :cond_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    return-void
.end method

.method public final S3()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 18
    .line 19
    instance-of v2, v1, LM6/K0;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    return v0
.end method

.method public final T3()LM6/K0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 18
    .line 19
    instance-of v2, v1, LM6/K0;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    check-cast v1, LM6/K0;

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return-object v0
.end method

.method public final U3()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 18
    .line 19
    instance-of v2, v1, LM6/a1;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    return v0
.end method

.method public V1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final V3()Lcom/auraudio/music/ui/fragment3/LocalFragment;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 18
    .line 19
    instance-of v2, v1, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    check-cast v1, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return-object v0
.end method

.method public W0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g1:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->z4(I)V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g1:I

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->A4(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final W3()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 18
    .line 19
    instance-of v2, v1, Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    return v0
.end method

.method public X1()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->j:Landroid/widget/ImageView;

    .line 12
    .line 13
    const v1, 0x7f080304

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance v1, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$d;-><init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->userCover(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public Z1(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->x4(Z)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->y4(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f1()V
    .locals 0

    .line 1
    return-void
.end method

.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h4()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    const-string v1, "show_type"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "song"

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_4

    .line 20
    .line 21
    const-string v1, "songer"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_4

    .line 28
    .line 29
    const-string v1, "style"

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_4

    .line 36
    .line 37
    const-string v1, "album"

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const-string v1, "hibylink_client"

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_2

    .line 53
    .line 54
    const-string v1, "hibylink_server"

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    const-string v1, "playlist"

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->U3()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->T3()LM6/K0;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-nez v1, :cond_3

    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->S3()I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-virtual {v2, v3}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v0}, LM6/K0;->t2(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->V3()Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    if-nez v1, :cond_5

    .line 106
    .line 107
    return-void

    .line 108
    :cond_5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v3, "onCreate: show_type: "

    .line 114
    .line 115
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const-string v3, "CayinLocaActivity"

    .line 126
    .line 127
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->Q1(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 134
    .line 135
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->W3()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 140
    .line 141
    .line 142
    :cond_6
    :goto_2
    return-void
.end method

.method public m4()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->n4()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public final n4()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "is_show_playview"

    .line 9
    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_0
    return v1
.end method

.method public final synthetic o4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/F;->initHibyLink()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lt5/F;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->initLanguageSetting(Landroid/content/res/Configuration;)V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->L:I

    .line 8
    .line 9
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 10
    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->removeBottomPlayBar()V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, LI2/l;->n()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 38
    .line 39
    :cond_0
    const/4 v0, -0x1

    .line 40
    iput v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g1:I

    .line 41
    .line 42
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 46
    .line 47
    iput p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->L:I

    .line 48
    .line 49
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b4()V

    .line 50
    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->W0(I)V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->setAppScreenShowStyle()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b4()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getInstance()Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->initWhenIdle(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 37
    .line 38
    invoke-interface {p1}, Lt5/F;->onCreate()V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v1, 0x0

    .line 53
    const-string v2, "is_need_updata_audio_menulist_when_is_ShowGuidView"

    .line 54
    .line 55
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_0

    .line 60
    .line 61
    new-instance p1, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 62
    .line 63
    invoke-direct {p1, p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 64
    .line 65
    .line 66
    const v0, 0x7f130502

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const v1, 0x7f130799

    .line 74
    .line 75
    .line 76
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 82
    .line 83
    .line 84
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 96
    .line 97
    iput p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->L:I

    .line 98
    .line 99
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->removeOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$n;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->t:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$k;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, LP6/F1;->H()V

    .line 29
    .line 30
    .line 31
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->removeBottomPlayBar()V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->s4()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-interface {v0}, Lt5/F;->onDestroy()V

    .line 42
    .line 43
    .line 44
    :cond_3
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->unregisterEventBus()V

    .line 45
    .line 46
    .line 47
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 16
    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 34
    .line 35
    .line 36
    return v1

    .line 37
    :cond_1
    const/16 v0, 0x16

    .line 38
    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->h()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->s()V

    .line 52
    .line 53
    .line 54
    return v1

    .line 55
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/F;->onPause()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onPostResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/F;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->e4()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 15
    .line 16
    invoke-virtual {v0}, LP6/F1;->A()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->o:Lcom/auraudio/music/widget/m;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b1:F

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y3()F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    cmpl-float v0, v0, v1

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->Y3()F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->b1:F

    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 43
    .line 44
    float-to-int v0, v0

    .line 45
    invoke-virtual {v1, v0}, Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;->setBehindWidth(I)V

    .line 46
    .line 47
    .line 48
    :cond_2
    iget v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->g1:I

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->W0(I)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D4()V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->P3()V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->r:Lt5/F;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/F;->onWindowFocusChange(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final synthetic p4()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->F4(Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->k:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu;

    .line 16
    .line 17
    const v1, 0x7f0a050b

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const v1, 0x7f13013e

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    const/16 v1, 0x8

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public q0()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->D4()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->l:LP6/F1;

    .line 5
    .line 6
    invoke-virtual {v0}, LP6/F1;->N()V

    .line 7
    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p0, v0, v1}, Lcom/auraudio/music/tools/Util;->translucentStatusbar(Landroid/app/Activity;ZZ)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic q4()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->F4(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public updataBackground(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->M:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->M:Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/16 v0, 0x56

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public x4(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->I:Landroid/widget/ImageView;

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
    const/4 p1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_1
    const/4 p1, 0x4

    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
