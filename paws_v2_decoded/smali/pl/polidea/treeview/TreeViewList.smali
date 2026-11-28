.class public final Lpl/polidea/treeview/TreeViewList;
.super Landroid/widget/ListView;
.source "_"


# instance fields
.field public final A:Landroid/graphics/drawable/Drawable;

.field public final B:Landroid/graphics/drawable/Drawable;

.field public final H:Z

.field public K:Z

.field public final x:I

.field public y:Lׅ/mv0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lpl/polidea/treeview/TreeViewList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f0102e4

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lpl/polidea/treeview/TreeViewList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    sget-object p3, Lׅ/m91;->R0:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 p3, 0x3

    .line 5
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    iput-object p3, p0, Lpl/polidea/treeview/TreeViewList;->B:Landroid/graphics/drawable/Drawable;

    if-nez p3, :cond_0

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f02008a

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    iput-object p3, p0, Lpl/polidea/treeview/TreeViewList;->B:Landroid/graphics/drawable/Drawable;

    :cond_0
    const/4 p3, 0x4

    .line 7
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    iput-object p3, p0, Lpl/polidea/treeview/TreeViewList;->A:Landroid/graphics/drawable/Drawable;

    if-nez p3, :cond_1

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p3, 0x7f020074

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lpl/polidea/treeview/TreeViewList;->A:Landroid/graphics/drawable/Drawable;

    :cond_1
    const/4 p1, 0x5

    const/4 p3, 0x0

    .line 9
    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    iput p1, p0, Lpl/polidea/treeview/TreeViewList;->x:I

    const/4 p1, 0x7

    const/16 v0, 0x13

    .line 10
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    const/16 p1, 0x8

    .line 11
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    const/16 p1, 0x9

    .line 12
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    const/4 p1, 0x2

    const/4 v0, 0x1

    .line 13
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lpl/polidea/treeview/TreeViewList;->K:Z

    const/4 p1, 0x6

    .line 14
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lpl/polidea/treeview/TreeViewList;->H:Z

    const/high16 p1, -0x1000000

    .line 15
    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    const/high16 p1, -0x10000

    .line 16
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 17
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public final layoutChildren()V
    .locals 3

    .line 1
    :try_start_0
    invoke-super {p0}, Landroid/widget/ListView;->layoutChildren()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception v0

    .line 6
    const-string v1, "TreeViewList"

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    :try_start_0
    invoke-super {p0}, Landroid/widget/ListView;->onDetachedFromWindow()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    const-string v1, "TreeViewList"

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/widget/ListView;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    const-string v0, "TreeViewList"

    .line 7
    .line 8
    const-string v1, ""

    .line 9
    .line 10
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final bridge synthetic setAdapter(Landroid/widget/Adapter;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/widget/ListAdapter;

    invoke-virtual {p0, p1}, Lpl/polidea/treeview/TreeViewList;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public final setAdapter(Landroid/widget/ListAdapter;)V
    .locals 1

    if-eqz p1, :cond_1

    .line 2
    instance-of v0, p1, Lׅ/mv0;

    if-eqz v0, :cond_0

    .line 3
    move-object v0, p1

    check-cast v0, Lׅ/mv0;

    iput-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 4
    invoke-virtual {p0}, Lpl/polidea/treeview/TreeViewList;->В()V

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Lׅ/t32;

    const-string v0, "The adapter is not of TreeViewAdapter type"

    .line 6
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 7
    throw p1

    :cond_1
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 9
    invoke-virtual {p0, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 10
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 2
    .line 3
    iget-object v1, p0, Lpl/polidea/treeview/TreeViewList;->A:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    iput-object v1, v0, Lׅ/mv0;->А:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/mv0;->В()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 11
    .line 12
    iget-object v1, p0, Lpl/polidea/treeview/TreeViewList;->B:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    iput-object v1, v0, Lׅ/mv0;->A:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/mv0;->В()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 20
    .line 21
    iget v1, p0, Lpl/polidea/treeview/TreeViewList;->x:I

    .line 22
    .line 23
    iput v1, v0, Lׅ/mv0;->B:I

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/mv0;->В()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/mv0;

    .line 29
    .line 30
    iget-boolean v1, p0, Lpl/polidea/treeview/TreeViewList;->K:Z

    .line 31
    .line 32
    iput-boolean v1, v0, Lׅ/mv0;->х:Z

    .line 33
    .line 34
    iget-boolean v0, p0, Lpl/polidea/treeview/TreeViewList;->H:Z

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    new-instance v0, Lׅ/v32;

    .line 39
    .line 40
    invoke-direct {v0, p0}, Lׅ/v32;-><init>(Lpl/polidea/treeview/TreeViewList;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
