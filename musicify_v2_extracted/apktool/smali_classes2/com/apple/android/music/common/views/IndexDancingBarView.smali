.class public Lcom/apple/android/music/common/views/IndexDancingBarView;
.super Lcom/apple/android/music/common/views/N;
.source "MusicApp"


# instance fields
.field public final c:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/IndexDancingBarView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/IndexDancingBarView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/views/N;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p1, 0x7f0a06fe

    .line 4
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lcom/apple/android/music/common/views/IndexDancingBarView;->c:Landroid/widget/TextView;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/N;->a:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->m(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/views/IndexDancingBarView;->c:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->n(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/N;->a:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->n(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/views/IndexDancingBarView;->c:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->m(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getIndexView()Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/IndexDancingBarView;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLayoutResource()I
    .locals 0

    .line 1
    const p0, 0x7f0d07a4

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public setContentItem(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    sget v0, Lq8/I8;->b:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPosition()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/IndexDancingBarView;->setIndex(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/common/views/N;->b:Ljava/lang/String;

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/common/views/IndexDancingBarView;->c:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-static {p0, p1}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public setDancingBarColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/N;->a:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/DancingProgressBar;->setBarColor(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIndex(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/views/IndexDancingBarView;->c:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
