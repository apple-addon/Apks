.class public Lcom/auraudio/music/Activity/AudioPlayTVActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/l$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;
    }
.end annotation


# static fields
.field public static final b1:Ljava/lang/String; = " kHz"

.field public static final g1:Ljava/lang/String; = " bit"

.field public static final h1:Ljava/lang/String; = " bits"

.field public static final k1:Ljava/lang/String; = " kbps"

.field public static final p1:Ljava/lang/String; = " | "


# instance fields
.field public C:Lt5/l;

.field public D:I

.field public E:Lcom/auraudio/music/ui/adapters3/c;

.field public H:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public I:I

.field public K:Landroid/widget/FrameLayout;

.field public L:Landroid/widget/SeekBar;

.field public M:Z

.field public O:Landroid/os/Handler;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HandlerLeak"
        }
    .end annotation
.end field

.field public Q:Ljava/util/Timer;

.field public T:Ljava/util/TimerTask;

.field public X:Z

.field public Y:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public Z:Lcom/auraudio/music/ui/adapters3/s;

.field public a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

.field public b:Landroid/view/View;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/widget/ImageButton;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public k:Landroid/widget/TextView;

.field public k0:LP6/l2;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/ImageView;

.field public o:Landroid/widget/ImageView;

.field public p:Landroid/widget/ImageView;

.field public q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

.field public r:Landroid/widget/ImageButton;

.field public s:Landroid/widget/ImageButton;

.field public t:Landroid/widget/ImageButton;

.field public u:Landroid/widget/TextView;

.field public v:Landroid/widget/TextView;

.field public w:Landroid/graphics/Bitmap;

.field public x:Ljava/lang/String;

.field public y:Landroidx/viewpager/widget/ViewPager;

.field public z:Lcom/auraudio/music/ui/widgets/CircleIndicator;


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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->w:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    const-string v0, "00:00"

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->x:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->D:I

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->M:Z

    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$b;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$b;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->O:Landroid/os/Handler;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->S3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Lt5/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Landroid/widget/SeekBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L:Landroid/widget/SeekBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->G3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->f:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Lcom/auraudio/music/ui/widgets/CircularSeekBar3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    return-object p0
.end method

.method private H3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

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

.method private J3()V
    .locals 3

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
    const v1, 0x7f0a06b6

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setStart(Z)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 24
    .line 25
    const/16 v2, 0x3e8

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setMax(I)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0a03e4

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/widget/ImageButton;

    .line 38
    .line 39
    iput-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->r:Landroid/widget/ImageButton;

    .line 40
    .line 41
    const v1, 0x7f0a03e2

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroid/widget/ImageButton;

    .line 49
    .line 50
    iput-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->s:Landroid/widget/ImageButton;

    .line 51
    .line 52
    const v1, 0x7f0a03e3

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Landroid/widget/ImageButton;

    .line 60
    .line 61
    iput-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->t:Landroid/widget/ImageButton;

    .line 62
    .line 63
    const v1, 0x7f0a090f

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Landroid/widget/TextView;

    .line 71
    .line 72
    iput-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->u:Landroid/widget/TextView;

    .line 73
    .line 74
    const v1, 0x7f0a0910

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Landroid/widget/TextView;

    .line 82
    .line 83
    iput-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->v:Landroid/widget/TextView;

    .line 84
    .line 85
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->r:Landroid/widget/ImageButton;

    .line 86
    .line 87
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->t:Landroid/widget/ImageButton;

    .line 91
    .line 92
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->s:Landroid/widget/ImageButton;

    .line 96
    .line 97
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 101
    .line 102
    new-instance v2, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;

    .line 103
    .line 104
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$k;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 111
    .line 112
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->setPassView(Landroid/view/View;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->R3()V

    .line 116
    .line 117
    .line 118
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->X:Z

    .line 119
    .line 120
    if-eqz v0, :cond_0

    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->t:Landroid/widget/ImageButton;

    .line 123
    .line 124
    const v1, 0x7f0800e8

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 128
    .line 129
    .line 130
    :cond_0
    return-void
.end method

.method private M3()V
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity$d;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$d;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 37
    .line 38
    .line 39
    const v0, 0x7f0a0413

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->z:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 49
    .line 50
    return-void
.end method

.method private P3()V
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->K:Landroid/widget/FrameLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->K:Landroid/widget/FrameLayout;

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

.method private R3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0xe3

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->p:Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->p:Landroid/widget/ImageView;

    .line 25
    .line 26
    const/16 v1, 0x8

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method private S3(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->I:I

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->D:I

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->D:I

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/f;->getFragments()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->I:I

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
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->D:I

    .line 48
    .line 49
    return-void
.end method

.method private initFoucsMove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->d:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->f:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->g:Landroid/widget/ImageButton;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->s:Landroid/widget/ImageButton;

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->t:Landroid/widget/ImageButton;

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->r:Landroid/widget/ImageButton;

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/Activity/x0;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/x0;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout$a;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a01ee

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->b:Landroid/view/View;

    .line 28
    .line 29
    new-instance v1, Lcom/auraudio/music/Activity/y0;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/y0;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0a090e

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->h:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a03c9

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/ImageView;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->n:Landroid/widget/ImageView;

    .line 58
    .line 59
    const v0, 0x7f0a03cb

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->o:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v0, 0x7f0a03cf

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->p:Landroid/widget/ImageView;

    .line 80
    .line 81
    const v0, 0x7f0a03fb

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Landroid/widget/ImageView;

    .line 89
    .line 90
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->c:Landroid/widget/ImageView;

    .line 91
    .line 92
    const v0, 0x7f0a03dd

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroid/widget/ImageButton;

    .line 100
    .line 101
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->d:Landroid/widget/ImageButton;

    .line 102
    .line 103
    const v0, 0x7f0a03df

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Landroid/widget/ImageButton;

    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->e:Landroid/widget/ImageButton;

    .line 113
    .line 114
    const v0, 0x7f0a03e0

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Landroid/widget/ImageButton;

    .line 122
    .line 123
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->f:Landroid/widget/ImageButton;

    .line 124
    .line 125
    const v0, 0x7f0a03e1

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Landroid/widget/ImageButton;

    .line 133
    .line 134
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->g:Landroid/widget/ImageButton;

    .line 135
    .line 136
    const v0, 0x7f0a090d

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Landroid/widget/TextView;

    .line 144
    .line 145
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->i:Landroid/widget/TextView;

    .line 146
    .line 147
    const v0, 0x7f0a090c

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Landroid/widget/TextView;

    .line 155
    .line 156
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->j:Landroid/widget/TextView;

    .line 157
    .line 158
    const v0, 0x7f0a0955

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Landroid/widget/TextView;

    .line 166
    .line 167
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->k:Landroid/widget/TextView;

    .line 168
    .line 169
    const v0, 0x7f0a0954

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Landroid/widget/TextView;

    .line 177
    .line 178
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->l:Landroid/widget/TextView;

    .line 179
    .line 180
    const v0, 0x7f0a0953

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Landroid/widget/TextView;

    .line 188
    .line 189
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->m:Landroid/widget/TextView;

    .line 190
    .line 191
    const v0, 0x7f0a067a

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Landroid/widget/SeekBar;

    .line 199
    .line 200
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L:Landroid/widget/SeekBar;

    .line 201
    .line 202
    const/4 v1, 0x0

    .line 203
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 204
    .line 205
    .line 206
    const v0, 0x7f0a0907

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 214
    .line 215
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->K3(Landroid/widget/RelativeLayout;)V

    .line 216
    .line 217
    .line 218
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->d:Landroid/widget/ImageButton;

    .line 219
    .line 220
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 221
    .line 222
    .line 223
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->e:Landroid/widget/ImageButton;

    .line 224
    .line 225
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 226
    .line 227
    .line 228
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->f:Landroid/widget/ImageButton;

    .line 229
    .line 230
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 231
    .line 232
    .line 233
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->g:Landroid/widget/ImageButton;

    .line 234
    .line 235
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 236
    .line 237
    .line 238
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->J3()V

    .line 239
    .line 240
    .line 241
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->M3()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->I3()V

    .line 245
    .line 246
    .line 247
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/l;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/l;->showOutputInfoDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->N3(Z)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->M:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->M:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->O3(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A0(Z)V
    .locals 0

    .line 1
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->H:Ljava/util/List;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->z:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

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

.method public final G3()V
    .locals 7

    .line 1
    new-instance v0, Ljava/util/Timer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Q:Ljava/util/Timer;

    .line 7
    .line 8
    new-instance v2, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;

    .line 9
    .line 10
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$g;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 11
    .line 12
    .line 13
    iput-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->T:Ljava/util/TimerTask;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Q:Ljava/util/Timer;

    .line 16
    .line 17
    const-wide/16 v3, 0x64

    .line 18
    .line 19
    const-wide/16 v5, 0x1f4

    .line 20
    .line 21
    invoke-virtual/range {v1 .. v6}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;JJ)V

    .line 22
    .line 23
    .line 24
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
    iget-object p2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->c:Landroid/widget/ImageView;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->c:Landroid/widget/ImageView;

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

.method public final I3()V
    .locals 3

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    int-to-long v0, v0

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L:Landroid/widget/SeekBar;

    .line 15
    .line 16
    long-to-int v1, v0

    .line 17
    invoke-virtual {v2, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L:Landroid/widget/SeekBar;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L:Landroid/widget/SeekBar;

    .line 27
    .line 28
    new-instance v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 34
    .line 35
    .line 36
    new-instance v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$f;

    .line 37
    .line 38
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$f;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public J1(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public K(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->o:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->o:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public K1(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final K3(Landroid/widget/RelativeLayout;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "window"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/WindowManager;

    .line 14
    .line 15
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Landroid/graphics/Point;

    .line 20
    .line 21
    invoke-direct {v1}, Landroid/graphics/Point;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/Display;->getRealSize(Landroid/graphics/Point;)V

    .line 25
    .line 26
    .line 27
    iget v0, v1, Landroid/graphics/Point;->y:I

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 34
    .line 35
    iput v0, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public L1(IIJ)V
    .locals 3

    .line 1
    const v0, 0x7f130737

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->k:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->k:Landroid/widget/TextView;

    .line 17
    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string p1, " kHz"

    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    const/4 p1, 0x1

    .line 39
    if-ne p2, p1, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->l:Landroid/widget/TextView;

    .line 42
    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p2, " bit"

    .line 52
    .line 53
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->l:Landroid/widget/TextView;

    .line 65
    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p2, " bits"

    .line 75
    .line 76
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    :goto_1
    const-wide/16 p1, 0x0

    .line 87
    .line 88
    cmp-long v1, p3, p1

    .line 89
    .line 90
    if-nez v1, :cond_2

    .line 91
    .line 92
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->m:Landroid/widget/TextView;

    .line 93
    .line 94
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->m:Landroid/widget/TextView;

    .line 103
    .line 104
    new-instance p2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string p3, " kbps"

    .line 113
    .line 114
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    :goto_2
    return-void
.end method

.method public final L3()V
    .locals 4

    .line 1
    const v0, 0x7f0a0258

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Y:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/ui/adapters3/s;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters3/s;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Z:Lcom/auraudio/music/ui/adapters3/s;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Y:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, LP6/l2;

    .line 25
    .line 26
    invoke-direct {v0, p0}, LP6/l2;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->k0:LP6/l2;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Y:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Z:Lcom/auraudio/music/ui/adapters3/s;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-virtual {v0, v1, v2, v3}, LP6/l2;->t(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;Lcom/auraudio/music/ui/adapters3/s;Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Y:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 40
    .line 41
    new-instance v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity$c;

    .line 42
    .line 43
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$c;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public M(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->n:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->n:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 5

    .line 1
    new-instance v0, Ljava/math/BigInteger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, ""

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Ljava/math/BigInteger;

    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-direct {v1, p2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance p2, Ljava/math/BigInteger;

    .line 48
    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {p2, v0}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    new-instance v0, Ljava/math/BigInteger;

    .line 72
    .line 73
    new-instance v1, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    new-instance v2, Ljava/math/BigInteger;

    .line 79
    .line 80
    new-instance v3, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    iget-object v4, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 86
    .line 87
    invoke-virtual {v4}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->getMax()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, v2}, Ljava/math/BigInteger;->divide(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-direct {v0, p1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(Ljava/math/BigInteger;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->R(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public N0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic N3(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->p:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->p:Landroid/widget/ImageView;

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public O(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->v:Landroid/widget/TextView;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final O3(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L:Landroid/widget/SeekBar;

    .line 7
    .line 8
    invoke-virtual {v0, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 9
    .line 10
    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Q:Ljava/util/Timer;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/util/Timer;->cancel()V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->T:Ljava/util/TimerTask;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/TimerTask;->cancel()Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public P(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x3e8

    .line 7
    .line 8
    if-le p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->n()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public Q(Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/w0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/w0;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public Q3(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->t:Landroid/widget/ImageButton;

    .line 4
    .line 5
    const v0, 0x7f0800e8

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->t:Landroid/widget/ImageButton;

    .line 13
    .line 14
    const v0, 0x7f0800f0

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public R(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->u:Landroid/widget/TextView;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public R1(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Q3(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public S(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public U()V
    .locals 0

    .line 1
    return-void
.end method

.method public V0()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->w:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V
    .locals 0

    .line 1
    new-instance p2, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;

    .line 2
    .line 3
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public X0(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->i:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->j:Landroid/widget/TextView;

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->j:Landroid/widget/TextView;

    .line 24
    .line 25
    const-string v1, ""

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-interface {v0, v1}, Lt5/l;->updateCover(Landroid/graphics/Bitmap;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->u:Landroid/widget/TextView;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->x:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->v:Landroid/widget/TextView;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->x:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setStart(Z)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 59
    .line 60
    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->clear()V

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method

.method public Y(Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$j;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$j;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public b0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->finish()V

    .line 2
    .line 3
    .line 4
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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Q3(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public c0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setMax(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->q:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setStart(Z)V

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->h:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->j:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->i:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->h:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->j:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->i:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->i:Landroid/widget/TextView;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->j:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->H:Ljava/util/List;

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
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    :pswitch_0
    goto :goto_0

    .line 9
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 10
    .line 11
    invoke-interface {p1}, Lt5/k;->onClickPrevSongButton()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 16
    .line 17
    invoke-interface {p1}, Lt5/k;->onClickPlayButton()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/k;->onClickNextSongButton()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/l;->onClickSonglistButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 34
    .line 35
    invoke-interface {p1}, Lt5/k;->onClickPlayModeButton()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 40
    .line 41
    invoke-interface {p1}, Lt5/l;->onClickMoreButton()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 46
    .line 47
    invoke-interface {p1}, Lt5/l;->onClickBackButton()V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void

    .line 51
    :pswitch_data_0
    .packed-switch 0x7f0a03dd
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "isExternalPlay"

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, v0, p0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->X:Z

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->P3()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->initUI()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L3()V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 27
    .line 28
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 32
    .line 33
    invoke-interface {p1, p0, p0}, Lt5/l;->getView(Lt5/l$a;Landroid/app/Activity;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->initFoucsMove()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->a:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameLayout;->e()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/k;->onFragmentDestroy()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->Q:Ljava/util/Timer;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->T:Ljava/util/TimerTask;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->T:Ljava/util/TimerTask;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/TimerTask;->cancel()Z

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    const/16 v0, 0x52

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x4

    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->X:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    new-instance p1, Ljava/util/Timer;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/util/Timer;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance p2, Lcom/auraudio/music/Activity/AudioPlayTVActivity$i;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity$i;-><init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V

    .line 22
    .line 23
    .line 24
    const v0, 0x7f1302f5

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 28
    .line 29
    .line 30
    const-wide/16 v2, 0x1f4

    .line 31
    .line 32
    invoke-virtual {p1, p2, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->I:I

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 10
    .line 11
    invoke-virtual {v2, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 12
    .line 13
    .line 14
    iput v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->I:I

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y:Landroidx/viewpager/widget/ViewPager;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E:Lcom/auraudio/music/ui/adapters3/c;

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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->R3()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->b1()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/l;->onActivityStart()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->L3()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->k0:LP6/l2;

    .line 13
    .line 14
    invoke-virtual {v0}, LP6/l2;->o()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C:Lt5/l;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/l;->onActivityStop()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->H3()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->k0:LP6/l2;

    .line 13
    .line 14
    invoke-virtual {v0}, LP6/l2;->p()V

    .line 15
    .line 16
    .line 17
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
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->I:I

    .line 2
    .line 3
    return-void
.end method

.method public v0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
