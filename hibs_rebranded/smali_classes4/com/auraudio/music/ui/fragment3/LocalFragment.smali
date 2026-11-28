.class public Lcom/auraudio/music/ui/fragment3/LocalFragment;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/C$a;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "NewApi"
    }
.end annotation


# static fields
.field public static D:I


# instance fields
.field public C:Ljava/lang/String;

.field public a:Ljava/lang/String;

.field public b:Landroid/widget/LinearLayout;

.field public c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/auraudio/music/ui/widgets/MenuItemView;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

.field public g:Landroid/view/View;

.field public h:F

.field public i:Lt5/E;

.field public j:Z

.field public k:Landroid/widget/ImageView;

.field public l:Landroid/widget/ImageView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/RelativeLayout;

.field public o:Landroid/app/Activity;

.field public p:Landroid/widget/RelativeLayout;

.field public q:Landroid/view/View;

.field public r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

.field public s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public t:Lcom/auraudio/music/ui/adapters3/v;

.field public u:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public v:Landroid/widget/ImageView;

.field public w:I

.field public x:Lcom/auraudio/music/widget/t;

.field public y:I

.field public z:Landroid/graphics/drawable/BitmapDrawable;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "LocalFragment"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->a:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->e:Ljava/util/List;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->h:F

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->j:Z

    .line 27
    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 34
    .line 35
    iput v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->w:I

    .line 36
    .line 37
    const/4 v0, -0x1

    .line 38
    iput v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->y:I

    .line 39
    .line 40
    const-string v0, ""

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->C:Ljava/lang/String;

    .line 43
    .line 44
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment3/LocalFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->N1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->v:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/widget/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->x:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->p:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method private H1(Landroid/view/View;)V
    .locals 7

    .line 1
    const v0, 0x7f0a079f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->g:Landroid/view/View;

    .line 9
    .line 10
    const v0, 0x7f0a03bd

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->b:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    const v0, 0x7f0a076d

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    const/high16 v0, 0x42040000    # 33.0f

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    const-wide/high16 v1, 0x4008000000000000L    # 3.0

    .line 49
    .line 50
    const-wide v3, 0x3fd999999999999aL    # 0.4

    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    int-to-double v5, p1

    .line 64
    mul-double v5, v5, v3

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 67
    .line 68
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    int-to-double v3, p1

    .line 73
    sub-double/2addr v5, v3

    .line 74
    div-double/2addr v5, v1

    .line 75
    double-to-int p1, v5

    .line 76
    sput p1, Lcom/auraudio/music/ui/fragment3/LocalFragment;->D:I

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    int-to-double v5, p1

    .line 86
    mul-double v5, v5, v3

    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 89
    .line 90
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    int-to-double v3, p1

    .line 95
    sub-double/2addr v5, v3

    .line 96
    div-double/2addr v5, v1

    .line 97
    double-to-int p1, v5

    .line 98
    sput p1, Lcom/auraudio/music/ui/fragment3/LocalFragment;->D:I

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_2

    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 108
    .line 109
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 114
    .line 115
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    sub-int/2addr p1, v0

    .line 120
    div-int/lit8 p1, p1, 0x5

    .line 121
    .line 122
    sput p1, Lcom/auraudio/music/ui/fragment3/LocalFragment;->D:I

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 126
    .line 127
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 132
    .line 133
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    sub-int/2addr p1, v0

    .line 138
    div-int/lit8 p1, p1, 0x4

    .line 139
    .line 140
    sput p1, Lcom/auraudio/music/ui/fragment3/LocalFragment;->D:I

    .line 141
    .line 142
    :goto_0
    return-void
.end method

.method private M1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->m:Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->l:Landroid/widget/ImageView;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->p:Landroid/widget/RelativeLayout;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->t:Lcom/auraudio/music/ui/adapters3/v;

    .line 28
    .line 29
    new-instance v1, Lcom/auraudio/music/ui/fragment3/LocalFragment$a;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment$a;-><init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/v;->d(Lcom/auraudio/music/ui/adapters3/v$a;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private N1(Landroid/view/View;)V
    .locals 4

    .line 1
    new-instance p1, Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/widget/t;-><init>(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->x:Lcom/auraudio/music/widget/t;

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->q:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a08a7

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/widget/ImageView;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->v:Landroid/widget/ImageView;

    .line 23
    .line 24
    new-instance v0, Lcom/auraudio/music/ui/fragment3/LocalFragment$d;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment$d;-><init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->x:Lcom/auraudio/music/widget/t;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 35
    .line 36
    new-instance v0, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;

    .line 37
    .line 38
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment$e;-><init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 42
    .line 43
    .line 44
    sget-object p1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 45
    .line 46
    const-string v0, "OnePlus"

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const/4 v1, 0x0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 56
    .line 57
    const/16 v2, 0x1b

    .line 58
    .line 59
    if-le v0, v2, :cond_0

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 v0, 0x0

    .line 69
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 70
    .line 71
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 78
    .line 79
    const/high16 v2, 0x42200000    # 40.0f

    .line 80
    .line 81
    invoke-static {p1, v2}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    sub-int/2addr v0, p1

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    const-string v2, "M300"

    .line 88
    .line 89
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_2

    .line 96
    .line 97
    const-string v2, "HiBy"

    .line 98
    .line 99
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    const/16 v0, -0x32

    .line 106
    .line 107
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->p:Landroid/widget/RelativeLayout;

    .line 108
    .line 109
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 110
    .line 111
    .line 112
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->x:Lcom/auraudio/music/widget/t;

    .line 113
    .line 114
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 115
    .line 116
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->p:Landroid/widget/RelativeLayout;

    .line 117
    .line 118
    invoke-virtual {p1, v2, v1, v0}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method private U1(Lcom/auraudio/music/ui/widgets/MenuItemView;Z)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->d:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p2, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->d:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 16
    .line 17
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->g:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    sget v0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->D:I

    .line 29
    .line 30
    iput v0, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->g:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u1(Lcom/auraudio/music/ui/widgets/MenuItemView;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->H1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a028f

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->p:Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    const v0, 0x7f0a09f5

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/ui/adapters3/v;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 33
    .line 34
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->t:Lcom/auraudio/music/ui/adapters3/v;

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 40
    .line 41
    const/4 v1, 0x4

    .line 42
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->t:Lcom/auraudio/music/ui/adapters3/v;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 50
    .line 51
    .line 52
    const v0, 0x7f0a05b6

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->n:Landroid/widget/RelativeLayout;

    .line 62
    .line 63
    const v0, 0x7f0a07cf

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/TextView;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->m:Landroid/widget/TextView;

    .line 73
    .line 74
    const v0, 0x7f0a0774

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroid/widget/ImageView;

    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->l:Landroid/widget/ImageView;

    .line 84
    .line 85
    const v0, 0x7f0a0a39

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Landroid/widget/ImageView;

    .line 93
    .line 94
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->k:Landroid/widget/ImageView;

    .line 95
    .line 96
    new-instance v0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c;

    .line 97
    .line 98
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment$c;-><init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method private t1(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/ui/fragment3/LocalFragment$b;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment$b;-><init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private u1(Lcom/auraudio/music/ui/widgets/MenuItemView;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->h:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v0, v0, v1

    .line 5
    .line 6
    if-ltz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    cmpg-float v0, v0, v1

    .line 13
    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->e:Ljava/util/List;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getStringID()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->e:Ljava/util/List;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getStringID()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v0, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_0
    new-instance v2, Landroid/view/animation/TranslateAnimation;

    .line 52
    .line 53
    iget v3, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->h:F

    .line 54
    .line 55
    sget v4, Lcom/auraudio/music/ui/fragment3/LocalFragment;->D:I

    .line 56
    .line 57
    mul-int v0, v0, v4

    .line 58
    .line 59
    int-to-float v0, v0

    .line 60
    invoke-direct {v2, v3, v0, v1, v1}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    invoke-virtual {v2, v0}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 65
    .line 66
    .line 67
    const-wide/16 v0, 0x12c

    .line 68
    .line 69
    invoke-virtual {v2, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->g:Landroid/view/View;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    iput p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->h:F

    .line 82
    .line 83
    :cond_2
    :goto_1
    return-void
.end method

.method private w1()V
    .locals 4

    .line 1
    new-instance v0, Landroid/view/animation/TranslateAnimation;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1, v1, v1}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v2}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v2, 0x12c

    .line 12
    .line 13
    invoke-virtual {v0, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->g:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 19
    .line 20
    .line 21
    iput v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->h:F

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic x1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/ui/adapters3/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->t:Lcom/auraudio/music/ui/adapters3/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/Presenter/LocalFragmentPresenter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public G1()Lcom/auraudio/music/Presenter/LocalFragmentPresenter;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    return-object v0
.end method

.method public J()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->b:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public L(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->w:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Landroidx/viewpager/widget/ViewPager;->O(IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final O1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->i:Lt5/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/E;->LocalFragmentChange(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final P1()V
    .locals 4

    .line 1
    const-string v0, "song"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->C:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f130628

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setCurrentView(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v0, "style"

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->C:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const v3, 0x7f130692

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setCurrentView(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    const-string v0, "album"

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->C:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 78
    .line 79
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    const v3, 0x7f130065

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setCurrentView(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    const-string v0, "songer"

    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->C:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_3

    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 105
    .line 106
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 107
    .line 108
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 109
    .line 110
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    const v3, 0x7f130091

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setCurrentView(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_3
    :goto_0
    return-void
.end method

.method public Q1(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->C:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public S1(Lt5/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->i:Lt5/E;

    .line 2
    .line 3
    return-void
.end method

.method public T1(Landroid/graphics/Bitmap;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->w:I

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 18
    .line 19
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/S;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    check-cast v0, Lcom/auraudio/music/ui/fragment/S;

    .line 24
    .line 25
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/ui/fragment/S;->m0(Landroid/graphics/Bitmap;Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/Z;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    check-cast v0, Lcom/auraudio/music/ui/fragment/Z;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/ui/fragment/Z;->m0(Landroid/graphics/Bitmap;Z)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/e0;

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    check-cast v0, Lcom/auraudio/music/ui/fragment/e0;

    .line 44
    .line 45
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/ui/fragment/e0;->c2(Landroid/graphics/Bitmap;Z)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/E0;

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    check-cast v0, Lcom/auraudio/music/ui/fragment/E0;

    .line 54
    .line 55
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/ui/fragment/E0;->a3(Landroid/graphics/Bitmap;Z)V

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_0
    return-void
.end method

.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0(Ljava/util/List;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->e:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 9
    .line 10
    const/high16 v1, 0x42180000    # 38.0f

    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-ge v2, v3, :cond_4

    .line 23
    .line 24
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 35
    .line 36
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    new-instance v5, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 45
    .line 46
    iget-object v6, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-direct {v5, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    add-int/lit8 v6, v6, -0x1

    .line 56
    .line 57
    if-ne v2, v6, :cond_0

    .line 58
    .line 59
    move v6, v0

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    const/4 v6, 0x0

    .line 62
    :goto_1
    invoke-virtual {v5, v0, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v3}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 69
    .line 70
    .line 71
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProHomeApp()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_1

    .line 76
    .line 77
    const/high16 v3, 0x41a00000    # 20.0f

    .line 78
    .line 79
    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 80
    .line 81
    .line 82
    :cond_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-ge v2, v3, :cond_2

    .line 87
    .line 88
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-virtual {v5, v3}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setIsNoSong(Z)V

    .line 99
    .line 100
    .line 101
    :cond_2
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->b:Landroid/widget/LinearLayout;

    .line 102
    .line 103
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 107
    .line 108
    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_3

    .line 116
    .line 117
    invoke-virtual {v5, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-direct {p0, v5}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->t1(Landroid/view/View;)V

    .line 121
    .line 122
    .line 123
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 127
    .line 128
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->updateSelectPosition(I)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 136
    .line 137
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 138
    .line 139
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->initMenuListener(Ljava/util/HashMap;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->y:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->x:Lcom/auraudio/music/widget/t;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v1, v1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->x:Lcom/auraudio/music/widget/t;

    .line 20
    .line 21
    iget-object v1, v1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 24
    .line 25
    .line 26
    :cond_0
    iput v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->y:I

    .line 27
    .line 28
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 p3, 0x0

    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const p2, 0x7f0d0155

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->q:Landroid/view/View;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const p2, 0x7f0d0154

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->q:Landroid/view/View;

    .line 29
    .line 30
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->q:Landroid/view/View;

    .line 37
    .line 38
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->initUI(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->scanRuquest(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 49
    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    new-instance p1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 53
    .line 54
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 58
    .line 59
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p1, p0, p2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->getView(Lt5/C$a;Landroid/app/Activity;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 69
    .line 70
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->i:Lt5/E;

    .line 71
    .line 72
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setMainActivityInterfance(Lt5/E;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->M1()V

    .line 82
    .line 83
    .line 84
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->q:Landroid/view/View;

    .line 85
    .line 86
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->onFragmentDestroyView()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->onHiddenChanged(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->O1(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->j:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->r:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatas()V

    .line 9
    .line 10
    .line 11
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->j:Z

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_4

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 30
    .line 31
    iget v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->w:I

    .line 32
    .line 33
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v0, v0, Lcom/auraudio/music/ui/fragment/e0;

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 42
    .line 43
    iget v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->w:I

    .line 44
    .line 45
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    instance-of v0, v0, Lcom/auraudio/music/ui/fragment/E0;

    .line 50
    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 62
    .line 63
    iget v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->w:I

    .line 64
    .line 65
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    instance-of v0, v0, Lcom/auraudio/music/ui/fragment/S;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    :cond_2
    const/4 v1, 0x1

    .line 74
    :cond_3
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->O1(Z)V

    .line 75
    .line 76
    .line 77
    :cond_4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->P1()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->s:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/Util;->isShowScanEnsureDialog()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->t:Lcom/auraudio/music/ui/adapters3/v;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->u:Ljava/util/List;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters3/v;->e(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->d:Lcom/auraudio/music/ui/widgets/MenuItemView;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->e:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lt p1, v0, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iput p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->w:I

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->e:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->c:Ljava/util/HashMap;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->o:Landroid/app/Activity;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 49
    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->d:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method
