.class public Lcom/apple/android/music/common/PageHeaderActionButton;
.super Lcom/apple/android/music/common/a;
.source "MusicApp"


# static fields
.field public static final synthetic y:I


# instance fields
.field public l:Landroid/view/View;

.field public x:Lcom/apple/android/music/common/views/TintableImageView;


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


# virtual methods
.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->l:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0a065b

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->l:Landroid/view/View;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->x:Lcom/apple/android/music/common/views/TintableImageView;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const v0, 0x7f0a0a48

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->x:Lcom/apple/android/music/common/views/TintableImageView;

    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->l:Landroid/view/View;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v2, 0x7f0807f3

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->x:Lcom/apple/android/music/common/views/TintableImageView;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const v1, 0x7f060434

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/views/TintableImageView;->setTintColor(I)V

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->l:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0a065b

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->l:Landroid/view/View;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->x:Lcom/apple/android/music/common/views/TintableImageView;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const v0, 0x7f0a0a48

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->x:Lcom/apple/android/music/common/views/TintableImageView;

    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->l:Landroid/view/View;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v2, 0x7f0807f2

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/PageHeaderActionButton;->x:Lcom/apple/android/music/common/views/TintableImageView;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const v1, 0x7f060081

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/views/TintableImageView;->setTintColor(I)V

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void
.end method

.method public getBindingLayoutId()I
    .locals 0

    .line 1
    const p0, 0x7f0d07ab

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public setDownloading(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1}, Lcom/apple/android/music/common/a;->setDownloading(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
