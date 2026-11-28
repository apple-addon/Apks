.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;
.super Lg1/a;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BeautyPagerAdapter"
.end annotation


# instance fields
.field private cardViewList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/CardView;",
            ">;"
        }
    .end annotation
.end field

.field private mContentData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

.field public views:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lg1/a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->views:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method private getCardView()Lcom/auraudio/music/dingfang/CardView;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->cardViewList:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/dingfang/CardView;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2200(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/app/Activity;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Lcom/auraudio/music/dingfang/CardView;-><init>(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->cardViewList:Ljava/util/List;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/auraudio/music/dingfang/CardView;

    .line 34
    .line 35
    return-object v0
.end method

.method private putCardView(Lcom/auraudio/music/dingfang/CardView;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->cardViewList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public destroyItem(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 0

    .line 1
    move-object p2, p3

    .line 2
    check-cast p2, Lcom/auraudio/music/dingfang/CardView;

    .line 3
    .line 4
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->putCardView(Lcom/auraudio/music/dingfang/CardView;)V

    .line 5
    .line 6
    .line 7
    move-object p2, p3

    .line 8
    check-cast p2, Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->views:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p1, p3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2400(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 33
    .line 34
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2400(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$VipChangeListener;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->removeSonyVipListener(Lcom/auraudio/music/smartplayer/user/UserManager$UpdateVipRefreshListener;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw p1
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2600(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7fffffff

    .line 7
    .line 8
    .line 9
    return v0
.end method

.method public getPageWidth(I)F
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2500(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2500(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    .line 22
    sub-float/2addr v0, p1

    .line 23
    const/high16 p1, 0x3f000000    # 0.5f

    .line 24
    .line 25
    mul-float v0, v0, p1

    .line 26
    .line 27
    return v0
.end method

.method public instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->getCardView()Lcom/auraudio/music/dingfang/CardView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/CardView;->getImageView()Landroid/widget/ImageView;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 20
    .line 21
    const v2, 0x7f1300f7

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->views:Ljava/util/List;

    .line 40
    .line 41
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->mContentData:Ljava/util/List;

    .line 49
    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_0

    .line 57
    .line 58
    add-int/lit8 p2, p2, 0x1

    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->mContentData:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    rem-int/2addr p2, p1

    .line 67
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->mContentData:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 74
    .line 75
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/CardView;->setCustomData(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 79
    .line 80
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-static {p2}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->imgUrl()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p2, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object p2, LO2/c;->c:LO2/c;

    .line 97
    .line 98
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const p2, 0x7f08007a

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, p2}, LI2/f;->x0(I)LI2/f;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/CardView;->getImageView()Landroid/widget/ImageView;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_0
    const p1, 0x7f08048f

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/CardView;->setImage(I)V

    .line 121
    .line 122
    .line 123
    :goto_0
    new-instance p1, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter$1;

    .line 124
    .line 125
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter$1;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 129
    .line 130
    .line 131
    return-object v0

    .line 132
    :catchall_0
    move-exception p1

    .line 133
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    throw p1
.end method

.method public isViewFromObject(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 0

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public setContentData(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$700()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "setContentData data "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->mContentData:Ljava/util/List;

    .line 30
    .line 31
    monitor-enter p0

    .line 32
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->mContentData:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->views:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Landroid/view/View;

    .line 55
    .line 56
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Ljava/lang/Integer;

    .line 61
    .line 62
    instance-of v3, v1, Lcom/auraudio/music/dingfang/CardView;

    .line 63
    .line 64
    if-eqz v3, :cond_0

    .line 65
    .line 66
    if-eqz v2, :cond_0

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->mContentData:Ljava/util/List;

    .line 73
    .line 74
    rem-int/2addr v2, p1

    .line 75
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 80
    .line 81
    move-object v3, v1

    .line 82
    check-cast v3, Lcom/auraudio/music/dingfang/CardView;

    .line 83
    .line 84
    invoke-virtual {v3, v2}, Lcom/auraudio/music/dingfang/CardView;->setCustomData(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget-object v3, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 88
    .line 89
    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-static {v3}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->imgUrl()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v3, v2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    const v3, 0x7f08048f

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, v3}, LI2/f;->x0(I)LI2/f;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    check-cast v1, Lcom/auraudio/music/dingfang/CardView;

    .line 113
    .line 114
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/CardView;->getImageView()Landroid/widget/ImageView;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v2, v1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :catchall_0
    move-exception p1

    .line 123
    goto :goto_1

    .line 124
    :cond_1
    monitor-exit p0

    .line 125
    return-void

    .line 126
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 127
    throw p1
.end method
