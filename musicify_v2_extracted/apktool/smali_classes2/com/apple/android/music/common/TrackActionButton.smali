.class public Lcom/apple/android/music/common/TrackActionButton;
.super Lcom/apple/android/music/common/a;
.source "MusicApp"


# static fields
.field public static final synthetic x:I


# instance fields
.field public l:Lcom/apple/android/music/common/views/TintableImageView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/a;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static i(FLandroid/content/Context;)Ljava/lang/String;
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    cmpl-float v0, p0, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const p0, 0x7f140acc

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    const/high16 v0, 0x42c80000    # 100.0f

    .line 16
    .line 17
    mul-float/2addr p0, v0

    .line 18
    float-to-int p0, p0

    .line 19
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const v0, 0x7f1407ba

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0, p0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static j(Lcom/apple/android/music/model/BaseContentItem;ZZF)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_3

    .line 3
    .line 4
    if-nez p1, :cond_3

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 p2, 0x1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    return p2

    .line 17
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    return v0

    .line 24
    :cond_2
    const/4 p0, 0x0

    .line 25
    cmpl-float p0, p3, p0

    .line 26
    .line 27
    if-lez p0, :cond_3

    .line 28
    .line 29
    return p2

    .line 30
    :cond_3
    :goto_0
    return v0
.end method

.method public static k(Lcom/apple/android/music/model/BaseContentItem;ZZF)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    if-eqz p0, :cond_5

    .line 10
    .line 11
    if-nez p1, :cond_5

    .line 12
    .line 13
    if-nez p2, :cond_5

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    cmpl-float p2, p3, p1

    .line 17
    .line 18
    if-lez p2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    return v1

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_3

    .line 33
    .line 34
    return v1

    .line 35
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getProgress()F

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    cmpg-float p1, p2, p1

    .line 40
    .line 41
    if-gtz p1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_4
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 56
    .line 57
    .line 58
    move-result-wide p2

    .line 59
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p1, p0}, Lt8/e;->b(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    return p0

    .line 68
    :cond_5
    :goto_0
    return v1
.end method


# virtual methods
.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0a0062

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const v2, 0x7f060084

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/TintableImageView;->setTintColor(I)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0a0062

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const v2, 0x7f060081

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/TintableImageView;->setTintColor(I)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/common/TrackActionButton;->l:Lcom/apple/android/music/common/views/TintableImageView;

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public getBindingLayoutId()I
    .locals 0

    .line 1
    const p0, 0x7f0d07b2

    .line 2
    .line 3
    .line 4
    return p0
.end method
