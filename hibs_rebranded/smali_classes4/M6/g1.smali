.class public LM6/g1;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/l$a;
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final h1:Ljava/lang/String; = " kHz"

.field public static final k1:Ljava/lang/String; = " bit"

.field public static final p1:Ljava/lang/String; = " bits"

.field public static final q1:Ljava/lang/String; = " kbps"

.field public static final x1:Ljava/lang/String; = " | "


# instance fields
.field public C:I

.field public D:Lcom/auraudio/music/ui/adapters3/c;

.field public E:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public H:I

.field public I:I

.field public K:Landroid/view/View;

.field public L:Landroid/widget/TextView;

.field public M:Landroid/widget/ImageView;

.field public O:Lt5/l$b;

.field public final Q:Ljava/lang/String;

.field public T:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

.field public X:Z

.field public Y:F

.field public Z:F

.field public a:Landroid/view/View;

.field public b:Landroid/widget/ImageView;

.field public b1:Landroid/view/View;

.field public c:Landroid/widget/ImageButton;

.field public d:Landroid/widget/ImageButton;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public g1:Lt5/F;

.field public h:Landroid/widget/ImageButton;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public k:Landroid/widget/TextView;

.field public k0:Landroidx/fragment/app/FragmentActivity;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/ImageView;

.field public p:Landroid/widget/ImageView;

.field public q:Landroid/widget/ImageView;

.field public r:Landroid/widget/ImageView;

.field public s:Landroid/widget/ImageView;

.field public t:LM6/K;

.field public u:LM6/W0;

.field public v:Landroid/graphics/Bitmap;

.field public w:Ljava/lang/String;

.field public x:Landroidx/viewpager/widget/ViewPager;

.field public y:Lcom/auraudio/music/ui/widgets/CircleIndicator;

.field public z:Lt5/l;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LM6/g1;->v:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    const-string v0, "00:00"

    .line 8
    .line 9
    iput-object v0, p0, LM6/g1;->w:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, LM6/g1;->C:I

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p0, LM6/g1;->I:I

    .line 16
    .line 17
    const-string v1, "play_bar"

    .line 18
    .line 19
    iput-object v1, p0, LM6/g1;->Q:Ljava/lang/String;

    .line 20
    .line 21
    iput-boolean v0, p0, LM6/g1;->X:Z

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput v0, p0, LM6/g1;->Y:F

    .line 25
    .line 26
    iput v0, p0, LM6/g1;->Z:F

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic A1(LM6/g1;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/g1;->M:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(LM6/g1;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/g1;->L:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(LM6/g1;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/g1;->X:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic E1(LM6/g1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/g1;->b2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(LM6/g1;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method private H1()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "DRIVE_MODE"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Landroid/os/Handler;

    .line 17
    .line 18
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v1, LM6/g1$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, LM6/g1$a;-><init>(LM6/g1;)V

    .line 24
    .line 25
    .line 26
    const-wide/16 v2, 0xc8

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method private M1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/f;->getFragmentByPosition(I)Landroidx/fragment/app/Fragment;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    instance-of v1, v0, LM6/j;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    check-cast v0, LM6/j;

    .line 18
    .line 19
    invoke-virtual {v0}, LM6/j;->X1()V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method private O1(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a056f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, LM6/g1;->L:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a0570

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroid/widget/ImageView;

    .line 20
    .line 21
    iput-object p1, p0, LM6/g1;->M:Landroid/widget/ImageView;

    .line 22
    .line 23
    invoke-direct {p0}, LM6/g1;->P1()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private P1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/g1;->T:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LM6/g1$e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LM6/g1$e;-><init>(LM6/g1;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/g1;->T:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LM6/g1;->T:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private Q1(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, p1}, LM6/g1;->N1(I)LM6/t1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v1, 0x7f0a01c3

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/fragment/app/D;->s()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LM6/g1;->O:Lt5/l$b;

    .line 23
    .line 24
    return-void
.end method

.method private S1(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a01c3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LM6/g1;->K:Landroid/view/View;

    .line 9
    .line 10
    return-void
.end method

.method private T1(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a09f2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 9
    .line 10
    iput-object v0, p0, LM6/g1;->x:Landroidx/viewpager/widget/ViewPager;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LM6/g1;->x:Landroidx/viewpager/widget/ViewPager;

    .line 17
    .line 18
    new-instance v1, LM6/g1$c;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LM6/g1$c;-><init>(LM6/g1;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a0413

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 34
    .line 35
    iput-object p1, p0, LM6/g1;->y:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 36
    .line 37
    return-void
.end method

.method private synthetic U1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/l;->showOutputInfoDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic V1(Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/16 p1, 0x8

    .line 6
    .line 7
    :goto_0
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private W1(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->g1:Lt5/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/F;->updataBackground(Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private Z1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->h:Landroid/widget/ImageButton;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x8

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method

.method private a2(Landroid/widget/ImageView;Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/Util;->isUiThread()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/16 p2, 0x8

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_2
    iget-object v0, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 21
    .line 22
    new-instance v1, LM6/f1;

    .line 23
    .line 24
    invoke-direct {v1, p1, p2}, LM6/f1;-><init>(Landroid/widget/ImageView;Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    :goto_1
    return-void
.end method

.method private b2()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, " kHz"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-boolean v0, p0, LM6/g1;->X:Z

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, LM6/g1;->M:Landroid/widget/ImageView;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, LM6/g1;->L:Landroid/widget/TextView;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 34
    .line 35
    if-eqz v0, :cond_5

    .line 36
    .line 37
    iget v3, p0, LM6/g1;->Z:F

    .line 38
    .line 39
    cmpl-float v2, v3, v2

    .line 40
    .line 41
    if-lez v2, :cond_5

    .line 42
    .line 43
    new-instance v2, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    iget v3, p0, LM6/g1;->Z:F

    .line 49
    .line 50
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 51
    .line 52
    div-float/2addr v3, v4

    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    iget-object v0, p0, LM6/g1;->M:Landroid/widget/ImageView;

    .line 68
    .line 69
    const/16 v3, 0x8

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    :cond_3
    iget-object v0, p0, LM6/g1;->L:Landroid/widget/TextView;

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    :cond_4
    iget-object v0, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    iget v3, p0, LM6/g1;->Y:F

    .line 88
    .line 89
    cmpl-float v2, v3, v2

    .line 90
    .line 91
    if-lez v2, :cond_5

    .line 92
    .line 93
    new-instance v2, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    iget v3, p0, LM6/g1;->Y:F

    .line 99
    .line 100
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 111
    .line 112
    .line 113
    :cond_5
    :goto_0
    return-void
.end method

.method private e2(I)V
    .locals 2

    .line 1
    iput p1, p0, LM6/g1;->H:I

    .line 2
    .line 3
    iget v0, p0, LM6/g1;->C:I

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-ge v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget v1, p0, LM6/g1;->C:I

    .line 26
    .line 27
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget v0, p0, LM6/g1;->H:I

    .line 40
    .line 41
    if-ltz v0, :cond_1

    .line 42
    .line 43
    iget-object v1, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-ge v0, v1, :cond_1

    .line 54
    .line 55
    iget-object v0, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget v1, p0, LM6/g1;->H:I

    .line 62
    .line 63
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 68
    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 73
    .line 74
    .line 75
    :cond_1
    iput p1, p0, LM6/g1;->C:I

    .line 76
    .line 77
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a01ee

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LM6/g1;->a:Landroid/view/View;

    .line 9
    .line 10
    new-instance v1, LM6/e1;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LM6/e1;-><init>(LM6/g1;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a090e

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LM6/g1;->i:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a03c9

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/ImageView;

    .line 37
    .line 38
    iput-object v0, p0, LM6/g1;->o:Landroid/widget/ImageView;

    .line 39
    .line 40
    const v0, 0x7f0a03cb

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/ImageView;

    .line 48
    .line 49
    iput-object v0, p0, LM6/g1;->p:Landroid/widget/ImageView;

    .line 50
    .line 51
    const v0, 0x7f0a03cf

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/widget/ImageView;

    .line 59
    .line 60
    iput-object v0, p0, LM6/g1;->q:Landroid/widget/ImageView;

    .line 61
    .line 62
    const v0, 0x7f0a03ce

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroid/widget/ImageView;

    .line 70
    .line 71
    iput-object v0, p0, LM6/g1;->r:Landroid/widget/ImageView;

    .line 72
    .line 73
    const v0, 0x7f0a03cc

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Landroid/widget/ImageView;

    .line 81
    .line 82
    iput-object v0, p0, LM6/g1;->s:Landroid/widget/ImageView;

    .line 83
    .line 84
    const v0, 0x7f0a03fb

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Landroid/widget/ImageView;

    .line 92
    .line 93
    iput-object v0, p0, LM6/g1;->b:Landroid/widget/ImageView;

    .line 94
    .line 95
    const v0, 0x7f0a03dd

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Landroid/widget/ImageButton;

    .line 103
    .line 104
    iput-object v0, p0, LM6/g1;->c:Landroid/widget/ImageButton;

    .line 105
    .line 106
    const v0, 0x7f0a03df

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Landroid/widget/ImageButton;

    .line 114
    .line 115
    iput-object v0, p0, LM6/g1;->d:Landroid/widget/ImageButton;

    .line 116
    .line 117
    const v0, 0x7f0a03de

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Landroid/widget/ImageButton;

    .line 125
    .line 126
    iput-object v0, p0, LM6/g1;->h:Landroid/widget/ImageButton;

    .line 127
    .line 128
    const v0, 0x7f0a03f1

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Landroid/widget/ImageButton;

    .line 136
    .line 137
    iput-object v0, p0, LM6/g1;->g:Landroid/widget/ImageButton;

    .line 138
    .line 139
    const v0, 0x7f0a03e0

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    check-cast v0, Landroid/widget/ImageButton;

    .line 147
    .line 148
    iput-object v0, p0, LM6/g1;->e:Landroid/widget/ImageButton;

    .line 149
    .line 150
    const v0, 0x7f0a03e1

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, Landroid/widget/ImageButton;

    .line 158
    .line 159
    iput-object v0, p0, LM6/g1;->f:Landroid/widget/ImageButton;

    .line 160
    .line 161
    const v0, 0x7f0a090d

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Landroid/widget/TextView;

    .line 169
    .line 170
    iput-object v0, p0, LM6/g1;->j:Landroid/widget/TextView;

    .line 171
    .line 172
    const v0, 0x7f0a090c

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    check-cast v0, Landroid/widget/TextView;

    .line 180
    .line 181
    iput-object v0, p0, LM6/g1;->k:Landroid/widget/TextView;

    .line 182
    .line 183
    const v0, 0x7f0a0955

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    check-cast v0, Landroid/widget/TextView;

    .line 191
    .line 192
    iput-object v0, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 193
    .line 194
    const v0, 0x7f0a0954

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Landroid/widget/TextView;

    .line 202
    .line 203
    iput-object v0, p0, LM6/g1;->m:Landroid/widget/TextView;

    .line 204
    .line 205
    const v0, 0x7f0a0953

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    check-cast v0, Landroid/widget/TextView;

    .line 213
    .line 214
    iput-object v0, p0, LM6/g1;->n:Landroid/widget/TextView;

    .line 215
    .line 216
    iget-object v0, p0, LM6/g1;->c:Landroid/widget/ImageButton;

    .line 217
    .line 218
    const/4 v1, 0x4

    .line 219
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 220
    .line 221
    .line 222
    iget-object v0, p0, LM6/g1;->d:Landroid/widget/ImageButton;

    .line 223
    .line 224
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 225
    .line 226
    .line 227
    iget-object v0, p0, LM6/g1;->h:Landroid/widget/ImageButton;

    .line 228
    .line 229
    if-eqz v0, :cond_0

    .line 230
    .line 231
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 232
    .line 233
    .line 234
    :cond_0
    iget-object v0, p0, LM6/g1;->e:Landroid/widget/ImageButton;

    .line 235
    .line 236
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 237
    .line 238
    .line 239
    iget-object v0, p0, LM6/g1;->f:Landroid/widget/ImageButton;

    .line 240
    .line 241
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 242
    .line 243
    .line 244
    iget-object v0, p0, LM6/g1;->g:Landroid/widget/ImageButton;

    .line 245
    .line 246
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 247
    .line 248
    .line 249
    iget-object v0, p0, LM6/g1;->g:Landroid/widget/ImageButton;

    .line 250
    .line 251
    new-instance v1, LM6/g1$b;

    .line 252
    .line 253
    invoke-direct {v1, p0}, LM6/g1$b;-><init>(LM6/g1;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 257
    .line 258
    .line 259
    invoke-direct {p0, p1}, LM6/g1;->S1(Landroid/view/View;)V

    .line 260
    .line 261
    .line 262
    invoke-direct {p0, p1}, LM6/g1;->T1(Landroid/view/View;)V

    .line 263
    .line 264
    .line 265
    iget-object p1, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 266
    .line 267
    instance-of p1, p1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 268
    .line 269
    if-eqz p1, :cond_1

    .line 270
    .line 271
    invoke-virtual {p0}, LM6/g1;->c2()V

    .line 272
    .line 273
    .line 274
    :cond_1
    return-void
.end method

.method public static synthetic t1(Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LM6/g1;->V1(Landroid/widget/ImageView;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/g1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/g1;->U1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/g1;)Landroidx/fragment/app/FragmentActivity;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x1(LM6/g1;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/g1;->g:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y1(LM6/g1;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/g1;->e2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/g1;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/g1;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->s:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, LM6/g1;->a2(Landroid/widget/ImageView;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public D0(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/g1;->E:Ljava/util/List;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/ui/adapters3/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/ui/adapters3/c;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 13
    .line 14
    iget-object p1, p0, LM6/g1;->x:Landroidx/viewpager/widget/ViewPager;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LM6/g1;->y:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 20
    .line 21
    iget-object v0, p0, LM6/g1;->x:Landroidx/viewpager/widget/ViewPager;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public D1()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public G1()V
    .locals 5

    .line 1
    iget v0, p0, LM6/g1;->I:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    add-int/2addr v0, v1

    .line 7
    iput v0, p0, LM6/g1;->I:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput v0, p0, LM6/g1;->I:I

    .line 12
    .line 13
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v2, p0, LM6/g1;->I:I

    .line 18
    .line 19
    iget-object v3, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 20
    .line 21
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "play_bar"

    .line 26
    .line 27
    invoke-virtual {v0, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0, v1}, LM6/g1;->Q1(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 34
    .line 35
    invoke-interface {v0}, Lt5/l;->changePlayBarStyle()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public I0(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p2, p0, LM6/g1;->b:Landroid/widget/ImageView;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p1}, LM6/g1;->W1(Landroid/graphics/Bitmap;)V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    iget-object p1, p0, LM6/g1;->b:Landroid/widget/ImageView;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const v0, 0x7f08048d

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p0, p1}, LM6/g1;->W1(Landroid/graphics/Bitmap;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-void
.end method

.method public I1(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public J1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->r:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, LM6/g1;->a2(Landroid/widget/ImageView;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public K(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, LM6/g1;->a2(Landroid/widget/ImageView;Z)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LM6/g1;->Z1(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public K1(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public L1(IIJ)V
    .locals 9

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
    const v1, 0x7f130737

    .line 10
    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 25
    .line 26
    const-string v3, " kHz"

    .line 27
    .line 28
    const-wide v4, 0x408f400000000000L    # 1000.0

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    iget-object v2, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 36
    .line 37
    new-instance v6, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    int-to-double v7, p1

    .line 43
    div-double/2addr v7, v4

    .line 44
    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    iget-object v2, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 69
    .line 70
    new-instance v6, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    int-to-double v7, p1

    .line 76
    div-double/2addr v7, v4

    .line 77
    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    int-to-double v6, p1

    .line 92
    div-double/2addr v6, v4

    .line 93
    double-to-float p1, v6

    .line 94
    iput p1, p0, LM6/g1;->Y:F

    .line 95
    .line 96
    iget-object p1, p0, LM6/g1;->M:Landroid/widget/ImageView;

    .line 97
    .line 98
    if-eqz p1, :cond_3

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_4

    .line 105
    .line 106
    :cond_3
    iget-object p1, p0, LM6/g1;->l:Landroid/widget/TextView;

    .line 107
    .line 108
    new-instance v2, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    iget v4, p0, LM6/g1;->Y:F

    .line 114
    .line 115
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    invoke-direct {p0}, LM6/g1;->b2()V

    .line 129
    .line 130
    .line 131
    :goto_0
    const/4 p1, 0x1

    .line 132
    if-ne p2, p1, :cond_5

    .line 133
    .line 134
    iget-object p1, p0, LM6/g1;->m:Landroid/widget/TextView;

    .line 135
    .line 136
    new-instance v2, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string p2, " bit"

    .line 145
    .line 146
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_5
    iget-object p1, p0, LM6/g1;->m:Landroid/widget/TextView;

    .line 158
    .line 159
    new-instance v2, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string p2, " bits"

    .line 168
    .line 169
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 177
    .line 178
    .line 179
    :goto_1
    const-wide/16 p1, 0x0

    .line 180
    .line 181
    cmp-long v2, p3, p1

    .line 182
    .line 183
    if-nez v2, :cond_6

    .line 184
    .line 185
    iget-object p1, p0, LM6/g1;->n:Landroid/widget/TextView;

    .line 186
    .line 187
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 192
    .line 193
    .line 194
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_9

    .line 203
    .line 204
    iget-object p1, p0, LM6/g1;->n:Landroid/widget/TextView;

    .line 205
    .line 206
    const/16 p2, 0x8

    .line 207
    .line 208
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_6
    const-string p1, " kbps"

    .line 213
    .line 214
    const/4 p2, 0x0

    .line 215
    if-eqz v0, :cond_8

    .line 216
    .line 217
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 218
    .line 219
    if-nez v1, :cond_7

    .line 220
    .line 221
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    const-string v1, "[sony]"

    .line 226
    .line 227
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_8

    .line 232
    .line 233
    :cond_7
    iget-object v0, p0, LM6/g1;->n:Landroid/widget/TextView;

    .line 234
    .line 235
    invoke-virtual {v0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 236
    .line 237
    .line 238
    iget-object p2, p0, LM6/g1;->n:Landroid/widget/TextView;

    .line 239
    .line 240
    new-instance v0, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    const-wide/16 v1, 0x3e8

    .line 246
    .line 247
    div-long/2addr p3, v1

    .line 248
    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 259
    .line 260
    .line 261
    goto :goto_2

    .line 262
    :cond_8
    iget-object v0, p0, LM6/g1;->n:Landroid/widget/TextView;

    .line 263
    .line 264
    invoke-virtual {v0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 265
    .line 266
    .line 267
    iget-object p2, p0, LM6/g1;->n:Landroid/widget/TextView;

    .line 268
    .line 269
    new-instance v0, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 285
    .line 286
    .line 287
    :cond_9
    :goto_2
    return-void
.end method

.method public M(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->o:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, LM6/g1;->a2(Landroid/widget/ImageView;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lt5/l$b;->N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public N0(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/g1;->h:Landroid/widget/ImageButton;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const p1, 0x7f0801ce

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, LM6/g1;->h:Landroid/widget/ImageButton;

    .line 19
    .line 20
    const v1, 0x7f0801ca

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-direct {p0, p1}, LM6/g1;->Z1(Z)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public N1(I)LM6/t1;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, LM6/g1;->u:LM6/W0;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, LM6/W0;

    .line 9
    .line 10
    invoke-direct {p1}, LM6/W0;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LM6/g1;->u:LM6/W0;

    .line 14
    .line 15
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LM6/W0;->b2(Lt5/l;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, LM6/g1;->u:LM6/W0;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    iget-object p1, p0, LM6/g1;->t:LM6/K;

    .line 24
    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    new-instance p1, LM6/K;

    .line 28
    .line 29
    invoke-direct {p1}, LM6/K;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LM6/g1;->t:LM6/K;

    .line 33
    .line 34
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, LM6/K;->b2(Lt5/l;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object p1, p0, LM6/g1;->t:LM6/K;

    .line 40
    .line 41
    return-object p1
.end method

.method public O(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {v0, p1}, Lt5/l$b;->O(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :cond_1
    :goto_0
    return-void
.end method

.method public P(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/l$b;->P(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public Q(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->q:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, LM6/g1;->a2(Landroid/widget/ImageView;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public R(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {v0, p1}, Lt5/l$b;->R(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :cond_1
    :goto_0
    return-void
.end method

.method public R1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/l$b;->Y1(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public S(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/l$b;->S(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public U()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/l$b;->U()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public V0()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->v:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V
    .locals 1

    .line 1
    iget-object p2, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    new-instance v0, LM6/g1$d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, LM6/g1$d;-><init>(LM6/g1;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public X0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/g1;->j:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const v2, 0x7f13019f

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, LM6/g1;->k:Landroid/widget/TextView;

    .line 32
    .line 33
    const v2, 0x7f0603e3

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LM6/g1;->k:Landroid/widget/TextView;

    .line 40
    .line 41
    const-string v1, ""

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-interface {v0, v1}, Lt5/l;->updateCover(Landroid/graphics/Bitmap;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-interface {v0, p1}, Lt5/k$a;->X0(Z)V

    .line 57
    .line 58
    .line 59
    :cond_1
    if-eqz p1, :cond_2

    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->clear()V

    .line 66
    .line 67
    .line 68
    :cond_2
    return-void
.end method

.method public X1(Lt5/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/g1;->g1:Lt5/F;

    .line 2
    .line 3
    return-void
.end method

.method public Y(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    new-instance v1, LM6/g1$f;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LM6/g1$f;-><init>(LM6/g1;Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b0()V
    .locals 0

    .line 1
    return-void
.end method

.method public b1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, LM6/g1;->b2()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public c0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/g1;->O:Lt5/l$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/l$b;->R0(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final c2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0603e2

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x3

    .line 21
    if-eq v2, v1, :cond_0

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x2

    .line 32
    if-eq v2, v1, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x4

    .line 43
    if-ne v2, v1, :cond_1

    .line 44
    .line 45
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const v1, 0x7f060414

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    :cond_1
    iget-object v1, p0, LM6/g1;->e:Landroid/widget/ImageButton;

    .line 57
    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object v1, p0, LM6/g1;->f:Landroid/widget/ImageButton;

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setColorFilter(I)V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public e0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public h0(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LM6/g1;->i:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LM6/g1;->k:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LM6/g1;->j:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, LM6/g1;->i:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LM6/g1;->k:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LM6/g1;->j:Landroid/widget/TextView;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method public k0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/g1;->c2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k1(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LM6/g1;->j:Landroid/widget/TextView;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p1, "-"

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    if-eqz p2, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, LM6/g1;->k:Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    :cond_1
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
    const v0, 0x7f0a03f1

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 15
    .line 16
    invoke-interface {p1}, Lt5/k;->onClickPrevSongButton()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_1
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 21
    .line 22
    invoke-interface {p1}, Lt5/k;->onClickPlayButton()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_2
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 27
    .line 28
    invoke-interface {p1}, Lt5/k;->onClickNextSongButton()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 33
    .line 34
    invoke-interface {p1}, Lt5/l;->onClickSonglistButton()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_4
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 39
    .line 40
    invoke-interface {p1}, Lt5/k;->onClickPlayModeButton()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :pswitch_5
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 45
    .line 46
    invoke-interface {p1}, Lt5/l;->onClickMoreButton()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_6
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 51
    .line 52
    invoke-interface {p1}, Lt5/l;->onClickFavButton()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_7
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 57
    .line 58
    invoke-interface {p1}, Lt5/l;->onClickBackButton()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    invoke-virtual {p0}, LM6/g1;->G1()V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x7f0a03dd
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->p1()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 14
    .line 15
    invoke-interface {v0}, Lt5/l;->onActivityStop()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityPause()V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    iget-object p1, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 p2, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 11
    .line 12
    const p3, 0x7f0d01f4

    .line 13
    .line 14
    .line 15
    invoke-static {p1, p3, p2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LM6/g1;->b1:Landroid/view/View;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, LM6/g1;->k0:Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    const p3, 0x7f0d01f3

    .line 25
    .line 26
    .line 27
    invoke-static {p1, p3, p2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, LM6/g1;->b1:Landroid/view/View;

    .line 32
    .line 33
    :goto_0
    iget-object p1, p0, LM6/g1;->b1:Landroid/view/View;

    .line 34
    .line 35
    invoke-direct {p0, p1}, LM6/g1;->initUI(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 39
    .line 40
    if-nez p1, :cond_1

    .line 41
    .line 42
    new-instance p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 43
    .line 44
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 48
    .line 49
    :cond_1
    iget-object p1, p0, LM6/g1;->z:Lt5/l;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-interface {p1, p0, p2}, Lt5/l;->getView(Lt5/l$a;Landroid/app/Activity;)V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    invoke-direct {p0, p1}, LM6/g1;->Q1(I)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, LM6/g1;->b1:Landroid/view/View;

    .line 63
    .line 64
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/k;->onFragmentDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LM6/g1;->T:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->removeOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, LM6/g1;->T:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 21
    .line 22
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityPause()V

    .line 10
    .line 11
    .line 12
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, LM6/g1;->H:I

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, LM6/g1;->x:Landroidx/viewpager/widget/ViewPager;

    .line 10
    .line 11
    invoke-virtual {v2, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 12
    .line 13
    .line 14
    iput v1, p0, LM6/g1;->H:I

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v2, p0, LM6/g1;->x:Landroidx/viewpager/widget/ViewPager;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, LM6/g1;->D:Lcom/auraudio/music/ui/adapters3/c;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iget-object v2, p0, LM6/g1;->x:Landroidx/viewpager/widget/ViewPager;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-le v3, v2, :cond_1

    .line 49
    .line 50
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p0, v0}, LM6/g1;->Q(Z)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    const/16 v2, 0xe8

    .line 85
    .line 86
    const/4 v3, 0x1

    .line 87
    if-ne v0, v2, :cond_2

    .line 88
    .line 89
    const/4 v0, 0x1

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    const/4 v0, 0x0

    .line 92
    :goto_0
    invoke-virtual {p0, v0}, LM6/g1;->J1(Z)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    const/16 v2, 0xe7

    .line 108
    .line 109
    if-ne v0, v2, :cond_3

    .line 110
    .line 111
    const/4 v1, 0x1

    .line 112
    :cond_3
    invoke-virtual {p0, v1}, LM6/g1;->A0(Z)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityResume()V

    .line 124
    .line 125
    .line 126
    invoke-direct {p0}, LM6/g1;->H1()V

    .line 127
    .line 128
    .line 129
    const-string v0, "###onResume  ###MainAudio"

    .line 130
    .line 131
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/l;->onActivityStart()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LM6/g1;->b1:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, v0}, LM6/g1;->O1(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/g1;->z:Lt5/l;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/l;->onActivityStop()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, LM6/g1;->M1()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public p0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public t0(I)V
    .locals 0

    .line 1
    iput p1, p0, LM6/g1;->H:I

    .line 2
    .line 3
    return-void
.end method

.method public v0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/g1;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
