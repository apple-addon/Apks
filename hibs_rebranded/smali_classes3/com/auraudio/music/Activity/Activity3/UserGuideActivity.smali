.class public Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;
    }
.end annotation


# instance fields
.field public a:Landroidx/viewpager/widget/ViewPager;

.field public b:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;

.field public c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lcom/auraudio/music/ui/widgets/CircleIndicator;

.field public e:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->c:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method private initUI()V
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;

    .line 13
    .line 14
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->b:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->b:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->u3()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->a(Ljava/util/List;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->d:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->b:Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity$a;->getCount()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-eq v0, v3, :cond_1

    .line 21
    .line 22
    const/4 v4, 0x2

    .line 23
    if-eq v0, v4, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget v4, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->e:F

    .line 31
    .line 32
    sub-float/2addr v0, v4

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    sub-int/2addr v2, v3

    .line 36
    if-lez v2, :cond_3

    .line 37
    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    const/high16 v1, -0x3db80000    # -50.0f

    .line 41
    .line 42
    cmpg-float v0, v0, v1

    .line 43
    .line 44
    if-gez v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget v4, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->e:F

    .line 55
    .line 56
    sub-float/2addr v0, v4

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    sub-int/2addr v2, v3

    .line 60
    if-lez v2, :cond_3

    .line 61
    .line 62
    if-ne v1, v2, :cond_3

    .line 63
    .line 64
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const/high16 v1, 0x41200000    # 10.0f

    .line 69
    .line 70
    cmpg-float v0, v0, v1

    .line 71
    .line 72
    if-gez v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->e:F

    .line 83
    .line 84
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    return p1
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0071

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UserGuideActivity;->c:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final u3()Ljava/util/List;
    .locals 1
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
    return-object v0
.end method

.method public final v3()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "zh"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return v0
.end method
