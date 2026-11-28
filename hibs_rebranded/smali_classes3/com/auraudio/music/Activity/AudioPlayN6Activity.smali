.class public Lcom/auraudio/music/Activity/AudioPlayN6Activity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/l$a;
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final E:Ljava/lang/String; = "AudioPlayN6Activity"


# instance fields
.field public C:F

.field public D:Ljava/lang/String;

.field public a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

.field public b:Landroid/view/View;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/ImageView;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/graphics/Bitmap;

.field public k:LM6/j1;

.field public l:LM6/k1;

.field public m:LM6/n1;

.field public n:Landroidx/viewpager/widget/ViewPager;

.field public o:Lcom/auraudio/music/ui/widgets/CircleIndicator;

.field public p:Lt5/l;

.field public q:Lt5/l$b;

.field public r:I

.field public s:Lcom/auraudio/music/ui/adapters3/c;

.field public t:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public u:I

.field public v:Landroid/widget/FrameLayout;

.field public w:Ljava/lang/String;

.field public x:I

.field public y:Landroid/content/ServiceConnection;

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->j:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->r:I

    .line 9
    .line 10
    const-string v0, "n6_skin"

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->w:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 16
    .line 17
    return-void
.end method

.method private B3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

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

.method private E3()V
    .locals 2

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
    new-instance v1, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;-><init>(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private F3(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->C3(I)LM6/t1;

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
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 23
    .line 24
    return-void
.end method

.method private G3()V
    .locals 2

    .line 1
    const v0, 0x7f0a09f2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

    .line 24
    .line 25
    new-instance v1, Lcom/auraudio/music/Activity/AudioPlayN6Activity$a;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity$a;-><init>(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 31
    .line 32
    .line 33
    const v0, 0x7f0a0413

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->o:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 43
    .line 44
    return-void
.end method

.method private I3()V
    .locals 3

    .line 1
    const v0, 0x1020002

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->v:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getInstance()Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p0}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getAudioPlayActivityLayout(Landroid/content/Context;)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    instance-of v1, v1, Landroid/widget/FrameLayout;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/FrameLayout;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->v:Landroid/widget/FrameLayout;

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getInstance()Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1, p0}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getAudioPlayActivityLayout(Landroid/content/Context;)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private K3(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->u:I

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->r:I

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->r:I

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->u:I

    .line 34
    .line 35
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 45
    .line 46
    .line 47
    :cond_1
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->r:I

    .line 48
    .line 49
    return-void
.end method

.method private initUI()V
    .locals 2

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/v0;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/v0;-><init>(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout$a;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a090e

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/TextView;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->g:Landroid/widget/TextView;

    .line 30
    .line 31
    const v0, 0x7f0a03fb

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/widget/ImageView;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->c:Landroid/widget/ImageView;

    .line 41
    .line 42
    const v0, 0x7f0a03dd

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/ImageButton;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->e:Landroid/widget/ImageButton;

    .line 52
    .line 53
    const v0, 0x7f0a03df

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/widget/ImageButton;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->f:Landroid/widget/ImageButton;

    .line 63
    .line 64
    const v0, 0x7f0a090d

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/TextView;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->h:Landroid/widget/TextView;

    .line 74
    .line 75
    const v0, 0x7f0a090c

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Landroid/widget/TextView;

    .line 83
    .line 84
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->i:Landroid/widget/TextView;

    .line 85
    .line 86
    const v0, 0x7f0a07cb

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroid/widget/ImageView;

    .line 94
    .line 95
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->d:Landroid/widget/ImageView;

    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->e:Landroid/widget/ImageButton;

    .line 98
    .line 99
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->f:Landroid/widget/ImageButton;

    .line 103
    .line 104
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->d:Landroid/widget/ImageView;

    .line 108
    .line 109
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->H3()V

    .line 113
    .line 114
    .line 115
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->G3()V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/l;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->K3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)Lt5/l$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->z:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->C:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->D:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public A0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public A3()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->C3(I)LM6/t1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LM6/t1;->s1()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    const/4 v3, 0x1

    .line 15
    if-ge v1, v2, :cond_0

    .line 16
    .line 17
    add-int/2addr v1, v3

    .line 18
    iput v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    iput v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 23
    .line 24
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->w:Ljava/lang/String;

    .line 29
    .line 30
    iget v4, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 31
    .line 32
    invoke-virtual {v1, v2, v4, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 36
    .line 37
    invoke-direct {p0, v1}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->F3(I)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 41
    .line 42
    invoke-interface {v1}, Lt5/l;->changePlayBarStyle()V

    .line 43
    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 48
    .line 49
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->z:I

    .line 50
    .line 51
    invoke-interface {v0, v1}, Lt5/l$b;->onMmqUIUpdateForMeta(I)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 55
    .line 56
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->C:F

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->D:Ljava/lang/String;

    .line 59
    .line 60
    invoke-interface {v0, v3, v1, v2}, Lt5/l$b;->onSampleRateUpdate(ZFLjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public C3(I)LM6/t1;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->l:LM6/k1;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, LM6/k1;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 11
    .line 12
    invoke-direct {p1, v0}, LM6/k1;-><init>(Lt5/l;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->l:LM6/k1;

    .line 16
    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->l:LM6/k1;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_1
    const/4 v0, 0x2

    .line 21
    if-ne p1, v0, :cond_3

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->m:LM6/n1;

    .line 24
    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    new-instance p1, LM6/n1;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 30
    .line 31
    invoke-direct {p1, v0}, LM6/n1;-><init>(Lt5/l;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->m:LM6/n1;

    .line 35
    .line 36
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->m:LM6/n1;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->k:LM6/j1;

    .line 40
    .line 41
    if-nez p1, :cond_4

    .line 42
    .line 43
    new-instance p1, LM6/j1;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 46
    .line 47
    invoke-direct {p1, v0}, LM6/j1;-><init>(Lt5/l;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->k:LM6/j1;

    .line 51
    .line 52
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->k:LM6/j1;

    .line 53
    .line 54
    return-object p1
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->t:Ljava/util/List;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/ui/adapters3/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/ui/adapters3/c;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->o:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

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

    return-wide v0
.end method

.method public D3()Landroid/view/View;
    .locals 1

    .line 1
    const v0, 0x7f0a04f9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public final H3()V
    .locals 2

    .line 1
    const v0, 0x7f0a01c3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->setPassView(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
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
    iget-object p2, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->c:Landroid/widget/ImageView;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->c:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const v0, 0x7f08048d

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 30
    .line 31
    .line 32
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
    .locals 0

    .line 1
    return-void
.end method

.method public final J3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-interface {v0, v1}, Lt5/l$b;->Q(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public K(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/l$b;->K(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public K1(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public L1(IIJ)V
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    move v1, p1

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    int-to-double v1, v1

    .line 14
    const-wide v3, 0x408f400000000000L    # 1000.0

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    div-double v6, v1, v3

    .line 20
    .line 21
    iget-object v5, v0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 22
    .line 23
    move/from16 v8, p2

    .line 24
    .line 25
    move-wide/from16 v9, p3

    .line 26
    .line 27
    invoke-interface/range {v5 .. v10}, Lt5/l$b;->d2(DIJ)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v8, v0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 32
    .line 33
    int-to-double v9, v1

    .line 34
    move/from16 v11, p2

    .line 35
    .line 36
    move-wide/from16 v12, p3

    .line 37
    .line 38
    invoke-interface/range {v8 .. v13}, Lt5/l$b;->d2(DIJ)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method public M(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/l$b;->M(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/l$b;->N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public N0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public O(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/l$b;->O(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public P(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/l$b;->P(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Q(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/l$b;->Q(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public R(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/l$b;->R(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public R1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0, p1}, Lt5/l$b;->Y1(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public S(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0, p1}, Lt5/l$b;->S(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public U()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->j:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/l$b;->W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public X0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f13019f

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->i:Landroid/widget/TextView;

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->i:Landroid/widget/TextView;

    .line 24
    .line 25
    const-string v1, ""

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-interface {v0, v1}, Lt5/l;->updateCover(Landroid/graphics/Bitmap;)V

    .line 34
    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->clear()V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public Y(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public b0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0, p1}, Lt5/l$b;->R0(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public e0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->q:Lt5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/k$a;->e0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public finish()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f010029

    .line 5
    .line 6
    .line 7
    const v1, 0x7f010010

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 11
    .line 12
    .line 13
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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->g:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->i:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->h:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->g:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->i:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->h:Landroid/widget/TextView;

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
    return-void
.end method

.method public k1(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->h:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->i:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public onBackPressed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->t:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/f;->getFragmentByPosition(I)Landroidx/fragment/app/Fragment;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    instance-of v1, v0, LM6/v;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v0, LM6/v;

    .line 26
    .line 27
    invoke-virtual {v0}, LM6/v;->O1()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    .line 35
    .line 36
    .line 37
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
    const v0, 0x7f0a03dd

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const v0, 0x7f0a07cb

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    packed-switch p1, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/l;->onClickSonglistButton()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 26
    .line 27
    invoke-interface {p1}, Lt5/k;->onClickPlayModeButton()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 32
    .line 33
    invoke-interface {p1}, Lt5/l;->onClickMoreButton()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->A3()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 42
    .line 43
    invoke-interface {p1}, Lt5/l;->onClickBackButton()V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void

    .line 47
    :pswitch_data_0
    .packed-switch 0x7f0a03df
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->I3()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->initUI()V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 11
    .line 12
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 16
    .line 17
    invoke-interface {p1, p0, p0}, Lt5/l;->getView(Lt5/l$a;Landroid/app/Activity;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->w:Ljava/lang/String;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p1, v0, p0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonCayin()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->d:Landroid/widget/ImageView;

    .line 43
    .line 44
    const/16 v0, 0x8

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x:I

    .line 50
    .line 51
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->F3(I)V

    .line 52
    .line 53
    .line 54
    const p1, 0x7f0a04f9

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->e()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/k;->onFragmentDestroy()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityPause()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->u:I

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

    .line 10
    .line 11
    invoke-virtual {v2, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 12
    .line 13
    .line 14
    iput v1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->u:I

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->n:Landroidx/viewpager/widget/ViewPager;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->s:Lcom/auraudio/music/ui/adapters3/c;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 59
    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->J3()V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityResume()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/l;->onActivityStart()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->E3()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->p:Lt5/l;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/l;->onActivityStop()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->B3()V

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
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->u:I

    .line 2
    .line 3
    return-void
.end method

.method public v0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
