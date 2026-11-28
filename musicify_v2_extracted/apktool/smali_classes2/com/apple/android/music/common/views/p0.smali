.class public Lcom/apple/android/music/common/views/p0;
.super Landroid/view/ViewGroup;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/views/f0$a;


# static fields
.field public static final synthetic d:I


# instance fields
.field public final a:Landroidx/databinding/ViewDataBinding;

.field public final b:Landroid/view/View;

.field public final c:LXh/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LXh/c<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/p0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/p0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x1

    .line 4
    const-string p2, "capacityHint"

    invoke-static {p1, p2}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 5
    new-instance p2, LXh/c;

    new-instance p3, LXh/c$e;

    invoke-direct {p3}, LXh/c$e;-><init>()V

    invoke-direct {p2, p3}, LXh/c;-><init>(LXh/c$b;)V

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/p0;->c:LXh/c;

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/p0;->getLayoutRes()I

    move-result p3

    .line 9
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    invoke-static {p2, p3, p0, p1, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/common/views/p0;->a:Landroidx/databinding/ViewDataBinding;

    .line 11
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 12
    iput-object p1, p0, Lcom/apple/android/music/common/views/p0;->b:Landroid/view/View;

    const p2, 0x7f0a0115

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/CustomImageView;->setExtraImageLoadCallback(Lcom/apple/android/music/common/views/f0$a;)V

    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/p0;->a()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 1
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0, v1, v1}, Landroid/view/View;->measure(II)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {p0, v0, v0, v1, v2}, Landroid/view/View;->layout(IIII)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/p0;->c:LXh/c;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LXh/c;->c(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/p0;->c:LXh/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LXh/c;->c(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getBitmapName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "sticker.png"

    .line 2
    .line 3
    return-object p0
.end method

.method public getLayoutRes()I
    .locals 0

    .line 1
    const p0, 0x7f0d03cc

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-ge p1, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p2, p3, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->measureChildren(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 p2, 0x0

    .line 9
    move v0, p2

    .line 10
    move v1, v0

    .line 11
    :goto_0
    if-ge p2, p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    add-int/2addr v0, v3

    .line 22
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/2addr v1, v2

    .line 27
    add-int/lit8 p2, p2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/high16 p1, 0x40000000    # 2.0f

    .line 31
    .line 32
    invoke-static {v0, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-static {v1, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public setItem(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const/16 v0, 0x5c

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/p0;->a:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
