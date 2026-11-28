.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/U$a;


# static fields
.field public static final s:I = 0x0

.field public static final t:I = 0x1

.field public static final u:I = 0x2

.field public static final v:I = 0x3


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

.field public c:I

.field public d:Landroid/widget/LinearLayout;

.field public e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public g:Lcom/auraudio/music/ui/adapters3/v;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public i:Le6/G;

.field public j:Landroid/widget/ImageButton;

.field public k:Landroid/widget/ImageButton;

.field public l:Landroid/widget/EditText;

.field public m:Lcom/auraudio/music/widget/m;

.field public n:Landroid/widget/ImageButton;

.field public o:Lcom/auraudio/music/ui/widgets/MenuItemView;

.field public p:Z

.field public q:Landroid/widget/RelativeLayout;

.field public r:Lcom/auraudio/music/ui/widgets/MenuItemView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->h:Ljava/util/List;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->p:Z

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)Lcom/auraudio/music/ui/adapters3/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method private SetFoucsMoveanditemMove(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$a;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$b;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$b;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters3/v;->d(Lcom/auraudio/music/ui/adapters3/v$a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private hideInputMethod(Landroid/view/inputmethod/InputMethodManager;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 14
    .line 15
    .line 16
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->p:Z

    .line 17
    .line 18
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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01f0

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->q:Landroid/widget/RelativeLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->m:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initButtonListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->j:Landroid/widget/ImageButton;

    .line 2
    .line 3
    new-instance v1, Le6/A;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Le6/A;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->k:Landroid/widget/ImageButton;

    .line 12
    .line 13
    new-instance v1, Le6/B;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Le6/B;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 22
    .line 23
    new-instance v1, Le6/C;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Le6/C;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 32
    .line 33
    new-instance v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$c;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$c;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 42
    .line 43
    new-instance v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$d;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity$d;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private initFoucsMove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->n:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->j:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->k:Landroid/widget/ImageButton;

    .line 13
    .line 14
    const v1, 0x7f080484

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Le6/G;

    .line 2
    .line 3
    invoke-direct {v0}, Le6/G;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->i:Le6/G;

    .line 7
    .line 8
    invoke-virtual {v0, p0, p0}, Le6/G;->setView(Lt5/U$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a03e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->n:Landroid/widget/ImageButton;

    .line 11
    .line 12
    new-instance v1, Le6/z;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Le6/z;-><init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a03ed

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/ImageButton;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->j:Landroid/widget/ImageButton;

    .line 30
    .line 31
    const v0, 0x7f0a03ec

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/widget/ImageButton;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->k:Landroid/widget/ImageButton;

    .line 41
    .line 42
    const v0, 0x7f0a02ce

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/EditText;

    .line 50
    .line 51
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 52
    .line 53
    const v0, 0x7f0a03bd

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/widget/LinearLayout;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->d:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    const v0, 0x7f0a076d

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 74
    .line 75
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/high16 v1, 0x42040000    # 33.0f

    .line 80
    .line 81
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    sub-int/2addr v0, v1

    .line 86
    div-int/lit8 v0, v0, 0x4

    .line 87
    .line 88
    iput v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->c:I

    .line 89
    .line 90
    const v0, 0x7f0a09f5

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 100
    .line 101
    const/4 v1, 0x3

    .line 102
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 103
    .line 104
    .line 105
    new-instance v0, Lcom/auraudio/music/ui/adapters3/v;

    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->h:Ljava/util/List;

    .line 112
    .line 113
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 119
    .line 120
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method private synthetic lambda$initButtonListener$1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->i:Le6/G;

    .line 2
    .line 3
    invoke-virtual {p1}, Le6/G;->onClickSearchButton()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->toggleInputMethod()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$initButtonListener$2(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->i:Le6/G;

    .line 2
    .line 3
    invoke-virtual {p1}, Le6/G;->onClickCleanSearchButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$initButtonListener$3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->toggleInputMethod()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$initUI$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->m:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private showInputMethod(Landroid/view/inputmethod/InputMethodManager;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v0, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->p:Z

    .line 24
    .line 25
    return-void
.end method

.method private toggleInputMethod()V
    .locals 2

    .line 1
    const-string v0, "input_method"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->p:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->hideInputMethod(Landroid/view/inputmethod/InputMethodManager;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->showInputMethod(Landroid/view/inputmethod/InputMethodManager;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method private updateFragmentUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->h:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->h:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_5

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->h:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 22
    .line 23
    instance-of v2, v1, LM6/d2;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    check-cast v1, LM6/d2;

    .line 28
    .line 29
    invoke-virtual {v1}, LM6/d2;->updateUIForCall()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    instance-of v2, v1, LM6/L1;

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    check-cast v1, LM6/L1;

    .line 38
    .line 39
    invoke-virtual {v1}, LM6/L1;->updateUIForCall()V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    instance-of v2, v1, LM6/G1;

    .line 44
    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    check-cast v1, LM6/G1;

    .line 48
    .line 49
    invoke-virtual {v1}, LM6/G1;->updateUIForCall()V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    instance-of v2, v1, LM6/Q1;

    .line 54
    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    check-cast v1, LM6/Q1;

    .line 58
    .line 59
    invoke-virtual {v1}, LM6/Q1;->updateUIForCall()V

    .line 60
    .line 61
    .line 62
    :cond_4
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_5
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->q:Landroid/widget/RelativeLayout;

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

.method public static updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-ne p2, v1, :cond_1

    .line 7
    .line 8
    const p2, 0x7f13035a

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-nez p2, :cond_4

    .line 20
    .line 21
    if-nez p3, :cond_2

    .line 22
    .line 23
    const p2, 0x7f1305dd

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 p2, 0x2

    .line 35
    if-ne p4, p2, :cond_3

    .line 36
    .line 37
    const p2, 0x7f1305dc

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-array p3, v1, [Ljava/lang/Object;

    .line 49
    .line 50
    aput-object p2, p3, v0

    .line 51
    .line 52
    invoke-static {p0, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    const p2, 0x7f13055b

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    new-array p3, v1, [Ljava/lang/Object;

    .line 72
    .line 73
    aput-object p2, p3, v0

    .line 74
    .line 75
    invoke-static {p0, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_0
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->lambda$initButtonListener$3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->lambda$initButtonListener$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->lambda$initButtonListener$2(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;)Le6/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->i:Le6/G;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public cleanSearchEditText()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getSearchString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object v0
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
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->updatePlayBar(Z)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d005b

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->initButtonListener()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->initBottomPlayBar()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->initPresenter()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v0, 0x2

    .line 27
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->initFoucsMove()V

    .line 37
    .line 38
    .line 39
    :cond_0
    const p1, 0x7f0a09e9

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->i:Le6/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Le6/G;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->removeBottomPlayBar()V

    .line 7
    .line 8
    .line 9
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->i:Le6/G;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Le6/G;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->m:Lcom/auraudio/music/widget/m;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->updateFragmentUI()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public openDrawer()V
    .locals 0

    return-void
.end method

.method public updateFragmentDatas(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->h:Ljava/util/List;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/v;->e(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public updateMenuView(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->a:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->d:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 11
    .line 12
    .line 13
    const/high16 v0, 0x42180000    # 38.0f

    .line 14
    .line 15
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_3

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    new-instance v5, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 42
    .line 43
    invoke-direct {v5, p0}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    iput-object v5, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    const/4 v7, 0x1

    .line 53
    sub-int/2addr v6, v7

    .line 54
    if-ne v3, v6, :cond_0

    .line 55
    .line 56
    move v6, v0

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    const/4 v6, 0x0

    .line 59
    :goto_1
    invoke-virtual {v5, v0, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v5, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    sub-int/2addr v8, v7

    .line 77
    if-ne v3, v8, :cond_1

    .line 78
    .line 79
    move v8, v0

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    const/4 v8, 0x0

    .line 82
    :goto_2
    invoke-virtual {v6, v0, v8}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 83
    .line 84
    .line 85
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 86
    .line 87
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 91
    .line 92
    invoke-virtual {v6, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_2

    .line 100
    .line 101
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->d:Landroid/widget/LinearLayout;

    .line 102
    .line 103
    invoke-virtual {v6, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 104
    .line 105
    .line 106
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 107
    .line 108
    invoke-virtual {v6, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 109
    .line 110
    .line 111
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 112
    .line 113
    invoke-virtual {v6, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 117
    .line 118
    invoke-direct {p0, v5}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->SetFoucsMoveanditemMove(Landroid/view/View;)V

    .line 119
    .line 120
    .line 121
    :cond_2
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->d:Landroid/widget/LinearLayout;

    .line 122
    .line 123
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 124
    .line 125
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 126
    .line 127
    .line 128
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->e:Ljava/util/HashMap;

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v6, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->o:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 139
    .line 140
    invoke-virtual {v5, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    add-int/lit8 v3, v3, 0x1

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 147
    .line 148
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->updateSelectPosition(I)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->i:Le6/G;

    .line 156
    .line 157
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->e:Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-virtual {p1, v0}, Le6/G;->initMenuListener(Ljava/util/HashMap;)V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method public updateSearchEditTextString(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->l:Landroid/widget/EditText;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->r:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->e:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->r:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzSearchActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method
