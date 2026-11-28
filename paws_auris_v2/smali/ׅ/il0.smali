.class public Lׅ/il0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/tu1;


# static fields
.field public static final e:Ljava/lang/reflect/Method;

.field public static final f:Ljava/lang/reflect/Method;

.field public static final g:Ljava/lang/reflect/Method;


# instance fields
.field public A:Landroid/widget/ListAdapter;

.field public final B:Landroid/content/Context;

.field public final C:Lׅ/ot;

.field public H:I

.field public K:I

.field public O:Landroid/view/View;

.field public P:Z

.field public X:Lׅ/kw;

.field public final a:Landroid/graphics/Rect;

.field public b:Z

.field public final c:Lׅ/fl0;

.field public final d:Lׅ/f7;

.field public final o:Lׅ/fl0;

.field public final p:I

.field public final x:I

.field public y:I

.field public О:Lׅ/gl0;

.field public final Р:I

.field public final С:Lׅ/hl0;

.field public о:Landroid/widget/AdapterView$OnItemClickListener;

.field public final р:I

.field public final с:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 8
    .line 9
    const-string v5, "ListPopupWindow"

    .line 10
    .line 11
    const-class v6, Landroid/widget/PopupWindow;

    .line 12
    .line 13
    if-gt v0, v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    const-string v0, "setClipToScreenEnabled"

    .line 16
    .line 17
    new-array v1, v3, [Ljava/lang/Class;

    .line 18
    .line 19
    aput-object v4, v1, v2

    .line 20
    .line 21
    invoke-virtual {v6, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lׅ/il0;->e:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    const-string v0, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well."

    .line 29
    .line 30
    invoke-static {v5, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    :goto_0
    :try_start_1
    const-string v0, "setEpicenterBounds"

    .line 34
    .line 35
    new-array v1, v3, [Ljava/lang/Class;

    .line 36
    .line 37
    const-class v7, Landroid/graphics/Rect;

    .line 38
    .line 39
    aput-object v7, v1, v2

    .line 40
    .line 41
    invoke-virtual {v6, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lׅ/il0;->g:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catch_1
    const-string v0, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well."

    .line 49
    .line 50
    invoke-static {v5, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    :cond_0
    :goto_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 54
    .line 55
    const/16 v1, 0x17

    .line 56
    .line 57
    if-gt v0, v1, :cond_1

    .line 58
    .line 59
    :try_start_2
    const-string v0, "getMaxAvailableHeight"

    .line 60
    .line 61
    const/4 v1, 0x3

    .line 62
    new-array v1, v1, [Ljava/lang/Class;

    .line 63
    .line 64
    const-class v7, Landroid/view/View;

    .line 65
    .line 66
    aput-object v7, v1, v2

    .line 67
    .line 68
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 69
    .line 70
    aput-object v2, v1, v3

    .line 71
    .line 72
    const/4 v2, 0x2

    .line 73
    aput-object v4, v1, v2

    .line 74
    .line 75
    invoke-virtual {v6, v0, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Lׅ/il0;->f:Ljava/lang/reflect/Method;
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_2

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :catch_2
    const-string v0, "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well."

    .line 83
    .line 84
    invoke-static {v5, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_2
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 p4, -0x2

    .line 5
    iput p4, p0, Lׅ/il0;->x:I

    .line 6
    .line 7
    iput p4, p0, Lׅ/il0;->y:I

    .line 8
    .line 9
    const/16 p4, 0x3ea

    .line 10
    .line 11
    iput p4, p0, Lׅ/il0;->Р:I

    .line 12
    .line 13
    const/4 p4, 0x0

    .line 14
    iput p4, p0, Lׅ/il0;->р:I

    .line 15
    .line 16
    const v0, 0x7fffffff

    .line 17
    .line 18
    .line 19
    iput v0, p0, Lׅ/il0;->p:I

    .line 20
    .line 21
    new-instance v0, Lׅ/fl0;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-direct {v0, p0, v1}, Lׅ/fl0;-><init>(Lׅ/il0;I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lׅ/il0;->o:Lׅ/fl0;

    .line 28
    .line 29
    new-instance v0, Lׅ/ot;

    .line 30
    .line 31
    invoke-direct {v0, v1, p0}, Lׅ/ot;-><init>(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lׅ/il0;->C:Lׅ/ot;

    .line 35
    .line 36
    new-instance v0, Lׅ/hl0;

    .line 37
    .line 38
    invoke-direct {v0, p0}, Lׅ/hl0;-><init>(Lׅ/il0;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lׅ/il0;->С:Lׅ/hl0;

    .line 42
    .line 43
    new-instance v0, Lׅ/fl0;

    .line 44
    .line 45
    invoke-direct {v0, p0, p4}, Lׅ/fl0;-><init>(Lׅ/il0;I)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lׅ/il0;->c:Lׅ/fl0;

    .line 49
    .line 50
    new-instance v0, Landroid/graphics/Rect;

    .line 51
    .line 52
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lׅ/il0;->a:Landroid/graphics/Rect;

    .line 56
    .line 57
    iput-object p1, p0, Lׅ/il0;->B:Landroid/content/Context;

    .line 58
    .line 59
    new-instance v0, Landroid/os/Handler;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lׅ/il0;->с:Landroid/os/Handler;

    .line 69
    .line 70
    sget-object v0, Lׅ/o91;->Н:[I

    .line 71
    .line 72
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0, p4, p4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    iput v2, p0, Lׅ/il0;->K:I

    .line 81
    .line 82
    invoke-virtual {v0, v1, p4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    iput v2, p0, Lׅ/il0;->H:I

    .line 87
    .line 88
    if-eqz v2, :cond_0

    .line 89
    .line 90
    iput-boolean v1, p0, Lׅ/il0;->P:Z

    .line 91
    .line 92
    :cond_0
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 93
    .line 94
    .line 95
    new-instance v0, Lׅ/f7;

    .line 96
    .line 97
    invoke-direct {v0, p1, p2, p3, p4}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 98
    .line 99
    .line 100
    sget-object v2, Lׅ/o91;->P:[I

    .line 101
    .line 102
    invoke-virtual {p1, p2, v2, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    const/4 p3, 0x2

    .line 107
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_1

    .line 112
    .line 113
    invoke-virtual {p2, p3, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    invoke-static {v0, p3}, Lׅ/s21;->S(Lׅ/f7;Z)V

    .line 118
    .line 119
    .line 120
    :cond_1
    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 121
    .line 122
    .line 123
    move-result p3

    .line 124
    if-eqz p3, :cond_2

    .line 125
    .line 126
    invoke-virtual {p2, p4, p4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 127
    .line 128
    .line 129
    move-result p3

    .line 130
    if-eqz p3, :cond_2

    .line 131
    .line 132
    invoke-static {p1, p3}, Lׅ/s21;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    goto :goto_0

    .line 137
    :cond_2
    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 145
    .line 146
    .line 147
    iput-object v0, p0, Lׅ/il0;->d:Lׅ/f7;

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    .line 150
    .line 151
    .line 152
    return-void
.end method


# virtual methods
.method public final A(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/il0;->d:Lׅ/f7;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/il0;->d:Lׅ/f7;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final K(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/il0;->d:Lׅ/f7;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/il0;->a:Landroid/graphics/Rect;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 12
    .line 13
    .line 14
    iget v0, v1, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 17
    .line 18
    add-int/2addr v0, v1

    .line 19
    add-int/2addr v0, p1

    .line 20
    iput v0, p0, Lׅ/il0;->y:I

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iput p1, p0, Lׅ/il0;->y:I

    .line 24
    .line 25
    return-void
.end method

.method public final X(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/il0;->K:I

    .line 2
    .line 3
    return-void
.end method

.method public final dismiss()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/il0;->d:Lׅ/f7;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/il0;->с:Landroid/os/Handler;

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/il0;->o:Lׅ/fl0;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final isShowing()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/il0;->d:Lׅ/f7;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final y()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/il0;->P:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lׅ/il0;->H:I

    .line 8
    .line 9
    return v0
.end method

.method public final В()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/il0;->K:I

    .line 2
    .line 3
    return v0
.end method

.method public К(Landroid/widget/ListAdapter;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/il0;->О:Lׅ/gl0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/gl0;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1, p0}, Lׅ/gl0;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/il0;->О:Lׅ/gl0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lׅ/il0;->A:Landroid/widget/ListAdapter;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v1, v0}, Landroid/widget/Adapter;->unregisterDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
    iput-object p1, p0, Lׅ/il0;->A:Landroid/widget/ListAdapter;

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lׅ/il0;->О:Lׅ/gl0;

    .line 26
    .line 27
    invoke-interface {p1, v0}, Landroid/widget/Adapter;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    iget-object p1, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 31
    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/il0;->A:Landroid/widget/ListAdapter;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    return-void
.end method

.method public final Н()V
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/il0;->B:Landroid/content/Context;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lׅ/il0;->d:Lׅ/f7;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, p0, Lׅ/il0;->b:Z

    .line 11
    .line 12
    xor-int/2addr v0, v2

    .line 13
    new-instance v4, Lׅ/kw;

    .line 14
    .line 15
    invoke-direct {v4, v1, v0}, Lׅ/kw;-><init>(Landroid/content/Context;Z)V

    .line 16
    .line 17
    .line 18
    iput-object v4, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 19
    .line 20
    iget-object v0, p0, Lׅ/il0;->A:Landroid/widget/ListAdapter;

    .line 21
    .line 22
    invoke-virtual {v4, v0}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 26
    .line 27
    iget-object v4, p0, Lׅ/il0;->о:Landroid/widget/AdapterView$OnItemClickListener;

    .line 28
    .line 29
    invoke-virtual {v0, v4}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 43
    .line 44
    new-instance v4, Lׅ/cl0;

    .line 45
    .line 46
    invoke-direct {v4, p0}, Lׅ/cl0;-><init>(Lׅ/il0;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v4}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 53
    .line 54
    iget-object v4, p0, Lׅ/il0;->С:Lׅ/hl0;

    .line 55
    .line 56
    invoke-virtual {v0, v4}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 60
    .line 61
    invoke-virtual {v3, v0}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual {v3}, Landroid/widget/PopupWindow;->getContentView()Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroid/view/ViewGroup;

    .line 70
    .line 71
    :goto_0
    invoke-virtual {v3}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v4, p0, Lׅ/il0;->a:Landroid/graphics/Rect;

    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 81
    .line 82
    .line 83
    iget v0, v4, Landroid/graphics/Rect;->top:I

    .line 84
    .line 85
    iget v6, v4, Landroid/graphics/Rect;->bottom:I

    .line 86
    .line 87
    add-int/2addr v6, v0

    .line 88
    iget-boolean v7, p0, Lׅ/il0;->P:Z

    .line 89
    .line 90
    if-nez v7, :cond_2

    .line 91
    .line 92
    neg-int v0, v0

    .line 93
    iput v0, p0, Lׅ/il0;->H:I

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    invoke-virtual {v4}, Landroid/graphics/Rect;->setEmpty()V

    .line 97
    .line 98
    .line 99
    const/4 v6, 0x0

    .line 100
    :cond_2
    :goto_1
    invoke-virtual {v3}, Landroid/widget/PopupWindow;->getInputMethodMode()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    const/4 v7, 0x2

    .line 105
    if-ne v0, v7, :cond_3

    .line 106
    .line 107
    const/4 v0, 0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_3
    const/4 v0, 0x0

    .line 110
    :goto_2
    iget-object v8, p0, Lׅ/il0;->O:Landroid/view/View;

    .line 111
    .line 112
    iget v9, p0, Lׅ/il0;->H:I

    .line 113
    .line 114
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 115
    .line 116
    const/16 v11, 0x17

    .line 117
    .line 118
    const-string v12, "ListPopupWindow"

    .line 119
    .line 120
    if-gt v10, v11, :cond_5

    .line 121
    .line 122
    sget-object v10, Lׅ/il0;->f:Ljava/lang/reflect/Method;

    .line 123
    .line 124
    if-eqz v10, :cond_4

    .line 125
    .line 126
    :try_start_0
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const/4 v13, 0x3

    .line 135
    new-array v13, v13, [Ljava/lang/Object;

    .line 136
    .line 137
    aput-object v8, v13, v5

    .line 138
    .line 139
    aput-object v11, v13, v2

    .line 140
    .line 141
    aput-object v0, v13, v7

    .line 142
    .line 143
    invoke-virtual {v10, v3, v13}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Ljava/lang/Integer;

    .line 148
    .line 149
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 153
    goto :goto_3

    .line 154
    :catch_0
    const-string v0, "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version."

    .line 155
    .line 156
    invoke-static {v12, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    :cond_4
    invoke-virtual {v3, v8, v9}, Landroid/widget/PopupWindow;->getMaxAvailableHeight(Landroid/view/View;I)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    goto :goto_3

    .line 164
    :cond_5
    invoke-static {v3, v8, v9, v0}, Lׅ/dl0;->В(Landroid/widget/PopupWindow;Landroid/view/View;IZ)I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    :goto_3
    iget v8, p0, Lׅ/il0;->x:I

    .line 169
    .line 170
    const/4 v9, -0x2

    .line 171
    const/4 v10, -0x1

    .line 172
    if-ne v8, v10, :cond_6

    .line 173
    .line 174
    add-int/2addr v0, v6

    .line 175
    goto :goto_6

    .line 176
    :cond_6
    iget v11, p0, Lׅ/il0;->y:I

    .line 177
    .line 178
    if-eq v11, v9, :cond_8

    .line 179
    .line 180
    const/high16 v13, 0x40000000    # 2.0f

    .line 181
    .line 182
    if-eq v11, v10, :cond_7

    .line 183
    .line 184
    invoke-static {v11, v13}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    goto :goto_4

    .line 189
    :cond_7
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 198
    .line 199
    iget v11, v4, Landroid/graphics/Rect;->left:I

    .line 200
    .line 201
    iget v4, v4, Landroid/graphics/Rect;->right:I

    .line 202
    .line 203
    add-int/2addr v11, v4

    .line 204
    sub-int/2addr v1, v11

    .line 205
    invoke-static {v1, v13}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    goto :goto_4

    .line 210
    :cond_8
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 219
    .line 220
    iget v11, v4, Landroid/graphics/Rect;->left:I

    .line 221
    .line 222
    iget v4, v4, Landroid/graphics/Rect;->right:I

    .line 223
    .line 224
    add-int/2addr v11, v4

    .line 225
    sub-int/2addr v1, v11

    .line 226
    const/high16 v4, -0x80000000

    .line 227
    .line 228
    invoke-static {v1, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    :goto_4
    iget-object v4, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 233
    .line 234
    invoke-virtual {v4, v1, v0}, Lׅ/kw;->В(II)I

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-lez v0, :cond_9

    .line 239
    .line 240
    iget-object v1, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 241
    .line 242
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    iget-object v4, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 247
    .line 248
    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    add-int/2addr v4, v1

    .line 253
    add-int/2addr v4, v6

    .line 254
    goto :goto_5

    .line 255
    :cond_9
    const/4 v4, 0x0

    .line 256
    :goto_5
    add-int/2addr v0, v4

    .line 257
    :goto_6
    invoke-virtual {v3}, Landroid/widget/PopupWindow;->getInputMethodMode()I

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-ne v1, v7, :cond_a

    .line 262
    .line 263
    const/4 v1, 0x1

    .line 264
    goto :goto_7

    .line 265
    :cond_a
    const/4 v1, 0x0

    .line 266
    :goto_7
    iget v4, p0, Lׅ/il0;->Р:I

    .line 267
    .line 268
    invoke-static {v3, v4}, Lׅ/s21;->U(Landroid/widget/PopupWindow;I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    if-eqz v4, :cond_16

    .line 276
    .line 277
    iget-object v4, p0, Lׅ/il0;->O:Landroid/view/View;

    .line 278
    .line 279
    invoke-virtual {v4}, Landroid/view/View;->isAttachedToWindow()Z

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    if-nez v4, :cond_b

    .line 284
    .line 285
    goto/16 :goto_11

    .line 286
    .line 287
    :cond_b
    iget v4, p0, Lׅ/il0;->y:I

    .line 288
    .line 289
    if-ne v4, v10, :cond_c

    .line 290
    .line 291
    const/4 v4, -0x1

    .line 292
    goto :goto_8

    .line 293
    :cond_c
    if-ne v4, v9, :cond_d

    .line 294
    .line 295
    iget-object v4, p0, Lׅ/il0;->O:Landroid/view/View;

    .line 296
    .line 297
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 298
    .line 299
    .line 300
    move-result v4

    .line 301
    :cond_d
    :goto_8
    if-ne v8, v10, :cond_12

    .line 302
    .line 303
    if-eqz v1, :cond_e

    .line 304
    .line 305
    move v8, v0

    .line 306
    goto :goto_9

    .line 307
    :cond_e
    const/4 v8, -0x1

    .line 308
    :goto_9
    if-eqz v1, :cond_10

    .line 309
    .line 310
    iget v0, p0, Lׅ/il0;->y:I

    .line 311
    .line 312
    if-ne v0, v10, :cond_f

    .line 313
    .line 314
    const/4 v0, -0x1

    .line 315
    goto :goto_a

    .line 316
    :cond_f
    const/4 v0, 0x0

    .line 317
    :goto_a
    invoke-virtual {v3, v0}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v3, v5}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 321
    .line 322
    .line 323
    goto :goto_b

    .line 324
    :cond_10
    iget v0, p0, Lׅ/il0;->y:I

    .line 325
    .line 326
    if-ne v0, v10, :cond_11

    .line 327
    .line 328
    const/4 v5, -0x1

    .line 329
    :cond_11
    invoke-virtual {v3, v5}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v3, v10}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 333
    .line 334
    .line 335
    goto :goto_b

    .line 336
    :cond_12
    if-ne v8, v9, :cond_13

    .line 337
    .line 338
    move v8, v0

    .line 339
    :cond_13
    :goto_b
    invoke-virtual {v3, v2}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 340
    .line 341
    .line 342
    move v0, v4

    .line 343
    iget-object v4, p0, Lׅ/il0;->O:Landroid/view/View;

    .line 344
    .line 345
    iget v5, p0, Lׅ/il0;->K:I

    .line 346
    .line 347
    iget v6, p0, Lׅ/il0;->H:I

    .line 348
    .line 349
    if-gez v0, :cond_14

    .line 350
    .line 351
    const/4 v7, -0x1

    .line 352
    goto :goto_c

    .line 353
    :cond_14
    move v7, v0

    .line 354
    :goto_c
    if-gez v8, :cond_15

    .line 355
    .line 356
    const/4 v8, -0x1

    .line 357
    :cond_15
    invoke-virtual/range {v3 .. v8}, Landroid/widget/PopupWindow;->update(Landroid/view/View;IIII)V

    .line 358
    .line 359
    .line 360
    goto/16 :goto_11

    .line 361
    .line 362
    :cond_16
    iget v1, p0, Lׅ/il0;->y:I

    .line 363
    .line 364
    if-ne v1, v10, :cond_17

    .line 365
    .line 366
    const/4 v1, -0x1

    .line 367
    goto :goto_d

    .line 368
    :cond_17
    if-ne v1, v9, :cond_18

    .line 369
    .line 370
    iget-object v1, p0, Lׅ/il0;->O:Landroid/view/View;

    .line 371
    .line 372
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 373
    .line 374
    .line 375
    move-result v1

    .line 376
    :cond_18
    :goto_d
    if-ne v8, v10, :cond_19

    .line 377
    .line 378
    const/4 v8, -0x1

    .line 379
    goto :goto_e

    .line 380
    :cond_19
    if-ne v8, v9, :cond_1a

    .line 381
    .line 382
    move v8, v0

    .line 383
    :cond_1a
    :goto_e
    invoke-virtual {v3, v1}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v3, v8}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 387
    .line 388
    .line 389
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 390
    .line 391
    const/16 v1, 0x1c

    .line 392
    .line 393
    if-gt v0, v1, :cond_1b

    .line 394
    .line 395
    sget-object v0, Lׅ/il0;->e:Ljava/lang/reflect/Method;

    .line 396
    .line 397
    if-eqz v0, :cond_1c

    .line 398
    .line 399
    :try_start_1
    new-array v4, v2, [Ljava/lang/Object;

    .line 400
    .line 401
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 402
    .line 403
    aput-object v6, v4, v5

    .line 404
    .line 405
    invoke-virtual {v0, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 406
    .line 407
    .line 408
    goto :goto_f

    .line 409
    :catch_1
    const-string v0, "Could not call setClipToScreenEnabled() on PopupWindow. Oh well."

    .line 410
    .line 411
    invoke-static {v12, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 412
    .line 413
    .line 414
    goto :goto_f

    .line 415
    :cond_1b
    invoke-static {v3, v2}, Lׅ/el0;->B(Landroid/widget/PopupWindow;Z)V

    .line 416
    .line 417
    .line 418
    :cond_1c
    :goto_f
    invoke-virtual {v3, v2}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    .line 419
    .line 420
    .line 421
    iget-object v0, p0, Lׅ/il0;->C:Lׅ/ot;

    .line 422
    .line 423
    invoke-virtual {v3, v0}, Landroid/widget/PopupWindow;->setTouchInterceptor(Landroid/view/View$OnTouchListener;)V

    .line 424
    .line 425
    .line 426
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 427
    .line 428
    const/4 v4, 0x0

    .line 429
    if-gt v0, v1, :cond_1d

    .line 430
    .line 431
    sget-object v0, Lׅ/il0;->g:Ljava/lang/reflect/Method;

    .line 432
    .line 433
    if-eqz v0, :cond_1e

    .line 434
    .line 435
    :try_start_2
    new-array v1, v2, [Ljava/lang/Object;

    .line 436
    .line 437
    aput-object v4, v1, v5

    .line 438
    .line 439
    invoke-virtual {v0, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 440
    .line 441
    .line 442
    goto :goto_10

    .line 443
    :catch_2
    move-exception v0

    .line 444
    const-string v1, "Could not invoke setEpicenterBounds on PopupWindow"

    .line 445
    .line 446
    invoke-static {v12, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 447
    .line 448
    .line 449
    goto :goto_10

    .line 450
    :cond_1d
    invoke-static {v3, v4}, Lׅ/el0;->В(Landroid/widget/PopupWindow;Landroid/graphics/Rect;)V

    .line 451
    .line 452
    .line 453
    :cond_1e
    :goto_10
    iget-object v0, p0, Lׅ/il0;->O:Landroid/view/View;

    .line 454
    .line 455
    iget v1, p0, Lׅ/il0;->K:I

    .line 456
    .line 457
    iget v4, p0, Lׅ/il0;->H:I

    .line 458
    .line 459
    iget v5, p0, Lׅ/il0;->р:I

    .line 460
    .line 461
    invoke-virtual {v3, v0, v1, v4, v5}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;III)V

    .line 462
    .line 463
    .line 464
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 465
    .line 466
    invoke-virtual {v0, v10}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 467
    .line 468
    .line 469
    iget-boolean v0, p0, Lׅ/il0;->b:Z

    .line 470
    .line 471
    if-eqz v0, :cond_1f

    .line 472
    .line 473
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 474
    .line 475
    invoke-virtual {v0}, Lׅ/kw;->isInTouchMode()Z

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    if-eqz v0, :cond_20

    .line 480
    .line 481
    :cond_1f
    iget-object v0, p0, Lׅ/il0;->X:Lׅ/kw;

    .line 482
    .line 483
    if-eqz v0, :cond_20

    .line 484
    .line 485
    iput-boolean v2, v0, Lׅ/kw;->P:Z

    .line 486
    .line 487
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 488
    .line 489
    .line 490
    :cond_20
    iget-boolean v0, p0, Lׅ/il0;->b:Z

    .line 491
    .line 492
    if-nez v0, :cond_21

    .line 493
    .line 494
    iget-object v0, p0, Lׅ/il0;->с:Landroid/os/Handler;

    .line 495
    .line 496
    iget-object v1, p0, Lׅ/il0;->c:Lׅ/fl0;

    .line 497
    .line 498
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 499
    .line 500
    .line 501
    :cond_21
    :goto_11
    return-void
.end method

.method public final х(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/il0;->H:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lׅ/il0;->P:Z

    .line 5
    .line 6
    return-void
.end method
