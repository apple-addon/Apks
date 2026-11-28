.class public Lcom/google/android/material/textfield/TextInputLayout;
.super Landroid/widget/LinearLayout;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/textfield/TextInputLayout$SavedState;
    }
.end annotation


# instance fields
.field public final A:Landroid/widget/LinearLayout;

.field public A0:Landroid/animation/ValueAnimator;

.field public final B:Landroid/widget/FrameLayout;

.field public B0:Z

.field public final C:I

.field public C0:Z

.field public final D:I

.field public E:I

.field public F:I

.field public final G:Landroid/graphics/Rect;

.field public H:Ljava/lang/CharSequence;

.field public final I:Landroid/graphics/Rect;

.field public final J:Landroid/graphics/RectF;

.field public K:Landroid/widget/EditText;

.field public final L:Lcom/google/android/material/internal/CheckableImageButton;

.field public final M:Landroid/content/res/ColorStateList;

.field public final N:Z

.field public O:Z

.field public P:I

.field public final Q:Landroid/graphics/PorterDuff$Mode;

.field public final R:Z

.field public S:Landroid/graphics/drawable/ColorDrawable;

.field public T:I

.field public final U:Ljava/util/LinkedHashSet;

.field public V:I

.field public final W:Landroid/util/SparseArray;

.field public final a:Landroid/content/res/ColorStateList;

.field public final a0:Lcom/google/android/material/internal/CheckableImageButton;

.field public b:I

.field public final b0:Ljava/util/LinkedHashSet;

.field public c:Z

.field public final c0:Landroid/content/res/ColorStateList;

.field public d:Lׅ/u20;

.field public final d0:Z

.field public e:Lׅ/u20;

.field public final e0:Landroid/graphics/PorterDuff$Mode;

.field public final f:Landroid/content/res/ColorStateList;

.field public final f0:Z

.field public final g:Landroid/content/res/ColorStateList;

.field public g0:Landroid/graphics/drawable/ColorDrawable;

.field public final h:Ljava/lang/CharSequence;

.field public h0:I

.field public final i:Lׅ/e8;

.field public i0:Landroid/graphics/drawable/Drawable;

.field public final j:Ljava/lang/CharSequence;

.field public final j0:Lcom/google/android/material/internal/CheckableImageButton;

.field public final k:Lׅ/e8;

.field public final k0:Landroid/content/res/ColorStateList;

.field public final l:Z

.field public l0:Landroid/content/res/ColorStateList;

.field public m:Ljava/lang/CharSequence;

.field public final m0:Landroid/content/res/ColorStateList;

.field public n:Z

.field public final n0:I

.field public final o:I

.field public final o0:I

.field public final p:Z

.field public p0:I

.field public q:Lׅ/sp0;

.field public final q0:Landroid/content/res/ColorStateList;

.field public r:Lׅ/sp0;

.field public final r0:I

.field public final s:Lׅ/at1;

.field public final s0:I

.field public final t:I

.field public final t0:I

.field public final u:I

.field public final u0:I

.field public v:I

.field public final v0:I

.field public w:I

.field public w0:Z

.field public final x:Landroid/widget/LinearLayout;

.field public final x0:Lׅ/im;

.field public final y:Landroid/widget/FrameLayout;

.field public final y0:Z

.field public final z:I

.field public final z0:Z

.field public final О:I

.field public Р:I

.field public С:Ljava/lang/CharSequence;

.field public final о:Lׅ/e8;

.field public final р:Lׅ/df0;

.field public с:Lׅ/e8;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/google/android/material/textfield/TextInputLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f010c9b

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/textfield/TextInputLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 26

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move/from16 v5, p3

    const v0, 0x7f0e09ba

    move-object/from16 v2, p1

    .line 3
    invoke-static {v2, v3, v5, v0}, Lׅ/s21;->b0(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2, v3, v5}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v8, -0x1

    .line 4
    iput v8, v1, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 5
    iput v8, v1, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 6
    new-instance v2, Lׅ/df0;

    invoke-direct {v2, v1}, Lׅ/df0;-><init>(Lcom/google/android/material/textfield/TextInputLayout;)V

    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 7
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->G:Landroid/graphics/Rect;

    .line 8
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->I:Landroid/graphics/Rect;

    .line 9
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->J:Landroid/graphics/RectF;

    .line 10
    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->U:Ljava/util/LinkedHashSet;

    const/4 v9, 0x0

    .line 11
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 12
    new-instance v2, Landroid/util/SparseArray;

    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    .line 13
    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->b0:Ljava/util/LinkedHashSet;

    .line 14
    new-instance v10, Lׅ/im;

    invoke-direct {v10, v1}, Lׅ/im;-><init>(Lcom/google/android/material/textfield/TextInputLayout;)V

    iput-object v10, v1, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v11, 0x1

    .line 16
    invoke-virtual {v1, v11}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 17
    invoke-virtual {v1, v9}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 18
    invoke-virtual {v1, v11}, Landroid/view/ViewGroup;->setAddStatesFromChildren(Z)V

    .line 19
    new-instance v4, Landroid/widget/FrameLayout;

    invoke-direct {v4, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v4, v1, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 20
    invoke-virtual {v4, v11}, Landroid/view/ViewGroup;->setAddStatesFromChildren(Z)V

    .line 21
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 22
    new-instance v6, Landroid/widget/LinearLayout;

    invoke-direct {v6, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 23
    invoke-virtual {v6, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 24
    new-instance v7, Landroid/widget/FrameLayout$LayoutParams;

    const v12, 0x800003

    const/4 v13, -0x2

    invoke-direct {v7, v13, v8, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v6, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    invoke-virtual {v4, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    new-instance v6, Landroid/widget/LinearLayout;

    invoke-direct {v6, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 27
    invoke-virtual {v6, v9}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 28
    new-instance v7, Landroid/widget/FrameLayout$LayoutParams;

    const v12, 0x800005

    invoke-direct {v7, v13, v8, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v6, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 29
    invoke-virtual {v4, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 30
    new-instance v4, Landroid/widget/FrameLayout;

    invoke-direct {v4, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    iput-object v4, v1, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 31
    new-instance v6, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v6, v13, v8}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 32
    sget-object v4, Lׅ/r5;->В:Landroid/view/animation/LinearInterpolator;

    .line 33
    iput-object v4, v10, Lׅ/im;->i:Landroid/animation/TimeInterpolator;

    .line 34
    invoke-virtual {v10}, Lׅ/im;->X()V

    .line 35
    iput-object v4, v10, Lׅ/im;->h:Landroid/animation/TimeInterpolator;

    .line 36
    invoke-virtual {v10}, Lׅ/im;->X()V

    .line 37
    iget v4, v10, Lׅ/im;->x:I

    const v6, 0x800033

    if-eq v4, v6, :cond_0

    .line 38
    iput v6, v10, Lׅ/im;->x:I

    .line 39
    invoke-virtual {v10}, Lׅ/im;->X()V

    :cond_0
    const/16 v12, 0x14

    const/16 v14, 0x12

    const/16 v15, 0x21

    const/16 v4, 0x26

    const/16 v6, 0x2a

    .line 40
    filled-new-array {v12, v14, v15, v4, v6}, [I

    move-result-object v7

    const/16 v16, 0x2a

    const v6, 0x7f0e09ba

    .line 41
    invoke-static {v2, v3, v5, v6}, Lׅ/mr;->К(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/16 v17, 0x26

    .line 42
    sget-object v4, Lׅ/l91;->O:[I

    const/16 v13, 0x26

    const/16 v14, 0x2a

    invoke-static/range {v2 .. v7}, Lׅ/mr;->K(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    .line 43
    new-instance v7, Lׅ/ls0;

    .line 44
    invoke-virtual {v2, v3, v4, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v4

    invoke-direct {v7, v2, v4}, Lׅ/ls0;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    const/16 v6, 0x29

    .line 45
    invoke-virtual {v4, v6, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v6

    .line 46
    iput-boolean v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    const/4 v6, 0x4

    .line 47
    invoke-virtual {v4, v6}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v6

    .line 48
    invoke-virtual {v1, v6}, Lcom/google/android/material/textfield/TextInputLayout;->о(Ljava/lang/CharSequence;)V

    const/16 v6, 0x28

    .line 49
    invoke-virtual {v4, v6, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v6

    .line 50
    iput-boolean v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->z0:Z

    const/16 v6, 0x23

    .line 51
    invoke-virtual {v4, v6, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v6

    .line 52
    iput-boolean v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->y0:Z

    const/4 v6, 0x3

    .line 53
    invoke-virtual {v4, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v17

    if-eqz v17, :cond_1

    .line 54
    invoke-virtual {v4, v6, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v12

    .line 55
    iput v12, v1, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 56
    iget-object v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    if-eqz v6, :cond_1

    if-eq v12, v8, :cond_1

    .line 57
    invoke-virtual {v6, v12}, Landroid/widget/TextView;->setMinWidth(I)V

    :cond_1
    const/4 v6, 0x2

    .line 58
    invoke-virtual {v4, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v12

    if-eqz v12, :cond_2

    .line 59
    invoke-virtual {v4, v6, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v12

    .line 60
    iput v12, v1, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 61
    iget-object v13, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    if-eqz v13, :cond_2

    if-eq v12, v8, :cond_2

    .line 62
    invoke-virtual {v13, v12}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 63
    :cond_2
    invoke-static {v2, v3, v5, v0}, Lׅ/at1;->B(Landroid/content/Context;Landroid/util/AttributeSet;II)Lׅ/at1;

    move-result-object v0

    invoke-virtual {v0}, Lׅ/at1;->В()Lׅ/at1;

    move-result-object v0

    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/at1;

    .line 64
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f0b0397

    .line 65
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v3

    iput v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->t:I

    const/4 v3, 0x7

    .line 66
    invoke-virtual {v4, v3, v9}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v3

    .line 67
    iput v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 68
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f0b0398

    .line 69
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    const/16 v5, 0xe

    .line 70
    invoke-virtual {v4, v5, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    .line 71
    iput v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->z:I

    .line 72
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v12, 0x7f0b0399

    .line 73
    invoke-virtual {v5, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    const/16 v12, 0xf

    .line 74
    invoke-virtual {v4, v12, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v5

    .line 75
    iput v5, v1, Lcom/google/android/material/textfield/TextInputLayout;->D:I

    .line 76
    iput v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    const/16 v3, 0xb

    const/high16 v5, -0x40800000    # -1.0f

    .line 77
    invoke-virtual {v4, v3, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v3

    const/16 v12, 0xa

    .line 78
    invoke-virtual {v4, v12, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v12

    const/16 v13, 0x8

    .line 79
    invoke-virtual {v4, v13, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v6

    const/16 v13, 0x9

    .line 80
    invoke-virtual {v4, v13, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v5

    .line 81
    invoke-virtual {v0}, Lׅ/at1;->х()Lׅ/at1;

    move-result-object v0

    const/4 v13, 0x0

    cmpl-float v19, v3, v13

    const/16 p3, 0x0

    if-ltz v19, :cond_3

    .line 82
    new-instance v13, Lׅ/x0;

    invoke-direct {v13, v3}, Lׅ/x0;-><init>(F)V

    iput-object v13, v0, Lׅ/at1;->х:Lׅ/yo;

    :cond_3
    cmpl-float v3, v12, p3

    if-ltz v3, :cond_4

    .line 83
    new-instance v3, Lׅ/x0;

    invoke-direct {v3, v12}, Lׅ/x0;-><init>(F)V

    iput-object v3, v0, Lׅ/at1;->Х:Lׅ/yo;

    :cond_4
    cmpl-float v3, v6, p3

    if-ltz v3, :cond_5

    .line 84
    new-instance v3, Lׅ/x0;

    invoke-direct {v3, v6}, Lׅ/x0;-><init>(F)V

    iput-object v3, v0, Lׅ/at1;->X:Lׅ/yo;

    :cond_5
    cmpl-float v3, v5, p3

    if-ltz v3, :cond_6

    .line 85
    new-instance v3, Lׅ/x0;

    invoke-direct {v3, v5}, Lׅ/x0;-><init>(F)V

    iput-object v3, v0, Lׅ/at1;->x:Lׅ/yo;

    .line 86
    :cond_6
    invoke-virtual {v0}, Lׅ/at1;->В()Lׅ/at1;

    move-result-object v0

    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/at1;

    const/4 v0, 0x5

    .line 87
    invoke-static {v2, v7, v0}, Lׅ/ww0;->Р(Landroid/content/Context;Lׅ/ls0;I)Landroid/content/res/ColorStateList;

    move-result-object v0

    const v3, 0x101009c

    const v5, 0x1010367

    const v6, 0x101009e

    const v12, -0x101009e

    if-eqz v0, :cond_8

    .line 88
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v13

    iput v13, v1, Lcom/google/android/material/textfield/TextInputLayout;->r0:I

    .line 89
    iput v13, v1, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 90
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->isStateful()Z

    move-result v19

    if-eqz v19, :cond_7

    .line 91
    filled-new-array {v12}, [I

    move-result-object v13

    .line 92
    invoke-virtual {v0, v13, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v13

    iput v13, v1, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 93
    filled-new-array {v3, v6}, [I

    move-result-object v13

    .line 94
    invoke-virtual {v0, v13, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v13

    iput v13, v1, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    .line 95
    filled-new-array {v5, v6}, [I

    move-result-object v13

    .line 96
    invoke-virtual {v0, v13, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    goto :goto_0

    .line 97
    :cond_7
    iput v13, v1, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    const v0, 0x7f0a0257

    .line 98
    invoke-static {v2, v0}, Lׅ/t8;->А(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 99
    filled-new-array {v12}, [I

    move-result-object v13

    .line 100
    invoke-virtual {v0, v13, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v13

    iput v13, v1, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 101
    filled-new-array {v5}, [I

    move-result-object v13

    .line 102
    invoke-virtual {v0, v13, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    goto :goto_0

    .line 103
    :cond_8
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 104
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->r0:I

    .line 105
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 106
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    .line 107
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    .line 108
    :goto_0
    invoke-virtual {v4, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_9

    .line 109
    invoke-virtual {v7, v11}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    :cond_9
    const/16 v0, 0xc

    .line 110
    invoke-static {v2, v7, v0}, Lׅ/ww0;->Р(Landroid/content/Context;Lׅ/ls0;I)Landroid/content/res/ColorStateList;

    move-result-object v13

    .line 111
    invoke-virtual {v4, v0, v9}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v0

    .line 112
    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    const v0, 0x7f0a026e

    .line 113
    invoke-static {v2, v0}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->n0:I

    const v0, 0x7f0a026f

    .line 114
    invoke-static {v2, v0}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    const v0, 0x7f0a0272

    .line 115
    invoke-static {v2, v0}, Lׅ/t8;->B(Landroid/content/Context;I)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->o0:I

    if-eqz v13, :cond_c

    .line 116
    invoke-virtual {v13}, Landroid/content/res/ColorStateList;->isStateful()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 117
    invoke-virtual {v13}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->n0:I

    .line 118
    filled-new-array {v12}, [I

    move-result-object v0

    .line 119
    invoke-virtual {v13, v0, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 120
    filled-new-array {v5, v6}, [I

    move-result-object v0

    .line 121
    invoke-virtual {v13, v0, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->o0:I

    .line 122
    filled-new-array {v3, v6}, [I

    move-result-object v0

    .line 123
    invoke-virtual {v13, v0, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    goto :goto_1

    .line 124
    :cond_a
    iget v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    invoke-virtual {v13}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v3

    if-eq v0, v3, :cond_b

    .line 125
    invoke-virtual {v13}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v0

    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 126
    :cond_b
    :goto_1
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    :cond_c
    const/16 v0, 0xd

    .line 127
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_d

    .line 128
    invoke-static {v2, v7, v0}, Lׅ/ww0;->Р(Landroid/content/Context;Lׅ/ls0;I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 129
    iget-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    if-eq v3, v0, :cond_d

    .line 130
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 131
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 132
    :cond_d
    invoke-virtual {v4, v14, v8}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    const/16 v3, 0x10

    if-eq v0, v8, :cond_1b

    .line 133
    invoke-virtual {v4, v14, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    .line 134
    new-instance v6, Lׅ/k02;

    iget-object v12, v10, Lׅ/im;->В:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v13

    invoke-direct {v6, v13, v0}, Lׅ/k02;-><init>(Landroid/content/Context;I)V

    .line 135
    iget-object v0, v6, Lׅ/k02;->y:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_e

    .line 136
    iput-object v0, v10, Lׅ/im;->K:Landroid/content/res/ColorStateList;

    .line 137
    :cond_e
    iget v0, v6, Lׅ/k02;->у:F

    cmpl-float v13, v0, p3

    if-eqz v13, :cond_f

    .line 138
    iput v0, v10, Lׅ/im;->у:F

    .line 139
    :cond_f
    iget-object v0, v6, Lׅ/k02;->В:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_10

    .line 140
    iput-object v0, v10, Lׅ/im;->m:Landroid/content/res/ColorStateList;

    .line 141
    :cond_10
    iget v0, v6, Lׅ/k02;->х:F

    iput v0, v10, Lׅ/im;->k:F

    .line 142
    iget v0, v6, Lׅ/k02;->Х:F

    iput v0, v10, Lׅ/im;->l:F

    .line 143
    iget v0, v6, Lׅ/k02;->X:F

    iput v0, v10, Lׅ/im;->j:F

    .line 144
    iget v0, v6, Lׅ/k02;->x:F

    iput v0, v10, Lׅ/im;->n:F

    .line 145
    iget-object v0, v10, Lׅ/im;->o:Lׅ/s52;

    if-eqz v0, :cond_11

    .line 146
    iput-boolean v11, v0, Lׅ/s52;->В:Z

    .line 147
    :cond_11
    new-instance v0, Lׅ/s52;

    new-instance v13, Lׅ/z4;

    invoke-direct {v13, v3, v10}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 148
    invoke-virtual {v6}, Lׅ/k02;->В()V

    .line 149
    iget-object v14, v6, Lׅ/k02;->Н:Landroid/graphics/Typeface;

    .line 150
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 151
    iput-object v14, v0, Lׅ/s52;->B:Ljava/lang/Object;

    .line 152
    iput-object v13, v0, Lׅ/s52;->А:Ljava/lang/Object;

    .line 153
    iput-object v0, v10, Lׅ/im;->o:Lׅ/s52;

    .line 154
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v19

    iget-object v12, v10, Lׅ/im;->o:Lׅ/s52;

    .line 155
    iget v0, v6, Lׅ/k02;->К:I

    if-eqz v0, :cond_13

    .line 156
    sget-object v13, Lׅ/uc1;->В:Ljava/lang/ThreadLocal;

    .line 157
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->isRestricted()Z

    move-result v13

    if-eqz v13, :cond_12

    goto :goto_2

    .line 158
    :cond_12
    new-instance v21, Landroid/util/TypedValue;

    invoke-direct/range {v21 .. v21}, Landroid/util/TypedValue;-><init>()V

    const/16 v24, 0x0

    const/16 v25, 0x1

    const/16 v22, 0x0

    const/16 v23, 0x0

    move/from16 v20, v0

    invoke-static/range {v19 .. v25}, Lׅ/uc1;->B(Landroid/content/Context;ILandroid/util/TypedValue;ILׅ/pl2;ZZ)Landroid/graphics/Typeface;

    move-result-object v0

    goto :goto_3

    :cond_13
    :goto_2
    const/4 v0, 0x0

    .line 159
    :goto_3
    iget-object v13, v6, Lׅ/k02;->B:Ljava/lang/String;

    const-string v14, "Error loading font "

    const-string v3, "TextAppearance"

    if-eqz v0, :cond_17

    .line 160
    iget-boolean v0, v6, Lׅ/k02;->K:Z

    if-eqz v0, :cond_14

    goto :goto_6

    .line 161
    :cond_14
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->isRestricted()Z

    move-result v0

    if-nez v0, :cond_16

    .line 162
    :try_start_0
    iget v0, v6, Lׅ/k02;->К:I

    sget-object v20, Lׅ/uc1;->В:Ljava/lang/ThreadLocal;

    .line 163
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->isRestricted()Z

    move-result v20

    if-eqz v20, :cond_15

    const/4 v0, 0x0

    goto :goto_4

    .line 164
    :cond_15
    new-instance v21, Landroid/util/TypedValue;

    invoke-direct/range {v21 .. v21}, Landroid/util/TypedValue;-><init>()V

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move/from16 v20, v0

    invoke-static/range {v19 .. v25}, Lׅ/uc1;->B(Landroid/content/Context;ILandroid/util/TypedValue;ILׅ/pl2;ZZ)Landroid/graphics/Typeface;

    move-result-object v0

    .line 165
    :goto_4
    iput-object v0, v6, Lׅ/k02;->Н:Landroid/graphics/Typeface;

    if-eqz v0, :cond_16

    .line 166
    iget v5, v6, Lׅ/k02;->А:I

    invoke-static {v0, v5}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object v0

    iput-object v0, v6, Lׅ/k02;->Н:Landroid/graphics/Typeface;
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :catch_0
    move-exception v0

    .line 167
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 168
    :catch_1
    :cond_16
    :goto_5
    invoke-virtual {v6}, Lׅ/k02;->В()V

    .line 169
    iput-boolean v11, v6, Lׅ/k02;->K:Z

    goto :goto_6

    .line 170
    :cond_17
    invoke-virtual {v6}, Lׅ/k02;->В()V

    .line 171
    :goto_6
    iget v0, v6, Lׅ/k02;->К:I

    if-nez v0, :cond_18

    .line 172
    iput-boolean v11, v6, Lׅ/k02;->K:Z

    .line 173
    :cond_18
    iget-boolean v5, v6, Lׅ/k02;->K:Z

    if-eqz v5, :cond_19

    .line 174
    iget-object v0, v6, Lׅ/k02;->Н:Landroid/graphics/Typeface;

    .line 175
    invoke-virtual {v12, v0}, Lׅ/s52;->В(Landroid/graphics/Typeface;)V

    goto :goto_7

    .line 176
    :cond_19
    :try_start_1
    new-instance v5, Lׅ/j02;

    invoke-direct {v5, v6, v12}, Lׅ/j02;-><init>(Lׅ/k02;Lׅ/s52;)V

    sget-object v20, Lׅ/uc1;->В:Ljava/lang/ThreadLocal;

    .line 177
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->isRestricted()Z

    move-result v20

    if-eqz v20, :cond_1a

    const/4 v0, -0x4

    .line 178
    invoke-virtual {v5, v0}, Lׅ/pl2;->x(I)V

    goto :goto_7

    .line 179
    :cond_1a
    new-instance v21, Landroid/util/TypedValue;

    invoke-direct/range {v21 .. v21}, Landroid/util/TypedValue;-><init>()V

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v22, 0x0

    move/from16 v20, v0

    move-object/from16 v23, v5

    invoke-static/range {v19 .. v25}, Lׅ/uc1;->B(Landroid/content/Context;ILandroid/util/TypedValue;ILׅ/pl2;ZZ)Landroid/graphics/Typeface;
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_7

    :catch_2
    move-exception v0

    .line 180
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 181
    iput-boolean v11, v6, Lׅ/k02;->K:Z

    .line 182
    iget-object v0, v12, Lׅ/s52;->B:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Typeface;

    .line 183
    invoke-virtual {v12, v0}, Lׅ/s52;->В(Landroid/graphics/Typeface;)V

    goto :goto_7

    .line 184
    :catch_3
    iput-boolean v11, v6, Lׅ/k02;->K:Z

    .line 185
    iget-object v0, v12, Lׅ/s52;->B:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Typeface;

    .line 186
    invoke-virtual {v12, v0}, Lׅ/s52;->В(Landroid/graphics/Typeface;)V

    .line 187
    :goto_7
    invoke-virtual {v10}, Lׅ/im;->X()V

    .line 188
    iget-object v0, v10, Lׅ/im;->K:Landroid/content/res/ColorStateList;

    .line 189
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 190
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    if-eqz v0, :cond_1b

    .line 191
    invoke-virtual {v1, v9, v9}, Lcom/google/android/material/textfield/TextInputLayout;->f(ZZ)V

    .line 192
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->e()V

    .line 193
    :cond_1b
    invoke-virtual {v4, v15, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    const/16 v3, 0x1c

    .line 194
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v3

    const/16 v5, 0x1d

    .line 195
    invoke-virtual {v4, v5, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    .line 196
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v6

    iget-object v10, v1, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    const v12, 0x7f0400ad

    .line 197
    invoke-virtual {v6, v12, v10, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v6

    check-cast v6, Lcom/google/android/material/internal/CheckableImageButton;

    iput-object v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    const v10, 0x7f0d07e5

    .line 198
    invoke-virtual {v6, v10}, Landroid/view/View;->setId(I)V

    const/16 v10, 0x8

    .line 199
    invoke-virtual {v6, v10}, Landroid/view/View;->setVisibility(I)V

    .line 200
    invoke-static {v2}, Lׅ/ww0;->f(Landroid/content/Context;)Z

    move-result v10

    if-eqz v10, :cond_1c

    .line 201
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v10

    check-cast v10, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 202
    invoke-virtual {v10, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    :cond_1c
    const/16 v10, 0x1e

    .line 203
    invoke-virtual {v4, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_1e

    .line 204
    invoke-virtual {v7, v10}, Lׅ/ls0;->l(I)Landroid/graphics/drawable/Drawable;

    move-result-object v10

    .line 205
    invoke-virtual {v6, v10}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    if-eqz v10, :cond_1d

    .line 206
    iget-object v10, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 207
    iget-boolean v10, v10, Lׅ/df0;->К:Z

    if-eqz v10, :cond_1d

    const/4 v10, 0x1

    goto :goto_8

    :cond_1d
    const/4 v10, 0x0

    .line 208
    :goto_8
    invoke-virtual {v1, v10}, Lcom/google/android/material/textfield/TextInputLayout;->p(Z)V

    :cond_1e
    const/16 v10, 0x1f

    .line 209
    invoke-virtual {v4, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_20

    .line 210
    invoke-static {v2, v7, v10}, Lׅ/ww0;->Р(Landroid/content/Context;Lׅ/ls0;I)Landroid/content/res/ColorStateList;

    move-result-object v10

    .line 211
    iput-object v10, v1, Lcom/google/android/material/textfield/TextInputLayout;->k0:Landroid/content/res/ColorStateList;

    .line 212
    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v13

    if-eqz v13, :cond_1f

    .line 213
    invoke-static {v13}, Lׅ/pl2;->L(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v13

    .line 214
    invoke-virtual {v13, v10}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 215
    :cond_1f
    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v10

    if-eq v10, v13, :cond_20

    .line 216
    invoke-virtual {v6, v13}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_20
    const/16 v10, 0x20

    .line 217
    invoke-virtual {v4, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_22

    .line 218
    invoke-virtual {v4, v10, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v10

    const/4 v13, 0x0

    .line 219
    invoke-static {v10, v13}, Lׅ/uy1;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v10

    .line 220
    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v13

    if-eqz v13, :cond_21

    .line 221
    invoke-static {v13}, Lׅ/pl2;->L(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v13

    invoke-virtual {v13}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v13

    .line 222
    invoke-virtual {v13, v10}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 223
    :cond_21
    invoke-virtual {v6}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v10

    if-eq v10, v13, :cond_22

    .line 224
    invoke-virtual {v6, v13}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 225
    :cond_22
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    const v13, 0x7f080259

    invoke-virtual {v10, v13}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    move-result-object v10

    .line 226
    invoke-virtual {v6, v10}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 227
    sget-object v10, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    const/4 v10, 0x2

    .line 228
    invoke-virtual {v6, v10}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 229
    invoke-virtual {v6, v9}, Landroid/view/View;->setClickable(Z)V

    .line 230
    iput-boolean v9, v6, Lcom/google/android/material/internal/CheckableImageButton;->H:Z

    .line 231
    invoke-virtual {v6, v9}, Landroid/view/View;->setFocusable(Z)V

    const/16 v13, 0x26

    .line 232
    invoke-virtual {v4, v13, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v10

    const/16 v13, 0x25

    .line 233
    invoke-virtual {v4, v13, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v13

    const/16 v14, 0x24

    .line 234
    invoke-virtual {v4, v14}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v14

    const/16 v15, 0x32

    .line 235
    invoke-virtual {v4, v15, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v15

    const/16 v12, 0x31

    .line 236
    invoke-virtual {v4, v12}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v12

    const/16 v11, 0x35

    .line 237
    invoke-virtual {v4, v11, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    const/16 v8, 0x34

    .line 238
    invoke-virtual {v4, v8}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v8

    move/from16 v21, v11

    const/16 v11, 0x3f

    .line 239
    invoke-virtual {v4, v11, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    move/from16 v22, v11

    const/16 v11, 0x3e

    .line 240
    invoke-virtual {v4, v11}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v11

    move-object/from16 v23, v11

    const/16 v11, 0x10

    .line 241
    invoke-virtual {v4, v11, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v11

    const/16 v9, 0x11

    move/from16 p3, v11

    const/4 v11, -0x1

    .line 242
    invoke-virtual {v4, v9, v11}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v9

    .line 243
    iget v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    if-eq v11, v9, :cond_25

    if-lez v9, :cond_23

    .line 244
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    goto :goto_9

    :cond_23
    const/4 v11, -0x1

    .line 245
    iput v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 246
    :goto_9
    iget-boolean v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    if-eqz v9, :cond_25

    .line 247
    iget-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    if-eqz v9, :cond_25

    .line 248
    iget-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    if-nez v9, :cond_24

    const/4 v9, 0x0

    goto :goto_a

    :cond_24
    invoke-virtual {v9}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v9

    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    move-result v9

    :goto_a
    invoke-virtual {v1, v9}, Lcom/google/android/material/textfield/TextInputLayout;->с(I)V

    :cond_25
    const/4 v9, 0x0

    const/16 v11, 0x14

    .line 249
    invoke-virtual {v4, v11, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    .line 250
    iput v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->C:I

    const/16 v11, 0x12

    .line 251
    invoke-virtual {v4, v11, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    .line 252
    iput v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->o:I

    .line 253
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v11

    invoke-static {v11}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v11

    move-object/from16 v16, v8

    const v8, 0x7f0400ae

    move/from16 v17, v15

    iget-object v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 254
    invoke-virtual {v11, v8, v15, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v8

    check-cast v8, Lcom/google/android/material/internal/CheckableImageButton;

    iput-object v8, v1, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    const/16 v11, 0x8

    .line 255
    invoke-virtual {v8, v11}, Landroid/view/View;->setVisibility(I)V

    .line 256
    invoke-static {v2}, Lׅ/ww0;->f(Landroid/content/Context;)Z

    move-result v11

    if-eqz v11, :cond_26

    .line 257
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v11

    check-cast v11, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 258
    invoke-virtual {v11, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    :cond_26
    const/4 v9, 0x0

    .line 259
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 260
    invoke-static {v8}, Lcom/google/android/material/textfield/TextInputLayout;->o(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 261
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 262
    invoke-static {v8}, Lcom/google/android/material/textfield/TextInputLayout;->o(Lcom/google/android/material/internal/CheckableImageButton;)V

    const/16 v9, 0x3b

    .line 263
    invoke-virtual {v4, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v11

    if-eqz v11, :cond_2c

    .line 264
    invoke-virtual {v7, v9}, Lׅ/ls0;->l(I)Landroid/graphics/drawable/Drawable;

    move-result-object v9

    .line 265
    invoke-virtual {v8, v9}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    if-eqz v9, :cond_28

    .line 266
    iget-boolean v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->N:Z

    iget-object v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    iget-boolean v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->R:Z

    move-object/from16 v25, v12

    iget-object v12, v1, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    invoke-static {v8, v9, v11, v15, v12}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    .line 267
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    move-result v9

    if-nez v9, :cond_27

    goto :goto_b

    :cond_27
    const/4 v9, 0x0

    .line 268
    invoke-virtual {v8, v9}, Landroid/view/View;->setVisibility(I)V

    .line 269
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->h()V

    .line 270
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->b()Z

    .line 271
    :goto_b
    iget-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    invoke-virtual {v1, v8, v9}, Lcom/google/android/material/textfield/TextInputLayout;->K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    goto :goto_c

    :cond_28
    move-object/from16 v25, v12

    .line 272
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    move-result v9

    if-nez v9, :cond_29

    const/16 v11, 0x8

    .line 273
    invoke-virtual {v8, v11}, Landroid/view/View;->setVisibility(I)V

    .line 274
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->h()V

    .line 275
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->b()Z

    :cond_29
    const/4 v9, 0x0

    .line 276
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 277
    invoke-static {v8}, Lcom/google/android/material/textfield/TextInputLayout;->o(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 278
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 279
    invoke-static {v8}, Lcom/google/android/material/textfield/TextInputLayout;->o(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 280
    invoke-virtual {v8}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v11

    if-eqz v11, :cond_2a

    .line 281
    invoke-virtual {v8, v9}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_2a
    :goto_c
    const/16 v9, 0x3a

    .line 282
    invoke-virtual {v4, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v11

    if-eqz v11, :cond_2b

    .line 283
    invoke-virtual {v4, v9}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v9

    .line 284
    invoke-virtual {v8}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v11

    if-eq v11, v9, :cond_2b

    .line 285
    invoke-virtual {v8, v9}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_2b
    const/16 v9, 0x39

    const/4 v11, 0x1

    .line 286
    invoke-virtual {v4, v9, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v9

    .line 287
    iget-boolean v11, v8, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    if-eq v11, v9, :cond_2d

    .line 288
    iput-boolean v9, v8, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    const/4 v9, 0x0

    .line 289
    invoke-virtual {v8, v9}, Landroid/view/View;->sendAccessibilityEvent(I)V

    goto :goto_d

    :cond_2c
    move-object/from16 v25, v12

    :cond_2d
    :goto_d
    const/16 v9, 0x3c

    .line 290
    invoke-virtual {v4, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v11

    if-eqz v11, :cond_2e

    .line 291
    invoke-static {v2, v7, v9}, Lׅ/ww0;->Р(Landroid/content/Context;Lׅ/ls0;I)Landroid/content/res/ColorStateList;

    move-result-object v9

    .line 292
    iget-object v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    if-eq v11, v9, :cond_2e

    .line 293
    iput-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    const/4 v11, 0x1

    .line 294
    iput-boolean v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->N:Z

    .line 295
    iget-boolean v12, v1, Lcom/google/android/material/textfield/TextInputLayout;->R:Z

    iget-object v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    invoke-static {v8, v11, v9, v12, v15}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    :cond_2e
    const/16 v9, 0x3d

    .line 296
    invoke-virtual {v4, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v11

    if-eqz v11, :cond_2f

    const/4 v11, -0x1

    .line 297
    invoke-virtual {v4, v9, v11}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v9

    const/4 v11, 0x0

    .line 298
    invoke-static {v9, v11}, Lׅ/uy1;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v9

    .line 299
    iget-object v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    if-eq v11, v9, :cond_2f

    .line 300
    iput-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->Q:Landroid/graphics/PorterDuff$Mode;

    const/4 v11, 0x1

    .line 301
    iput-boolean v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->R:Z

    .line 302
    iget-boolean v12, v1, Lcom/google/android/material/textfield/TextInputLayout;->N:Z

    iget-object v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    invoke-static {v8, v12, v15, v11, v9}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    :cond_2f
    const/4 v9, 0x6

    const/4 v11, 0x0

    .line 303
    invoke-virtual {v4, v9, v11}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v9

    .line 304
    iget v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    if-ne v9, v11, :cond_30

    goto :goto_e

    .line 305
    :cond_30
    iput v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 306
    iget-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    if-eqz v9, :cond_31

    .line 307
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->y()V

    .line 308
    :cond_31
    :goto_e
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    invoke-static {v9}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v9

    iget-object v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    const v12, 0x7f0400ad

    const/4 v15, 0x0

    .line 309
    invoke-virtual {v9, v12, v11, v15}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/google/android/material/internal/CheckableImageButton;

    iput-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 310
    iget-object v11, v1, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    invoke-virtual {v11, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/16 v11, 0x8

    .line 311
    invoke-virtual {v9, v11}, Landroid/view/View;->setVisibility(I)V

    .line 312
    invoke-static {v2}, Lׅ/ww0;->f(Landroid/content/Context;)Z

    move-result v11

    if-eqz v11, :cond_32

    .line 313
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v11

    check-cast v11, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 314
    invoke-virtual {v11, v15}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    :cond_32
    const/16 v11, 0x18

    .line 315
    invoke-virtual {v4, v11, v15}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    .line 316
    iget-object v12, v1, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    move-object/from16 p2, v3

    new-instance v3, Lׅ/cq;

    .line 317
    invoke-direct {v3, v1, v11, v15}, Lׅ/cq;-><init>(Lcom/google/android/material/textfield/TextInputLayout;II)V

    const/4 v15, -0x1

    .line 318
    invoke-virtual {v12, v15, v3}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 319
    iget-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    new-instance v12, Lׅ/cq;

    move/from16 v18, v5

    const/4 v5, 0x0

    const/4 v15, 0x1

    .line 320
    invoke-direct {v12, v1, v5, v15}, Lׅ/cq;-><init>(Lcom/google/android/material/textfield/TextInputLayout;II)V

    .line 321
    invoke-virtual {v3, v5, v12}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 322
    iget-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    new-instance v12, Lׅ/a31;

    if-nez v11, :cond_33

    const/16 v15, 0x2d

    .line 323
    invoke-virtual {v4, v15, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v15

    goto :goto_f

    :cond_33
    move v15, v11

    .line 324
    :goto_f
    invoke-direct {v12, v1, v15}, Lׅ/a31;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    const/4 v15, 0x1

    .line 325
    invoke-virtual {v3, v15, v12}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 326
    iget-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    new-instance v5, Lׅ/nl;

    invoke-direct {v5, v1, v11}, Lׅ/nl;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    const/4 v12, 0x2

    invoke-virtual {v3, v12, v5}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 327
    iget-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    new-instance v5, Lׅ/ww;

    invoke-direct {v5, v1, v11}, Lׅ/ww;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    const/4 v11, 0x3

    invoke-virtual {v3, v11, v5}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    const/16 v3, 0x19

    .line 328
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    const/16 v11, 0x2e

    if-eqz v5, :cond_36

    const/4 v15, 0x0

    .line 329
    invoke-virtual {v4, v3, v15}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    .line 330
    invoke-virtual {v1, v3}, Lcom/google/android/material/textfield/TextInputLayout;->Р(I)V

    const/16 v3, 0x17

    .line 331
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_34

    .line 332
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v3

    .line 333
    invoke-virtual {v1, v3}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Ljava/lang/CharSequence;)V

    :cond_34
    const/16 v3, 0x16

    const/4 v15, 0x1

    .line 334
    invoke-virtual {v4, v3, v15}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    .line 335
    iget-boolean v5, v9, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    if-eq v5, v3, :cond_35

    .line 336
    iput-boolean v3, v9, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    const/4 v15, 0x0

    .line 337
    invoke-virtual {v9, v15}, Landroid/view/View;->sendAccessibilityEvent(I)V

    goto :goto_10

    :cond_35
    const/4 v15, 0x0

    goto :goto_10

    :cond_36
    const/4 v15, 0x0

    .line 338
    invoke-virtual {v4, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_38

    .line 339
    invoke-virtual {v4, v11, v15}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    .line 340
    invoke-virtual {v1, v3}, Lcom/google/android/material/textfield/TextInputLayout;->Р(I)V

    const/16 v3, 0x2c

    .line 341
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object v3

    .line 342
    invoke-virtual {v1, v3}, Lcom/google/android/material/textfield/TextInputLayout;->Н(Ljava/lang/CharSequence;)V

    const/16 v3, 0x2f

    .line 343
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_37

    .line 344
    invoke-static {v2, v7, v3}, Lׅ/ww0;->Р(Landroid/content/Context;Lׅ/ls0;I)Landroid/content/res/ColorStateList;

    move-result-object v3

    .line 345
    iget-object v5, v1, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    if-eq v5, v3, :cond_37

    .line 346
    iput-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    const/4 v15, 0x1

    .line 347
    iput-boolean v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->d0:Z

    .line 348
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    :cond_37
    const/16 v3, 0x30

    .line 349
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v5

    if-eqz v5, :cond_38

    const/4 v15, -0x1

    .line 350
    invoke-virtual {v4, v3, v15}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    const/4 v9, 0x0

    .line 351
    invoke-static {v3, v9}, Lׅ/uy1;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v3

    .line 352
    iget-object v5, v1, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    if-eq v5, v3, :cond_38

    .line 353
    iput-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    const/4 v15, 0x1

    .line 354
    iput-boolean v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->f0:Z

    .line 355
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 356
    :cond_38
    :goto_10
    invoke-virtual {v4, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    const/16 v5, 0x1a

    if-nez v3, :cond_3a

    .line 357
    invoke-virtual {v4, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_39

    .line 358
    invoke-static {v2, v7, v5}, Lׅ/ww0;->Р(Landroid/content/Context;Lׅ/ls0;I)Landroid/content/res/ColorStateList;

    move-result-object v3

    .line 359
    iget-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    if-eq v9, v3, :cond_39

    .line 360
    iput-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    const/4 v15, 0x1

    .line 361
    iput-boolean v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->d0:Z

    .line 362
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    :cond_39
    const/16 v3, 0x1b

    .line 363
    invoke-virtual {v4, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v9

    if-eqz v9, :cond_3a

    const/4 v11, -0x1

    .line 364
    invoke-virtual {v4, v3, v11}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    const/4 v9, 0x0

    .line 365
    invoke-static {v3, v9}, Lׅ/uy1;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    move-result-object v3

    .line 366
    iget-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    if-eq v9, v3, :cond_3a

    .line 367
    iput-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    const/4 v15, 0x1

    .line 368
    iput-boolean v15, v1, Lcom/google/android/material/textfield/TextInputLayout;->f0:Z

    .line 369
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 370
    :cond_3a
    new-instance v3, Lׅ/e8;

    const/4 v9, 0x0

    .line 371
    invoke-direct {v3, v2, v9}, Lׅ/e8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 372
    iput-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/e8;

    const v9, 0x7f0d07eb

    .line 373
    invoke-virtual {v3, v9}, Landroid/view/View;->setId(I)V

    .line 374
    new-instance v9, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v11, -0x2

    invoke-direct {v9, v11, v11}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v3, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v15, 0x1

    .line 375
    invoke-virtual {v3, v15}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 376
    iget-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    invoke-virtual {v9, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 377
    iget-object v8, v1, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    invoke-virtual {v8, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 378
    new-instance v8, Lׅ/e8;

    const/4 v9, 0x0

    .line 379
    invoke-direct {v8, v2, v9}, Lׅ/e8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 380
    iput-object v8, v1, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/e8;

    const v2, 0x7f0d07ec

    .line 381
    invoke-virtual {v8, v2}, Landroid/view/View;->setId(I)V

    .line 382
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v9, 0x50

    const/4 v11, -0x2

    invoke-direct {v2, v11, v11, v9}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v8, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v15, 0x1

    .line 383
    invoke-virtual {v8, v15}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 384
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 385
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    invoke-virtual {v2, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 386
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    iget-object v6, v1, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    invoke-virtual {v2, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 387
    invoke-virtual {v1, v13}, Lcom/google/android/material/textfield/TextInputLayout;->O(Z)V

    .line 388
    invoke-virtual {v1, v14}, Lcom/google/android/material/textfield/TextInputLayout;->О(Ljava/lang/CharSequence;)V

    .line 389
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 390
    iput v10, v2, Lׅ/df0;->О:I

    .line 391
    iget-object v2, v2, Lׅ/df0;->p:Lׅ/e8;

    if-eqz v2, :cond_3b

    .line 392
    invoke-static {v2, v10}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    :cond_3b
    move/from16 v2, v18

    .line 393
    invoke-virtual {v1, v2}, Lcom/google/android/material/textfield/TextInputLayout;->р(Z)V

    .line 394
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 395
    iput v0, v2, Lׅ/df0;->H:I

    .line 396
    iget-object v6, v2, Lׅ/df0;->K:Lׅ/e8;

    if-eqz v6, :cond_3c

    .line 397
    iget-object v2, v2, Lׅ/df0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v2, v6, v0}, Lcom/google/android/material/textfield/TextInputLayout;->c(Lׅ/e8;I)V

    .line 398
    :cond_3c
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    move-object/from16 v2, p2

    .line 399
    iput-object v2, v0, Lׅ/df0;->Н:Ljava/lang/CharSequence;

    .line 400
    iget-object v0, v0, Lׅ/df0;->K:Lׅ/e8;

    if-eqz v0, :cond_3d

    .line 401
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_3d
    move-object/from16 v0, v25

    .line 402
    invoke-virtual {v1, v0}, Lcom/google/android/material/textfield/TextInputLayout;->C(Ljava/lang/CharSequence;)V

    move/from16 v0, v17

    .line 403
    iput v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->b:I

    .line 404
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    if-eqz v2, :cond_3e

    .line 405
    invoke-static {v2, v0}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    .line 406
    :cond_3e
    invoke-static/range {v16 .. v16}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3f

    const/4 v0, 0x0

    goto :goto_11

    :cond_3f
    move-object/from16 v0, v16

    :goto_11
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    move-object/from16 v0, v16

    .line 407
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 408
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->i()V

    move/from16 v0, v21

    .line 409
    invoke-static {v3, v0}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    .line 410
    invoke-static/range {v23 .. v23}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_40

    const/4 v0, 0x0

    goto :goto_12

    :cond_40
    move-object/from16 v0, v23

    :goto_12
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->j:Ljava/lang/CharSequence;

    move-object/from16 v0, v23

    .line 411
    invoke-virtual {v8, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 412
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->l()V

    move/from16 v0, v22

    .line 413
    invoke-static {v8, v0}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    const/16 v0, 0x22

    .line 414
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_41

    .line 415
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 416
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 417
    iput-object v0, v2, Lׅ/df0;->Р:Landroid/content/res/ColorStateList;

    .line 418
    iget-object v2, v2, Lׅ/df0;->K:Lׅ/e8;

    if-eqz v2, :cond_41

    if-eqz v0, :cond_41

    .line 419
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_41
    const/16 v0, 0x27

    .line 420
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_42

    .line 421
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 422
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 423
    iput-object v0, v2, Lׅ/df0;->O:Landroid/content/res/ColorStateList;

    .line 424
    iget-object v2, v2, Lׅ/df0;->p:Lׅ/e8;

    if-eqz v2, :cond_42

    if-eqz v0, :cond_42

    .line 425
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_42
    const/16 v0, 0x2b

    .line 426
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_44

    .line 427
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 428
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    if-eq v2, v0, :cond_44

    .line 429
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    if-nez v2, :cond_43

    .line 430
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    invoke-virtual {v2, v0}, Lׅ/im;->x(Landroid/content/res/ColorStateList;)V

    .line 431
    :cond_43
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 432
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    if-eqz v0, :cond_44

    const/4 v15, 0x0

    .line 433
    invoke-virtual {v1, v15, v15}, Lcom/google/android/material/textfield/TextInputLayout;->f(ZZ)V

    :cond_44
    const/16 v0, 0x15

    .line 434
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_45

    .line 435
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 436
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->f:Landroid/content/res/ColorStateList;

    if-eq v2, v0, :cond_45

    .line 437
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->f:Landroid/content/res/ColorStateList;

    .line 438
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->a()V

    :cond_45
    const/16 v0, 0x13

    .line 439
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_46

    .line 440
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 441
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->g:Landroid/content/res/ColorStateList;

    if-eq v2, v0, :cond_46

    .line 442
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->g:Landroid/content/res/ColorStateList;

    .line 443
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->a()V

    :cond_46
    const/16 v0, 0x33

    .line 444
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_47

    .line 445
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 446
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->a:Landroid/content/res/ColorStateList;

    if-eq v2, v0, :cond_47

    .line 447
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->a:Landroid/content/res/ColorStateList;

    .line 448
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    if-eqz v2, :cond_47

    if-eqz v0, :cond_47

    .line 449
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_47
    const/16 v0, 0x36

    .line 450
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_48

    .line 451
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 452
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_48
    const/16 v0, 0x40

    .line 453
    invoke-virtual {v4, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v2

    if-eqz v2, :cond_49

    .line 454
    invoke-virtual {v7, v0}, Lׅ/ls0;->k(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    .line 455
    invoke-virtual {v8, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 456
    :cond_49
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    iget-boolean v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    move/from16 v3, p3

    if-eq v2, v3, :cond_4d

    if-eqz v3, :cond_4c

    .line 457
    new-instance v2, Lׅ/e8;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    const/4 v9, 0x0

    .line 458
    invoke-direct {v2, v6, v9}, Lׅ/e8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 459
    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    const v6, 0x7f0d07e7

    .line 460
    invoke-virtual {v2, v6}, Landroid/view/View;->setId(I)V

    .line 461
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    const/4 v15, 0x1

    invoke-virtual {v2, v15}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 462
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    const/4 v12, 0x2

    invoke-virtual {v0, v2, v12}, Lׅ/df0;->В(Lׅ/e8;I)V

    .line 463
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 464
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 465
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v6, 0x7f0b039a

    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v2

    .line 466
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 467
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->a()V

    .line 468
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    if-eqz v0, :cond_4b

    .line 469
    iget-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    if-nez v0, :cond_4a

    const/4 v9, 0x0

    goto :goto_13

    :cond_4a
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v9

    :goto_13
    invoke-virtual {v1, v9}, Lcom/google/android/material/textfield/TextInputLayout;->с(I)V

    :cond_4b
    const/4 v12, 0x2

    goto :goto_14

    .line 470
    :cond_4c
    iget-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    const/4 v12, 0x2

    invoke-virtual {v0, v2, v12}, Lׅ/df0;->x(Lׅ/e8;I)V

    const/4 v9, 0x0

    .line 471
    iput-object v9, v1, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 472
    :goto_14
    iput-boolean v3, v1, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    :goto_15
    const/4 v9, 0x0

    const/4 v15, 0x1

    goto :goto_16

    :cond_4d
    const/4 v12, 0x2

    goto :goto_15

    .line 473
    :goto_16
    invoke-virtual {v4, v9, v15}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    .line 474
    invoke-virtual {v1, v0}, Lcom/google/android/material/textfield/TextInputLayout;->setEnabled(Z)V

    .line 475
    invoke-virtual {v7}, Lׅ/ls0;->I()V

    .line 476
    invoke-virtual {v1, v12}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 477
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v5, :cond_4e

    if-lt v0, v5, :cond_4e

    .line 478
    invoke-static {v1, v15}, Lׅ/d72;->B(Landroid/view/View;I)V

    :cond_4e
    return-void
.end method

.method public static o(Lcom/google/android/material/internal/CheckableImageButton;)V
    .locals 2

    .line 1
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->hasOnClickListeners()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 11
    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/google/android/material/internal/CheckableImageButton;->H:Z

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v1}, Landroid/view/View;->setLongClickable(Z)V

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x2

    .line 24
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    if-eqz p3, :cond_2

    .line 10
    .line 11
    :cond_0
    invoke-static {v0}, Lׅ/pl2;->L(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    if-eqz p3, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, p4}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eq p1, v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 36
    .line 37
    .line 38
    :cond_3
    return-void
.end method

.method public static К(Landroid/view/ViewGroup;Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    check-cast v2, Landroid/view/ViewGroup;

    .line 20
    .line 21
    invoke-static {v2, p1}, Lcom/google/android/material/textfield/TextInputLayout;->К(Landroid/view/ViewGroup;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method


# virtual methods
.method public final A()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 10
    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v2, v3, :cond_2

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    if-eq v2, v3, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    invoke-virtual {v0}, Lׅ/im;->А()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/high16 v1, 0x40000000    # 2.0f

    .line 25
    .line 26
    div-float/2addr v0, v1

    .line 27
    :goto_0
    float-to-int v0, v0

    .line 28
    return v0

    .line 29
    :cond_2
    invoke-virtual {v0}, Lׅ/im;->А()F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    goto :goto_0
.end method

.method public final B()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->f0:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->e0:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->d0:Z

    .line 8
    .line 9
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    invoke-static {v2, v3, v4, v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->А(Lcom/google/android/material/internal/CheckableImageButton;ZLandroid/content/res/ColorStateList;ZLandroid/graphics/PorterDuff$Mode;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final C(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->С(Z)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->С(Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iput-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 25
    .line 26
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 27
    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    :goto_1
    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->g(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final H(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Lׅ/s21;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getDrawableState()[I

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    array-length v3, v1

    .line 29
    array-length v4, v1

    .line 30
    array-length v5, v2

    .line 31
    add-int/2addr v4, v5

    .line 32
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const/4 v4, 0x0

    .line 37
    array-length v5, v2

    .line 38
    invoke-static {v2, v4, v1, v3, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {p2, v1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    invoke-static {v0}, Lׅ/pl2;->L(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    :goto_0
    return-void
.end method

.method public final O(Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/df0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    iget-boolean v2, v0, Lׅ/df0;->р:Z

    .line 6
    .line 7
    if-ne v2, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lׅ/df0;->А()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz p1, :cond_3

    .line 16
    .line 17
    new-instance v1, Lׅ/e8;

    .line 18
    .line 19
    iget-object v4, v0, Lׅ/df0;->В:Landroid/content/Context;

    .line 20
    .line 21
    invoke-direct {v1, v4, v3}, Lׅ/e8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 25
    .line 26
    const v3, 0x7f0d07e9

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/view/View;->setId(I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 33
    .line 34
    const/4 v3, 0x5

    .line 35
    invoke-virtual {v1, v3}, Landroid/view/View;->setTextAlignment(I)V

    .line 36
    .line 37
    .line 38
    iget-object v1, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 39
    .line 40
    const/4 v3, 0x4

    .line 41
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 47
    .line 48
    .line 49
    iget v1, v0, Lׅ/df0;->О:I

    .line 50
    .line 51
    iput v1, v0, Lׅ/df0;->О:I

    .line 52
    .line 53
    iget-object v3, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 54
    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    invoke-static {v3, v1}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v1, v0, Lׅ/df0;->O:Landroid/content/res/ColorStateList;

    .line 61
    .line 62
    iput-object v1, v0, Lׅ/df0;->O:Landroid/content/res/ColorStateList;

    .line 63
    .line 64
    iget-object v3, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 65
    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    iget-object v1, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Lׅ/df0;->В(Lׅ/e8;I)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-virtual {v0}, Lׅ/df0;->А()V

    .line 80
    .line 81
    .line 82
    iget v4, v0, Lׅ/df0;->x:I

    .line 83
    .line 84
    const/4 v5, 0x2

    .line 85
    if-ne v4, v5, :cond_4

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    iput v5, v0, Lׅ/df0;->y:I

    .line 89
    .line 90
    :cond_4
    iget v5, v0, Lׅ/df0;->y:I

    .line 91
    .line 92
    iget-object v6, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 93
    .line 94
    invoke-virtual {v0, v6, v3}, Lׅ/df0;->y(Lׅ/e8;Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    invoke-virtual {v0, v4, v5, v6}, Lׅ/df0;->у(IIZ)V

    .line 99
    .line 100
    .line 101
    iget-object v4, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 102
    .line 103
    invoke-virtual {v0, v4, v2}, Lׅ/df0;->x(Lׅ/e8;I)V

    .line 104
    .line 105
    .line 106
    iput-object v3, v0, Lׅ/df0;->p:Lׅ/e8;

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 112
    .line 113
    .line 114
    :goto_0
    iput-boolean p1, v0, Lׅ/df0;->р:Z

    .line 115
    .line 116
    return-void
.end method

.method public final P(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->x()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq v0, p1, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 p1, 0x8

    .line 12
    .line 13
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->k()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->b()Z

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final X()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->o:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->C:I

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->c(Lׅ/e8;I)V

    .line 15
    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->f:Landroid/content/res/ColorStateList;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->g:Landroid/content/res/ColorStateList;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 4

    .line 1
    instance-of v0, p1, Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_13

    .line 4
    .line 5
    new-instance p2, Landroid/widget/FrameLayout$LayoutParams;

    .line 6
    .line 7
    invoke-direct {p2, p3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 8
    .line 9
    .line 10
    iget v0, p2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 11
    .line 12
    and-int/lit8 v0, v0, -0x71

    .line 13
    .line 14
    or-int/lit8 v0, v0, 0x10

    .line 15
    .line 16
    iput v0, p2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->e()V

    .line 27
    .line 28
    .line 29
    check-cast p1, Landroid/widget/EditText;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 32
    .line 33
    if-nez p2, :cond_12

    .line 34
    .line 35
    iget p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 36
    .line 37
    const/4 p3, 0x3

    .line 38
    if-eq p2, p3, :cond_0

    .line 39
    .line 40
    instance-of p2, p1, Lcom/google/android/material/textfield/TextInputEditText;

    .line 41
    .line 42
    if-nez p2, :cond_0

    .line 43
    .line 44
    const-string p2, "TextInputLayout"

    .line 45
    .line 46
    const-string p3, "EditText added is not a TextInputEditText. Please switch to using that class instead."

    .line 47
    .line 48
    invoke-static {p2, p3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    :cond_0
    iput-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 52
    .line 53
    iget p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 54
    .line 55
    iput p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->Р:I

    .line 56
    .line 57
    const/4 p3, -0x1

    .line 58
    if-eq p2, p3, :cond_1

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 64
    .line 65
    iput p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->P:I

    .line 66
    .line 67
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    if-eq p2, p3, :cond_2

    .line 72
    .line 73
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 74
    .line 75
    .line 76
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->y()V

    .line 77
    .line 78
    .line 79
    new-instance p2, Lׅ/hf;

    .line 80
    .line 81
    invoke-direct {p2, p0}, Lׅ/hf;-><init>(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 82
    .line 83
    .line 84
    iget-object p3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 85
    .line 86
    if-eqz p3, :cond_3

    .line 87
    .line 88
    invoke-static {p3, p2}, Lׅ/j72;->О(Landroid/view/View;Lׅ/m1;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    iget-object p3, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 98
    .line 99
    iget-object v0, p3, Lׅ/im;->o:Lׅ/s52;

    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    iput-boolean v1, v0, Lׅ/s52;->В:Z

    .line 105
    .line 106
    :cond_4
    iget-object v0, p3, Lׅ/im;->О:Landroid/graphics/Typeface;

    .line 107
    .line 108
    const/4 v2, 0x0

    .line 109
    if-eq v0, p2, :cond_5

    .line 110
    .line 111
    iput-object p2, p3, Lׅ/im;->О:Landroid/graphics/Typeface;

    .line 112
    .line 113
    const/4 v0, 0x1

    .line 114
    goto :goto_0

    .line 115
    :cond_5
    const/4 v0, 0x0

    .line 116
    :goto_0
    iget-object v3, p3, Lׅ/im;->O:Landroid/graphics/Typeface;

    .line 117
    .line 118
    if-eq v3, p2, :cond_6

    .line 119
    .line 120
    iput-object p2, p3, Lׅ/im;->O:Landroid/graphics/Typeface;

    .line 121
    .line 122
    const/4 p2, 0x1

    .line 123
    goto :goto_1

    .line 124
    :cond_6
    const/4 p2, 0x0

    .line 125
    :goto_1
    if-nez v0, :cond_7

    .line 126
    .line 127
    if-eqz p2, :cond_8

    .line 128
    .line 129
    :cond_7
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 130
    .line 131
    .line 132
    :cond_8
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 133
    .line 134
    invoke-virtual {p2}, Landroid/widget/TextView;->getTextSize()F

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    iget v0, p3, Lׅ/im;->y:F

    .line 139
    .line 140
    cmpl-float v0, v0, p2

    .line 141
    .line 142
    if-eqz v0, :cond_9

    .line 143
    .line 144
    iput p2, p3, Lׅ/im;->y:F

    .line 145
    .line 146
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 147
    .line 148
    .line 149
    :cond_9
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 150
    .line 151
    invoke-virtual {p2}, Landroid/widget/TextView;->getGravity()I

    .line 152
    .line 153
    .line 154
    move-result p2

    .line 155
    and-int/lit8 v0, p2, -0x71

    .line 156
    .line 157
    or-int/lit8 v0, v0, 0x30

    .line 158
    .line 159
    iget v3, p3, Lׅ/im;->x:I

    .line 160
    .line 161
    if-eq v3, v0, :cond_a

    .line 162
    .line 163
    iput v0, p3, Lׅ/im;->x:I

    .line 164
    .line 165
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 166
    .line 167
    .line 168
    :cond_a
    iget v0, p3, Lׅ/im;->X:I

    .line 169
    .line 170
    if-eq v0, p2, :cond_b

    .line 171
    .line 172
    iput p2, p3, Lׅ/im;->X:I

    .line 173
    .line 174
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 175
    .line 176
    .line 177
    :cond_b
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 178
    .line 179
    new-instance p3, Lׅ/hl;

    .line 180
    .line 181
    const/4 v0, 0x1

    .line 182
    invoke-direct {p3, v0, p0}, Lׅ/hl;-><init>(ILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 186
    .line 187
    .line 188
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 189
    .line 190
    if-nez p2, :cond_c

    .line 191
    .line 192
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 193
    .line 194
    invoke-virtual {p2}, Landroid/widget/TextView;->getHintTextColors()Landroid/content/res/ColorStateList;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    iput-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 199
    .line 200
    :cond_c
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 201
    .line 202
    if-eqz p2, :cond_e

    .line 203
    .line 204
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 205
    .line 206
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    if-eqz p2, :cond_d

    .line 211
    .line 212
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 213
    .line 214
    invoke-virtual {p2}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iput-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->H:Ljava/lang/CharSequence;

    .line 219
    .line 220
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->о(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 224
    .line 225
    const/4 p3, 0x0

    .line 226
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 227
    .line 228
    .line 229
    :cond_d
    iput-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 230
    .line 231
    :cond_e
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 232
    .line 233
    if-eqz p2, :cond_f

    .line 234
    .line 235
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 236
    .line 237
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 242
    .line 243
    .line 244
    move-result p2

    .line 245
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->с(I)V

    .line 246
    .line 247
    .line 248
    :cond_f
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 249
    .line 250
    .line 251
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 252
    .line 253
    invoke-virtual {p2}, Lׅ/df0;->B()V

    .line 254
    .line 255
    .line 256
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 257
    .line 258
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 259
    .line 260
    .line 261
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 262
    .line 263
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 264
    .line 265
    .line 266
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 267
    .line 268
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 269
    .line 270
    .line 271
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 272
    .line 273
    invoke-virtual {p2}, Landroid/view/View;->bringToFront()V

    .line 274
    .line 275
    .line 276
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->U:Ljava/util/LinkedHashSet;

    .line 277
    .line 278
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result p3

    .line 286
    if-eqz p3, :cond_10

    .line 287
    .line 288
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object p3

    .line 292
    check-cast p3, Lׅ/jl;

    .line 293
    .line 294
    invoke-virtual {p3, p0}, Lׅ/jl;->В(Lcom/google/android/material/textfield/TextInputLayout;)V

    .line 295
    .line 296
    .line 297
    goto :goto_2

    .line 298
    :cond_10
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->h()V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->k()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 305
    .line 306
    .line 307
    move-result p2

    .line 308
    if-nez p2, :cond_11

    .line 309
    .line 310
    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 311
    .line 312
    .line 313
    :cond_11
    invoke-virtual {p0, v2, v1}, Lcom/google/android/material/textfield/TextInputLayout;->f(ZZ)V

    .line 314
    .line 315
    .line 316
    return-void

    .line 317
    :cond_12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 318
    .line 319
    const-string p2, "We already have an EditText, can only have one"

    .line 320
    .line 321
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw p1

    .line 325
    :cond_13
    invoke-super {p0, p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 326
    .line 327
    .line 328
    return-void
.end method

.method public final b()Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x2

    .line 15
    const/4 v4, 0x3

    .line 16
    const/4 v5, 0x1

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    .line 20
    .line 21
    if-eqz v0, :cond_4

    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-lez v6, :cond_4

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 36
    .line 37
    invoke-virtual {v6}, Landroid/view/View;->getPaddingLeft()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    sub-int/2addr v0, v6

    .line 42
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 43
    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->T:I

    .line 47
    .line 48
    if-eq v6, v0, :cond_3

    .line 49
    .line 50
    :cond_2
    new-instance v6, Landroid/graphics/drawable/ColorDrawable;

    .line 51
    .line 52
    invoke-direct {v6}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 56
    .line 57
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->T:I

    .line 58
    .line 59
    invoke-virtual {v6, v1, v1, v0, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 60
    .line 61
    .line 62
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    aget-object v6, v0, v1

    .line 69
    .line 70
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 71
    .line 72
    if-eq v6, v7, :cond_5

    .line 73
    .line 74
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 75
    .line 76
    aget-object v8, v0, v5

    .line 77
    .line 78
    aget-object v9, v0, v3

    .line 79
    .line 80
    aget-object v0, v0, v4

    .line 81
    .line 82
    invoke-virtual {v6, v7, v8, v9, v0}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 87
    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 97
    .line 98
    aget-object v7, v0, v5

    .line 99
    .line 100
    aget-object v8, v0, v3

    .line 101
    .line 102
    aget-object v0, v0, v4

    .line 103
    .line 104
    invoke-virtual {v6, v2, v7, v8, v0}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 105
    .line 106
    .line 107
    iput-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->S:Landroid/graphics/drawable/ColorDrawable;

    .line 108
    .line 109
    :goto_0
    const/4 v0, 0x1

    .line 110
    goto :goto_1

    .line 111
    :cond_5
    const/4 v0, 0x0

    .line 112
    :goto_1
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 113
    .line 114
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_7

    .line 119
    .line 120
    iget v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 121
    .line 122
    if-eqz v7, :cond_6

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->x()Z

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    if-nez v7, :cond_7

    .line 129
    .line 130
    :cond_6
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->j:Ljava/lang/CharSequence;

    .line 131
    .line 132
    if-eqz v7, :cond_d

    .line 133
    .line 134
    :cond_7
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 135
    .line 136
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-lez v7, :cond_d

    .line 141
    .line 142
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/e8;

    .line 143
    .line 144
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 149
    .line 150
    invoke-virtual {v8}, Landroid/view/View;->getPaddingRight()I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    sub-int/2addr v7, v8

    .line 155
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    if-nez v8, :cond_8

    .line 160
    .line 161
    move-object v2, v6

    .line 162
    goto :goto_2

    .line 163
    :cond_8
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 164
    .line 165
    if-eqz v6, :cond_9

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->x()Z

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_9

    .line 172
    .line 173
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 174
    .line 175
    :cond_9
    :goto_2
    if-eqz v2, :cond_a

    .line 176
    .line 177
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    add-int/2addr v6, v7

    .line 182
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 187
    .line 188
    invoke-virtual {v2}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    add-int v7, v2, v6

    .line 193
    .line 194
    :cond_a
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 195
    .line 196
    invoke-virtual {v2}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 201
    .line 202
    if-eqz v6, :cond_b

    .line 203
    .line 204
    iget v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->h0:I

    .line 205
    .line 206
    if-eq v8, v7, :cond_b

    .line 207
    .line 208
    iput v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->h0:I

    .line 209
    .line 210
    invoke-virtual {v6, v1, v1, v7, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 211
    .line 212
    .line 213
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 214
    .line 215
    aget-object v1, v2, v1

    .line 216
    .line 217
    aget-object v3, v2, v5

    .line 218
    .line 219
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 220
    .line 221
    aget-object v2, v2, v4

    .line 222
    .line 223
    invoke-virtual {v0, v1, v3, v6, v2}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 224
    .line 225
    .line 226
    return v5

    .line 227
    :cond_b
    if-nez v6, :cond_c

    .line 228
    .line 229
    new-instance v6, Landroid/graphics/drawable/ColorDrawable;

    .line 230
    .line 231
    invoke-direct {v6}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 232
    .line 233
    .line 234
    iput-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 235
    .line 236
    iput v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->h0:I

    .line 237
    .line 238
    invoke-virtual {v6, v1, v1, v7, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 239
    .line 240
    .line 241
    :cond_c
    aget-object v3, v2, v3

    .line 242
    .line 243
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 244
    .line 245
    if-eq v3, v6, :cond_f

    .line 246
    .line 247
    iput-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->i0:Landroid/graphics/drawable/Drawable;

    .line 248
    .line 249
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 250
    .line 251
    aget-object v1, v2, v1

    .line 252
    .line 253
    aget-object v3, v2, v5

    .line 254
    .line 255
    aget-object v2, v2, v4

    .line 256
    .line 257
    invoke-virtual {v0, v1, v3, v6, v2}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 258
    .line 259
    .line 260
    return v5

    .line 261
    :cond_d
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 262
    .line 263
    if-eqz v6, :cond_f

    .line 264
    .line 265
    iget-object v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 266
    .line 267
    invoke-virtual {v6}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    aget-object v3, v6, v3

    .line 272
    .line 273
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 274
    .line 275
    if-ne v3, v7, :cond_e

    .line 276
    .line 277
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 278
    .line 279
    aget-object v1, v6, v1

    .line 280
    .line 281
    aget-object v3, v6, v5

    .line 282
    .line 283
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->i0:Landroid/graphics/drawable/Drawable;

    .line 284
    .line 285
    aget-object v4, v6, v4

    .line 286
    .line 287
    invoke-virtual {v0, v1, v3, v7, v4}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 288
    .line 289
    .line 290
    goto :goto_3

    .line 291
    :cond_e
    move v5, v0

    .line 292
    :goto_3
    iput-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->g0:Landroid/graphics/drawable/ColorDrawable;

    .line 293
    .line 294
    return v5

    .line 295
    :cond_f
    return v0
.end method

.method public final c(Lׅ/e8;I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p1, p2}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    .line 2
    .line 3
    .line 4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v0, 0x17

    .line 7
    .line 8
    if-lt p2, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 15
    .line 16
    .line 17
    move-result p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    const v0, -0xff01

    .line 19
    .line 20
    .line 21
    if-ne p2, v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void

    .line 25
    :catch_0
    :goto_0
    const p2, 0x7f0e07f5

    .line 26
    .line 27
    .line 28
    invoke-static {p1, p2}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const v0, 0x7f0a0077

    .line 36
    .line 37
    .line 38
    invoke-static {p2, v0}, Lׅ/t8;->B(Landroid/content/Context;I)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    sget-object v1, Lׅ/aw;->В:[I

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/df0;->х()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    iget-object v1, v1, Lׅ/df0;->K:Lׅ/e8;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v1, -0x1

    .line 41
    :goto_0
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 42
    .line 43
    invoke-static {v1, v2}, Lׅ/z6;->А(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 52
    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 56
    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    invoke-virtual {v1}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 64
    .line 65
    invoke-static {v1, v2}, Lׅ/z6;->А(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_4
    invoke-static {v0}, Lׅ/pl2;->К(Landroid/graphics/drawable/Drawable;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/view/View;->refreshDrawableState()V

    .line 79
    .line 80
    .line 81
    :cond_5
    :goto_1
    return-void
.end method

.method public final dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->H:Ljava/lang/CharSequence;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 15
    .line 16
    iput-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/widget/TextView;->getHint()Ljava/lang/CharSequence;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->H:Ljava/lang/CharSequence;

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    :try_start_0
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    iput-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    iput-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->n:Z

    .line 47
    .line 48
    throw p1

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroid/widget/LinearLayout;->getAutofillId()Landroid/view/autofill/AutofillId;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1, v0}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1, p2}, Landroid/widget/LinearLayout;->onProvideAutofillStructure(Landroid/view/ViewStructure;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1, p2}, Landroid/widget/LinearLayout;->onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {p1, v1}, Landroid/view/ViewStructure;->setChildCount(I)V

    .line 69
    .line 70
    .line 71
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-ge v2, v1, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1, v2}, Landroid/view/ViewStructure;->newChild(I)Landroid/view/ViewStructure;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v1, v3, p2}, Landroid/view/View;->dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V

    .line 86
    .line 87
    .line 88
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 89
    .line 90
    if-ne v1, v4, :cond_2

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->X()Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v3, v1}, Landroid/view/ViewStructure;->setHint(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    return-void
.end method

.method public final dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->C0:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->dispatchRestoreInstanceState(Landroid/util/SparseArray;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->C0:Z

    .line 9
    .line 10
    return-void
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, v0, Lׅ/im;->С:Ljava/lang/CharSequence;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-boolean v2, v0, Lׅ/im;->B:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iget-object v2, v0, Lׅ/im;->q:Landroid/text/StaticLayout;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {v2, v3}, Landroid/text/Layout;->getLineLeft(I)F

    .line 29
    .line 30
    .line 31
    iget-object v2, v0, Lׅ/im;->f:Landroid/text/TextPaint;

    .line 32
    .line 33
    iget v3, v0, Lׅ/im;->b:F

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 36
    .line 37
    .line 38
    iget v2, v0, Lׅ/im;->р:F

    .line 39
    .line 40
    iget v3, v0, Lׅ/im;->p:F

    .line 41
    .line 42
    iget v4, v0, Lׅ/im;->a:F

    .line 43
    .line 44
    const/high16 v5, 0x3f800000    # 1.0f

    .line 45
    .line 46
    cmpl-float v5, v4, v5

    .line 47
    .line 48
    if-eqz v5, :cond_0

    .line 49
    .line 50
    invoke-virtual {p1, v4, v4, v2, v3}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 54
    .line 55
    .line 56
    iget-object v0, v0, Lׅ/im;->q:Landroid/text/StaticLayout;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/sp0;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget v1, v0, Landroid/graphics/Rect;->bottom:I

    .line 73
    .line 74
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 75
    .line 76
    sub-int/2addr v1, v2

    .line 77
    iput v1, v0, Landroid/graphics/Rect;->top:I

    .line 78
    .line 79
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/sp0;

    .line 80
    .line 81
    invoke-virtual {v0, p1}, Lׅ/sp0;->draw(Landroid/graphics/Canvas;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void
.end method

.method public final drawableStateChanged()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B0:Z

    .line 8
    .line 9
    invoke-super {p0}, Landroid/widget/LinearLayout;->drawableStateChanged()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 18
    .line 19
    if-eqz v3, :cond_3

    .line 20
    .line 21
    iput-object v1, v3, Lׅ/im;->d:[I

    .line 22
    .line 23
    iget-object v1, v3, Lׅ/im;->K:Landroid/content/res/ColorStateList;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    :cond_1
    iget-object v1, v3, Lׅ/im;->К:Landroid/content/res/ColorStateList;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->isStateful()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    :cond_2
    invoke-virtual {v3}, Lׅ/im;->X()V

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    const/4 v1, 0x0

    .line 49
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 50
    .line 51
    if-eqz v3, :cond_5

    .line 52
    .line 53
    sget-object v3, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    const/4 v0, 0x0

    .line 69
    :goto_1
    invoke-virtual {p0, v0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->f(ZZ)V

    .line 70
    .line 71
    .line 72
    :cond_5
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 76
    .line 77
    .line 78
    if-eqz v1, :cond_6

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 81
    .line 82
    .line 83
    :cond_6
    iput-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->B0:Z

    .line 84
    .line 85
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->A()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget v3, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 19
    .line 20
    if-eq v2, v3, :cond_0

    .line 21
    .line 22
    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final f(ZZ)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 25
    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/view/View;->hasFocus()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v4, 0x0

    .line 37
    :goto_1
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 38
    .line 39
    invoke-virtual {v5}, Lׅ/df0;->х()Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 46
    .line 47
    if-eqz v7, :cond_2

    .line 48
    .line 49
    invoke-virtual {v8, v7}, Lׅ/im;->x(Landroid/content/res/ColorStateList;)V

    .line 50
    .line 51
    .line 52
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 53
    .line 54
    iget-object v9, v8, Lׅ/im;->К:Landroid/content/res/ColorStateList;

    .line 55
    .line 56
    if-eq v9, v7, :cond_2

    .line 57
    .line 58
    iput-object v7, v8, Lׅ/im;->К:Landroid/content/res/ColorStateList;

    .line 59
    .line 60
    invoke-virtual {v8}, Lׅ/im;->X()V

    .line 61
    .line 62
    .line 63
    :cond_2
    const/4 v7, 0x0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l0:Landroid/content/res/ColorStateList;

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    const v5, -0x101009e

    .line 71
    .line 72
    .line 73
    filled-new-array {v5}, [I

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    iget v6, p0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 78
    .line 79
    invoke-virtual {v0, v5, v6}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 85
    .line 86
    :goto_2
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v8, v5}, Lׅ/im;->x(Landroid/content/res/ColorStateList;)V

    .line 91
    .line 92
    .line 93
    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iget-object v5, v8, Lׅ/im;->К:Landroid/content/res/ColorStateList;

    .line 98
    .line 99
    if-eq v5, v0, :cond_8

    .line 100
    .line 101
    iput-object v0, v8, Lׅ/im;->К:Landroid/content/res/ColorStateList;

    .line 102
    .line 103
    invoke-virtual {v8}, Lׅ/im;->X()V

    .line 104
    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_4
    if-eqz v6, :cond_6

    .line 108
    .line 109
    iget-object v0, v5, Lׅ/df0;->K:Lׅ/e8;

    .line 110
    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    invoke-virtual {v0}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    goto :goto_3

    .line 118
    :cond_5
    move-object v0, v7

    .line 119
    :goto_3
    invoke-virtual {v8, v0}, Lׅ/im;->x(Landroid/content/res/ColorStateList;)V

    .line 120
    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_6
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 124
    .line 125
    if-eqz v0, :cond_7

    .line 126
    .line 127
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 128
    .line 129
    if-eqz v0, :cond_7

    .line 130
    .line 131
    invoke-virtual {v0}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v8, v0}, Lׅ/im;->x(Landroid/content/res/ColorStateList;)V

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_7
    if-eqz v4, :cond_8

    .line 140
    .line 141
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m0:Landroid/content/res/ColorStateList;

    .line 142
    .line 143
    if-eqz v0, :cond_8

    .line 144
    .line 145
    invoke-virtual {v8, v0}, Lׅ/im;->x(Landroid/content/res/ColorStateList;)V

    .line 146
    .line 147
    .line 148
    :cond_8
    :goto_4
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->z0:Z

    .line 149
    .line 150
    if-nez v1, :cond_f

    .line 151
    .line 152
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->y0:Z

    .line 153
    .line 154
    if-eqz v1, :cond_f

    .line 155
    .line 156
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_9

    .line 161
    .line 162
    if-eqz v4, :cond_9

    .line 163
    .line 164
    goto :goto_6

    .line 165
    :cond_9
    if-nez p2, :cond_a

    .line 166
    .line 167
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 168
    .line 169
    if-nez p2, :cond_10

    .line 170
    .line 171
    :cond_a
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 172
    .line 173
    if-eqz p2, :cond_b

    .line 174
    .line 175
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    if-eqz p2, :cond_b

    .line 180
    .line 181
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 182
    .line 183
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 184
    .line 185
    .line 186
    :cond_b
    const/4 p2, 0x0

    .line 187
    if-eqz p1, :cond_c

    .line 188
    .line 189
    if-eqz v0, :cond_c

    .line 190
    .line 191
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->В(F)V

    .line 192
    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_c
    invoke-virtual {v8, p2}, Lׅ/im;->y(F)V

    .line 196
    .line 197
    .line 198
    :goto_5
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_d

    .line 203
    .line 204
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 205
    .line 206
    check-cast p1, Lׅ/eq;

    .line 207
    .line 208
    iget-object p1, p1, Lׅ/eq;->g:Landroid/graphics/RectF;

    .line 209
    .line 210
    invoke-virtual {p1}, Landroid/graphics/RectF;->isEmpty()Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-nez p1, :cond_d

    .line 215
    .line 216
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_d

    .line 221
    .line 222
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 223
    .line 224
    check-cast p1, Lׅ/eq;

    .line 225
    .line 226
    invoke-virtual {p1, p2, p2, p2, p2}, Lׅ/eq;->Р(FFFF)V

    .line 227
    .line 228
    .line 229
    :cond_d
    iput-boolean v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 230
    .line 231
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 232
    .line 233
    if-eqz p1, :cond_e

    .line 234
    .line 235
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 236
    .line 237
    if-eqz p2, :cond_e

    .line 238
    .line 239
    invoke-virtual {p1, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 243
    .line 244
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->e:Lׅ/u20;

    .line 245
    .line 246
    invoke-static {p1, p2}, Lׅ/m32;->В(Landroid/view/ViewGroup;Lׅ/d32;)V

    .line 247
    .line 248
    .line 249
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 250
    .line 251
    const/4 p2, 0x4

    .line 252
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 253
    .line 254
    .line 255
    :cond_e
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->i()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->l()V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_f
    :goto_6
    if-nez p2, :cond_11

    .line 263
    .line 264
    iget-boolean p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 265
    .line 266
    if-eqz p2, :cond_10

    .line 267
    .line 268
    goto :goto_7

    .line 269
    :cond_10
    return-void

    .line 270
    :cond_11
    :goto_7
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 271
    .line 272
    if-eqz p2, :cond_12

    .line 273
    .line 274
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 275
    .line 276
    .line 277
    move-result p2

    .line 278
    if-eqz p2, :cond_12

    .line 279
    .line 280
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 281
    .line 282
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 283
    .line 284
    .line 285
    :cond_12
    const/high16 p2, 0x3f800000    # 1.0f

    .line 286
    .line 287
    if-eqz p1, :cond_13

    .line 288
    .line 289
    if-eqz v0, :cond_13

    .line 290
    .line 291
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/TextInputLayout;->В(F)V

    .line 292
    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_13
    invoke-virtual {v8, p2}, Lׅ/im;->y(F)V

    .line 296
    .line 297
    .line 298
    :goto_8
    iput-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 299
    .line 300
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    if-eqz p1, :cond_14

    .line 305
    .line 306
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->у()V

    .line 307
    .line 308
    .line 309
    :cond_14
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 310
    .line 311
    if-nez p1, :cond_15

    .line 312
    .line 313
    goto :goto_9

    .line 314
    :cond_15
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    :goto_9
    invoke-virtual {p0, v2}, Lcom/google/android/material/textfield/TextInputLayout;->g(I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->i()V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->l()V

    .line 329
    .line 330
    .line 331
    return-void
.end method

.method public final g(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->d:Lׅ/u20;

    .line 23
    .line 24
    invoke-static {v0, p1}, Lׅ/m32;->В(Landroid/view/ViewGroup;Lׅ/d32;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    iget-boolean v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->e:Lׅ/u20;

    .line 52
    .line 53
    invoke-static {v0, p1}, Lׅ/m32;->В(Landroid/view/ViewGroup;Lׅ/d32;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 57
    .line 58
    const/4 v0, 0x4

    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method

.method public final getBaseline()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getBaseline()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v0

    .line 14
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->A()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    add-int/2addr v0, v1

    .line 19
    return v0

    .line 20
    :cond_0
    invoke-super {p0}, Landroid/widget/LinearLayout;->getBaseline()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    return v0
.end method

.method public final h()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 17
    .line 18
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const v3, 0x7f0b02c9

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 46
    .line 47
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    sget-object v4, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 52
    .line 53
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/e8;

    .line 54
    .line 55
    invoke-virtual {v4, v0, v1, v2, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 v0, 0x8

    .line 12
    .line 13
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/e8;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->b()Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final j(ZZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0x1010367

    .line 8
    .line 9
    .line 10
    const v2, 0x101009e

    .line 11
    .line 12
    .line 13
    filled-new-array {v1, v2}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 18
    .line 19
    invoke-virtual {v3, v1, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const v3, 0x10102fe

    .line 24
    .line 25
    .line 26
    filled-new-array {v3, v2}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 31
    .line 32
    invoke-virtual {v3, v2, v0}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iput v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    if-eqz p2, :cond_1

    .line 42
    .line 43
    iput v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 47
    .line 48
    return-void
.end method

.method public final k()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->x()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 22
    .line 23
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getPaddingEnd()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 31
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const v2, 0x7f0b02c9

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 47
    .line 48
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 53
    .line 54
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    sget-object v4, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 59
    .line 60
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/e8;

    .line 61
    .line 62
    invoke-virtual {v4, v1, v2, v0, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final l()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->k:Lׅ/e8;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->j:Ljava/lang/CharSequence;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iget-boolean v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-eqz v2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/16 v3, 0x8

    .line 23
    .line 24
    :goto_1
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eq v1, v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/lz;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v2}, Lׅ/lz;->А(Z)V

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->b()Z

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final m()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 2
    .line 3
    if-eqz v0, :cond_1f

    .line 4
    .line 5
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_c

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/view/View;->hasFocus()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v1, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    :goto_0
    const/4 v1, 0x1

    .line 33
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->isHovered()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_4

    .line 38
    .line 39
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 40
    .line 41
    if-eqz v4, :cond_3

    .line 42
    .line 43
    invoke-virtual {v4}, Landroid/view/View;->isHovered()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    const/4 v4, 0x0

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    :goto_2
    const/4 v4, 0x1

    .line 53
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    const/4 v6, -0x1

    .line 58
    iget-object v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 59
    .line 60
    if-nez v5, :cond_5

    .line 61
    .line 62
    iget v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->v0:I

    .line 63
    .line 64
    iput v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_5
    invoke-virtual {v7}, Lׅ/df0;->х()Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->q0:Landroid/content/res/ColorStateList;

    .line 72
    .line 73
    if-eqz v5, :cond_8

    .line 74
    .line 75
    if-eqz v8, :cond_6

    .line 76
    .line 77
    invoke-virtual {p0, v1, v4}, Lcom/google/android/material/textfield/TextInputLayout;->j(ZZ)V

    .line 78
    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_6
    iget-object v5, v7, Lׅ/df0;->K:Lׅ/e8;

    .line 82
    .line 83
    if-eqz v5, :cond_7

    .line 84
    .line 85
    invoke-virtual {v5}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    goto :goto_4

    .line 90
    :cond_7
    const/4 v5, -0x1

    .line 91
    :goto_4
    iput v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_8
    iget-boolean v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 95
    .line 96
    if-eqz v5, :cond_a

    .line 97
    .line 98
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 99
    .line 100
    if-eqz v5, :cond_a

    .line 101
    .line 102
    if-eqz v8, :cond_9

    .line 103
    .line 104
    invoke-virtual {p0, v1, v4}, Lcom/google/android/material/textfield/TextInputLayout;->j(ZZ)V

    .line 105
    .line 106
    .line 107
    goto :goto_5

    .line 108
    :cond_9
    invoke-virtual {v5}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    iput v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_a
    if-eqz v1, :cond_b

    .line 116
    .line 117
    iget v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->p0:I

    .line 118
    .line 119
    iput v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_b
    if-eqz v4, :cond_c

    .line 123
    .line 124
    iget v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->o0:I

    .line 125
    .line 126
    iput v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_c
    iget v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->n0:I

    .line 130
    .line 131
    iput v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 132
    .line 133
    :goto_5
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 134
    .line 135
    invoke-virtual {v5}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    if-eqz v8, :cond_d

    .line 140
    .line 141
    iget-boolean v8, v7, Lׅ/df0;->К:Z

    .line 142
    .line 143
    if-eqz v8, :cond_d

    .line 144
    .line 145
    invoke-virtual {v7}, Lׅ/df0;->х()Z

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    if-eqz v8, :cond_d

    .line 150
    .line 151
    const/4 v8, 0x1

    .line 152
    goto :goto_6

    .line 153
    :cond_d
    const/4 v8, 0x0

    .line 154
    :goto_6
    invoke-virtual {p0, v8}, Lcom/google/android/material/textfield/TextInputLayout;->p(Z)V

    .line 155
    .line 156
    .line 157
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->k0:Landroid/content/res/ColorStateList;

    .line 158
    .line 159
    invoke-virtual {p0, v5, v8}, Lcom/google/android/material/textfield/TextInputLayout;->K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 160
    .line 161
    .line 162
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->L:Lcom/google/android/material/internal/CheckableImageButton;

    .line 163
    .line 164
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->M:Landroid/content/res/ColorStateList;

    .line 165
    .line 166
    invoke-virtual {p0, v5, v8}, Lcom/google/android/material/textfield/TextInputLayout;->K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 167
    .line 168
    .line 169
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->c0:Landroid/content/res/ColorStateList;

    .line 170
    .line 171
    iget-object v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 172
    .line 173
    invoke-virtual {p0, v8, v5}, Lcom/google/android/material/textfield/TextInputLayout;->K(Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/lz;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    instance-of v5, v5, Lׅ/ww;

    .line 184
    .line 185
    if-eqz v5, :cond_10

    .line 186
    .line 187
    invoke-virtual {v7}, Lׅ/df0;->х()Z

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    if-eqz v5, :cond_f

    .line 192
    .line 193
    invoke-virtual {v8}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    if-eqz v5, :cond_f

    .line 198
    .line 199
    invoke-virtual {v8}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-static {v5}, Lׅ/pl2;->L(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    iget-object v7, v7, Lׅ/df0;->K:Lׅ/e8;

    .line 212
    .line 213
    if-eqz v7, :cond_e

    .line 214
    .line 215
    invoke-virtual {v7}, Landroid/widget/TextView;->getCurrentTextColor()I

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    goto :goto_7

    .line 220
    :cond_e
    const/4 v7, -0x1

    .line 221
    :goto_7
    invoke-virtual {v5, v7}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v8, v5}, Lׅ/b7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 225
    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_f
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 229
    .line 230
    .line 231
    :cond_10
    :goto_8
    iget v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 232
    .line 233
    if-eqz v1, :cond_11

    .line 234
    .line 235
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 236
    .line 237
    .line 238
    move-result v7

    .line 239
    if-eqz v7, :cond_11

    .line 240
    .line 241
    iget v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->D:I

    .line 242
    .line 243
    iput v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 244
    .line 245
    goto :goto_9

    .line 246
    :cond_11
    iget v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->z:I

    .line 247
    .line 248
    iput v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 249
    .line 250
    :goto_9
    iget v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 251
    .line 252
    const/4 v8, 0x2

    .line 253
    if-eq v7, v5, :cond_13

    .line 254
    .line 255
    if-ne v0, v8, :cond_13

    .line 256
    .line 257
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    if-eqz v5, :cond_13

    .line 262
    .line 263
    iget-boolean v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 264
    .line 265
    if-nez v5, :cond_13

    .line 266
    .line 267
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    if-eqz v5, :cond_12

    .line 272
    .line 273
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 274
    .line 275
    check-cast v5, Lׅ/eq;

    .line 276
    .line 277
    const/4 v7, 0x0

    .line 278
    invoke-virtual {v5, v7, v7, v7, v7}, Lׅ/eq;->Р(FFFF)V

    .line 279
    .line 280
    .line 281
    :cond_12
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->у()V

    .line 282
    .line 283
    .line 284
    :cond_13
    if-ne v0, v3, :cond_17

    .line 285
    .line 286
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 287
    .line 288
    .line 289
    move-result v5

    .line 290
    if-nez v5, :cond_14

    .line 291
    .line 292
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->s0:I

    .line 293
    .line 294
    iput v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 295
    .line 296
    goto :goto_a

    .line 297
    :cond_14
    if-eqz v4, :cond_15

    .line 298
    .line 299
    if-nez v1, :cond_15

    .line 300
    .line 301
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->u0:I

    .line 302
    .line 303
    iput v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 304
    .line 305
    goto :goto_a

    .line 306
    :cond_15
    if-eqz v1, :cond_16

    .line 307
    .line 308
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->t0:I

    .line 309
    .line 310
    iput v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 311
    .line 312
    goto :goto_a

    .line 313
    :cond_16
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->r0:I

    .line 314
    .line 315
    iput v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 316
    .line 317
    :cond_17
    :goto_a
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 318
    .line 319
    if-nez v1, :cond_18

    .line 320
    .line 321
    goto/16 :goto_c

    .line 322
    .line 323
    :cond_18
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/at1;

    .line 324
    .line 325
    invoke-virtual {v1, v4}, Lׅ/sp0;->В(Lׅ/at1;)V

    .line 326
    .line 327
    .line 328
    if-ne v0, v8, :cond_19

    .line 329
    .line 330
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 331
    .line 332
    if-le v1, v6, :cond_19

    .line 333
    .line 334
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 335
    .line 336
    if-eqz v4, :cond_19

    .line 337
    .line 338
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 339
    .line 340
    int-to-float v1, v1

    .line 341
    iget-object v7, v5, Lׅ/sp0;->B:Lׅ/rp0;

    .line 342
    .line 343
    iput v1, v7, Lׅ/rp0;->у:F

    .line 344
    .line 345
    invoke-virtual {v5}, Lׅ/sp0;->invalidateSelf()V

    .line 346
    .line 347
    .line 348
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    iget-object v4, v5, Lׅ/sp0;->B:Lׅ/rp0;

    .line 353
    .line 354
    iget-object v7, v4, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 355
    .line 356
    if-eq v7, v1, :cond_19

    .line 357
    .line 358
    iput-object v1, v4, Lׅ/rp0;->A:Landroid/content/res/ColorStateList;

    .line 359
    .line 360
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    invoke-virtual {v5, v1}, Lׅ/sp0;->onStateChange([I)Z

    .line 365
    .line 366
    .line 367
    :cond_19
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 368
    .line 369
    if-ne v0, v3, :cond_1b

    .line 370
    .line 371
    const v0, 0x7f0109a9

    .line 372
    .line 373
    .line 374
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-static {v1, v0}, Lׅ/vp0;->Q(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    if-eqz v0, :cond_1a

    .line 383
    .line 384
    iget v2, v0, Landroid/util/TypedValue;->data:I

    .line 385
    .line 386
    :cond_1a
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 387
    .line 388
    invoke-static {v0, v2}, Lׅ/pm;->Х(II)I

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    :cond_1b
    iput v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 393
    .line 394
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 395
    .line 396
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-virtual {v0, v1}, Lׅ/sp0;->у(Landroid/content/res/ColorStateList;)V

    .line 401
    .line 402
    .line 403
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 404
    .line 405
    const/4 v1, 0x3

    .line 406
    if-ne v0, v1, :cond_1c

    .line 407
    .line 408
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 409
    .line 410
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 415
    .line 416
    .line 417
    :cond_1c
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/sp0;

    .line 418
    .line 419
    if-nez v0, :cond_1d

    .line 420
    .line 421
    goto :goto_b

    .line 422
    :cond_1d
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 423
    .line 424
    if-le v1, v6, :cond_1e

    .line 425
    .line 426
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->E:I

    .line 427
    .line 428
    if-eqz v1, :cond_1e

    .line 429
    .line 430
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-virtual {v0, v1}, Lׅ/sp0;->у(Landroid/content/res/ColorStateList;)V

    .line 435
    .line 436
    .line 437
    :cond_1e
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 438
    .line 439
    .line 440
    :goto_b
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 441
    .line 442
    .line 443
    :cond_1f
    :goto_c
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 7

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/LinearLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 6
    .line 7
    if-eqz p2, :cond_13

    .line 8
    .line 9
    sget-object p3, Lׅ/at;->В:Ljava/lang/ThreadLocal;

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    iget-object p5, p1, Lcom/google/android/material/textfield/TextInputLayout;->G:Landroid/graphics/Rect;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p5, v0, v0, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 23
    .line 24
    .line 25
    sget-object p3, Lׅ/at;->В:Ljava/lang/ThreadLocal;

    .line 26
    .line 27
    invoke-virtual {p3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    check-cast p4, Landroid/graphics/Matrix;

    .line 32
    .line 33
    if-nez p4, :cond_0

    .line 34
    .line 35
    new-instance p4, Landroid/graphics/Matrix;

    .line 36
    .line 37
    invoke-direct {p4}, Landroid/graphics/Matrix;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p4}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p4}, Landroid/graphics/Matrix;->reset()V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-static {p0, p2, p4}, Lׅ/at;->В(Lcom/google/android/material/textfield/TextInputLayout;Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 48
    .line 49
    .line 50
    sget-object p2, Lׅ/at;->B:Ljava/lang/ThreadLocal;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    check-cast p3, Landroid/graphics/RectF;

    .line 57
    .line 58
    if-nez p3, :cond_1

    .line 59
    .line 60
    new-instance p3, Landroid/graphics/RectF;

    .line 61
    .line 62
    invoke-direct {p3}, Landroid/graphics/RectF;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p3}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-virtual {p3, p5}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p4, p3}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 72
    .line 73
    .line 74
    iget p2, p3, Landroid/graphics/RectF;->left:F

    .line 75
    .line 76
    const/high16 p4, 0x3f000000    # 0.5f

    .line 77
    .line 78
    add-float/2addr p2, p4

    .line 79
    float-to-int p2, p2

    .line 80
    iget v1, p3, Landroid/graphics/RectF;->top:F

    .line 81
    .line 82
    add-float/2addr v1, p4

    .line 83
    float-to-int v1, v1

    .line 84
    iget v2, p3, Landroid/graphics/RectF;->right:F

    .line 85
    .line 86
    add-float/2addr v2, p4

    .line 87
    float-to-int v2, v2

    .line 88
    iget p3, p3, Landroid/graphics/RectF;->bottom:F

    .line 89
    .line 90
    add-float/2addr p3, p4

    .line 91
    float-to-int p3, p3

    .line 92
    invoke-virtual {p5, p2, v1, v2, p3}, Landroid/graphics/Rect;->set(IIII)V

    .line 93
    .line 94
    .line 95
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/sp0;

    .line 96
    .line 97
    if-eqz p2, :cond_2

    .line 98
    .line 99
    iget p3, p5, Landroid/graphics/Rect;->bottom:I

    .line 100
    .line 101
    iget p4, p1, Lcom/google/android/material/textfield/TextInputLayout;->D:I

    .line 102
    .line 103
    sub-int p4, p3, p4

    .line 104
    .line 105
    iget v1, p5, Landroid/graphics/Rect;->left:I

    .line 106
    .line 107
    iget v2, p5, Landroid/graphics/Rect;->right:I

    .line 108
    .line 109
    invoke-virtual {p2, v1, p4, v2, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 110
    .line 111
    .line 112
    :cond_2
    iget-boolean p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 113
    .line 114
    if-eqz p2, :cond_13

    .line 115
    .line 116
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 117
    .line 118
    invoke-virtual {p2}, Landroid/widget/TextView;->getTextSize()F

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    iget-object p3, p1, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 123
    .line 124
    iget p4, p3, Lׅ/im;->y:F

    .line 125
    .line 126
    cmpl-float p4, p4, p2

    .line 127
    .line 128
    if-eqz p4, :cond_3

    .line 129
    .line 130
    iput p2, p3, Lׅ/im;->y:F

    .line 131
    .line 132
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 133
    .line 134
    .line 135
    :cond_3
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 136
    .line 137
    invoke-virtual {p2}, Landroid/widget/TextView;->getGravity()I

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    and-int/lit8 p4, p2, -0x71

    .line 142
    .line 143
    or-int/lit8 p4, p4, 0x30

    .line 144
    .line 145
    iget v1, p3, Lׅ/im;->x:I

    .line 146
    .line 147
    if-eq v1, p4, :cond_4

    .line 148
    .line 149
    iput p4, p3, Lׅ/im;->x:I

    .line 150
    .line 151
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 152
    .line 153
    .line 154
    :cond_4
    iget p4, p3, Lׅ/im;->X:I

    .line 155
    .line 156
    if-eq p4, p2, :cond_5

    .line 157
    .line 158
    iput p2, p3, Lׅ/im;->X:I

    .line 159
    .line 160
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 161
    .line 162
    .line 163
    :cond_5
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 164
    .line 165
    if-eqz p2, :cond_12

    .line 166
    .line 167
    sget-object p2, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 168
    .line 169
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    const/4 p4, 0x1

    .line 174
    if-ne p2, p4, :cond_6

    .line 175
    .line 176
    const/4 v0, 0x1

    .line 177
    :cond_6
    iget p2, p5, Landroid/graphics/Rect;->bottom:I

    .line 178
    .line 179
    iget-object v1, p1, Lcom/google/android/material/textfield/TextInputLayout;->I:Landroid/graphics/Rect;

    .line 180
    .line 181
    iput p2, v1, Landroid/graphics/Rect;->bottom:I

    .line 182
    .line 183
    iget p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 184
    .line 185
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->h:Ljava/lang/CharSequence;

    .line 186
    .line 187
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->i:Lׅ/e8;

    .line 188
    .line 189
    if-eq p2, p4, :cond_a

    .line 190
    .line 191
    const/4 v4, 0x2

    .line 192
    if-eq p2, v4, :cond_9

    .line 193
    .line 194
    iget v4, p5, Landroid/graphics/Rect;->left:I

    .line 195
    .line 196
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 197
    .line 198
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    add-int/2addr v5, v4

    .line 203
    if-eqz v2, :cond_7

    .line 204
    .line 205
    if-nez v0, :cond_7

    .line 206
    .line 207
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    sub-int/2addr v5, v4

    .line 212
    invoke-virtual {v3}, Landroid/view/View;->getPaddingLeft()I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    add-int/2addr v5, v4

    .line 217
    :cond_7
    iput v5, v1, Landroid/graphics/Rect;->left:I

    .line 218
    .line 219
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    iput v4, v1, Landroid/graphics/Rect;->top:I

    .line 224
    .line 225
    iget v4, p5, Landroid/graphics/Rect;->right:I

    .line 226
    .line 227
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 228
    .line 229
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    sub-int/2addr v4, v5

    .line 234
    if-eqz v2, :cond_8

    .line 235
    .line 236
    if-eqz v0, :cond_8

    .line 237
    .line 238
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    sub-int/2addr v0, v2

    .line 247
    add-int/2addr v4, v0

    .line 248
    :cond_8
    iput v4, v1, Landroid/graphics/Rect;->right:I

    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_9
    iget v0, p5, Landroid/graphics/Rect;->left:I

    .line 252
    .line 253
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 254
    .line 255
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    add-int/2addr v2, v0

    .line 260
    iput v2, v1, Landroid/graphics/Rect;->left:I

    .line 261
    .line 262
    iget v0, p5, Landroid/graphics/Rect;->top:I

    .line 263
    .line 264
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->A()I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    sub-int/2addr v0, v2

    .line 269
    iput v0, v1, Landroid/graphics/Rect;->top:I

    .line 270
    .line 271
    iget v0, p5, Landroid/graphics/Rect;->right:I

    .line 272
    .line 273
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 274
    .line 275
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    sub-int/2addr v0, v2

    .line 280
    iput v0, v1, Landroid/graphics/Rect;->right:I

    .line 281
    .line 282
    goto :goto_1

    .line 283
    :cond_a
    iget v4, p5, Landroid/graphics/Rect;->left:I

    .line 284
    .line 285
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 286
    .line 287
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 288
    .line 289
    .line 290
    move-result v5

    .line 291
    add-int/2addr v5, v4

    .line 292
    if-eqz v2, :cond_b

    .line 293
    .line 294
    if-nez v0, :cond_b

    .line 295
    .line 296
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    sub-int/2addr v5, v4

    .line 301
    invoke-virtual {v3}, Landroid/view/View;->getPaddingLeft()I

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    add-int/2addr v5, v4

    .line 306
    :cond_b
    iput v5, v1, Landroid/graphics/Rect;->left:I

    .line 307
    .line 308
    iget v4, p5, Landroid/graphics/Rect;->top:I

    .line 309
    .line 310
    iget v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 311
    .line 312
    add-int/2addr v4, v5

    .line 313
    iput v4, v1, Landroid/graphics/Rect;->top:I

    .line 314
    .line 315
    iget v4, p5, Landroid/graphics/Rect;->right:I

    .line 316
    .line 317
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 318
    .line 319
    invoke-virtual {v5}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    sub-int/2addr v4, v5

    .line 324
    if-eqz v2, :cond_c

    .line 325
    .line 326
    if-eqz v0, :cond_c

    .line 327
    .line 328
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    sub-int/2addr v0, v2

    .line 337
    add-int/2addr v4, v0

    .line 338
    :cond_c
    iput v4, v1, Landroid/graphics/Rect;->right:I

    .line 339
    .line 340
    :goto_1
    iget v0, v1, Landroid/graphics/Rect;->left:I

    .line 341
    .line 342
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 343
    .line 344
    iget v3, v1, Landroid/graphics/Rect;->right:I

    .line 345
    .line 346
    iget v4, v1, Landroid/graphics/Rect;->bottom:I

    .line 347
    .line 348
    iget-object v5, p3, Lׅ/im;->х:Landroid/graphics/Rect;

    .line 349
    .line 350
    iget v6, v5, Landroid/graphics/Rect;->left:I

    .line 351
    .line 352
    if-ne v6, v0, :cond_d

    .line 353
    .line 354
    iget v6, v5, Landroid/graphics/Rect;->top:I

    .line 355
    .line 356
    if-ne v6, v2, :cond_d

    .line 357
    .line 358
    iget v6, v5, Landroid/graphics/Rect;->right:I

    .line 359
    .line 360
    if-ne v6, v3, :cond_d

    .line 361
    .line 362
    iget v6, v5, Landroid/graphics/Rect;->bottom:I

    .line 363
    .line 364
    if-ne v6, v4, :cond_d

    .line 365
    .line 366
    goto :goto_2

    .line 367
    :cond_d
    invoke-virtual {v5, v0, v2, v3, v4}, Landroid/graphics/Rect;->set(IIII)V

    .line 368
    .line 369
    .line 370
    iput-boolean p4, p3, Lׅ/im;->e:Z

    .line 371
    .line 372
    invoke-virtual {p3}, Lׅ/im;->Х()V

    .line 373
    .line 374
    .line 375
    :goto_2
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 376
    .line 377
    if-eqz v0, :cond_11

    .line 378
    .line 379
    iget-object v0, p3, Lׅ/im;->g:Landroid/text/TextPaint;

    .line 380
    .line 381
    iget v2, p3, Lׅ/im;->y:F

    .line 382
    .line 383
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 384
    .line 385
    .line 386
    iget-object v2, p3, Lׅ/im;->O:Landroid/graphics/Typeface;

    .line 387
    .line 388
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 389
    .line 390
    .line 391
    const/4 v2, 0x0

    .line 392
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v0}, Landroid/graphics/Paint;->ascent()F

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    neg-float v0, v0

    .line 400
    iget v2, p5, Landroid/graphics/Rect;->left:I

    .line 401
    .line 402
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 403
    .line 404
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 405
    .line 406
    .line 407
    move-result v3

    .line 408
    add-int/2addr v3, v2

    .line 409
    iput v3, v1, Landroid/graphics/Rect;->left:I

    .line 410
    .line 411
    if-ne p2, p4, :cond_e

    .line 412
    .line 413
    iget-object v2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 414
    .line 415
    invoke-virtual {v2}, Landroid/widget/TextView;->getMinLines()I

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    if-gt v2, p4, :cond_e

    .line 420
    .line 421
    invoke-virtual {p5}, Landroid/graphics/Rect;->centerY()I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    int-to-float v2, v2

    .line 426
    const/high16 v3, 0x40000000    # 2.0f

    .line 427
    .line 428
    div-float v3, v0, v3

    .line 429
    .line 430
    sub-float/2addr v2, v3

    .line 431
    float-to-int v2, v2

    .line 432
    goto :goto_3

    .line 433
    :cond_e
    iget v2, p5, Landroid/graphics/Rect;->top:I

    .line 434
    .line 435
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 436
    .line 437
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    .line 438
    .line 439
    .line 440
    move-result v3

    .line 441
    add-int/2addr v2, v3

    .line 442
    :goto_3
    iput v2, v1, Landroid/graphics/Rect;->top:I

    .line 443
    .line 444
    iget v2, p5, Landroid/graphics/Rect;->right:I

    .line 445
    .line 446
    iget-object v3, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 447
    .line 448
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 449
    .line 450
    .line 451
    move-result v3

    .line 452
    sub-int/2addr v2, v3

    .line 453
    iput v2, v1, Landroid/graphics/Rect;->right:I

    .line 454
    .line 455
    if-ne p2, p4, :cond_f

    .line 456
    .line 457
    iget-object p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 458
    .line 459
    invoke-virtual {p2}, Landroid/widget/TextView;->getMinLines()I

    .line 460
    .line 461
    .line 462
    move-result p2

    .line 463
    if-gt p2, p4, :cond_f

    .line 464
    .line 465
    iget p2, v1, Landroid/graphics/Rect;->top:I

    .line 466
    .line 467
    int-to-float p2, p2

    .line 468
    add-float/2addr p2, v0

    .line 469
    float-to-int p2, p2

    .line 470
    goto :goto_4

    .line 471
    :cond_f
    iget p2, p5, Landroid/graphics/Rect;->bottom:I

    .line 472
    .line 473
    iget-object p5, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 474
    .line 475
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    .line 476
    .line 477
    .line 478
    move-result p5

    .line 479
    sub-int/2addr p2, p5

    .line 480
    :goto_4
    iput p2, v1, Landroid/graphics/Rect;->bottom:I

    .line 481
    .line 482
    iget p5, v1, Landroid/graphics/Rect;->left:I

    .line 483
    .line 484
    iget v0, v1, Landroid/graphics/Rect;->top:I

    .line 485
    .line 486
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 487
    .line 488
    iget-object v2, p3, Lׅ/im;->A:Landroid/graphics/Rect;

    .line 489
    .line 490
    iget v3, v2, Landroid/graphics/Rect;->left:I

    .line 491
    .line 492
    if-ne v3, p5, :cond_10

    .line 493
    .line 494
    iget v3, v2, Landroid/graphics/Rect;->top:I

    .line 495
    .line 496
    if-ne v3, v0, :cond_10

    .line 497
    .line 498
    iget v3, v2, Landroid/graphics/Rect;->right:I

    .line 499
    .line 500
    if-ne v3, v1, :cond_10

    .line 501
    .line 502
    iget v3, v2, Landroid/graphics/Rect;->bottom:I

    .line 503
    .line 504
    if-ne v3, p2, :cond_10

    .line 505
    .line 506
    goto :goto_5

    .line 507
    :cond_10
    invoke-virtual {v2, p5, v0, v1, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 508
    .line 509
    .line 510
    iput-boolean p4, p3, Lׅ/im;->e:Z

    .line 511
    .line 512
    invoke-virtual {p3}, Lׅ/im;->Х()V

    .line 513
    .line 514
    .line 515
    :goto_5
    invoke-virtual {p3}, Lׅ/im;->X()V

    .line 516
    .line 517
    .line 518
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 519
    .line 520
    .line 521
    move-result p2

    .line 522
    if-eqz p2, :cond_13

    .line 523
    .line 524
    iget-boolean p2, p1, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 525
    .line 526
    if-nez p2, :cond_13

    .line 527
    .line 528
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->у()V

    .line 529
    .line 530
    .line 531
    return-void

    .line 532
    :cond_11
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 533
    .line 534
    invoke-direct {p2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 535
    .line 536
    .line 537
    throw p2

    .line 538
    :cond_12
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 539
    .line 540
    invoke-direct {p2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 541
    .line 542
    .line 543
    throw p2

    .line 544
    :cond_13
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->x:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->A:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-ge v0, p1, :cond_1

    .line 33
    .line 34
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Landroid/view/View;->setMinimumHeight(I)V

    .line 37
    .line 38
    .line 39
    const/4 p2, 0x1

    .line 40
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->b()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p2, :cond_2

    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 49
    .line 50
    new-instance p2, Lׅ/o02;

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-direct {p2, p0, v0}, Lׅ/o02;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    :cond_3
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/widget/TextView;->getGravity()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setGravity(I)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 77
    .line 78
    iget-object p2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 79
    .line 80
    invoke-virtual {p2}, Landroid/widget/TextView;->getCompoundPaddingLeft()I

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 91
    .line 92
    invoke-virtual {v1}, Landroid/widget/TextView;->getCompoundPaddingRight()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 97
    .line 98
    invoke-virtual {v2}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    invoke-virtual {p1, p2, v0, v1, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 103
    .line 104
    .line 105
    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->h()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->k()V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 5

    .line 1
    instance-of v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;

    .line 10
    .line 11
    iget-object v0, p1, Landroidx/customview/view/AbsSavedState;->B:Landroid/os/Parcelable;

    .line 12
    .line 13
    invoke-super {p0, v0}, Landroid/widget/LinearLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->X:Ljava/lang/CharSequence;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 19
    .line 20
    iget-boolean v2, v1, Lׅ/df0;->К:Z

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0, v3}, Lcom/google/android/material/textfield/TextInputLayout;->р(Z)V

    .line 33
    .line 34
    .line 35
    :cond_2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_4

    .line 40
    .line 41
    invoke-virtual {v1}, Lׅ/df0;->А()V

    .line 42
    .line 43
    .line 44
    iput-object v0, v1, Lׅ/df0;->у:Ljava/lang/CharSequence;

    .line 45
    .line 46
    iget-object v2, v1, Lׅ/df0;->K:Lׅ/e8;

    .line 47
    .line 48
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget v2, v1, Lׅ/df0;->x:I

    .line 52
    .line 53
    if-eq v2, v3, :cond_3

    .line 54
    .line 55
    iput v3, v1, Lׅ/df0;->y:I

    .line 56
    .line 57
    :cond_3
    iget v3, v1, Lׅ/df0;->y:I

    .line 58
    .line 59
    iget-object v4, v1, Lׅ/df0;->K:Lׅ/e8;

    .line 60
    .line 61
    invoke-virtual {v1, v4, v0}, Lׅ/df0;->y(Lׅ/e8;Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {v1, v2, v3, v0}, Lׅ/df0;->у(IIZ)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    invoke-virtual {v1}, Lׅ/df0;->X()V

    .line 70
    .line 71
    .line 72
    :goto_0
    iget-boolean v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->x:Z

    .line 73
    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    new-instance v0, Lׅ/o02;

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    invoke-direct {v0, p0, v1}, Lׅ/o02;-><init>(Lcom/google/android/material/textfield/TextInputLayout;I)V

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 85
    .line 86
    .line 87
    :cond_5
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->y:Ljava/lang/CharSequence;

    .line 88
    .line 89
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->о(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->K:Ljava/lang/CharSequence;

    .line 93
    .line 94
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->О(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->H:Ljava/lang/CharSequence;

    .line 98
    .line 99
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->C(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/widget/LinearLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/df0;->х()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-boolean v2, v0, Lׅ/df0;->К:Z

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v2, v0, Lׅ/df0;->у:Ljava/lang/CharSequence;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v2, v3

    .line 27
    :goto_0
    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->X:Ljava/lang/CharSequence;

    .line 28
    .line 29
    :cond_1
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 34
    .line 35
    iget-boolean v2, v2, Lcom/google/android/material/internal/CheckableImageButton;->y:Z

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v2, 0x0

    .line 42
    :goto_1
    iput-boolean v2, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->x:Z

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->X()Ljava/lang/CharSequence;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iput-object v2, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->y:Ljava/lang/CharSequence;

    .line 49
    .line 50
    iget-boolean v2, v0, Lׅ/df0;->р:Z

    .line 51
    .line 52
    if-eqz v2, :cond_3

    .line 53
    .line 54
    iget-object v0, v0, Lׅ/df0;->P:Ljava/lang/CharSequence;

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    move-object v0, v3

    .line 58
    :goto_2
    iput-object v0, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->K:Ljava/lang/CharSequence;

    .line 59
    .line 60
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 61
    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 65
    .line 66
    :cond_4
    iput-object v3, v1, Lcom/google/android/material/textfield/TextInputLayout$SavedState;->H:Ljava/lang/CharSequence;

    .line 67
    .line 68
    return-object v1
.end method

.method public final p(Z)V
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 v2, 0x8

    .line 9
    .line 10
    :goto_0
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    :goto_1
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->k()V

    .line 25
    .line 26
    .line 27
    iget p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->b()Z

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final setEnabled(Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->К(Landroid/view/ViewGroup;Z)V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->setEnabled(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final x()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->y:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final y()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 4
    .line 5
    if-eqz v2, :cond_3

    .line 6
    .line 7
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->s:Lׅ/at1;

    .line 8
    .line 9
    if-eq v2, v0, :cond_2

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    if-ne v2, v4, :cond_1

    .line 13
    .line 14
    iget-boolean v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 19
    .line 20
    instance-of v4, v4, Lׅ/eq;

    .line 21
    .line 22
    if-nez v4, :cond_0

    .line 23
    .line 24
    new-instance v4, Lׅ/eq;

    .line 25
    .line 26
    invoke-direct {v4, v3}, Lׅ/eq;-><init>(Lׅ/at1;)V

    .line 27
    .line 28
    .line 29
    iput-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v4, Lׅ/sp0;

    .line 33
    .line 34
    invoke-direct {v4, v3}, Lׅ/sp0;-><init>(Lׅ/at1;)V

    .line 35
    .line 36
    .line 37
    iput-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 38
    .line 39
    :goto_0
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/sp0;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v3, " is illegal; only @BoxBackgroundMode constants are supported."

    .line 50
    .line 51
    invoke-static {v2, v3, v1}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v0

    .line 59
    :cond_2
    new-instance v1, Lׅ/sp0;

    .line 60
    .line 61
    invoke-direct {v1, v3}, Lׅ/sp0;-><init>(Lׅ/at1;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 65
    .line 66
    new-instance v1, Lׅ/sp0;

    .line 67
    .line 68
    invoke-direct {v1}, Lׅ/sp0;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/sp0;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 75
    .line 76
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->r:Lׅ/sp0;

    .line 77
    .line 78
    :goto_1
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 79
    .line 80
    if-eqz v1, :cond_4

    .line 81
    .line 82
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 83
    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-nez v1, :cond_4

    .line 91
    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 95
    .line 96
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 97
    .line 98
    sget-object v4, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 99
    .line 100
    invoke-virtual {v1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 104
    .line 105
    .line 106
    const/high16 v1, 0x40000000    # 2.0f

    .line 107
    .line 108
    if-ne v2, v0, :cond_6

    .line 109
    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget v3, v3, Landroid/content/res/Configuration;->fontScale:F

    .line 123
    .line 124
    cmpl-float v3, v3, v1

    .line 125
    .line 126
    if-ltz v3, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    const v4, 0x7f0b02c5

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    iput v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v3}, Lׅ/ww0;->f(Landroid/content/Context;)Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-eqz v3, :cond_6

    .line 151
    .line 152
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    const v4, 0x7f0b02c4

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    iput v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->v:I

    .line 164
    .line 165
    :cond_6
    :goto_2
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 166
    .line 167
    if-eqz v3, :cond_9

    .line 168
    .line 169
    if-eq v2, v0, :cond_7

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    .line 185
    .line 186
    cmpl-float v0, v0, v1

    .line 187
    .line 188
    if-ltz v0, :cond_8

    .line 189
    .line 190
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 191
    .line 192
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    const v4, 0x7f0b02c3

    .line 203
    .line 204
    .line 205
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 210
    .line 211
    invoke-virtual {v4}, Landroid/view/View;->getPaddingEnd()I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    const v6, 0x7f0b02c2

    .line 220
    .line 221
    .line 222
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 223
    .line 224
    .line 225
    move-result v5

    .line 226
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 227
    .line 228
    .line 229
    goto :goto_3

    .line 230
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0}, Lׅ/ww0;->f(Landroid/content/Context;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_9

    .line 239
    .line 240
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 241
    .line 242
    sget-object v1, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 243
    .line 244
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    const v4, 0x7f0b02c1

    .line 253
    .line 254
    .line 255
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    iget-object v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 260
    .line 261
    invoke-virtual {v4}, Landroid/view/View;->getPaddingEnd()I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    const v6, 0x7f0b02c0

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 277
    .line 278
    .line 279
    :cond_9
    :goto_3
    if-eqz v2, :cond_a

    .line 280
    .line 281
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->e()V

    .line 282
    .line 283
    .line 284
    :cond_a
    return-void
.end method

.method public final В(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 2
    .line 3
    iget v1, v0, Lׅ/im;->А:F

    .line 4
    .line 5
    cmpl-float v1, v1, p1

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    new-instance v1, Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    invoke-direct {v1}, Landroid/animation/ValueAnimator;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 20
    .line 21
    sget-object v2, Lׅ/r5;->B:Lׅ/g30;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 27
    .line 28
    const-wide/16 v2, 0xa7

    .line 29
    .line 30
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 34
    .line 35
    new-instance v2, Lׅ/jh;

    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    invoke-direct {v2, v3, p0}, Lׅ/jh;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 45
    .line 46
    iget v0, v0, Lׅ/im;->А:F

    .line 47
    .line 48
    const/4 v2, 0x2

    .line 49
    new-array v2, v2, [F

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    aput v0, v2, v3

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    aput p1, v2, v0

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->A0:Landroid/animation/ValueAnimator;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final Н(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eq v1, p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final О(Ljava/lang/CharSequence;)V
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean p1, v1, Lׅ/df0;->р:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/TextInputLayout;->O(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    iget-boolean v0, v1, Lׅ/df0;->р:Z

    .line 19
    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->O(Z)V

    .line 24
    .line 25
    .line 26
    :cond_2
    invoke-virtual {v1}, Lׅ/df0;->А()V

    .line 27
    .line 28
    .line 29
    iput-object p1, v1, Lׅ/df0;->P:Ljava/lang/CharSequence;

    .line 30
    .line 31
    iget-object v0, v1, Lׅ/df0;->p:Lׅ/e8;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget v0, v1, Lׅ/df0;->x:I

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    if-eq v0, v2, :cond_3

    .line 40
    .line 41
    iput v2, v1, Lׅ/df0;->y:I

    .line 42
    .line 43
    :cond_3
    iget v2, v1, Lׅ/df0;->y:I

    .line 44
    .line 45
    iget-object v3, v1, Lׅ/df0;->p:Lׅ/e8;

    .line 46
    .line 47
    invoke-virtual {v1, v3, p1}, Lׅ/df0;->y(Lׅ/e8;Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {v1, v0, v2, p1}, Lׅ/df0;->у(IIZ)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final Р(I)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 2
    .line 3
    iput p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->b0:Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lׅ/kl;

    .line 22
    .line 23
    iget v3, v2, Lׅ/kl;->В:I

    .line 24
    .line 25
    packed-switch v3, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    if-ne v0, v4, :cond_0

    .line 34
    .line 35
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 40
    .line 41
    .line 42
    new-instance v4, Lׅ/xj2;

    .line 43
    .line 44
    const/16 v5, 0xd

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    invoke-direct {v4, v2, v3, v5, v6}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :pswitch_0
    iget-object v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 55
    .line 56
    check-cast v3, Landroid/widget/AutoCompleteTextView;

    .line 57
    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    const/4 v4, 0x3

    .line 61
    if-ne v0, v4, :cond_0

    .line 62
    .line 63
    new-instance v4, Lׅ/xj2;

    .line 64
    .line 65
    const/16 v5, 0x8

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    invoke-direct {v4, v2, v3, v5, v6}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Landroid/view/View;->getOnFocusChangeListener()Landroid/view/View$OnFocusChangeListener;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    iget-object v2, v2, Lׅ/kl;->B:Lׅ/lz;

    .line 79
    .line 80
    check-cast v2, Lׅ/ww;

    .line 81
    .line 82
    iget-object v2, v2, Lׅ/ww;->Х:Lׅ/il;

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    if-ne v4, v2, :cond_1

    .line 86
    .line 87
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v5}, Landroid/widget/AutoCompleteTextView;->setOnDismissListener(Landroid/widget/AutoCompleteTextView$OnDismissListener;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :pswitch_1
    iget-object v3, v2, Lׅ/kl;->B:Lׅ/lz;

    .line 98
    .line 99
    check-cast v3, Lׅ/nl;

    .line 100
    .line 101
    iget-object v4, v3, Lׅ/lz;->А:Lcom/google/android/material/internal/CheckableImageButton;

    .line 102
    .line 103
    iget-object v3, v3, Lׅ/nl;->Х:Lׅ/il;

    .line 104
    .line 105
    iget-object v5, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 106
    .line 107
    if-eqz v5, :cond_0

    .line 108
    .line 109
    const/4 v6, 0x2

    .line 110
    if-ne v0, v6, :cond_0

    .line 111
    .line 112
    new-instance v6, Lׅ/xj2;

    .line 113
    .line 114
    const/4 v7, 0x6

    .line 115
    const/4 v8, 0x0

    .line 116
    invoke-direct {v6, v2, v5, v7, v8}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, v6}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5}, Landroid/view/View;->getOnFocusChangeListener()Landroid/view/View$OnFocusChangeListener;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    const/4 v6, 0x0

    .line 127
    if-ne v2, v3, :cond_2

    .line 128
    .line 129
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 130
    .line 131
    .line 132
    :cond_2
    invoke-virtual {v4}, Landroid/view/View;->getOnFocusChangeListener()Landroid/view/View$OnFocusChangeListener;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-ne v2, v3, :cond_0

    .line 137
    .line 138
    invoke-virtual {v4, v6}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_3
    if-eqz p1, :cond_4

    .line 144
    .line 145
    const/4 v0, 0x1

    .line 146
    goto :goto_1

    .line 147
    :cond_4
    const/4 v0, 0x0

    .line 148
    :goto_1
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/TextInputLayout;->P(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/lz;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Lׅ/lz;->B(I)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_5

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->Х()Lׅ/lz;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Lׅ/lz;->В()V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->B()V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 175
    .line 176
    new-instance v1, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    const-string v2, "The current box background mode "

    .line 179
    .line 180
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 184
    .line 185
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v2, " is not supported by the end icon mode "

    .line 189
    .line 190
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v0

    .line 204
    nop

    .line 205
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final С(Z)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    new-instance v1, Lׅ/e8;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v2, v0}, Lׅ/e8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 19
    .line 20
    const v0, 0x7f0d07ea

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/view/View;->setId(I)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lׅ/u20;

    .line 27
    .line 28
    invoke-direct {v0}, Lׅ/u20;-><init>()V

    .line 29
    .line 30
    .line 31
    const-wide/16 v1, 0x57

    .line 32
    .line 33
    iput-wide v1, v0, Lׅ/d32;->X:J

    .line 34
    .line 35
    sget-object v3, Lׅ/r5;->В:Landroid/view/animation/LinearInterpolator;

    .line 36
    .line 37
    iput-object v3, v0, Lׅ/d32;->x:Landroid/animation/TimeInterpolator;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->d:Lׅ/u20;

    .line 40
    .line 41
    const-wide/16 v4, 0x43

    .line 42
    .line 43
    iput-wide v4, v0, Lׅ/d32;->A:J

    .line 44
    .line 45
    new-instance v0, Lׅ/u20;

    .line 46
    .line 47
    invoke-direct {v0}, Lׅ/u20;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-wide v1, v0, Lׅ/d32;->X:J

    .line 51
    .line 52
    iput-object v3, v0, Lׅ/d32;->x:Landroid/animation/TimeInterpolator;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->e:Lׅ/u20;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 57
    .line 58
    const/4 v1, 0x1

    .line 59
    invoke-virtual {v0, v1}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 60
    .line 61
    .line 62
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->b:I

    .line 63
    .line 64
    iput v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->b:I

    .line 65
    .line 66
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 67
    .line 68
    if-eqz v1, :cond_1

    .line 69
    .line 70
    invoke-static {v1, v0}, Lׅ/i2;->s(Landroid/widget/TextView;I)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->B:Landroid/widget/FrameLayout;

    .line 78
    .line 79
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    const/16 v2, 0x8

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    :cond_3
    iput-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->с:Lׅ/e8;

    .line 99
    .line 100
    :cond_4
    :goto_0
    iput-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 101
    .line 102
    return-void
.end method

.method public final Х()Lׅ/lz;
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->V:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->W:Landroid/util/SparseArray;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lׅ/lz;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/lz;

    .line 20
    .line 21
    return-object v0
.end method

.method public final о(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_3

    .line 12
    .line 13
    iput-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lׅ/im;->C:Ljava/lang/CharSequence;

    .line 20
    .line 21
    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    :cond_0
    iput-object p1, v0, Lׅ/im;->C:Ljava/lang/CharSequence;

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-object p1, v0, Lׅ/im;->С:Ljava/lang/CharSequence;

    .line 31
    .line 32
    iget-object v1, v0, Lׅ/im;->с:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 37
    .line 38
    .line 39
    iput-object p1, v0, Lׅ/im;->с:Landroid/graphics/Bitmap;

    .line 40
    .line 41
    :cond_1
    invoke-virtual {v0}, Lׅ/im;->X()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 45
    .line 46
    if-nez p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->у()V

    .line 49
    .line 50
    .line 51
    :cond_3
    const/16 p1, 0x800

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 54
    .line 55
    .line 56
    :cond_4
    return-void
.end method

.method public final р(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/df0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    iget-boolean v2, v0, Lׅ/df0;->К:Z

    .line 6
    .line 7
    if-ne v2, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lׅ/df0;->А()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz p1, :cond_4

    .line 16
    .line 17
    new-instance v1, Lׅ/e8;

    .line 18
    .line 19
    iget-object v4, v0, Lׅ/df0;->В:Landroid/content/Context;

    .line 20
    .line 21
    invoke-direct {v1, v4, v3}, Lׅ/e8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 25
    .line 26
    const v3, 0x7f0d07e8

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/view/View;->setId(I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 33
    .line 34
    const/4 v3, 0x5

    .line 35
    invoke-virtual {v1, v3}, Landroid/view/View;->setTextAlignment(I)V

    .line 36
    .line 37
    .line 38
    iget v1, v0, Lׅ/df0;->H:I

    .line 39
    .line 40
    iput v1, v0, Lׅ/df0;->H:I

    .line 41
    .line 42
    iget-object v3, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    iget-object v4, v0, Lׅ/df0;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 47
    .line 48
    invoke-virtual {v4, v3, v1}, Lcom/google/android/material/textfield/TextInputLayout;->c(Lׅ/e8;I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-object v1, v0, Lׅ/df0;->Р:Landroid/content/res/ColorStateList;

    .line 52
    .line 53
    iput-object v1, v0, Lׅ/df0;->Р:Landroid/content/res/ColorStateList;

    .line 54
    .line 55
    iget-object v3, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 56
    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v1, v0, Lׅ/df0;->Н:Ljava/lang/CharSequence;

    .line 65
    .line 66
    iput-object v1, v0, Lׅ/df0;->Н:Ljava/lang/CharSequence;

    .line 67
    .line 68
    iget-object v3, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 69
    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    invoke-virtual {v3, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    iget-object v1, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 76
    .line 77
    const/4 v3, 0x4

    .line 78
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    iget-object v1, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    invoke-virtual {v1, v3}, Landroid/view/View;->setAccessibilityLiveRegion(I)V

    .line 85
    .line 86
    .line 87
    iget-object v1, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 88
    .line 89
    invoke-virtual {v0, v1, v2}, Lׅ/df0;->В(Lׅ/e8;I)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-virtual {v0}, Lׅ/df0;->X()V

    .line 94
    .line 95
    .line 96
    iget-object v4, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 97
    .line 98
    invoke-virtual {v0, v4, v2}, Lׅ/df0;->x(Lׅ/e8;I)V

    .line 99
    .line 100
    .line 101
    iput-object v3, v0, Lׅ/df0;->K:Lׅ/e8;

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 107
    .line 108
    .line 109
    :goto_0
    iput-boolean p1, v0, Lׅ/df0;->К:Z

    .line 110
    .line 111
    return-void
.end method

.method public final с(I)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    iget v4, p0, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 8
    .line 9
    const/4 v5, -0x1

    .line 10
    if-ne v4, v5, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iput-boolean v3, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 23
    .line 24
    goto/16 :goto_a

    .line 25
    .line 26
    :cond_0
    const/4 v6, 0x1

    .line 27
    if-le p1, v4, :cond_1

    .line 28
    .line 29
    const/4 v7, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v7, 0x0

    .line 32
    :goto_0
    iput-boolean v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    iget-boolean v8, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 39
    .line 40
    if-eqz v8, :cond_2

    .line 41
    .line 42
    const v8, 0x7f0801ad

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const v8, 0x7f0801ac

    .line 47
    .line 48
    .line 49
    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    const/4 v11, 0x2

    .line 58
    new-array v12, v11, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v9, v12, v3

    .line 61
    .line 62
    aput-object v10, v12, v6

    .line 63
    .line 64
    invoke-virtual {v7, v8, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    invoke-virtual {v1, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 69
    .line 70
    .line 71
    iget-boolean v7, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 72
    .line 73
    if-eq v0, v7, :cond_3

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->a()V

    .line 76
    .line 77
    .line 78
    :cond_3
    sget-object v7, Lׅ/rg;->B:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-static {v7}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-ne v7, v6, :cond_4

    .line 89
    .line 90
    sget-object v7, Lׅ/rg;->х:Lׅ/rg;

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    sget-object v7, Lׅ/rg;->A:Lׅ/rg;

    .line 94
    .line 95
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    new-array v9, v11, [Ljava/lang/Object;

    .line 108
    .line 109
    aput-object p1, v9, v3

    .line 110
    .line 111
    aput-object v4, v9, v6

    .line 112
    .line 113
    const p1, 0x7f0801ae

    .line 114
    .line 115
    .line 116
    invoke-virtual {v8, p1, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    sget-object v4, Lׅ/n02;->А:Lׅ/ev0;

    .line 124
    .line 125
    if-nez p1, :cond_5

    .line 126
    .line 127
    goto/16 :goto_9

    .line 128
    .line 129
    :cond_5
    sget-object v2, Lׅ/rg;->А:Ljava/lang/String;

    .line 130
    .line 131
    sget-object v8, Lׅ/rg;->B:Ljava/lang/String;

    .line 132
    .line 133
    iget-boolean v7, v7, Lׅ/rg;->В:Z

    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    invoke-virtual {v4, p1, v9}, Lׅ/ev0;->A(Ljava/lang/CharSequence;I)Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    new-instance v9, Landroid/text/SpannableStringBuilder;

    .line 144
    .line 145
    invoke-direct {v9}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    if-eqz v4, :cond_6

    .line 149
    .line 150
    sget-object v10, Lׅ/n02;->B:Lׅ/ev0;

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_6
    sget-object v10, Lׅ/n02;->В:Lׅ/ev0;

    .line 154
    .line 155
    :goto_3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    invoke-virtual {v10, p1, v11}, Lׅ/ev0;->A(Ljava/lang/CharSequence;I)Z

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    const-string v11, ""

    .line 164
    .line 165
    if-nez v7, :cond_8

    .line 166
    .line 167
    if-nez v10, :cond_7

    .line 168
    .line 169
    invoke-static {p1}, Lׅ/rg;->В(Ljava/lang/String;)I

    .line 170
    .line 171
    .line 172
    move-result v12

    .line 173
    if-ne v12, v6, :cond_8

    .line 174
    .line 175
    :cond_7
    move-object v10, v8

    .line 176
    goto :goto_4

    .line 177
    :cond_8
    if-eqz v7, :cond_a

    .line 178
    .line 179
    if-eqz v10, :cond_9

    .line 180
    .line 181
    invoke-static {p1}, Lׅ/rg;->В(Ljava/lang/String;)I

    .line 182
    .line 183
    .line 184
    move-result v10

    .line 185
    if-ne v10, v5, :cond_a

    .line 186
    .line 187
    :cond_9
    move-object v10, v2

    .line 188
    goto :goto_4

    .line 189
    :cond_a
    move-object v10, v11

    .line 190
    :goto_4
    invoke-virtual {v9, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 191
    .line 192
    .line 193
    if-eq v4, v7, :cond_c

    .line 194
    .line 195
    if-eqz v4, :cond_b

    .line 196
    .line 197
    const/16 v10, 0x202b

    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_b
    const/16 v10, 0x202a

    .line 201
    .line 202
    :goto_5
    invoke-virtual {v9, v10}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v9, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 206
    .line 207
    .line 208
    const/16 v10, 0x202c

    .line 209
    .line 210
    invoke-virtual {v9, v10}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 211
    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_c
    invoke-virtual {v9, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 215
    .line 216
    .line 217
    :goto_6
    if-eqz v4, :cond_d

    .line 218
    .line 219
    sget-object v4, Lׅ/n02;->B:Lׅ/ev0;

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_d
    sget-object v4, Lׅ/n02;->В:Lׅ/ev0;

    .line 223
    .line 224
    :goto_7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 225
    .line 226
    .line 227
    move-result v10

    .line 228
    invoke-virtual {v4, p1, v10}, Lׅ/ev0;->A(Ljava/lang/CharSequence;I)Z

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    if-nez v7, :cond_f

    .line 233
    .line 234
    if-nez v4, :cond_e

    .line 235
    .line 236
    invoke-static {p1}, Lׅ/rg;->B(Ljava/lang/String;)I

    .line 237
    .line 238
    .line 239
    move-result v10

    .line 240
    if-ne v10, v6, :cond_f

    .line 241
    .line 242
    :cond_e
    move-object v2, v8

    .line 243
    goto :goto_8

    .line 244
    :cond_f
    if-eqz v7, :cond_10

    .line 245
    .line 246
    if-eqz v4, :cond_11

    .line 247
    .line 248
    invoke-static {p1}, Lׅ/rg;->B(Ljava/lang/String;)I

    .line 249
    .line 250
    .line 251
    move-result p1

    .line 252
    if-ne p1, v5, :cond_10

    .line 253
    .line 254
    goto :goto_8

    .line 255
    :cond_10
    move-object v2, v11

    .line 256
    :cond_11
    :goto_8
    invoke-virtual {v9, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    :goto_9
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    :goto_a
    iget-object p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 267
    .line 268
    if-eqz p1, :cond_12

    .line 269
    .line 270
    iget-boolean p1, p0, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 271
    .line 272
    if-eq v0, p1, :cond_12

    .line 273
    .line 274
    invoke-virtual {p0, v3, v3}, Lcom/google/android/material/textfield/TextInputLayout;->f(ZZ)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->m()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->d()V

    .line 281
    .line 282
    .line 283
    :cond_12
    return-void
.end method

.method public final у()V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/TextInputLayout;->х()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/widget/TextView;->getGravity()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->x0:Lׅ/im;

    .line 21
    .line 22
    iget-object v3, v2, Lׅ/im;->C:Ljava/lang/CharSequence;

    .line 23
    .line 24
    iget-object v4, v2, Lׅ/im;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 25
    .line 26
    sget-object v5, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/view/View;->getLayoutDirection()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x1

    .line 33
    if-ne v4, v5, :cond_1

    .line 34
    .line 35
    sget-object v4, Lׅ/n02;->A:Lׅ/ev0;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sget-object v4, Lׅ/n02;->А:Lׅ/ev0;

    .line 39
    .line 40
    :goto_0
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-virtual {v4, v3, v6}, Lׅ/ev0;->A(Ljava/lang/CharSequence;I)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iput-boolean v3, v2, Lׅ/im;->c:Z

    .line 49
    .line 50
    iget-object v4, v2, Lׅ/im;->х:Landroid/graphics/Rect;

    .line 51
    .line 52
    const/high16 v6, 0x40000000    # 2.0f

    .line 53
    .line 54
    const/4 v7, 0x5

    .line 55
    const v8, 0x800005

    .line 56
    .line 57
    .line 58
    const/16 v9, 0x11

    .line 59
    .line 60
    if-eq v1, v9, :cond_7

    .line 61
    .line 62
    and-int/lit8 v10, v1, 0x7

    .line 63
    .line 64
    if-ne v10, v5, :cond_2

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_2
    and-int v10, v1, v8

    .line 68
    .line 69
    if-eq v10, v8, :cond_5

    .line 70
    .line 71
    and-int/lit8 v10, v1, 0x5

    .line 72
    .line 73
    if-ne v10, v7, :cond_3

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    if-eqz v3, :cond_4

    .line 77
    .line 78
    iget v10, v4, Landroid/graphics/Rect;->right:I

    .line 79
    .line 80
    int-to-float v10, v10

    .line 81
    iget v11, v2, Lׅ/im;->r:F

    .line 82
    .line 83
    :goto_1
    sub-float/2addr v10, v11

    .line 84
    goto :goto_5

    .line 85
    :cond_4
    iget v10, v4, Landroid/graphics/Rect;->left:I

    .line 86
    .line 87
    :goto_2
    int-to-float v10, v10

    .line 88
    goto :goto_5

    .line 89
    :cond_5
    :goto_3
    if-eqz v3, :cond_6

    .line 90
    .line 91
    iget v10, v4, Landroid/graphics/Rect;->left:I

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_6
    iget v10, v4, Landroid/graphics/Rect;->right:I

    .line 95
    .line 96
    int-to-float v10, v10

    .line 97
    iget v11, v2, Lׅ/im;->r:F

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_7
    :goto_4
    int-to-float v10, v0

    .line 101
    div-float/2addr v10, v6

    .line 102
    iget v11, v2, Lׅ/im;->r:F

    .line 103
    .line 104
    div-float/2addr v11, v6

    .line 105
    goto :goto_1

    .line 106
    :goto_5
    iget-object v11, p0, Lcom/google/android/material/textfield/TextInputLayout;->J:Landroid/graphics/RectF;

    .line 107
    .line 108
    iput v10, v11, Landroid/graphics/RectF;->left:F

    .line 109
    .line 110
    iget v12, v4, Landroid/graphics/Rect;->top:I

    .line 111
    .line 112
    int-to-float v12, v12

    .line 113
    iput v12, v11, Landroid/graphics/RectF;->top:F

    .line 114
    .line 115
    if-eq v1, v9, :cond_d

    .line 116
    .line 117
    and-int/lit8 v9, v1, 0x7

    .line 118
    .line 119
    if-ne v9, v5, :cond_8

    .line 120
    .line 121
    goto :goto_9

    .line 122
    :cond_8
    and-int v0, v1, v8

    .line 123
    .line 124
    if-eq v0, v8, :cond_b

    .line 125
    .line 126
    and-int/lit8 v0, v1, 0x5

    .line 127
    .line 128
    if-ne v0, v7, :cond_9

    .line 129
    .line 130
    goto :goto_8

    .line 131
    :cond_9
    if-eqz v3, :cond_a

    .line 132
    .line 133
    iget v0, v4, Landroid/graphics/Rect;->right:I

    .line 134
    .line 135
    :goto_6
    int-to-float v0, v0

    .line 136
    goto :goto_a

    .line 137
    :cond_a
    iget v0, v2, Lׅ/im;->r:F

    .line 138
    .line 139
    :goto_7
    add-float/2addr v0, v10

    .line 140
    goto :goto_a

    .line 141
    :cond_b
    :goto_8
    if-eqz v3, :cond_c

    .line 142
    .line 143
    iget v0, v2, Lׅ/im;->r:F

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_c
    iget v0, v4, Landroid/graphics/Rect;->right:I

    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_d
    :goto_9
    int-to-float v0, v0

    .line 150
    div-float/2addr v0, v6

    .line 151
    iget v1, v2, Lׅ/im;->r:F

    .line 152
    .line 153
    div-float/2addr v1, v6

    .line 154
    add-float/2addr v0, v1

    .line 155
    :goto_a
    iput v0, v11, Landroid/graphics/RectF;->right:F

    .line 156
    .line 157
    invoke-virtual {v2}, Lׅ/im;->А()F

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    add-float/2addr v0, v12

    .line 162
    iput v0, v11, Landroid/graphics/RectF;->bottom:F

    .line 163
    .line 164
    iget v0, v11, Landroid/graphics/RectF;->left:F

    .line 165
    .line 166
    iget v1, p0, Lcom/google/android/material/textfield/TextInputLayout;->t:I

    .line 167
    .line 168
    int-to-float v1, v1

    .line 169
    sub-float/2addr v0, v1

    .line 170
    iput v0, v11, Landroid/graphics/RectF;->left:F

    .line 171
    .line 172
    iget v0, v11, Landroid/graphics/RectF;->right:F

    .line 173
    .line 174
    add-float/2addr v0, v1

    .line 175
    iput v0, v11, Landroid/graphics/RectF;->right:F

    .line 176
    .line 177
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    neg-int v0, v0

    .line 182
    int-to-float v0, v0

    .line 183
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    neg-int v1, v1

    .line 188
    int-to-float v1, v1

    .line 189
    invoke-virtual {v11}, Landroid/graphics/RectF;->height()F

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    div-float/2addr v2, v6

    .line 194
    sub-float/2addr v1, v2

    .line 195
    iget v2, p0, Lcom/google/android/material/textfield/TextInputLayout;->w:I

    .line 196
    .line 197
    int-to-float v2, v2

    .line 198
    add-float/2addr v1, v2

    .line 199
    invoke-virtual {v11, v0, v1}, Landroid/graphics/RectF;->offset(FF)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 203
    .line 204
    check-cast v0, Lׅ/eq;

    .line 205
    .line 206
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    iget v1, v11, Landroid/graphics/RectF;->left:F

    .line 210
    .line 211
    iget v2, v11, Landroid/graphics/RectF;->top:F

    .line 212
    .line 213
    iget v3, v11, Landroid/graphics/RectF;->right:F

    .line 214
    .line 215
    iget v4, v11, Landroid/graphics/RectF;->bottom:F

    .line 216
    .line 217
    invoke-virtual {v0, v1, v2, v3, v4}, Lׅ/eq;->Р(FFFF)V

    .line 218
    .line 219
    .line 220
    return-void
.end method

.method public final х()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->m:Ljava/lang/CharSequence;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/sp0;

    .line 14
    .line 15
    instance-of v0, v0, Lׅ/eq;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method
