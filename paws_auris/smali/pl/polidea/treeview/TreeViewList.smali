.class public final Lpl/polidea/treeview/TreeViewList;
.super Landroid/widget/ListView;
.source "_"


# instance fields
.field public final A:Landroid/graphics/drawable/Drawable;

.field public final B:Landroid/graphics/drawable/Drawable;

.field public final H:Z

.field public K:Z

.field public final x:I

.field public y:Lׅ/tw0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    const v0, 0x7f0102e4

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lׅ/wa1;->O0:[I

    .line 8
    .line 9
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lpl/polidea/treeview/TreeViewList;->B:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v1, 0x7f02008a

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lpl/polidea/treeview/TreeViewList;->B:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    :cond_0
    const/4 v0, 0x4

    .line 36
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lpl/polidea/treeview/TreeViewList;->A:Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const v0, 0x7f020074

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lpl/polidea/treeview/TreeViewList;->A:Landroid/graphics/drawable/Drawable;

    .line 56
    .line 57
    :cond_1
    const/4 p1, 0x5

    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lpl/polidea/treeview/TreeViewList;->x:I

    .line 64
    .line 65
    const/4 p1, 0x7

    .line 66
    const/16 v1, 0x13

    .line 67
    .line 68
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 69
    .line 70
    .line 71
    const/16 p1, 0x8

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 74
    .line 75
    .line 76
    const/16 p1, 0x9

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 79
    .line 80
    .line 81
    const/4 p1, 0x2

    .line 82
    const/4 v1, 0x1

    .line 83
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    iput-boolean p1, p0, Lpl/polidea/treeview/TreeViewList;->K:Z

    .line 88
    .line 89
    const/4 p1, 0x6

    .line 90
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    iput-boolean p1, p0, Lpl/polidea/treeview/TreeViewList;->H:Z

    .line 95
    .line 96
    const/high16 p1, -0x1000000

    .line 97
    .line 98
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 99
    .line 100
    .line 101
    const/high16 p1, -0x10000

    .line 102
    .line 103
    invoke-virtual {p2, v1, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 107
    .line 108
    .line 109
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
    instance-of v0, p1, Lׅ/tw0;

    if-eqz v0, :cond_0

    .line 3
    move-object v0, p1

    check-cast v0, Lׅ/tw0;

    iput-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/tw0;

    .line 4
    invoke-virtual {p0}, Lpl/polidea/treeview/TreeViewList;->В()V

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Lׅ/e42;

    const-string v0, "The adapter is not of TreeViewAdapter type"

    .line 6
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 7
    throw p1

    :cond_1
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/tw0;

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
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/tw0;

    .line 2
    .line 3
    iget-object v1, p0, Lpl/polidea/treeview/TreeViewList;->A:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    iput-object v1, v0, Lׅ/tw0;->А:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/tw0;->В()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/tw0;

    .line 11
    .line 12
    iget-object v1, p0, Lpl/polidea/treeview/TreeViewList;->B:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    iput-object v1, v0, Lׅ/tw0;->A:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/tw0;->В()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/tw0;

    .line 20
    .line 21
    iget v1, p0, Lpl/polidea/treeview/TreeViewList;->x:I

    .line 22
    .line 23
    iput v1, v0, Lׅ/tw0;->B:I

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/tw0;->В()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lpl/polidea/treeview/TreeViewList;->y:Lׅ/tw0;

    .line 29
    .line 30
    iget-boolean v1, p0, Lpl/polidea/treeview/TreeViewList;->K:Z

    .line 31
    .line 32
    iput-boolean v1, v0, Lׅ/tw0;->х:Z

    .line 33
    .line 34
    iget-boolean v0, p0, Lpl/polidea/treeview/TreeViewList;->H:Z

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    new-instance v0, Lׅ/g42;

    .line 39
    .line 40
    invoke-direct {v0, p0}, Lׅ/g42;-><init>(Lpl/polidea/treeview/TreeViewList;)V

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
