.class public Landroidx/recyclerview/widget/RecyclerView;
.super Landroid/view/ViewGroup;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/RecyclerView$SavedState;
    }
.end annotation


# static fields
.field public static final q0:[I

.field public static final r0:Z

.field public static final s0:Z

.field public static final t0:Z

.field public static final u0:[Ljava/lang/Class;

.field public static final v0:Lׅ/bc1;


# instance fields
.field public final A:Lׅ/oc1;

.field public final B:Landroidx/recyclerview/widget/B;

.field public final C:Ljava/util/ArrayList;

.field public D:Landroid/view/VelocityTracker;

.field public E:I

.field public F:I

.field public G:I

.field public final H:Lׅ/vb1;

.field public I:I

.field public final J:I

.field public final K:Lׅ/ft0;

.field public L:Lׅ/s11;

.field public final M:I

.field public final N:I

.field public O:Lׅ/ec1;

.field public final P:Lׅ/ac1;

.field public final Q:F

.field public final R:F

.field public final S:Z

.field public final T:Lׅ/rc1;

.field public U:Lׅ/m90;

.field public final V:Lׅ/k90;

.field public final W:Lׅ/qc1;

.field public a:Z

.field public a0:Ljava/util/ArrayList;

.field public b:Z

.field public b0:Z

.field public c:Lׅ/v40;

.field public c0:Z

.field public d:I

.field public d0:Z

.field public e:Z

.field public final e0:Lׅ/tc1;

.field public f:Z

.field public final f0:[I

.field public g:Z

.field public g0:Lׅ/kx0;

.field public h:I

.field public final h0:[I

.field public i:Z

.field public final i0:[I

.field public final j:Landroid/view/accessibility/AccessibilityManager;

.field public final j0:[I

.field public k:Z

.field public final k0:Ljava/util/ArrayList;

.field public l:Z

.field public final l0:Lׅ/ac1;

.field public m:I

.field public m0:Z

.field public n:I

.field public n0:I

.field public final o:Ljava/util/ArrayList;

.field public o0:I

.field public final p:Landroid/graphics/Rect;

.field public final p0:Lׅ/cc1;

.field public final q:Lׅ/cc0;

.field public r:Landroid/widget/EdgeEffect;

.field public s:Landroid/widget/EdgeEffect;

.field public t:Landroid/widget/EdgeEffect;

.field public u:Landroid/widget/EdgeEffect;

.field public v:Lׅ/jt;

.field public w:I

.field public x:Landroidx/recyclerview/widget/RecyclerView$SavedState;

.field public final y:Lׅ/e3;

.field public z:I

.field public final О:Landroid/graphics/RectF;

.field public Р:Z

.field public final С:Ljava/util/ArrayList;

.field public о:Lׅ/kc1;

.field public final р:Landroid/graphics/Rect;

.field public с:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const v0, 0x1010436

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Landroidx/recyclerview/widget/RecyclerView;->q0:[I

    .line 9
    .line 10
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v1, 0x17

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    if-lt v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    sput-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->r0:Z

    .line 22
    .line 23
    sput-boolean v2, Landroidx/recyclerview/widget/RecyclerView;->s0:Z

    .line 24
    .line 25
    sput-boolean v2, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    new-array v0, v0, [Ljava/lang/Class;

    .line 29
    .line 30
    const-class v1, Landroid/content/Context;

    .line 31
    .line 32
    aput-object v1, v0, v3

    .line 33
    .line 34
    const-class v1, Landroid/util/AttributeSet;

    .line 35
    .line 36
    aput-object v1, v0, v2

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 40
    .line 41
    aput-object v2, v0, v1

    .line 42
    .line 43
    const/4 v1, 0x3

    .line 44
    aput-object v2, v0, v1

    .line 45
    .line 46
    sput-object v0, Landroidx/recyclerview/widget/RecyclerView;->u0:[Ljava/lang/Class;

    .line 47
    .line 48
    new-instance v0, Lׅ/bc1;

    .line 49
    .line 50
    invoke-direct {v0, v3}, Lׅ/bc1;-><init>(I)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Landroidx/recyclerview/widget/RecyclerView;->v0:Lׅ/bc1;

    .line 54
    .line 55
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f0107e4

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p2

    move/from16 v6, p3

    .line 2
    invoke-direct/range {p0 .. p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    new-instance v0, Landroidx/recyclerview/widget/B;

    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/B;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->B:Landroidx/recyclerview/widget/B;

    .line 4
    new-instance v0, Lׅ/oc1;

    invoke-direct {v0, v1}, Lׅ/oc1;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 5
    new-instance v0, Lׅ/vb1;

    const/16 v3, 0x10

    invoke-direct {v0, v3}, Lׅ/vb1;-><init>(I)V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/vb1;

    .line 6
    new-instance v0, Lׅ/ac1;

    const/4 v9, 0x0

    invoke-direct {v0, v1, v9}, Lׅ/ac1;-><init>(Landroidx/recyclerview/widget/RecyclerView;I)V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->P:Lׅ/ac1;

    .line 7
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->р:Landroid/graphics/Rect;

    .line 8
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->p:Landroid/graphics/Rect;

    .line 9
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->О:Landroid/graphics/RectF;

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->o:Ljava/util/ArrayList;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->C:Ljava/util/ArrayList;

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->С:Ljava/util/ArrayList;

    .line 13
    iput v9, v1, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 14
    iput-boolean v9, v1, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 15
    iput-boolean v9, v1, Landroidx/recyclerview/widget/RecyclerView;->l:Z

    .line 16
    iput v9, v1, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 17
    iput v9, v1, Landroidx/recyclerview/widget/RecyclerView;->n:I

    .line 18
    new-instance v0, Lׅ/cc0;

    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->q:Lׅ/cc0;

    .line 21
    new-instance v0, Lׅ/jt;

    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v10, 0x0

    .line 23
    iput-object v10, v0, Lׅ/jt;->В:Lׅ/cc1;

    .line 24
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->B:Ljava/util/ArrayList;

    const-wide/16 v7, 0x78

    .line 25
    iput-wide v7, v0, Lׅ/jt;->А:J

    .line 26
    iput-wide v7, v0, Lׅ/jt;->A:J

    const-wide/16 v7, 0xfa

    .line 27
    iput-wide v7, v0, Lׅ/jt;->х:J

    .line 28
    iput-wide v7, v0, Lׅ/jt;->Х:J

    const/4 v11, 0x1

    .line 29
    iput-boolean v11, v0, Lׅ/jt;->X:Z

    .line 30
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->x:Ljava/util/ArrayList;

    .line 31
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->y:Ljava/util/ArrayList;

    .line 32
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->у:Ljava/util/ArrayList;

    .line 33
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->К:Ljava/util/ArrayList;

    .line 34
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->K:Ljava/util/ArrayList;

    .line 35
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->Н:Ljava/util/ArrayList;

    .line 36
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->H:Ljava/util/ArrayList;

    .line 37
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->Р:Ljava/util/ArrayList;

    .line 38
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->P:Ljava/util/ArrayList;

    .line 39
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->р:Ljava/util/ArrayList;

    .line 40
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Lׅ/jt;->p:Ljava/util/ArrayList;

    .line 41
    iput-object v0, v1, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 42
    iput v9, v1, Landroidx/recyclerview/widget/RecyclerView;->w:I

    const/4 v0, -0x1

    .line 43
    iput v0, v1, Landroidx/recyclerview/widget/RecyclerView;->z:I

    const/4 v3, 0x1

    .line 44
    iput v3, v1, Landroidx/recyclerview/widget/RecyclerView;->Q:F

    .line 45
    iput v3, v1, Landroidx/recyclerview/widget/RecyclerView;->R:F

    .line 46
    iput-boolean v11, v1, Landroidx/recyclerview/widget/RecyclerView;->S:Z

    .line 47
    new-instance v3, Lׅ/rc1;

    invoke-direct {v3, v1}, Lׅ/rc1;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    iput-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 48
    sget-boolean v3, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    if-eqz v3, :cond_0

    new-instance v3, Lׅ/k90;

    .line 49
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    goto :goto_0

    :cond_0
    move-object v3, v10

    .line 50
    :goto_0
    iput-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->V:Lׅ/k90;

    .line 51
    new-instance v3, Lׅ/qc1;

    .line 52
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 53
    iput v0, v3, Lׅ/qc1;->В:I

    .line 54
    iput v9, v3, Lׅ/qc1;->B:I

    .line 55
    iput v9, v3, Lׅ/qc1;->А:I

    .line 56
    iput v11, v3, Lׅ/qc1;->A:I

    .line 57
    iput v9, v3, Lׅ/qc1;->х:I

    .line 58
    iput-boolean v9, v3, Lׅ/qc1;->Х:Z

    .line 59
    iput-boolean v9, v3, Lׅ/qc1;->X:Z

    .line 60
    iput-boolean v9, v3, Lׅ/qc1;->x:Z

    .line 61
    iput-boolean v9, v3, Lׅ/qc1;->y:Z

    .line 62
    iput-boolean v9, v3, Lׅ/qc1;->у:Z

    .line 63
    iput-boolean v9, v3, Lׅ/qc1;->К:Z

    .line 64
    iput-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 65
    iput-boolean v9, v1, Landroidx/recyclerview/widget/RecyclerView;->b0:Z

    .line 66
    iput-boolean v9, v1, Landroidx/recyclerview/widget/RecyclerView;->c0:Z

    .line 67
    new-instance v3, Lׅ/cc1;

    invoke-direct {v3, v1}, Lׅ/cc1;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 68
    iput-boolean v9, v1, Landroidx/recyclerview/widget/RecyclerView;->d0:Z

    const/4 v12, 0x2

    .line 69
    new-array v5, v12, [I

    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->f0:[I

    .line 70
    new-array v5, v12, [I

    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->h0:[I

    .line 71
    new-array v5, v12, [I

    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->i0:[I

    .line 72
    new-array v5, v12, [I

    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 73
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->k0:Ljava/util/ArrayList;

    .line 74
    new-instance v5, Lׅ/ac1;

    invoke-direct {v5, v1, v11}, Lׅ/ac1;-><init>(Landroidx/recyclerview/widget/RecyclerView;I)V

    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->l0:Lׅ/ac1;

    .line 75
    iput v9, v1, Landroidx/recyclerview/widget/RecyclerView;->n0:I

    .line 76
    iput v9, v1, Landroidx/recyclerview/widget/RecyclerView;->o0:I

    .line 77
    new-instance v5, Lׅ/cc1;

    invoke-direct {v5, v1}, Lׅ/cc1;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    iput-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->p0:Lׅ/cc1;

    .line 78
    invoke-virtual {v1, v11}, Landroid/view/View;->setScrollContainer(Z)V

    .line 79
    invoke-virtual {v1, v11}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 80
    invoke-static {v2}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v5

    .line 81
    invoke-virtual {v5}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v7

    iput v7, v1, Landroidx/recyclerview/widget/RecyclerView;->J:I

    .line 82
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x1a

    if-lt v7, v8, :cond_1

    .line 83
    sget-object v13, Lׅ/u72;->В:Ljava/lang/reflect/Method;

    .line 84
    invoke-static {v5}, Lׅ/hg0;->X(Landroid/view/ViewConfiguration;)F

    move-result v13

    goto :goto_1

    .line 85
    :cond_1
    invoke-static {v5, v2}, Lׅ/u72;->В(Landroid/view/ViewConfiguration;Landroid/content/Context;)F

    move-result v13

    .line 86
    :goto_1
    iput v13, v1, Landroidx/recyclerview/widget/RecyclerView;->Q:F

    if-lt v7, v8, :cond_2

    .line 87
    invoke-static {v5}, Lׅ/hg0;->x(Landroid/view/ViewConfiguration;)F

    move-result v13

    goto :goto_2

    .line 88
    :cond_2
    invoke-static {v5, v2}, Lׅ/u72;->В(Landroid/view/ViewConfiguration;Landroid/content/Context;)F

    move-result v13

    .line 89
    :goto_2
    iput v13, v1, Landroidx/recyclerview/widget/RecyclerView;->R:F

    .line 90
    invoke-virtual {v5}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    move-result v13

    iput v13, v1, Landroidx/recyclerview/widget/RecyclerView;->M:I

    .line 91
    invoke-virtual {v5}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    move-result v5

    iput v5, v1, Landroidx/recyclerview/widget/RecyclerView;->N:I

    .line 92
    invoke-virtual {v1}, Landroid/view/View;->getOverScrollMode()I

    move-result v5

    if-ne v5, v12, :cond_3

    const/4 v5, 0x1

    goto :goto_3

    :cond_3
    const/4 v5, 0x0

    :goto_3
    invoke-virtual {v1, v5}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 93
    iget-object v5, v1, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 94
    iput-object v3, v5, Lׅ/jt;->В:Lׅ/cc1;

    .line 95
    new-instance v3, Lׅ/e3;

    new-instance v5, Lׅ/cc1;

    invoke-direct {v5, v1}, Lׅ/cc1;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-direct {v3, v5}, Lׅ/e3;-><init>(Lׅ/cc1;)V

    iput-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 96
    new-instance v3, Lׅ/ft0;

    new-instance v5, Lׅ/cc1;

    invoke-direct {v5, v1}, Lׅ/cc1;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    invoke-direct {v3, v5}, Lׅ/ft0;-><init>(Lׅ/cc1;)V

    iput-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 97
    sget-object v3, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    if-lt v7, v8, :cond_4

    .line 98
    invoke-static {v1}, Lׅ/n72;->В(Landroid/view/View;)I

    move-result v3

    goto :goto_4

    :cond_4
    const/4 v3, 0x0

    :goto_4
    const/16 v13, 0x8

    if-nez v3, :cond_5

    if-lt v7, v8, :cond_5

    .line 99
    invoke-static {v1, v13}, Lׅ/n72;->B(Landroid/view/View;I)V

    .line 100
    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->getImportantForAccessibility()I

    move-result v3

    if-nez v3, :cond_6

    .line 101
    invoke-virtual {v1, v11}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 102
    :cond_6
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    const-string v5, "accessibility"

    .line 103
    invoke-virtual {v3, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/accessibility/AccessibilityManager;

    iput-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->j:Landroid/view/accessibility/AccessibilityManager;

    .line 104
    new-instance v3, Lׅ/tc1;

    invoke-direct {v3, v1}, Lׅ/tc1;-><init>(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 105
    iput-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->e0:Lׅ/tc1;

    .line 106
    invoke-static {v1, v3}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 107
    sget-object v3, Lׅ/ua1;->В:[I

    invoke-virtual {v2, v4, v3, v6, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v5

    .line 108
    invoke-static/range {v1 .. v6}, Lׅ/t72;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;I)V

    move-object v14, v2

    move-object v15, v4

    move-object v2, v5

    .line 109
    invoke-virtual {v2, v13}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v13

    .line 110
    invoke-virtual {v2, v12, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    if-ne v3, v0, :cond_7

    const/high16 v0, 0x40000

    .line 111
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 112
    :cond_7
    invoke-virtual {v2, v11, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, v1, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    const/4 v0, 0x3

    .line 113
    invoke-virtual {v2, v0, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    const/4 v4, 0x4

    if-eqz v3, :cond_9

    const/4 v3, 0x6

    .line 114
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    check-cast v3, Landroid/graphics/drawable/StateListDrawable;

    const/4 v5, 0x7

    .line 115
    invoke-virtual {v2, v5}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v5

    .line 116
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v6

    check-cast v6, Landroid/graphics/drawable/StateListDrawable;

    const/4 v7, 0x5

    .line 117
    invoke-virtual {v2, v7}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    if-eqz v3, :cond_8

    if-eqz v5, :cond_8

    if-eqz v6, :cond_8

    if-eqz v7, :cond_8

    .line 118
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const/16 v16, 0x3

    .line 119
    new-instance v0, Lׅ/v40;

    const v4, 0x7f0b0103

    .line 120
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    const/16 v18, 0x2

    const v12, 0x7f0b0105

    .line 121
    invoke-virtual {v8, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v12

    const/16 v19, 0x1

    const v11, 0x7f0b0104

    .line 122
    invoke-virtual {v8, v11}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result v8

    move v10, v12

    move-object v12, v2

    move-object v2, v3

    move-object v3, v5

    move-object v5, v7

    move v7, v10

    move-object v10, v6

    move v6, v4

    move-object v4, v10

    move/from16 v11, p3

    const/4 v10, 0x4

    const/16 v17, 0x3

    invoke-direct/range {v0 .. v8}, Lׅ/v40;-><init>(Landroidx/recyclerview/widget/RecyclerView;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;III)V

    goto :goto_5

    .line 123
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Trying to set fast scroller without both required drawables."

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    move/from16 v11, p3

    move-object v12, v2

    const/4 v10, 0x4

    const/16 v17, 0x3

    const/16 v18, 0x2

    const/16 v19, 0x1

    .line 125
    :goto_5
    invoke-virtual {v12}, Landroid/content/res/TypedArray;->recycle()V

    .line 126
    const-string v2, ": Could not instantiate the LayoutManager: "

    if-eqz v13, :cond_d

    .line 127
    invoke-virtual {v13}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    .line 128
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_d

    .line 129
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x2e

    if-ne v3, v4, :cond_a

    .line 130
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_6
    move-object v3, v0

    goto :goto_7

    .line 131
    :cond_a
    const-string v3, "."

    invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_6

    .line 132
    :cond_b
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-class v5, Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v5}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Package;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_6

    .line 133
    :goto_7
    :try_start_0
    invoke-virtual {v1}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 134
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    goto :goto_8

    :catch_0
    move-exception v0

    goto/16 :goto_b

    :catch_1
    move-exception v0

    goto/16 :goto_c

    :catch_2
    move-exception v0

    goto/16 :goto_d

    :catch_3
    move-exception v0

    goto/16 :goto_e

    :catch_4
    move-exception v0

    goto/16 :goto_f

    .line 135
    :cond_c
    invoke-virtual {v14}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    .line 136
    :goto_8
    invoke-static {v3, v9, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    const-class v4, Lׅ/kc1;

    .line 137
    invoke-virtual {v0, v4}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v4
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 138
    :try_start_1
    sget-object v0, Landroidx/recyclerview/widget/RecyclerView;->u0:[Ljava/lang/Class;

    .line 139
    invoke-virtual {v4, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    .line 140
    new-array v5, v10, [Ljava/lang/Object;

    aput-object v14, v5, v9

    aput-object v15, v5, v19

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v5, v18

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v5, v17
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v10, v5

    :goto_9
    const/4 v4, 0x1

    goto :goto_a

    :catch_5
    move-exception v0

    move-object v5, v0

    const/4 v6, 0x0

    .line 141
    :try_start_2
    invoke-virtual {v4, v6}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/InstantiationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_0

    move-object v10, v6

    goto :goto_9

    .line 142
    :goto_a
    :try_start_3
    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 143
    invoke-virtual {v0, v10}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lׅ/kc1;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->N(Lׅ/kc1;)V

    goto/16 :goto_10

    :catch_6
    move-exception v0

    .line 144
    invoke-virtual {v0, v5}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 145
    new-instance v4, Ljava/lang/IllegalStateException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v15}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ": Error creating LayoutManager "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v4
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/InstantiationException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/ClassCastException; {:try_start_3 .. :try_end_3} :catch_0

    .line 146
    :goto_b
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v15}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ": Class is not a LayoutManager "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 147
    :goto_c
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v15}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ": Cannot access non-public constructor "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 148
    :goto_d
    new-instance v4, Ljava/lang/IllegalStateException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v15}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v4, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v4

    .line 149
    :goto_e
    new-instance v4, Ljava/lang/IllegalStateException;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v15}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v4, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v4

    .line 150
    :goto_f
    new-instance v2, Ljava/lang/IllegalStateException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v15}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ": Unable to find LayoutManager "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 151
    :cond_d
    :goto_10
    sget-object v3, Landroidx/recyclerview/widget/RecyclerView;->q0:[I

    invoke-virtual {v14, v15, v3, v11, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v5

    move v6, v11

    move-object v2, v14

    move-object v4, v15

    .line 152
    invoke-static/range {v1 .. v6}, Lׅ/t72;->p(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;I)V

    const/4 v4, 0x1

    .line 153
    invoke-virtual {v5, v9, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    .line 154
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V

    .line 155
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    return-void
.end method

.method public static synthetic A(Landroidx/recyclerview/widget/RecyclerView;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->awakenScrollBars()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic B(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroid/view/ViewGroup;->attachViewToParent(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 4

    .line 1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    instance-of v0, p0, Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    check-cast p0, Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_1
    check-cast p0, Landroid/view/ViewGroup;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-ge v2, v0, :cond_3

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-static {v3}, Landroidx/recyclerview/widget/RecyclerView;->b(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    return-object v3

    .line 34
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    return-object v1
.end method

.method public static h(Landroid/view/View;)Lׅ/sc1;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lׅ/lc1;

    .line 10
    .line 11
    iget-object p0, p0, Lׅ/lc1;->В:Lׅ/sc1;

    .line 12
    .line 13
    return-object p0
.end method

.method public static j()J
    .locals 2

    .line 1
    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    return-wide v0
.end method

.method public static synthetic А(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->detachViewFromParent(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static у(Lׅ/sc1;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sc1;->В:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    :goto_0
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v2, p0, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 15
    .line 16
    if-ne v0, v2, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v2, v0, Landroid/view/View;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    check-cast v0, Landroid/view/View;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move-object v0, v1

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    iput-object v1, p0, Lׅ/sc1;->В:Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    :cond_3
    :goto_1
    return-void
.end method

.method public static synthetic х(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final C()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, " "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Landroid/view/ViewGroup;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ", adapter:"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, ", layout:"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, ", context:"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    return-object v0
.end method

.method public final D(Lׅ/sc1;Lׅ/jg0;)V
    .locals 4

    .line 1
    iget v0, p1, Lׅ/sc1;->y:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p1, Lׅ/sc1;->y:I

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/qc1;->x:Z

    .line 10
    .line 11
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/vb1;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lׅ/sc1;->y()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/sc1;->Х()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Lׅ/sc1;->K()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->f(Lׅ/sc1;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    iget-object v0, v1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lׅ/ao0;

    .line 40
    .line 41
    invoke-virtual {v0, v2, v3, p1}, Lׅ/ao0;->X(JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v0, v1, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lׅ/lv1;

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lׅ/z72;

    .line 53
    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    invoke-static {}, Lׅ/z72;->В()Lׅ/z72;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, p1, v1}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_1
    iput-object p2, v1, Lׅ/z72;->B:Lׅ/jg0;

    .line 64
    .line 65
    iget p1, v1, Lׅ/z72;->В:I

    .line 66
    .line 67
    or-int/lit8 p1, p1, 0x4

    .line 68
    .line 69
    iput p1, v1, Lׅ/z72;->В:I

    .line 70
    .line 71
    return-void
.end method

.method public final E(Landroid/view/View;Landroid/view/View;)V
    .locals 11

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    move-object v0, p2

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    move-object v0, p1

    .line 6
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->р:Landroid/graphics/Rect;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-virtual {v3, v4, v4, v1, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    instance-of v1, v0, Lׅ/lc1;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    check-cast v0, Lׅ/lc1;

    .line 29
    .line 30
    iget-boolean v1, v0, Lׅ/lc1;->А:Z

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    iget-object v0, v0, Lׅ/lc1;->B:Landroid/graphics/Rect;

    .line 35
    .line 36
    iget v1, v3, Landroid/graphics/Rect;->left:I

    .line 37
    .line 38
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 39
    .line 40
    sub-int/2addr v1, v2

    .line 41
    iput v1, v3, Landroid/graphics/Rect;->left:I

    .line 42
    .line 43
    iget v1, v3, Landroid/graphics/Rect;->right:I

    .line 44
    .line 45
    iget v2, v0, Landroid/graphics/Rect;->right:I

    .line 46
    .line 47
    add-int/2addr v1, v2

    .line 48
    iput v1, v3, Landroid/graphics/Rect;->right:I

    .line 49
    .line 50
    iget v1, v3, Landroid/graphics/Rect;->top:I

    .line 51
    .line 52
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 53
    .line 54
    sub-int/2addr v1, v2

    .line 55
    iput v1, v3, Landroid/graphics/Rect;->top:I

    .line 56
    .line 57
    iget v1, v3, Landroid/graphics/Rect;->bottom:I

    .line 58
    .line 59
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 60
    .line 61
    add-int/2addr v1, v0

    .line 62
    iput v1, v3, Landroid/graphics/Rect;->bottom:I

    .line 63
    .line 64
    :cond_1
    if-eqz p2, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0, p2, v3}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1, v3}, Landroid/view/ViewGroup;->offsetRectIntoDescendantCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 73
    .line 74
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 75
    .line 76
    const/4 v1, 0x1

    .line 77
    xor-int/lit8 v9, v0, 0x1

    .line 78
    .line 79
    if-nez p2, :cond_3

    .line 80
    .line 81
    const/4 v10, 0x1

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const/4 v10, 0x0

    .line 84
    :goto_1
    iget-object v8, p0, Landroidx/recyclerview/widget/RecyclerView;->р:Landroid/graphics/Rect;

    .line 85
    .line 86
    move-object v6, p0

    .line 87
    move-object v7, p1

    .line 88
    invoke-virtual/range {v5 .. v10}, Lׅ/kc1;->S(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final F()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lׅ/kx0;->Н(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    or-int/2addr v1, v0

    .line 43
    :cond_2
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    or-int/2addr v1, v0

    .line 57
    :cond_3
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    or-int/2addr v1, v0

    .line 71
    :cond_4
    if-eqz v1, :cond_5

    .line 72
    .line 73
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 76
    .line 77
    .line 78
    :cond_5
    return-void
.end method

.method public final G(IILandroid/view/MotionEvent;I)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->Н()V

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 11
    .line 12
    iget-object v11, v0, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 13
    .line 14
    const/4 v12, 0x1

    .line 15
    const/4 v13, 0x0

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    aput v13, v11, v13

    .line 19
    .line 20
    aput v13, v11, v12

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2, v11}, Landroidx/recyclerview/widget/RecyclerView;->I(II[I)V

    .line 23
    .line 24
    .line 25
    aget v3, v11, v13

    .line 26
    .line 27
    aget v4, v11, v12

    .line 28
    .line 29
    sub-int v5, v1, v3

    .line 30
    .line 31
    sub-int v6, v2, v4

    .line 32
    .line 33
    move v7, v5

    .line 34
    move v8, v6

    .line 35
    move v5, v3

    .line 36
    move v6, v4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x0

    .line 42
    :goto_0
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->C:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 51
    .line 52
    .line 53
    :cond_1
    aput v13, v11, v13

    .line 54
    .line 55
    aput v13, v11, v12

    .line 56
    .line 57
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->h0:[I

    .line 58
    .line 59
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    move/from16 v10, p4

    .line 64
    .line 65
    invoke-virtual/range {v4 .. v11}, Lׅ/kx0;->Х(IIII[II[I)Z

    .line 66
    .line 67
    .line 68
    aget v3, v11, v13

    .line 69
    .line 70
    sub-int/2addr v7, v3

    .line 71
    aget v4, v11, v12

    .line 72
    .line 73
    sub-int/2addr v8, v4

    .line 74
    if-nez v3, :cond_3

    .line 75
    .line 76
    if-eqz v4, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    const/4 v3, 0x0

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    :goto_1
    const/4 v3, 0x1

    .line 82
    :goto_2
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 83
    .line 84
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->h0:[I

    .line 85
    .line 86
    aget v10, v9, v13

    .line 87
    .line 88
    sub-int/2addr v4, v10

    .line 89
    iput v4, v0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 90
    .line 91
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 92
    .line 93
    aget v9, v9, v12

    .line 94
    .line 95
    sub-int/2addr v4, v9

    .line 96
    iput v4, v0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 97
    .line 98
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->i0:[I

    .line 99
    .line 100
    aget v11, v4, v13

    .line 101
    .line 102
    add-int/2addr v11, v10

    .line 103
    aput v11, v4, v13

    .line 104
    .line 105
    aget v10, v4, v12

    .line 106
    .line 107
    add-int/2addr v10, v9

    .line 108
    aput v10, v4, v12

    .line 109
    .line 110
    invoke-virtual {v0}, Landroid/view/View;->getOverScrollMode()I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    const/4 v9, 0x2

    .line 115
    if-eq v4, v9, :cond_b

    .line 116
    .line 117
    if-eqz p3, :cond_a

    .line 118
    .line 119
    invoke-virtual/range {p3 .. p3}, Landroid/view/MotionEvent;->getSource()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    const/16 v9, 0x2002

    .line 124
    .line 125
    and-int/2addr v4, v9

    .line 126
    if-ne v4, v9, :cond_4

    .line 127
    .line 128
    goto/16 :goto_7

    .line 129
    .line 130
    :cond_4
    invoke-virtual/range {p3 .. p3}, Landroid/view/MotionEvent;->getX()F

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    int-to-float v7, v7

    .line 135
    invoke-virtual/range {p3 .. p3}, Landroid/view/MotionEvent;->getY()F

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    int-to-float v8, v8

    .line 140
    const/4 v11, 0x0

    .line 141
    cmpg-float v14, v7, v11

    .line 142
    .line 143
    if-gez v14, :cond_5

    .line 144
    .line 145
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->O()V

    .line 146
    .line 147
    .line 148
    iget-object v14, v0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 149
    .line 150
    neg-float v15, v7

    .line 151
    const/high16 p3, 0x3f800000    # 1.0f

    .line 152
    .line 153
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    int-to-float v10, v10

    .line 158
    div-float/2addr v15, v10

    .line 159
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    int-to-float v10, v10

    .line 164
    div-float/2addr v9, v10

    .line 165
    sub-float v10, p3, v9

    .line 166
    .line 167
    invoke-static {v14, v15, v10}, Lׅ/vy;->В(Landroid/widget/EdgeEffect;FF)V

    .line 168
    .line 169
    .line 170
    :goto_3
    const/4 v9, 0x1

    .line 171
    goto :goto_4

    .line 172
    :cond_5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 173
    .line 174
    cmpl-float v10, v7, v11

    .line 175
    .line 176
    if-lez v10, :cond_6

    .line 177
    .line 178
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->о()V

    .line 179
    .line 180
    .line 181
    iget-object v10, v0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 182
    .line 183
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 184
    .line 185
    .line 186
    move-result v14

    .line 187
    int-to-float v14, v14

    .line 188
    div-float v14, v7, v14

    .line 189
    .line 190
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 191
    .line 192
    .line 193
    move-result v15

    .line 194
    int-to-float v15, v15

    .line 195
    div-float/2addr v9, v15

    .line 196
    invoke-static {v10, v14, v9}, Lׅ/vy;->В(Landroid/widget/EdgeEffect;FF)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_6
    const/4 v9, 0x0

    .line 201
    :goto_4
    cmpg-float v10, v8, v11

    .line 202
    .line 203
    if-gez v10, :cond_7

    .line 204
    .line 205
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->o()V

    .line 206
    .line 207
    .line 208
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 209
    .line 210
    neg-float v10, v8

    .line 211
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    int-to-float v14, v14

    .line 216
    div-float/2addr v10, v14

    .line 217
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 218
    .line 219
    .line 220
    move-result v14

    .line 221
    int-to-float v14, v14

    .line 222
    div-float/2addr v4, v14

    .line 223
    invoke-static {v9, v10, v4}, Lׅ/vy;->В(Landroid/widget/EdgeEffect;FF)V

    .line 224
    .line 225
    .line 226
    :goto_5
    const/4 v9, 0x1

    .line 227
    goto :goto_6

    .line 228
    :cond_7
    cmpl-float v10, v8, v11

    .line 229
    .line 230
    if-lez v10, :cond_8

    .line 231
    .line 232
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->О()V

    .line 233
    .line 234
    .line 235
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 236
    .line 237
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 238
    .line 239
    .line 240
    move-result v10

    .line 241
    int-to-float v10, v10

    .line 242
    div-float v10, v8, v10

    .line 243
    .line 244
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 245
    .line 246
    .line 247
    move-result v14

    .line 248
    int-to-float v14, v14

    .line 249
    div-float/2addr v4, v14

    .line 250
    sub-float v4, p3, v4

    .line 251
    .line 252
    invoke-static {v9, v10, v4}, Lׅ/vy;->В(Landroid/widget/EdgeEffect;FF)V

    .line 253
    .line 254
    .line 255
    goto :goto_5

    .line 256
    :cond_8
    :goto_6
    if-nez v9, :cond_9

    .line 257
    .line 258
    cmpl-float v4, v7, v11

    .line 259
    .line 260
    if-nez v4, :cond_9

    .line 261
    .line 262
    cmpl-float v4, v8, v11

    .line 263
    .line 264
    if-eqz v4, :cond_a

    .line 265
    .line 266
    :cond_9
    sget-object v4, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 267
    .line 268
    invoke-virtual {v0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 269
    .line 270
    .line 271
    :cond_a
    :goto_7
    invoke-virtual/range {p0 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->K(II)V

    .line 272
    .line 273
    .line 274
    :cond_b
    if-nez v5, :cond_c

    .line 275
    .line 276
    if-eqz v6, :cond_d

    .line 277
    .line 278
    :cond_c
    invoke-virtual {v0, v5, v6}, Landroidx/recyclerview/widget/RecyclerView;->p(II)V

    .line 279
    .line 280
    .line 281
    :cond_d
    invoke-virtual {v0}, Landroid/view/View;->awakenScrollBars()Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-nez v1, :cond_e

    .line 286
    .line 287
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 288
    .line 289
    .line 290
    :cond_e
    if-nez v3, :cond_10

    .line 291
    .line 292
    if-nez v5, :cond_10

    .line 293
    .line 294
    if-eqz v6, :cond_f

    .line 295
    .line 296
    goto :goto_8

    .line 297
    :cond_f
    return v13

    .line 298
    :cond_10
    :goto_8
    return v12
.end method

.method public final H(II)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getMinimumWidth()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {p1, v1, v0}, Lׅ/kc1;->X(III)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    add-int/2addr v1, v0

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getMinimumHeight()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {p2, v1, v0}, Lׅ/kc1;->X(III)I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final I(II[I)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->s()V

    .line 5
    .line 6
    .line 7
    sget v0, Lׅ/q22;->В:I

    .line 8
    .line 9
    const-string v0, "RV Scroll"

    .line 10
    .line 11
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->С(Lׅ/qc1;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 25
    .line 26
    invoke-virtual {v3, p1, v1, v0}, Lׅ/kc1;->U(ILׅ/oc1;Lׅ/qc1;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    :goto_0
    if-eqz p2, :cond_1

    .line 33
    .line 34
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 35
    .line 36
    invoke-virtual {v3, p2, v1, v0}, Lׅ/kc1;->W(ILׅ/oc1;Lׅ/qc1;)I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 p2, 0x0

    .line 42
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 46
    .line 47
    invoke-virtual {v0}, Lׅ/ft0;->С()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/4 v3, 0x0

    .line 52
    :goto_2
    if-ge v3, v1, :cond_4

    .line 53
    .line 54
    invoke-virtual {v0, v3}, Lׅ/ft0;->C(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroid/view/View;)Lׅ/sc1;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    if-eqz v5, :cond_3

    .line 63
    .line 64
    iget-object v5, v5, Lׅ/sc1;->x:Lׅ/sc1;

    .line 65
    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    iget-object v5, v5, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 69
    .line 70
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-ne v6, v7, :cond_2

    .line 83
    .line 84
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eq v4, v7, :cond_3

    .line 89
    .line 90
    :cond_2
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    add-int/2addr v7, v6

    .line 95
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    add-int/2addr v8, v4

    .line 100
    invoke-virtual {v5, v6, v4, v7, v8}, Landroid/view/View;->layout(IIII)V

    .line 101
    .line 102
    .line 103
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    const/4 v0, 0x1

    .line 107
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->t(Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 111
    .line 112
    .line 113
    if-eqz p3, :cond_5

    .line 114
    .line 115
    aput p1, p3, v2

    .line 116
    .line 117
    aput p2, p3, v0

    .line 118
    .line 119
    :cond_5
    return-void
.end method

.method public final J(I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 11
    .line 12
    iget-object v1, v0, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, Lׅ/kc1;->х:Lׅ/dl0;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/dl0;->X()V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    const-string p1, "RecyclerView"

    .line 38
    .line 39
    const-string v0, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument."

    .line 40
    .line 41
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    invoke-virtual {v0, p1}, Lׅ/kc1;->V(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->awakenScrollBars()Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final K(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    if-lez p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    if-gez p1, :cond_1

    .line 37
    .line 38
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    or-int/2addr v0, p1

    .line 50
    :cond_1
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_2

    .line 59
    .line 60
    if-lez p2, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    or-int/2addr v0, p1

    .line 74
    :cond_2
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 75
    .line 76
    if-eqz p1, :cond_3

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_3

    .line 83
    .line 84
    if-gez p2, :cond_3

    .line 85
    .line 86
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->onRelease()V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    or-int/2addr v0, p1

    .line 98
    :cond_3
    if-eqz v0, :cond_4

    .line 99
    .line 100
    sget-object p1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 101
    .line 102
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 103
    .line 104
    .line 105
    :cond_4
    return-void
.end method

.method public final L(Lׅ/ec1;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->suppressLayout(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 6
    .line 7
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->B:Landroidx/recyclerview/widget/B;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lׅ/ec1;->unregisterAdapterDataObserver(Lׅ/gc1;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lׅ/jt;->x()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 27
    .line 28
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Lׅ/kc1;->M(Lׅ/oc1;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Lׅ/kc1;->N(Lׅ/oc1;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object v1, v3, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Lׅ/oc1;->A()V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 49
    .line 50
    iget-object v4, v1, Lׅ/e3;->А:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v4, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v1, v4}, Lׅ/e3;->P(Ljava/util/ArrayList;)V

    .line 55
    .line 56
    .line 57
    iget-object v4, v1, Lׅ/e3;->A:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v4, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {v1, v4}, Lׅ/e3;->P(Ljava/util/ArrayList;)V

    .line 62
    .line 63
    .line 64
    iput v0, v1, Lׅ/e3;->В:I

    .line 65
    .line 66
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 67
    .line 68
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 69
    .line 70
    invoke-virtual {p1, v2}, Lׅ/ec1;->registerAdapterDataObserver(Lׅ/gc1;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    invoke-virtual {p1}, Lׅ/kc1;->n()V

    .line 78
    .line 79
    .line 80
    :cond_3
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 81
    .line 82
    iget-object v2, v3, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3}, Lׅ/oc1;->A()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3}, Lׅ/oc1;->А()Lׅ/a4;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    const/4 v3, 0x1

    .line 95
    if-eqz v1, :cond_4

    .line 96
    .line 97
    iget v1, v2, Lׅ/a4;->A:I

    .line 98
    .line 99
    sub-int/2addr v1, v3

    .line 100
    iput v1, v2, Lׅ/a4;->A:I

    .line 101
    .line 102
    :cond_4
    iget v1, v2, Lׅ/a4;->A:I

    .line 103
    .line 104
    if-nez v1, :cond_5

    .line 105
    .line 106
    iget-object v1, v2, Lׅ/a4;->X:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Landroid/util/SparseArray;

    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    :goto_0
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-ge v4, v5, :cond_5

    .line 116
    .line 117
    invoke-virtual {v1, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Lׅ/nc1;

    .line 122
    .line 123
    iget-object v5, v5, Lׅ/nc1;->В:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 126
    .line 127
    .line 128
    add-int/lit8 v4, v4, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    if-eqz p1, :cond_6

    .line 132
    .line 133
    iget p1, v2, Lׅ/a4;->A:I

    .line 134
    .line 135
    add-int/2addr p1, v3

    .line 136
    iput p1, v2, Lׅ/a4;->A:I

    .line 137
    .line 138
    :cond_6
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 139
    .line 140
    iput-boolean v3, p1, Lׅ/qc1;->Х:Z

    .line 141
    .line 142
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->z(Z)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public final M()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/jt;->x()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 10
    .line 11
    iput-object v1, v0, Lׅ/jt;->В:Lׅ/cc1;

    .line 12
    .line 13
    :cond_0
    iput-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 14
    .line 15
    return-void
.end method

.method public final N(Lׅ/kc1;)V
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 11
    .line 12
    iget-object v2, v1, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    iget-object v1, v1, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v1, v1, Lׅ/kc1;->х:Lׅ/dl0;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/dl0;->X()V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 34
    .line 35
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 36
    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1}, Lׅ/jt;->x()V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Lׅ/kc1;->M(Lׅ/oc1;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Lׅ/kc1;->N(Lׅ/oc1;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v2, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Lׅ/oc1;->A()V

    .line 62
    .line 63
    .line 64
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->с:Z

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 69
    .line 70
    iput-boolean v0, v1, Lׅ/kc1;->X:Z

    .line 71
    .line 72
    invoke-virtual {v1, p0}, Lׅ/kc1;->q(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-virtual {v1, v3}, Lׅ/kc1;->c0(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 79
    .line 80
    .line 81
    iput-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    iget-object v1, v2, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Lׅ/oc1;->A()V

    .line 90
    .line 91
    .line 92
    :goto_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 93
    .line 94
    iget-object v3, v1, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v3, Lׅ/cc1;

    .line 97
    .line 98
    iget-object v3, v3, Lׅ/cc1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 99
    .line 100
    iget-object v4, v1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v4, Lׅ/m51;

    .line 103
    .line 104
    invoke-virtual {v4}, Lׅ/m51;->y()V

    .line 105
    .line 106
    .line 107
    iget-object v1, v1, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v1, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    const/4 v5, 0x1

    .line 116
    sub-int/2addr v4, v5

    .line 117
    :goto_1
    if-ltz v4, :cond_7

    .line 118
    .line 119
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    check-cast v6, Landroid/view/View;

    .line 124
    .line 125
    invoke-static {v6}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    if-eqz v6, :cond_6

    .line 130
    .line 131
    iget v7, v6, Lׅ/sc1;->Р:I

    .line 132
    .line 133
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->m()Z

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    if-eqz v8, :cond_5

    .line 138
    .line 139
    iput v7, v6, Lׅ/sc1;->P:I

    .line 140
    .line 141
    iget-object v7, v3, Landroidx/recyclerview/widget/RecyclerView;->k0:Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    iget-object v8, v6, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 148
    .line 149
    sget-object v9, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 150
    .line 151
    invoke-virtual {v8, v7}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 152
    .line 153
    .line 154
    :goto_2
    iput v0, v6, Lׅ/sc1;->Р:I

    .line 155
    .line 156
    :cond_6
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    add-int/lit8 v4, v4, -0x1

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_7
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    :goto_3
    if-ge v0, v1, :cond_8

    .line 167
    .line 168
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4}, Landroid/view/View;->clearAnimation()V

    .line 176
    .line 177
    .line 178
    add-int/lit8 v0, v0, 0x1

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_8
    invoke-virtual {v3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 182
    .line 183
    .line 184
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 185
    .line 186
    if-eqz p1, :cond_a

    .line 187
    .line 188
    iget-object v0, p1, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 189
    .line 190
    if-nez v0, :cond_9

    .line 191
    .line 192
    invoke-virtual {p1, p0}, Lׅ/kc1;->c0(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 193
    .line 194
    .line 195
    iget-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->с:Z

    .line 196
    .line 197
    if-eqz p1, :cond_a

    .line 198
    .line 199
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 200
    .line 201
    iput-boolean v5, p1, Lׅ/kc1;->X:Z

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 205
    .line 206
    new-instance v1, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    const-string v2, "LayoutManager "

    .line 209
    .line 210
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    const-string v2, " is already attached to a RecyclerView:"

    .line 217
    .line 218
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget-object p1, p1, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 222
    .line 223
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw v0

    .line 238
    :cond_a
    :goto_4
    invoke-virtual {v2}, Lׅ/oc1;->К()V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 242
    .line 243
    .line 244
    return-void
.end method

.method public final O()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->q:Lׅ/cc0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroid/widget/EdgeEffect;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/widget/EdgeEffect;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 21
    .line 22
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sub-int/2addr v1, v2

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    sub-int/2addr v1, v2

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sub-int/2addr v2, v3

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    sub-int/2addr v2, v3

    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final P()V
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lׅ/qc1;->В(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->С(Lׅ/qc1;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-boolean v2, v0, Lׅ/qc1;->y:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 14
    .line 15
    .line 16
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/vb1;

    .line 17
    .line 18
    iget-object v4, v3, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, Lׅ/lv1;

    .line 21
    .line 22
    iget-object v5, v3, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v5, Lׅ/lv1;

    .line 25
    .line 26
    invoke-virtual {v4}, Lׅ/lv1;->clear()V

    .line 27
    .line 28
    .line 29
    iget-object v3, v3, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, Lׅ/ao0;

    .line 32
    .line 33
    invoke-virtual {v3}, Lׅ/ao0;->B()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->s()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->w()V

    .line 40
    .line 41
    .line 42
    iget-boolean v4, p0, Landroidx/recyclerview/widget/RecyclerView;->S:Z

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    if-eqz v4, :cond_0

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->hasFocus()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 54
    .line 55
    if-eqz v4, :cond_0

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    move-object v4, v6

    .line 63
    :goto_0
    if-nez v4, :cond_1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView;->c(Landroid/view/View;)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-nez v4, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroid/view/View;)Lׅ/sc1;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    :goto_1
    const-wide/16 v7, -0x1

    .line 78
    .line 79
    const/4 v4, -0x1

    .line 80
    if-nez v6, :cond_3

    .line 81
    .line 82
    iput-wide v7, v0, Lׅ/qc1;->Н:J

    .line 83
    .line 84
    iput v4, v0, Lׅ/qc1;->K:I

    .line 85
    .line 86
    iput v4, v0, Lׅ/qc1;->H:I

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_3
    iget-object v9, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 90
    .line 91
    iget-boolean v9, v9, Lׅ/ec1;->B:Z

    .line 92
    .line 93
    if-eqz v9, :cond_4

    .line 94
    .line 95
    iget-wide v7, v6, Lׅ/sc1;->A:J

    .line 96
    .line 97
    :cond_4
    iput-wide v7, v0, Lׅ/qc1;->Н:J

    .line 98
    .line 99
    iget-boolean v7, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 100
    .line 101
    if-eqz v7, :cond_5

    .line 102
    .line 103
    const/4 v7, -0x1

    .line 104
    goto :goto_2

    .line 105
    :cond_5
    invoke-virtual {v6}, Lׅ/sc1;->Х()Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    if-eqz v7, :cond_6

    .line 110
    .line 111
    iget v7, v6, Lׅ/sc1;->А:I

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    invoke-virtual {v6}, Lׅ/sc1;->getAbsoluteAdapterPosition()I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    :goto_2
    iput v7, v0, Lׅ/qc1;->K:I

    .line 119
    .line 120
    iget-object v6, v6, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 121
    .line 122
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    :cond_7
    :goto_3
    invoke-virtual {v6}, Landroid/view/View;->isFocused()Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-nez v8, :cond_8

    .line 131
    .line 132
    instance-of v8, v6, Landroid/view/ViewGroup;

    .line 133
    .line 134
    if-eqz v8, :cond_8

    .line 135
    .line 136
    invoke-virtual {v6}, Landroid/view/View;->hasFocus()Z

    .line 137
    .line 138
    .line 139
    move-result v8

    .line 140
    if-eqz v8, :cond_8

    .line 141
    .line 142
    check-cast v6, Landroid/view/ViewGroup;

    .line 143
    .line 144
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    if-eq v8, v4, :cond_7

    .line 153
    .line 154
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    goto :goto_3

    .line 159
    :cond_8
    iput v7, v0, Lׅ/qc1;->H:I

    .line 160
    .line 161
    :goto_4
    iget-boolean v6, v0, Lׅ/qc1;->у:Z

    .line 162
    .line 163
    if-eqz v6, :cond_9

    .line 164
    .line 165
    iget-boolean v6, p0, Landroidx/recyclerview/widget/RecyclerView;->c0:Z

    .line 166
    .line 167
    if-eqz v6, :cond_9

    .line 168
    .line 169
    const/4 v6, 0x1

    .line 170
    goto :goto_5

    .line 171
    :cond_9
    const/4 v6, 0x0

    .line 172
    :goto_5
    iput-boolean v6, v0, Lׅ/qc1;->x:Z

    .line 173
    .line 174
    iput-boolean v2, p0, Landroidx/recyclerview/widget/RecyclerView;->c0:Z

    .line 175
    .line 176
    iput-boolean v2, p0, Landroidx/recyclerview/widget/RecyclerView;->b0:Z

    .line 177
    .line 178
    iget-boolean v6, v0, Lׅ/qc1;->К:Z

    .line 179
    .line 180
    iput-boolean v6, v0, Lׅ/qc1;->X:Z

    .line 181
    .line 182
    iget-object v6, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 183
    .line 184
    invoke-virtual {v6}, Lׅ/ec1;->getItemCount()I

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    iput v6, v0, Lׅ/qc1;->х:I

    .line 189
    .line 190
    iget-object v6, p0, Landroidx/recyclerview/widget/RecyclerView;->f0:[I

    .line 191
    .line 192
    invoke-virtual {p0, v6}, Landroidx/recyclerview/widget/RecyclerView;->a([I)V

    .line 193
    .line 194
    .line 195
    iget-boolean v6, v0, Lׅ/qc1;->у:Z

    .line 196
    .line 197
    if-eqz v6, :cond_d

    .line 198
    .line 199
    iget-object v6, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 200
    .line 201
    invoke-virtual {v6}, Lׅ/ft0;->С()I

    .line 202
    .line 203
    .line 204
    move-result v6

    .line 205
    const/4 v7, 0x0

    .line 206
    :goto_6
    if-ge v7, v6, :cond_d

    .line 207
    .line 208
    iget-object v8, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 209
    .line 210
    invoke-virtual {v8, v7}, Lׅ/ft0;->C(I)Landroid/view/View;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    invoke-static {v8}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    invoke-virtual {v8}, Lׅ/sc1;->K()Z

    .line 219
    .line 220
    .line 221
    move-result v9

    .line 222
    if-nez v9, :cond_c

    .line 223
    .line 224
    invoke-virtual {v8}, Lׅ/sc1;->х()Z

    .line 225
    .line 226
    .line 227
    move-result v9

    .line 228
    if-eqz v9, :cond_a

    .line 229
    .line 230
    iget-object v9, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 231
    .line 232
    iget-boolean v9, v9, Lׅ/ec1;->B:Z

    .line 233
    .line 234
    if-nez v9, :cond_a

    .line 235
    .line 236
    goto :goto_7

    .line 237
    :cond_a
    iget-object v9, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 238
    .line 239
    invoke-static {v8}, Lׅ/jt;->А(Lׅ/sc1;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v8}, Lׅ/sc1;->B()Ljava/util/List;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    new-instance v9, Lׅ/jg0;

    .line 249
    .line 250
    const/4 v10, 0x2

    .line 251
    invoke-direct {v9, v10}, Lׅ/jg0;-><init>(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v9, v8}, Lׅ/jg0;->В(Lׅ/sc1;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v5, v8}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v10

    .line 261
    check-cast v10, Lׅ/z72;

    .line 262
    .line 263
    if-nez v10, :cond_b

    .line 264
    .line 265
    invoke-static {}, Lׅ/z72;->В()Lׅ/z72;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    invoke-virtual {v5, v8, v10}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    :cond_b
    iput-object v9, v10, Lׅ/z72;->B:Lׅ/jg0;

    .line 273
    .line 274
    iget v9, v10, Lׅ/z72;->В:I

    .line 275
    .line 276
    or-int/lit8 v9, v9, 0x4

    .line 277
    .line 278
    iput v9, v10, Lׅ/z72;->В:I

    .line 279
    .line 280
    iget-boolean v9, v0, Lׅ/qc1;->x:Z

    .line 281
    .line 282
    if-eqz v9, :cond_c

    .line 283
    .line 284
    invoke-virtual {v8}, Lׅ/sc1;->y()Z

    .line 285
    .line 286
    .line 287
    move-result v9

    .line 288
    if-eqz v9, :cond_c

    .line 289
    .line 290
    invoke-virtual {v8}, Lׅ/sc1;->Х()Z

    .line 291
    .line 292
    .line 293
    move-result v9

    .line 294
    if-nez v9, :cond_c

    .line 295
    .line 296
    invoke-virtual {v8}, Lׅ/sc1;->K()Z

    .line 297
    .line 298
    .line 299
    move-result v9

    .line 300
    if-nez v9, :cond_c

    .line 301
    .line 302
    invoke-virtual {v8}, Lׅ/sc1;->х()Z

    .line 303
    .line 304
    .line 305
    move-result v9

    .line 306
    if-nez v9, :cond_c

    .line 307
    .line 308
    invoke-virtual {p0, v8}, Landroidx/recyclerview/widget/RecyclerView;->f(Lׅ/sc1;)J

    .line 309
    .line 310
    .line 311
    move-result-wide v9

    .line 312
    invoke-virtual {v3, v9, v10, v8}, Lׅ/ao0;->X(JLjava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_c
    :goto_7
    add-int/lit8 v7, v7, 0x1

    .line 316
    .line 317
    goto :goto_6

    .line 318
    :cond_d
    iget-boolean v3, v0, Lׅ/qc1;->К:Z

    .line 319
    .line 320
    const/4 v6, 0x2

    .line 321
    if-eqz v3, :cond_16

    .line 322
    .line 323
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 324
    .line 325
    invoke-virtual {v3}, Lׅ/ft0;->g()I

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    const/4 v7, 0x0

    .line 330
    :goto_8
    if-ge v7, v3, :cond_f

    .line 331
    .line 332
    iget-object v8, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 333
    .line 334
    invoke-virtual {v8, v7}, Lׅ/ft0;->f(I)Landroid/view/View;

    .line 335
    .line 336
    .line 337
    move-result-object v8

    .line 338
    invoke-static {v8}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    invoke-virtual {v8}, Lׅ/sc1;->K()Z

    .line 343
    .line 344
    .line 345
    move-result v9

    .line 346
    if-nez v9, :cond_e

    .line 347
    .line 348
    iget v9, v8, Lׅ/sc1;->А:I

    .line 349
    .line 350
    if-ne v9, v4, :cond_e

    .line 351
    .line 352
    iget v9, v8, Lׅ/sc1;->B:I

    .line 353
    .line 354
    iput v9, v8, Lׅ/sc1;->А:I

    .line 355
    .line 356
    :cond_e
    add-int/lit8 v7, v7, 0x1

    .line 357
    .line 358
    goto :goto_8

    .line 359
    :cond_f
    iget-boolean v3, v0, Lׅ/qc1;->Х:Z

    .line 360
    .line 361
    iput-boolean v2, v0, Lׅ/qc1;->Х:Z

    .line 362
    .line 363
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 364
    .line 365
    iget-object v7, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 366
    .line 367
    invoke-virtual {v4, v7, v0}, Lׅ/kc1;->F(Lׅ/oc1;Lׅ/qc1;)V

    .line 368
    .line 369
    .line 370
    iput-boolean v3, v0, Lׅ/qc1;->Х:Z

    .line 371
    .line 372
    const/4 v3, 0x0

    .line 373
    :goto_9
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 374
    .line 375
    invoke-virtual {v4}, Lׅ/ft0;->С()I

    .line 376
    .line 377
    .line 378
    move-result v4

    .line 379
    if-ge v3, v4, :cond_15

    .line 380
    .line 381
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 382
    .line 383
    invoke-virtual {v4, v3}, Lׅ/ft0;->C(I)Landroid/view/View;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    invoke-virtual {v4}, Lׅ/sc1;->K()Z

    .line 392
    .line 393
    .line 394
    move-result v7

    .line 395
    if-eqz v7, :cond_10

    .line 396
    .line 397
    goto :goto_b

    .line 398
    :cond_10
    invoke-virtual {v5, v4}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v7

    .line 402
    check-cast v7, Lׅ/z72;

    .line 403
    .line 404
    if-eqz v7, :cond_11

    .line 405
    .line 406
    iget v7, v7, Lׅ/z72;->В:I

    .line 407
    .line 408
    and-int/lit8 v7, v7, 0x4

    .line 409
    .line 410
    if-eqz v7, :cond_11

    .line 411
    .line 412
    goto :goto_b

    .line 413
    :cond_11
    invoke-static {v4}, Lׅ/jt;->А(Lׅ/sc1;)V

    .line 414
    .line 415
    .line 416
    iget v7, v4, Lׅ/sc1;->y:I

    .line 417
    .line 418
    and-int/lit16 v7, v7, 0x2000

    .line 419
    .line 420
    if-eqz v7, :cond_12

    .line 421
    .line 422
    const/4 v7, 0x1

    .line 423
    goto :goto_a

    .line 424
    :cond_12
    const/4 v7, 0x0

    .line 425
    :goto_a
    iget-object v8, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 426
    .line 427
    invoke-virtual {v4}, Lׅ/sc1;->B()Ljava/util/List;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 431
    .line 432
    .line 433
    new-instance v8, Lׅ/jg0;

    .line 434
    .line 435
    const/4 v9, 0x2

    .line 436
    invoke-direct {v8, v9}, Lׅ/jg0;-><init>(I)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v8, v4}, Lׅ/jg0;->В(Lׅ/sc1;)V

    .line 440
    .line 441
    .line 442
    if-eqz v7, :cond_13

    .line 443
    .line 444
    invoke-virtual {p0, v4, v8}, Landroidx/recyclerview/widget/RecyclerView;->D(Lׅ/sc1;Lׅ/jg0;)V

    .line 445
    .line 446
    .line 447
    goto :goto_b

    .line 448
    :cond_13
    invoke-virtual {v5, v4}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v7

    .line 452
    check-cast v7, Lׅ/z72;

    .line 453
    .line 454
    if-nez v7, :cond_14

    .line 455
    .line 456
    invoke-static {}, Lׅ/z72;->В()Lׅ/z72;

    .line 457
    .line 458
    .line 459
    move-result-object v7

    .line 460
    invoke-virtual {v5, v4, v7}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    :cond_14
    iget v4, v7, Lׅ/z72;->В:I

    .line 464
    .line 465
    or-int/2addr v4, v6

    .line 466
    iput v4, v7, Lׅ/z72;->В:I

    .line 467
    .line 468
    iput-object v8, v7, Lׅ/z72;->B:Lׅ/jg0;

    .line 469
    .line 470
    :goto_b
    add-int/lit8 v3, v3, 0x1

    .line 471
    .line 472
    goto :goto_9

    .line 473
    :cond_15
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->К()V

    .line 474
    .line 475
    .line 476
    goto :goto_c

    .line 477
    :cond_16
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->К()V

    .line 478
    .line 479
    .line 480
    :goto_c
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView;->t(Z)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 484
    .line 485
    .line 486
    iput v6, v0, Lׅ/qc1;->A:I

    .line 487
    .line 488
    return-void
.end method

.method public final Q(I)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, v0, Lׅ/kc1;->х:Lׅ/dl0;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lׅ/dl0;->X()V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Lׅ/kc1;->L(I)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    add-int/lit8 v0, v0, -0x1

    .line 50
    .line 51
    :goto_0
    if-ltz v0, :cond_3

    .line 52
    .line 53
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lׅ/mc1;

    .line 60
    .line 61
    invoke-virtual {v1, p0, p1}, Lׅ/mc1;->В(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 62
    .line 63
    .line 64
    add-int/lit8 v0, v0, -0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    :goto_1
    return-void
.end method

.method public final R(IIZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "RecyclerView"

    .line 6
    .line 7
    const-string p2, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument."

    .line 8
    .line 9
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {v0}, Lׅ/kc1;->A()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    :cond_2
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/kc1;->х()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    :cond_3
    if-nez p1, :cond_5

    .line 36
    .line 37
    if-eqz p2, :cond_4

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_4
    :goto_0
    return-void

    .line 41
    :cond_5
    :goto_1
    if-eqz p3, :cond_8

    .line 42
    .line 43
    const/4 p3, 0x1

    .line 44
    if-eqz p1, :cond_6

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    :cond_6
    if-eqz p2, :cond_7

    .line 48
    .line 49
    or-int/lit8 v1, v1, 0x2

    .line 50
    .line 51
    :cond_7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, v1, p3}, Lׅ/kx0;->K(II)Z

    .line 56
    .line 57
    .line 58
    :cond_8
    iget-object p3, p0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 59
    .line 60
    const/high16 v0, -0x80000000

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    invoke-virtual {p3, p1, p2, v0, v1}, Lׅ/rc1;->B(IIILandroid/view/animation/Interpolator;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final S(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const-string p1, "RecyclerView"

    .line 11
    .line 12
    const-string v0, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument."

    .line 13
    .line 14
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    invoke-virtual {v0, p0, p1}, Lׅ/kc1;->g0(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final T()V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final U(Z)V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iput v1, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    iget-boolean v2, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 12
    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 16
    .line 17
    :cond_1
    iget v2, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 18
    .line 19
    if-ne v2, v1, :cond_3

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    iget-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    iget-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->Р()V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 43
    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 47
    .line 48
    :cond_3
    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 49
    .line 50
    sub-int/2addr p1, v1

    .line 51
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 52
    .line 53
    return-void
.end method

.method public final X(Lׅ/hc1;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "Cannot add item decoration during a scroll  or layout"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lׅ/kc1;->А(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->C:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->q()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final a([I)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ft0;->С()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    aput v0, p1, v2

    .line 13
    .line 14
    aput v0, p1, v1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const v3, 0x7fffffff

    .line 18
    .line 19
    .line 20
    const/high16 v4, -0x80000000

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    :goto_0
    if-ge v5, v0, :cond_4

    .line 24
    .line 25
    iget-object v6, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 26
    .line 27
    invoke-virtual {v6, v5}, Lׅ/ft0;->C(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-static {v6}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-virtual {v6}, Lׅ/sc1;->K()Z

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    if-eqz v7, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v6}, Lׅ/sc1;->getLayoutPosition()I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-ge v6, v3, :cond_2

    .line 47
    .line 48
    move v3, v6

    .line 49
    :cond_2
    if-le v6, v4, :cond_3

    .line 50
    .line 51
    move v4, v6

    .line 52
    :cond_3
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    aput v3, p1, v2

    .line 56
    .line 57
    aput v4, p1, v1

    .line 58
    .line 59
    return-void
.end method

.method public final addFocusables(Ljava/util/ArrayList;II)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/view/ViewGroup;->addFocusables(Ljava/util/ArrayList;II)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Landroid/view/View;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_0

    .line 6
    .line 7
    if-eq v0, p0, :cond_0

    .line 8
    .line 9
    instance-of v1, v0, Landroid/view/View;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    move-object p1, v0

    .line 14
    check-cast p1, Landroid/view/View;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    if-ne v0, p0, :cond_1

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    return-object p1
.end method

.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/lc1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 6
    .line 7
    check-cast p1, Lׅ/lc1;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/kc1;->Х(Lׅ/lc1;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public final computeHorizontalScrollExtent()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/kc1;->A()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lׅ/kc1;->у(Lׅ/qc1;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final computeHorizontalScrollOffset()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/kc1;->A()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lׅ/kc1;->К(Lׅ/qc1;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final computeHorizontalScrollRange()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/kc1;->A()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lׅ/kc1;->K(Lׅ/qc1;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final computeVerticalScrollExtent()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/kc1;->х()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lׅ/kc1;->Н(Lׅ/qc1;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final computeVerticalScrollOffset()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/kc1;->х()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lׅ/kc1;->H(Lׅ/qc1;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final computeVerticalScrollRange()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Lׅ/kc1;->х()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lׅ/kc1;->Р(Lׅ/qc1;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public final d(I)Lׅ/sc1;
    .locals 5

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/ft0;->g()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v0, :cond_3

    .line 15
    .line 16
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 17
    .line 18
    invoke-virtual {v3, v2}, Lׅ/ft0;->f(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {v3}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    invoke-virtual {v3}, Lׅ/sc1;->Х()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView;->e(Lׅ/sc1;)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-ne v4, p1, :cond_2

    .line 39
    .line 40
    iget-object v1, v3, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 41
    .line 42
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 43
    .line 44
    iget-object v4, v4, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v4, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    move-object v1, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    return-object v3

    .line 57
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    return-object v1
.end method

.method public final dispatchNestedFling(FFZ)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Lׅ/kx0;->А(FFZ)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final dispatchNestedPreFling(FF)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lׅ/kx0;->A(FF)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final dispatchNestedPreScroll(II[I[I)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v3, 0x0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move-object v4, p3

    .line 9
    move-object v5, p4

    .line 10
    invoke-virtual/range {v0 .. v5}, Lׅ/kx0;->х(III[I[I)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final dispatchNestedScroll(IIII[I)Z
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-virtual/range {v0 .. v7}, Lׅ/kx0;->Х(IIII[II[I)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/View;->onPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public final dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->dispatchThawSelfOnly(Landroid/util/SparseArray;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final dispatchSaveInstanceState(Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->dispatchFreezeSelfOnly(Landroid/util/SparseArray;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->C:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Lׅ/hc1;

    .line 19
    .line 20
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 21
    .line 22
    invoke-virtual {v4, p1, p0, v5}, Lׅ/hc1;->onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lׅ/qc1;)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v3, v3, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iget-boolean v4, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 44
    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/4 v4, 0x0

    .line 53
    :goto_1
    const/high16 v5, 0x43870000    # 270.0f

    .line 54
    .line 55
    invoke-virtual {p1, v5}, Landroid/graphics/Canvas;->rotate(F)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    neg-int v5, v5

    .line 63
    add-int/2addr v5, v4

    .line 64
    int-to-float v4, v5

    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-virtual {p1, v4, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 67
    .line 68
    .line 69
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 70
    .line 71
    if-eqz v4, :cond_2

    .line 72
    .line 73
    invoke-virtual {v4, p1}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    const/4 v4, 0x1

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    const/4 v4, 0x0

    .line 82
    :goto_2
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    const/4 v4, 0x0

    .line 87
    :goto_3
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 88
    .line 89
    if-eqz v1, :cond_6

    .line 90
    .line 91
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_6

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    iget-boolean v5, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 102
    .line 103
    if-eqz v5, :cond_4

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    int-to-float v5, v5

    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    int-to-float v6, v6

    .line 115
    invoke-virtual {p1, v5, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 116
    .line 117
    .line 118
    :cond_4
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 119
    .line 120
    if-eqz v5, :cond_5

    .line 121
    .line 122
    invoke-virtual {v5, p1}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_5

    .line 127
    .line 128
    const/4 v5, 0x1

    .line 129
    goto :goto_4

    .line 130
    :cond_5
    const/4 v5, 0x0

    .line 131
    :goto_4
    or-int/2addr v4, v5

    .line 132
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 133
    .line 134
    .line 135
    :cond_6
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 136
    .line 137
    if-eqz v1, :cond_9

    .line 138
    .line 139
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_9

    .line 144
    .line 145
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    iget-boolean v6, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 154
    .line 155
    if-eqz v6, :cond_7

    .line 156
    .line 157
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    goto :goto_5

    .line 162
    :cond_7
    const/4 v6, 0x0

    .line 163
    :goto_5
    const/high16 v7, 0x42b40000    # 90.0f

    .line 164
    .line 165
    invoke-virtual {p1, v7}, Landroid/graphics/Canvas;->rotate(F)V

    .line 166
    .line 167
    .line 168
    int-to-float v6, v6

    .line 169
    neg-int v5, v5

    .line 170
    int-to-float v5, v5

    .line 171
    invoke-virtual {p1, v6, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 172
    .line 173
    .line 174
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 175
    .line 176
    if-eqz v5, :cond_8

    .line 177
    .line 178
    invoke-virtual {v5, p1}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_8

    .line 183
    .line 184
    const/4 v5, 0x1

    .line 185
    goto :goto_6

    .line 186
    :cond_8
    const/4 v5, 0x0

    .line 187
    :goto_6
    or-int/2addr v4, v5

    .line 188
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 189
    .line 190
    .line 191
    :cond_9
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 192
    .line 193
    if-eqz v1, :cond_c

    .line 194
    .line 195
    invoke-virtual {v1}, Landroid/widget/EdgeEffect;->isFinished()Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-nez v1, :cond_c

    .line 200
    .line 201
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    const/high16 v5, 0x43340000    # 180.0f

    .line 206
    .line 207
    invoke-virtual {p1, v5}, Landroid/graphics/Canvas;->rotate(F)V

    .line 208
    .line 209
    .line 210
    iget-boolean v5, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 211
    .line 212
    if-eqz v5, :cond_a

    .line 213
    .line 214
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    neg-int v5, v5

    .line 219
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    add-int/2addr v6, v5

    .line 224
    int-to-float v5, v6

    .line 225
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    neg-int v6, v6

    .line 230
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    add-int/2addr v7, v6

    .line 235
    int-to-float v6, v7

    .line 236
    invoke-virtual {p1, v5, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 237
    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_a
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    neg-int v5, v5

    .line 245
    int-to-float v5, v5

    .line 246
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 247
    .line 248
    .line 249
    move-result v6

    .line 250
    neg-int v6, v6

    .line 251
    int-to-float v6, v6

    .line 252
    invoke-virtual {p1, v5, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 253
    .line 254
    .line 255
    :goto_7
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 256
    .line 257
    if-eqz v5, :cond_b

    .line 258
    .line 259
    invoke-virtual {v5, p1}, Landroid/widget/EdgeEffect;->draw(Landroid/graphics/Canvas;)Z

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    if-eqz v5, :cond_b

    .line 264
    .line 265
    const/4 v2, 0x1

    .line 266
    :cond_b
    or-int/2addr v4, v2

    .line 267
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 268
    .line 269
    .line 270
    :cond_c
    if-nez v4, :cond_d

    .line 271
    .line 272
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 273
    .line 274
    if-eqz p1, :cond_d

    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    if-lez p1, :cond_d

    .line 281
    .line 282
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 283
    .line 284
    invoke-virtual {p1}, Lׅ/jt;->К()Z

    .line 285
    .line 286
    .line 287
    move-result p1

    .line 288
    if-eqz p1, :cond_d

    .line 289
    .line 290
    goto :goto_8

    .line 291
    :cond_d
    move v3, v4

    .line 292
    :goto_8
    if-eqz v3, :cond_e

    .line 293
    .line 294
    sget-object p1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 295
    .line 296
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 297
    .line 298
    .line 299
    :cond_e
    return-void
.end method

.method public final drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final e(Lׅ/sc1;)I
    .locals 7

    .line 1
    iget v0, p1, Lׅ/sc1;->y:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x20c

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Lׅ/sc1;->A()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget p1, p1, Lׅ/sc1;->B:I

    .line 17
    .line 18
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/e3;->А:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    :goto_0
    if-ge v3, v2, :cond_9

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lׅ/d3;

    .line 36
    .line 37
    iget v5, v4, Lׅ/d3;->В:I

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    if-eq v5, v6, :cond_7

    .line 41
    .line 42
    const/4 v6, 0x2

    .line 43
    if-eq v5, v6, :cond_5

    .line 44
    .line 45
    const/16 v6, 0x8

    .line 46
    .line 47
    if-eq v5, v6, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    iget v5, v4, Lׅ/d3;->B:I

    .line 51
    .line 52
    if-ne v5, p1, :cond_3

    .line 53
    .line 54
    iget p1, v4, Lׅ/d3;->A:I

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    if-ge v5, p1, :cond_4

    .line 58
    .line 59
    add-int/lit8 p1, p1, -0x1

    .line 60
    .line 61
    :cond_4
    iget v4, v4, Lׅ/d3;->A:I

    .line 62
    .line 63
    if-gt v4, p1, :cond_8

    .line 64
    .line 65
    add-int/lit8 p1, p1, 0x1

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_5
    iget v5, v4, Lׅ/d3;->B:I

    .line 69
    .line 70
    if-gt v5, p1, :cond_8

    .line 71
    .line 72
    iget v4, v4, Lׅ/d3;->A:I

    .line 73
    .line 74
    add-int/2addr v5, v4

    .line 75
    if-le v5, p1, :cond_6

    .line 76
    .line 77
    :goto_1
    return v1

    .line 78
    :cond_6
    sub-int/2addr p1, v4

    .line 79
    goto :goto_2

    .line 80
    :cond_7
    iget v5, v4, Lׅ/d3;->B:I

    .line 81
    .line 82
    if-gt v5, p1, :cond_8

    .line 83
    .line 84
    iget v4, v4, Lׅ/d3;->A:I

    .line 85
    .line 86
    add-int/2addr p1, v4

    .line 87
    :cond_8
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_9
    return p1
.end method

.method public final f(Lׅ/sc1;)J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ec1;->B:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p1, Lׅ/sc1;->A:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget p1, p1, Lׅ/sc1;->B:I

    .line 11
    .line 12
    int-to-long v0, p1

    .line 13
    return-wide v0
.end method

.method public final focusSearch(Landroid/view/View;I)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 8
    .line 9
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    const/4 v5, 0x0

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->m()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    iget-boolean v3, v0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 29
    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v3, 0x0

    .line 35
    :goto_0
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    iget-object v7, v0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 40
    .line 41
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 42
    .line 43
    const/16 v9, 0x11

    .line 44
    .line 45
    const/16 v11, 0x21

    .line 46
    .line 47
    const/4 v13, 0x0

    .line 48
    const/4 v14, 0x2

    .line 49
    if-eqz v3, :cond_b

    .line 50
    .line 51
    if-eq v2, v14, :cond_1

    .line 52
    .line 53
    if-ne v2, v4, :cond_b

    .line 54
    .line 55
    :cond_1
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 56
    .line 57
    invoke-virtual {v3}, Lׅ/kc1;->х()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    if-ne v2, v14, :cond_2

    .line 64
    .line 65
    const/16 v3, 0x82

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const/16 v3, 0x21

    .line 69
    .line 70
    :goto_1
    invoke-virtual {v6, v0, v1, v3}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    if-nez v3, :cond_3

    .line 75
    .line 76
    const/4 v3, 0x1

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    const/4 v3, 0x0

    .line 79
    :goto_2
    if-nez v3, :cond_8

    .line 80
    .line 81
    iget-object v15, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 82
    .line 83
    invoke-virtual {v15}, Lׅ/kc1;->A()Z

    .line 84
    .line 85
    .line 86
    move-result v15

    .line 87
    if-eqz v15, :cond_8

    .line 88
    .line 89
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 90
    .line 91
    iget-object v3, v3, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 92
    .line 93
    sget-object v15, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 94
    .line 95
    invoke-virtual {v3}, Landroid/view/View;->getLayoutDirection()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-ne v3, v4, :cond_4

    .line 100
    .line 101
    const/4 v3, 0x1

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    const/4 v3, 0x0

    .line 104
    :goto_3
    if-ne v2, v14, :cond_5

    .line 105
    .line 106
    const/4 v15, 0x1

    .line 107
    goto :goto_4

    .line 108
    :cond_5
    const/4 v15, 0x0

    .line 109
    :goto_4
    xor-int/2addr v3, v15

    .line 110
    if-eqz v3, :cond_6

    .line 111
    .line 112
    const/16 v3, 0x42

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_6
    const/16 v3, 0x11

    .line 116
    .line 117
    :goto_5
    invoke-virtual {v6, v0, v1, v3}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    if-nez v3, :cond_7

    .line 122
    .line 123
    const/4 v3, 0x1

    .line 124
    goto :goto_6

    .line 125
    :cond_7
    const/4 v3, 0x0

    .line 126
    :cond_8
    :goto_6
    if-eqz v3, :cond_a

    .line 127
    .line 128
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->Н()V

    .line 129
    .line 130
    .line 131
    invoke-virtual/range {p0 .. p1}, Landroidx/recyclerview/widget/RecyclerView;->c(Landroid/view/View;)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-nez v3, :cond_9

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_9
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 139
    .line 140
    .line 141
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 142
    .line 143
    invoke-virtual {v3, v1, v2, v8, v7}, Lׅ/kc1;->r(Landroid/view/View;ILׅ/oc1;Lׅ/qc1;)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v5}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 147
    .line 148
    .line 149
    :cond_a
    invoke-virtual {v6, v0, v1, v2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    goto :goto_8

    .line 154
    :cond_b
    invoke-virtual {v6, v0, v1, v2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    if-nez v6, :cond_d

    .line 159
    .line 160
    if-eqz v3, :cond_d

    .line 161
    .line 162
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->Н()V

    .line 163
    .line 164
    .line 165
    invoke-virtual/range {p0 .. p1}, Landroidx/recyclerview/widget/RecyclerView;->c(Landroid/view/View;)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    if-nez v3, :cond_c

    .line 170
    .line 171
    :goto_7
    return-object v13

    .line 172
    :cond_c
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 173
    .line 174
    .line 175
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 176
    .line 177
    invoke-virtual {v3, v1, v2, v8, v7}, Lׅ/kc1;->r(Landroid/view/View;ILׅ/oc1;Lׅ/qc1;)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-virtual {v0, v5}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 182
    .line 183
    .line 184
    goto :goto_8

    .line 185
    :cond_d
    move-object v3, v6

    .line 186
    :goto_8
    if-eqz v3, :cond_f

    .line 187
    .line 188
    invoke-virtual {v3}, Landroid/view/View;->hasFocusable()Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-nez v6, :cond_f

    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    if-nez v4, :cond_e

    .line 199
    .line 200
    invoke-super/range {p0 .. p2}, Landroid/view/ViewGroup;->focusSearch(Landroid/view/View;I)Landroid/view/View;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    return-object v1

    .line 205
    :cond_e
    invoke-virtual {v0, v3, v13}, Landroidx/recyclerview/widget/RecyclerView;->E(Landroid/view/View;Landroid/view/View;)V

    .line 206
    .line 207
    .line 208
    return-object v1

    .line 209
    :cond_f
    if-eqz v3, :cond_11

    .line 210
    .line 211
    if-eq v3, v0, :cond_11

    .line 212
    .line 213
    if-ne v3, v1, :cond_10

    .line 214
    .line 215
    goto :goto_9

    .line 216
    :cond_10
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->c(Landroid/view/View;)Landroid/view/View;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    if-nez v6, :cond_12

    .line 221
    .line 222
    :cond_11
    :goto_9
    const/4 v4, 0x0

    .line 223
    goto/16 :goto_d

    .line 224
    .line 225
    :cond_12
    if-nez v1, :cond_13

    .line 226
    .line 227
    goto/16 :goto_d

    .line 228
    .line 229
    :cond_13
    invoke-virtual/range {p0 .. p1}, Landroidx/recyclerview/widget/RecyclerView;->c(Landroid/view/View;)Landroid/view/View;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    if-nez v6, :cond_14

    .line 234
    .line 235
    goto/16 :goto_d

    .line 236
    .line 237
    :cond_14
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView;->р:Landroid/graphics/Rect;

    .line 246
    .line 247
    invoke-virtual {v8, v5, v5, v6, v7}, Landroid/graphics/Rect;->set(IIII)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 255
    .line 256
    .line 257
    move-result v7

    .line 258
    iget-object v13, v0, Landroidx/recyclerview/widget/RecyclerView;->p:Landroid/graphics/Rect;

    .line 259
    .line 260
    invoke-virtual {v13, v5, v5, v6, v7}, Landroid/graphics/Rect;->set(IIII)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0, v1, v8}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v3, v13}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 267
    .line 268
    .line 269
    iget-object v6, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 270
    .line 271
    iget-object v6, v6, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 272
    .line 273
    sget-object v7, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 274
    .line 275
    invoke-virtual {v6}, Landroid/view/View;->getLayoutDirection()I

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    if-ne v6, v4, :cond_15

    .line 280
    .line 281
    const/4 v6, -0x1

    .line 282
    goto :goto_a

    .line 283
    :cond_15
    const/4 v6, 0x1

    .line 284
    :goto_a
    iget v15, v8, Landroid/graphics/Rect;->left:I

    .line 285
    .line 286
    iget v5, v13, Landroid/graphics/Rect;->left:I

    .line 287
    .line 288
    if-lt v15, v5, :cond_16

    .line 289
    .line 290
    iget v7, v8, Landroid/graphics/Rect;->right:I

    .line 291
    .line 292
    if-gt v7, v5, :cond_17

    .line 293
    .line 294
    :cond_16
    iget v7, v8, Landroid/graphics/Rect;->right:I

    .line 295
    .line 296
    iget v12, v13, Landroid/graphics/Rect;->right:I

    .line 297
    .line 298
    if-ge v7, v12, :cond_17

    .line 299
    .line 300
    const/4 v5, 0x1

    .line 301
    goto :goto_b

    .line 302
    :cond_17
    iget v7, v8, Landroid/graphics/Rect;->right:I

    .line 303
    .line 304
    iget v12, v13, Landroid/graphics/Rect;->right:I

    .line 305
    .line 306
    if-gt v7, v12, :cond_18

    .line 307
    .line 308
    if-lt v15, v12, :cond_19

    .line 309
    .line 310
    :cond_18
    if-le v15, v5, :cond_19

    .line 311
    .line 312
    const/4 v5, -0x1

    .line 313
    goto :goto_b

    .line 314
    :cond_19
    const/4 v5, 0x0

    .line 315
    :goto_b
    iget v7, v8, Landroid/graphics/Rect;->top:I

    .line 316
    .line 317
    iget v12, v13, Landroid/graphics/Rect;->top:I

    .line 318
    .line 319
    if-lt v7, v12, :cond_1a

    .line 320
    .line 321
    iget v15, v8, Landroid/graphics/Rect;->bottom:I

    .line 322
    .line 323
    if-gt v15, v12, :cond_1b

    .line 324
    .line 325
    :cond_1a
    iget v15, v8, Landroid/graphics/Rect;->bottom:I

    .line 326
    .line 327
    iget v10, v13, Landroid/graphics/Rect;->bottom:I

    .line 328
    .line 329
    if-ge v15, v10, :cond_1b

    .line 330
    .line 331
    const/4 v7, 0x1

    .line 332
    goto :goto_c

    .line 333
    :cond_1b
    iget v8, v8, Landroid/graphics/Rect;->bottom:I

    .line 334
    .line 335
    iget v10, v13, Landroid/graphics/Rect;->bottom:I

    .line 336
    .line 337
    if-gt v8, v10, :cond_1c

    .line 338
    .line 339
    if-lt v7, v10, :cond_1d

    .line 340
    .line 341
    :cond_1c
    if-le v7, v12, :cond_1d

    .line 342
    .line 343
    const/4 v7, -0x1

    .line 344
    goto :goto_c

    .line 345
    :cond_1d
    const/4 v7, 0x0

    .line 346
    :goto_c
    if-eq v2, v4, :cond_23

    .line 347
    .line 348
    if-eq v2, v14, :cond_22

    .line 349
    .line 350
    if-eq v2, v9, :cond_21

    .line 351
    .line 352
    if-eq v2, v11, :cond_20

    .line 353
    .line 354
    const/16 v6, 0x42

    .line 355
    .line 356
    if-eq v2, v6, :cond_1f

    .line 357
    .line 358
    const/16 v6, 0x82

    .line 359
    .line 360
    if-ne v2, v6, :cond_1e

    .line 361
    .line 362
    if-lez v7, :cond_11

    .line 363
    .line 364
    goto :goto_d

    .line 365
    :cond_1e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 366
    .line 367
    new-instance v3, Ljava/lang/StringBuilder;

    .line 368
    .line 369
    const-string v4, "Invalid direction: "

    .line 370
    .line 371
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    throw v1

    .line 392
    :cond_1f
    if-lez v5, :cond_11

    .line 393
    .line 394
    goto :goto_d

    .line 395
    :cond_20
    if-gez v7, :cond_11

    .line 396
    .line 397
    goto :goto_d

    .line 398
    :cond_21
    if-gez v5, :cond_11

    .line 399
    .line 400
    goto :goto_d

    .line 401
    :cond_22
    if-gtz v7, :cond_24

    .line 402
    .line 403
    if-nez v7, :cond_11

    .line 404
    .line 405
    mul-int v5, v5, v6

    .line 406
    .line 407
    if-lez v5, :cond_11

    .line 408
    .line 409
    goto :goto_d

    .line 410
    :cond_23
    if-ltz v7, :cond_24

    .line 411
    .line 412
    if-nez v7, :cond_11

    .line 413
    .line 414
    mul-int v5, v5, v6

    .line 415
    .line 416
    if-gez v5, :cond_11

    .line 417
    .line 418
    :cond_24
    :goto_d
    if-eqz v4, :cond_25

    .line 419
    .line 420
    return-object v3

    .line 421
    :cond_25
    invoke-super/range {p0 .. p2}, Landroid/view/ViewGroup;->focusSearch(Landroid/view/View;I)Landroid/view/View;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    return-object v1
.end method

.method public final g(Landroid/view/View;)Lׅ/sc1;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v2, "View "

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, " is not a direct child of "

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    :goto_0
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public final generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/kc1;->p()Lׅ/lc1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v2, "RecyclerView has no LayoutManager"

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lׅ/kc1;->О(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/lc1;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RecyclerView has no LayoutManager"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Lׅ/kc1;->O(Landroid/view/ViewGroup$LayoutParams;)Lׅ/lc1;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RecyclerView has no LayoutManager"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "androidx.recyclerview.widget.RecyclerView"

    .line 2
    .line 3
    return-object v0
.end method

.method public final getBaseline()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    return v0

    .line 10
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->getBaseline()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public final getChildDrawingOrder(II)I
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->getChildDrawingOrder(II)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final getClipToPadding()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 2
    .line 3
    return v0
.end method

.method public final hasNestedScrollingParent()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lׅ/kx0;->у(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public final i(Landroid/view/View;)Landroid/graphics/Rect;
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/lc1;

    .line 6
    .line 7
    iget-boolean v1, v0, Lׅ/lc1;->А:Z

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/lc1;->B:Landroid/graphics/Rect;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 15
    .line 16
    iget-boolean v3, v1, Lׅ/qc1;->X:Z

    .line 17
    .line 18
    if-eqz v3, :cond_2

    .line 19
    .line 20
    iget-object v3, v0, Lׅ/lc1;->В:Lׅ/sc1;

    .line 21
    .line 22
    invoke-virtual {v3}, Lׅ/sc1;->y()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    iget-object v3, v0, Lׅ/lc1;->В:Lׅ/sc1;

    .line 29
    .line 30
    invoke-virtual {v3}, Lׅ/sc1;->х()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    :cond_1
    :goto_0
    return-object v2

    .line 37
    :cond_2
    const/4 v3, 0x0

    .line 38
    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 39
    .line 40
    .line 41
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->C:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    const/4 v6, 0x0

    .line 48
    :goto_1
    if-ge v6, v5, :cond_3

    .line 49
    .line 50
    iget-object v7, p0, Landroidx/recyclerview/widget/RecyclerView;->р:Landroid/graphics/Rect;

    .line 51
    .line 52
    invoke-virtual {v7, v3, v3, v3, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    check-cast v8, Lׅ/hc1;

    .line 60
    .line 61
    invoke-virtual {v8, v7, p1, p0, v1}, Lׅ/hc1;->getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lׅ/qc1;)V

    .line 62
    .line 63
    .line 64
    iget v8, v2, Landroid/graphics/Rect;->left:I

    .line 65
    .line 66
    iget v9, v7, Landroid/graphics/Rect;->left:I

    .line 67
    .line 68
    add-int/2addr v8, v9

    .line 69
    iput v8, v2, Landroid/graphics/Rect;->left:I

    .line 70
    .line 71
    iget v8, v2, Landroid/graphics/Rect;->top:I

    .line 72
    .line 73
    iget v9, v7, Landroid/graphics/Rect;->top:I

    .line 74
    .line 75
    add-int/2addr v8, v9

    .line 76
    iput v8, v2, Landroid/graphics/Rect;->top:I

    .line 77
    .line 78
    iget v8, v2, Landroid/graphics/Rect;->right:I

    .line 79
    .line 80
    iget v9, v7, Landroid/graphics/Rect;->right:I

    .line 81
    .line 82
    add-int/2addr v8, v9

    .line 83
    iput v8, v2, Landroid/graphics/Rect;->right:I

    .line 84
    .line 85
    iget v8, v2, Landroid/graphics/Rect;->bottom:I

    .line 86
    .line 87
    iget v7, v7, Landroid/graphics/Rect;->bottom:I

    .line 88
    .line 89
    add-int/2addr v8, v7

    .line 90
    iput v8, v2, Landroid/graphics/Rect;->bottom:I

    .line 91
    .line 92
    add-int/lit8 v6, v6, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    iput-boolean v3, v0, Lׅ/lc1;->А:Z

    .line 96
    .line 97
    return-object v2
.end method

.method public final isAttachedToWindow()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->с:Z

    .line 2
    .line 3
    return v0
.end method

.method public final isLayoutSuppressed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public final isNestedScrollingEnabled()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lׅ/kx0;->В:Z

    .line 6
    .line 7
    return v0
.end method

.method public final k()Lׅ/kx0;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->g0:Lׅ/kx0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/kx0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/kx0;-><init>(Landroid/view/ViewGroup;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->g0:Lׅ/kx0;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->g0:Lׅ/kx0;

    .line 13
    .line 14
    return-object v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/e3;->y()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public final m()Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final n(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x2

    .line 7
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lׅ/kc1;->V(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->awakenScrollBars()Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final o()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->q:Lׅ/cc0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroid/widget/EdgeEffect;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/widget/EdgeEffect;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 21
    .line 22
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sub-int/2addr v1, v2

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    sub-int/2addr v1, v2

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sub-int/2addr v2, v3

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    sub-int/2addr v2, v3

    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->с:Z

    .line 9
    .line 10
    iget-boolean v2, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x0

    .line 23
    :goto_0
    iput-boolean v2, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 24
    .line 25
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    iput-boolean v1, v2, Lׅ/kc1;->X:Z

    .line 30
    .line 31
    :cond_1
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->d0:Z

    .line 32
    .line 33
    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 34
    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    sget-object v0, Lׅ/m90;->y:Ljava/lang/ThreadLocal;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lׅ/m90;

    .line 44
    .line 45
    iput-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 46
    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    new-instance v1, Lׅ/m90;

    .line 50
    .line 51
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v2, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v2, v1, Lׅ/m90;->B:Ljava/util/ArrayList;

    .line 60
    .line 61
    new-instance v2, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v2, v1, Lׅ/m90;->x:Ljava/util/ArrayList;

    .line 67
    .line 68
    iput-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 69
    .line 70
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getDisplay()Landroid/view/Display;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-nez v2, :cond_2

    .line 81
    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    invoke-virtual {v1}, Landroid/view/Display;->getRefreshRate()F

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    const/high16 v2, 0x41f00000    # 30.0f

    .line 89
    .line 90
    cmpl-float v2, v1, v2

    .line 91
    .line 92
    if-ltz v2, :cond_2

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    const/high16 v1, 0x42700000    # 60.0f

    .line 96
    .line 97
    :goto_1
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 98
    .line 99
    const v3, 0x4e6e6b28    # 1.0E9f

    .line 100
    .line 101
    .line 102
    div-float/2addr v3, v1

    .line 103
    float-to-long v3, v3

    .line 104
    iput-wide v3, v2, Lׅ/m90;->X:J

    .line 105
    .line 106
    invoke-virtual {v0, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 110
    .line 111
    iget-object v0, v0, Lׅ/m90;->B:Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    :cond_4
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/jt;->x()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 16
    .line 17
    iget-object v2, v1, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    iget-object v1, v1, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v1, v1, Lׅ/kc1;->х:Lׅ/dl0;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lׅ/dl0;->X()V

    .line 36
    .line 37
    .line 38
    :cond_1
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->с:Z

    .line 39
    .line 40
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    iput-boolean v0, v1, Lׅ/kc1;->X:Z

    .line 45
    .line 46
    invoke-virtual {v1, p0}, Lׅ/kc1;->q(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->k0:Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->l0:Lׅ/ac1;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/vb1;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    :goto_0
    sget-object v0, Lׅ/z72;->A:Lׅ/k61;

    .line 65
    .line 66
    invoke-virtual {v0}, Lׅ/k61;->В()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    sget-boolean v0, Landroidx/recyclerview/widget/RecyclerView;->t0:Z

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    iget-object v0, v0, Lׅ/m90;->B:Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    const/4 v0, 0x0

    .line 87
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 88
    .line 89
    :cond_4
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->C:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lׅ/hc1;

    .line 18
    .line 19
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 20
    .line 21
    invoke-virtual {v3, p1, p0, v4}, Lׅ/hc1;->onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lׅ/qc1;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public final onGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto/16 :goto_8

    .line 11
    .line 12
    :cond_0
    iget-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    goto/16 :goto_8

    .line 17
    .line 18
    :cond_1
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/16 v4, 0x8

    .line 23
    .line 24
    if-ne v2, v4, :cond_12

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getSource()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    and-int/lit8 v2, v2, 0x2

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 36
    .line 37
    invoke-virtual {v2}, Lׅ/kc1;->х()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    const/16 v2, 0x9

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    neg-float v2, v2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/4 v2, 0x0

    .line 52
    :goto_0
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 53
    .line 54
    invoke-virtual {v5}, Lׅ/kc1;->A()Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_3

    .line 59
    .line 60
    const/16 v5, 0xa

    .line 61
    .line 62
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    goto :goto_2

    .line 67
    :cond_3
    :goto_1
    const/4 v5, 0x0

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getSource()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const/high16 v5, 0x400000

    .line 74
    .line 75
    and-int/2addr v2, v5

    .line 76
    if-eqz v2, :cond_6

    .line 77
    .line 78
    const/16 v2, 0x1a

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 85
    .line 86
    invoke-virtual {v5}, Lׅ/kc1;->х()Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_5

    .line 91
    .line 92
    neg-float v2, v2

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 95
    .line 96
    invoke-virtual {v5}, Lׅ/kc1;->A()Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_6

    .line 101
    .line 102
    move v5, v2

    .line 103
    const/4 v2, 0x0

    .line 104
    goto :goto_2

    .line 105
    :cond_6
    const/4 v2, 0x0

    .line 106
    goto :goto_1

    .line 107
    :goto_2
    cmpl-float v6, v2, v4

    .line 108
    .line 109
    if-nez v6, :cond_7

    .line 110
    .line 111
    cmpl-float v4, v5, v4

    .line 112
    .line 113
    if-eqz v4, :cond_12

    .line 114
    .line 115
    :cond_7
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView;->Q:F

    .line 116
    .line 117
    mul-float v5, v5, v4

    .line 118
    .line 119
    float-to-int v4, v5

    .line 120
    iget v5, v0, Landroidx/recyclerview/widget/RecyclerView;->R:F

    .line 121
    .line 122
    mul-float v2, v2, v5

    .line 123
    .line 124
    float-to-int v2, v2

    .line 125
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 126
    .line 127
    if-nez v5, :cond_8

    .line 128
    .line 129
    const-string v1, "RecyclerView"

    .line 130
    .line 131
    const-string v2, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument."

    .line 132
    .line 133
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    return v3

    .line 137
    :cond_8
    iget-boolean v6, v0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 138
    .line 139
    if-eqz v6, :cond_9

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_9
    iget-object v6, v0, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 143
    .line 144
    aput v3, v6, v3

    .line 145
    .line 146
    const/4 v7, 0x1

    .line 147
    aput v3, v6, v7

    .line 148
    .line 149
    invoke-virtual {v5}, Lׅ/kc1;->A()Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 154
    .line 155
    invoke-virtual {v8}, Lׅ/kc1;->х()Z

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    if-eqz v8, :cond_a

    .line 160
    .line 161
    or-int/lit8 v9, v5, 0x2

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_a
    move v9, v5

    .line 165
    :goto_3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 166
    .line 167
    .line 168
    move-result-object v10

    .line 169
    const/4 v14, 0x1

    .line 170
    invoke-virtual {v10, v9, v14}, Lׅ/kx0;->K(II)Z

    .line 171
    .line 172
    .line 173
    if-eqz v5, :cond_b

    .line 174
    .line 175
    move v12, v4

    .line 176
    goto :goto_4

    .line 177
    :cond_b
    const/4 v12, 0x0

    .line 178
    :goto_4
    if-eqz v8, :cond_c

    .line 179
    .line 180
    move v13, v2

    .line 181
    goto :goto_5

    .line 182
    :cond_c
    const/4 v13, 0x0

    .line 183
    :goto_5
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->h0:[I

    .line 184
    .line 185
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    iget-object v15, v0, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 190
    .line 191
    move-object/from16 v16, v9

    .line 192
    .line 193
    invoke-virtual/range {v11 .. v16}, Lׅ/kx0;->х(III[I[I)Z

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    if-eqz v9, :cond_d

    .line 198
    .line 199
    aget v9, v6, v3

    .line 200
    .line 201
    sub-int/2addr v4, v9

    .line 202
    aget v6, v6, v7

    .line 203
    .line 204
    sub-int/2addr v2, v6

    .line 205
    :cond_d
    if-eqz v5, :cond_e

    .line 206
    .line 207
    move v5, v4

    .line 208
    goto :goto_6

    .line 209
    :cond_e
    const/4 v5, 0x0

    .line 210
    :goto_6
    if-eqz v8, :cond_f

    .line 211
    .line 212
    move v6, v2

    .line 213
    goto :goto_7

    .line 214
    :cond_f
    const/4 v6, 0x0

    .line 215
    :goto_7
    invoke-virtual {v0, v5, v6, v1, v14}, Landroidx/recyclerview/widget/RecyclerView;->G(IILandroid/view/MotionEvent;I)Z

    .line 216
    .line 217
    .line 218
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 219
    .line 220
    if-eqz v1, :cond_11

    .line 221
    .line 222
    if-nez v4, :cond_10

    .line 223
    .line 224
    if-eqz v2, :cond_11

    .line 225
    .line 226
    :cond_10
    invoke-virtual {v1, v0, v4, v2}, Lׅ/m90;->В(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 227
    .line 228
    .line 229
    :cond_11
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {v1, v14}, Lׅ/kx0;->Н(I)V

    .line 234
    .line 235
    .line 236
    :cond_12
    :goto_8
    return v3
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 8

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_2

    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->c:Lׅ/v40;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->с(Landroid/view/MotionEvent;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->F()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 22
    .line 23
    .line 24
    return v2

    .line 25
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :cond_2
    invoke-virtual {v0}, Lׅ/kc1;->A()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 36
    .line 37
    invoke-virtual {v3}, Lׅ/kc1;->х()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 42
    .line 43
    if-nez v4, :cond_3

    .line 44
    .line 45
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    iput-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 50
    .line 51
    :cond_3
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 52
    .line 53
    invoke-virtual {v4, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    const/4 v6, 0x2

    .line 65
    const/high16 v7, 0x3f000000    # 0.5f

    .line 66
    .line 67
    if-eqz v4, :cond_c

    .line 68
    .line 69
    if-eq v4, v2, :cond_b

    .line 70
    .line 71
    if-eq v4, v6, :cond_7

    .line 72
    .line 73
    const/4 v0, 0x3

    .line 74
    if-eq v4, v0, :cond_6

    .line 75
    .line 76
    const/4 v0, 0x5

    .line 77
    if-eq v4, v0, :cond_5

    .line 78
    .line 79
    const/4 v0, 0x6

    .line 80
    if-eq v4, v0, :cond_4

    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->u(Landroid/view/MotionEvent;)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_1

    .line 88
    .line 89
    :cond_5
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 94
    .line 95
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    add-float/2addr v0, v7

    .line 100
    float-to-int v0, v0

    .line 101
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 102
    .line 103
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->E:I

    .line 104
    .line 105
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getY(I)F

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    add-float/2addr p1, v7

    .line 110
    float-to-int p1, p1

    .line 111
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 112
    .line 113
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->F:I

    .line 114
    .line 115
    goto/16 :goto_1

    .line 116
    .line 117
    :cond_6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->F()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_1

    .line 124
    .line 125
    :cond_7
    iget v4, p0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 126
    .line 127
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-gez v4, :cond_8

    .line 132
    .line 133
    new-instance p1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v0, "Error processing scroll; pointer index for id "

    .line 136
    .line 137
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v0, " not found. Did any MotionEvents get skipped?"

    .line 146
    .line 147
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    const-string v0, "RecyclerView"

    .line 155
    .line 156
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    return v1

    .line 160
    :cond_8
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    add-float/2addr v5, v7

    .line 165
    float-to-int v5, v5

    .line 166
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    add-float/2addr p1, v7

    .line 171
    float-to-int p1, p1

    .line 172
    iget v4, p0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 173
    .line 174
    if-eq v4, v2, :cond_10

    .line 175
    .line 176
    iget v4, p0, Landroidx/recyclerview/widget/RecyclerView;->E:I

    .line 177
    .line 178
    sub-int v4, v5, v4

    .line 179
    .line 180
    iget v6, p0, Landroidx/recyclerview/widget/RecyclerView;->F:I

    .line 181
    .line 182
    sub-int v6, p1, v6

    .line 183
    .line 184
    iget v7, p0, Landroidx/recyclerview/widget/RecyclerView;->J:I

    .line 185
    .line 186
    if-eqz v0, :cond_9

    .line 187
    .line 188
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-le v0, v7, :cond_9

    .line 193
    .line 194
    iput v5, p0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 195
    .line 196
    const/4 v0, 0x1

    .line 197
    goto :goto_0

    .line 198
    :cond_9
    const/4 v0, 0x0

    .line 199
    :goto_0
    if-eqz v3, :cond_a

    .line 200
    .line 201
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-le v3, v7, :cond_a

    .line 206
    .line 207
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 208
    .line 209
    const/4 v0, 0x1

    .line 210
    :cond_a
    if-eqz v0, :cond_10

    .line 211
    .line 212
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 213
    .line 214
    .line 215
    goto :goto_1

    .line 216
    :cond_b
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 217
    .line 218
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->clear()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p1, v1}, Lׅ/kx0;->Н(I)V

    .line 226
    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_c
    iget-boolean v4, p0, Landroidx/recyclerview/widget/RecyclerView;->g:Z

    .line 230
    .line 231
    if-eqz v4, :cond_d

    .line 232
    .line 233
    iput-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->g:Z

    .line 234
    .line 235
    :cond_d
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    iput v4, p0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 240
    .line 241
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    add-float/2addr v4, v7

    .line 246
    float-to-int v4, v4

    .line 247
    iput v4, p0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 248
    .line 249
    iput v4, p0, Landroidx/recyclerview/widget/RecyclerView;->E:I

    .line 250
    .line 251
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 252
    .line 253
    .line 254
    move-result p1

    .line 255
    add-float/2addr p1, v7

    .line 256
    float-to-int p1, p1

    .line 257
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 258
    .line 259
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->F:I

    .line 260
    .line 261
    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 262
    .line 263
    if-ne p1, v6, :cond_e

    .line 264
    .line 265
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-virtual {p1, v2}, Lׅ/kx0;->Н(I)V

    .line 280
    .line 281
    .line 282
    :cond_e
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->i0:[I

    .line 283
    .line 284
    aput v1, p1, v2

    .line 285
    .line 286
    aput v1, p1, v1

    .line 287
    .line 288
    if-eqz v3, :cond_f

    .line 289
    .line 290
    or-int/lit8 v0, v0, 0x2

    .line 291
    .line 292
    :cond_f
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    invoke-virtual {p1, v0, v1}, Lׅ/kx0;->K(II)Z

    .line 297
    .line 298
    .line 299
    :cond_10
    :goto_1
    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 300
    .line 301
    if-ne p1, v2, :cond_11

    .line 302
    .line 303
    return v2

    .line 304
    :cond_11
    :goto_2
    return v1
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    sget p1, Lׅ/q22;->В:I

    .line 2
    .line 3
    const-string p1, "RV OnLayout"

    .line 4
    .line 5
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->Р()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 16
    .line 17
    return-void
.end method

.method public final onMeasure(II)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->H(II)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {v0}, Lׅ/kc1;->i()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 16
    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 28
    .line 29
    iget-object v5, v5, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    invoke-virtual {v5, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->H(II)V

    .line 32
    .line 33
    .line 34
    const/high16 v5, 0x40000000    # 2.0f

    .line 35
    .line 36
    if-ne v0, v5, :cond_1

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    :cond_1
    iput-boolean v2, p0, Landroidx/recyclerview/widget/RecyclerView;->m0:Z

    .line 42
    .line 43
    if-nez v2, :cond_5

    .line 44
    .line 45
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 46
    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget v0, v3, Lׅ/qc1;->A:I

    .line 51
    .line 52
    if-ne v0, v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->P()V

    .line 55
    .line 56
    .line 57
    :cond_3
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 58
    .line 59
    invoke-virtual {v0, p1, p2}, Lׅ/kc1;->Z(II)V

    .line 60
    .line 61
    .line 62
    iput-boolean v1, v3, Lׅ/qc1;->y:Z

    .line 63
    .line 64
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->р()V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 68
    .line 69
    invoke-virtual {v0, p1, p2}, Lׅ/kc1;->b0(II)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 73
    .line 74
    invoke-virtual {v0}, Lׅ/kc1;->e0()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    invoke-static {v2, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    invoke-static {v4, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    invoke-virtual {v0, v2, v4}, Lׅ/kc1;->Z(II)V

    .line 99
    .line 100
    .line 101
    iput-boolean v1, v3, Lׅ/qc1;->y:Z

    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->р()V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 107
    .line 108
    invoke-virtual {v0, p1, p2}, Lׅ/kc1;->b0(II)V

    .line 109
    .line 110
    .line 111
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->n0:I

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->o0:I

    .line 122
    .line 123
    :cond_5
    :goto_0
    return-void

    .line 124
    :cond_6
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->a:Z

    .line 125
    .line 126
    if-eqz v0, :cond_7

    .line 127
    .line 128
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 129
    .line 130
    iget-object v0, v0, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 131
    .line 132
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->H(II)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_7
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->i:Z

    .line 137
    .line 138
    if-eqz v0, :cond_9

    .line 139
    .line 140
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->s()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->w()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/RecyclerView;->t(Z)V

    .line 150
    .line 151
    .line 152
    iget-boolean v0, v3, Lׅ/qc1;->К:Z

    .line 153
    .line 154
    if-eqz v0, :cond_8

    .line 155
    .line 156
    iput-boolean v1, v3, Lׅ/qc1;->X:Z

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_8
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 160
    .line 161
    invoke-virtual {v0}, Lׅ/e3;->A()V

    .line 162
    .line 163
    .line 164
    iput-boolean v2, v3, Lׅ/qc1;->X:Z

    .line 165
    .line 166
    :goto_1
    iput-boolean v2, p0, Landroidx/recyclerview/widget/RecyclerView;->i:Z

    .line 167
    .line 168
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_9
    iget-boolean v0, v3, Lׅ/qc1;->К:Z

    .line 173
    .line 174
    if-eqz v0, :cond_a

    .line 175
    .line 176
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 181
    .line 182
    .line 183
    move-result p2

    .line 184
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :cond_a
    :goto_2
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 189
    .line 190
    if-eqz v0, :cond_b

    .line 191
    .line 192
    invoke-virtual {v0}, Lׅ/ec1;->getItemCount()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    iput v0, v3, Lׅ/qc1;->х:I

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_b
    iput v2, v3, Lׅ/qc1;->х:I

    .line 200
    .line 201
    :goto_3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 205
    .line 206
    iget-object v0, v0, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 207
    .line 208
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->H(II)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 212
    .line 213
    .line 214
    iput-boolean v2, v3, Lׅ/qc1;->X:Z

    .line 215
    .line 216
    return-void
.end method

.method public final onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->m()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 10
    .line 11
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->x:Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 12
    .line 13
    iget-object p1, p1, Landroidx/customview/view/AbsSavedState;->B:Landroid/os/Parcelable;

    .line 14
    .line 15
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 2
    .line 3
    invoke-super {p0}, Landroid/view/ViewGroup;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->x:Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView$SavedState;->X:Landroid/os/Parcelable;

    .line 15
    .line 16
    iput-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$SavedState;->X:Landroid/os/Parcelable;

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lׅ/kc1;->J()Landroid/os/Parcelable;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iput-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$SavedState;->X:Landroid/os/Parcelable;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    const/4 v1, 0x0

    .line 31
    iput-object v1, v0, Landroidx/recyclerview/widget/RecyclerView$SavedState;->X:Landroid/os/Parcelable;

    .line 32
    .line 33
    return-object v0
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    if-ne p1, p3, :cond_1

    .line 5
    .line 6
    if-eq p2, p4, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    return-void

    .line 10
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 12
    .line 13
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 14
    .line 15
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 16
    .line 17
    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 18
    .line 19
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_59

    .line 9
    .line 10
    iget-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView;->g:Z

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_27

    .line 15
    .line 16
    :cond_0
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->c:Lׅ/v40;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x3

    .line 20
    const/4 v6, 0x2

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, 0x1

    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_1
    invoke-virtual/range {p0 .. p1}, Landroidx/recyclerview/widget/RecyclerView;->с(Landroid/view/MotionEvent;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_2
    iget v9, v2, Lׅ/v40;->B:I

    .line 41
    .line 42
    iget v10, v2, Lׅ/v40;->o:I

    .line 43
    .line 44
    if-nez v10, :cond_3

    .line 45
    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :cond_3
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    if-nez v10, :cond_7

    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    invoke-virtual {v2, v9, v10}, Lׅ/v40;->B(FF)Z

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    .line 71
    .line 72
    .line 73
    move-result v11

    .line 74
    invoke-virtual {v2, v10, v11}, Lׅ/v40;->В(FF)Z

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    if-nez v9, :cond_4

    .line 79
    .line 80
    if-eqz v10, :cond_e

    .line 81
    .line 82
    :cond_4
    if-eqz v10, :cond_5

    .line 83
    .line 84
    iput v8, v2, Lׅ/v40;->C:I

    .line 85
    .line 86
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    float-to-int v9, v9

    .line 91
    int-to-float v9, v9

    .line 92
    iput v9, v2, Lׅ/v40;->P:F

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    if-eqz v9, :cond_6

    .line 96
    .line 97
    iput v6, v2, Lׅ/v40;->C:I

    .line 98
    .line 99
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    float-to-int v9, v9

    .line 104
    int-to-float v9, v9

    .line 105
    iput v9, v2, Lׅ/v40;->Н:F

    .line 106
    .line 107
    :cond_6
    :goto_0
    invoke-virtual {v2, v6}, Lׅ/v40;->A(I)V

    .line 108
    .line 109
    .line 110
    goto/16 :goto_2

    .line 111
    .line 112
    :cond_7
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 113
    .line 114
    .line 115
    move-result v10

    .line 116
    if-ne v10, v8, :cond_8

    .line 117
    .line 118
    iget v10, v2, Lׅ/v40;->o:I

    .line 119
    .line 120
    if-ne v10, v6, :cond_8

    .line 121
    .line 122
    iput v7, v2, Lׅ/v40;->Н:F

    .line 123
    .line 124
    iput v7, v2, Lׅ/v40;->P:F

    .line 125
    .line 126
    invoke-virtual {v2, v8}, Lׅ/v40;->A(I)V

    .line 127
    .line 128
    .line 129
    iput v3, v2, Lׅ/v40;->C:I

    .line 130
    .line 131
    goto/16 :goto_2

    .line 132
    .line 133
    :cond_8
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    if-ne v10, v6, :cond_e

    .line 138
    .line 139
    iget v10, v2, Lׅ/v40;->o:I

    .line 140
    .line 141
    if-ne v10, v6, :cond_e

    .line 142
    .line 143
    invoke-virtual {v2}, Lׅ/v40;->х()V

    .line 144
    .line 145
    .line 146
    iget v10, v2, Lׅ/v40;->C:I

    .line 147
    .line 148
    const/high16 v11, 0x40000000    # 2.0f

    .line 149
    .line 150
    if-ne v10, v8, :cond_b

    .line 151
    .line 152
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    iget-object v14, v2, Lׅ/v40;->с:[I

    .line 157
    .line 158
    aput v9, v14, v3

    .line 159
    .line 160
    iget v12, v2, Lׅ/v40;->р:I

    .line 161
    .line 162
    sub-int/2addr v12, v9

    .line 163
    aput v12, v14, v8

    .line 164
    .line 165
    int-to-float v13, v9

    .line 166
    int-to-float v12, v12

    .line 167
    invoke-static {v12, v10}, Ljava/lang/Math;->min(FF)F

    .line 168
    .line 169
    .line 170
    move-result v10

    .line 171
    invoke-static {v13, v10}, Ljava/lang/Math;->max(FF)F

    .line 172
    .line 173
    .line 174
    move-result v13

    .line 175
    iget v10, v2, Lׅ/v40;->Р:I

    .line 176
    .line 177
    int-to-float v10, v10

    .line 178
    sub-float/2addr v10, v13

    .line 179
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    cmpg-float v10, v10, v11

    .line 184
    .line 185
    if-gez v10, :cond_9

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_9
    iget v12, v2, Lׅ/v40;->P:F

    .line 189
    .line 190
    iget-object v10, v2, Lׅ/v40;->О:Landroidx/recyclerview/widget/RecyclerView;

    .line 191
    .line 192
    invoke-virtual {v10}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollRange()I

    .line 193
    .line 194
    .line 195
    move-result v15

    .line 196
    iget-object v10, v2, Lׅ/v40;->О:Landroidx/recyclerview/widget/RecyclerView;

    .line 197
    .line 198
    invoke-virtual {v10}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollOffset()I

    .line 199
    .line 200
    .line 201
    move-result v16

    .line 202
    iget v10, v2, Lׅ/v40;->р:I

    .line 203
    .line 204
    move/from16 v17, v10

    .line 205
    .line 206
    invoke-static/range {v12 .. v17}, Lׅ/v40;->А(FF[IIII)I

    .line 207
    .line 208
    .line 209
    move-result v10

    .line 210
    if-eqz v10, :cond_a

    .line 211
    .line 212
    iget-object v12, v2, Lׅ/v40;->О:Landroidx/recyclerview/widget/RecyclerView;

    .line 213
    .line 214
    invoke-virtual {v12, v10, v3}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 215
    .line 216
    .line 217
    :cond_a
    iput v13, v2, Lׅ/v40;->P:F

    .line 218
    .line 219
    :cond_b
    :goto_1
    iget v10, v2, Lׅ/v40;->C:I

    .line 220
    .line 221
    if-ne v10, v6, :cond_e

    .line 222
    .line 223
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    .line 224
    .line 225
    .line 226
    move-result v10

    .line 227
    iget-object v14, v2, Lׅ/v40;->С:[I

    .line 228
    .line 229
    aput v9, v14, v3

    .line 230
    .line 231
    iget v12, v2, Lׅ/v40;->p:I

    .line 232
    .line 233
    sub-int/2addr v12, v9

    .line 234
    aput v12, v14, v8

    .line 235
    .line 236
    int-to-float v9, v9

    .line 237
    int-to-float v12, v12

    .line 238
    invoke-static {v12, v10}, Ljava/lang/Math;->min(FF)F

    .line 239
    .line 240
    .line 241
    move-result v10

    .line 242
    invoke-static {v9, v10}, Ljava/lang/Math;->max(FF)F

    .line 243
    .line 244
    .line 245
    move-result v13

    .line 246
    iget v9, v2, Lׅ/v40;->K:I

    .line 247
    .line 248
    int-to-float v9, v9

    .line 249
    sub-float/2addr v9, v13

    .line 250
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 251
    .line 252
    .line 253
    move-result v9

    .line 254
    cmpg-float v9, v9, v11

    .line 255
    .line 256
    if-gez v9, :cond_c

    .line 257
    .line 258
    goto :goto_2

    .line 259
    :cond_c
    iget v12, v2, Lׅ/v40;->Н:F

    .line 260
    .line 261
    iget-object v9, v2, Lׅ/v40;->О:Landroidx/recyclerview/widget/RecyclerView;

    .line 262
    .line 263
    invoke-virtual {v9}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollRange()I

    .line 264
    .line 265
    .line 266
    move-result v15

    .line 267
    iget-object v9, v2, Lׅ/v40;->О:Landroidx/recyclerview/widget/RecyclerView;

    .line 268
    .line 269
    invoke-virtual {v9}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    .line 270
    .line 271
    .line 272
    move-result v16

    .line 273
    iget v9, v2, Lׅ/v40;->p:I

    .line 274
    .line 275
    move/from16 v17, v9

    .line 276
    .line 277
    invoke-static/range {v12 .. v17}, Lׅ/v40;->А(FF[IIII)I

    .line 278
    .line 279
    .line 280
    move-result v9

    .line 281
    if-eqz v9, :cond_d

    .line 282
    .line 283
    iget-object v10, v2, Lׅ/v40;->О:Landroidx/recyclerview/widget/RecyclerView;

    .line 284
    .line 285
    invoke-virtual {v10, v3, v9}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    .line 286
    .line 287
    .line 288
    :cond_d
    iput v13, v2, Lׅ/v40;->Н:F

    .line 289
    .line 290
    :cond_e
    :goto_2
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-eq v2, v5, :cond_f

    .line 295
    .line 296
    if-ne v2, v8, :cond_10

    .line 297
    .line 298
    :cond_f
    iput-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->c:Lׅ/v40;

    .line 299
    .line 300
    :cond_10
    const/4 v2, 0x1

    .line 301
    :goto_3
    if-eqz v2, :cond_11

    .line 302
    .line 303
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->F()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 307
    .line 308
    .line 309
    return v8

    .line 310
    :cond_11
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 311
    .line 312
    if-nez v2, :cond_12

    .line 313
    .line 314
    goto/16 :goto_27

    .line 315
    .line 316
    :cond_12
    invoke-virtual {v2}, Lׅ/kc1;->A()Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 321
    .line 322
    invoke-virtual {v9}, Lׅ/kc1;->х()Z

    .line 323
    .line 324
    .line 325
    move-result v9

    .line 326
    iget-object v10, v0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 327
    .line 328
    if-nez v10, :cond_13

    .line 329
    .line 330
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 331
    .line 332
    .line 333
    move-result-object v10

    .line 334
    iput-object v10, v0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 335
    .line 336
    :cond_13
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 337
    .line 338
    .line 339
    move-result v10

    .line 340
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 341
    .line 342
    .line 343
    move-result v11

    .line 344
    iget-object v12, v0, Landroidx/recyclerview/widget/RecyclerView;->i0:[I

    .line 345
    .line 346
    if-nez v10, :cond_14

    .line 347
    .line 348
    aput v3, v12, v8

    .line 349
    .line 350
    aput v3, v12, v3

    .line 351
    .line 352
    :cond_14
    invoke-static {v1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 353
    .line 354
    .line 355
    move-result-object v13

    .line 356
    aget v14, v12, v3

    .line 357
    .line 358
    int-to-float v14, v14

    .line 359
    aget v15, v12, v8

    .line 360
    .line 361
    int-to-float v15, v15

    .line 362
    invoke-virtual {v13, v14, v15}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 363
    .line 364
    .line 365
    const/high16 v14, 0x3f000000    # 0.5f

    .line 366
    .line 367
    if-eqz v10, :cond_56

    .line 368
    .line 369
    const-string v15, "RecyclerView"

    .line 370
    .line 371
    if-eq v10, v8, :cond_26

    .line 372
    .line 373
    if-eq v10, v6, :cond_18

    .line 374
    .line 375
    if-eq v10, v5, :cond_17

    .line 376
    .line 377
    const/4 v2, 0x5

    .line 378
    if-eq v10, v2, :cond_16

    .line 379
    .line 380
    const/4 v2, 0x6

    .line 381
    if-eq v10, v2, :cond_15

    .line 382
    .line 383
    goto/16 :goto_25

    .line 384
    .line 385
    :cond_15
    invoke-virtual/range {p0 .. p1}, Landroidx/recyclerview/widget/RecyclerView;->u(Landroid/view/MotionEvent;)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_25

    .line 389
    .line 390
    :cond_16
    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 391
    .line 392
    .line 393
    move-result v2

    .line 394
    iput v2, v0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 395
    .line 396
    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getX(I)F

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    add-float/2addr v2, v14

    .line 401
    float-to-int v2, v2

    .line 402
    iput v2, v0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 403
    .line 404
    iput v2, v0, Landroidx/recyclerview/widget/RecyclerView;->E:I

    .line 405
    .line 406
    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getY(I)F

    .line 407
    .line 408
    .line 409
    move-result v1

    .line 410
    add-float/2addr v1, v14

    .line 411
    float-to-int v1, v1

    .line 412
    iput v1, v0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 413
    .line 414
    iput v1, v0, Landroidx/recyclerview/widget/RecyclerView;->F:I

    .line 415
    .line 416
    goto/16 :goto_25

    .line 417
    .line 418
    :cond_17
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->F()V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 422
    .line 423
    .line 424
    goto/16 :goto_25

    .line 425
    .line 426
    :cond_18
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 427
    .line 428
    invoke-virtual {v1, v4}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 429
    .line 430
    .line 431
    move-result v4

    .line 432
    if-gez v4, :cond_19

    .line 433
    .line 434
    new-instance v1, Ljava/lang/StringBuilder;

    .line 435
    .line 436
    const-string v2, "Error processing scroll; pointer index for id "

    .line 437
    .line 438
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    iget v2, v0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 442
    .line 443
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    const-string v2, " not found. Did any MotionEvents get skipped?"

    .line 447
    .line 448
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    invoke-static {v15, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 456
    .line 457
    .line 458
    return v3

    .line 459
    :cond_19
    invoke-virtual {v1, v4}, Landroid/view/MotionEvent;->getX(I)F

    .line 460
    .line 461
    .line 462
    move-result v5

    .line 463
    add-float/2addr v5, v14

    .line 464
    float-to-int v5, v5

    .line 465
    invoke-virtual {v1, v4}, Landroid/view/MotionEvent;->getY(I)F

    .line 466
    .line 467
    .line 468
    move-result v4

    .line 469
    add-float/2addr v4, v14

    .line 470
    float-to-int v4, v4

    .line 471
    iget v6, v0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 472
    .line 473
    sub-int/2addr v6, v5

    .line 474
    iget v7, v0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 475
    .line 476
    sub-int/2addr v7, v4

    .line 477
    iget v10, v0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 478
    .line 479
    if-eq v10, v8, :cond_1e

    .line 480
    .line 481
    iget v10, v0, Landroidx/recyclerview/widget/RecyclerView;->J:I

    .line 482
    .line 483
    if-eqz v2, :cond_1b

    .line 484
    .line 485
    if-lez v6, :cond_1a

    .line 486
    .line 487
    sub-int/2addr v6, v10

    .line 488
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 489
    .line 490
    .line 491
    move-result v6

    .line 492
    goto :goto_4

    .line 493
    :cond_1a
    add-int/2addr v6, v10

    .line 494
    invoke-static {v3, v6}, Ljava/lang/Math;->min(II)I

    .line 495
    .line 496
    .line 497
    move-result v6

    .line 498
    :goto_4
    if-eqz v6, :cond_1b

    .line 499
    .line 500
    const/4 v11, 0x1

    .line 501
    goto :goto_5

    .line 502
    :cond_1b
    const/4 v11, 0x0

    .line 503
    :goto_5
    if-eqz v9, :cond_1d

    .line 504
    .line 505
    if-lez v7, :cond_1c

    .line 506
    .line 507
    sub-int/2addr v7, v10

    .line 508
    invoke-static {v3, v7}, Ljava/lang/Math;->max(II)I

    .line 509
    .line 510
    .line 511
    move-result v7

    .line 512
    goto :goto_6

    .line 513
    :cond_1c
    add-int/2addr v7, v10

    .line 514
    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    .line 515
    .line 516
    .line 517
    move-result v7

    .line 518
    :goto_6
    if-eqz v7, :cond_1d

    .line 519
    .line 520
    const/4 v11, 0x1

    .line 521
    :cond_1d
    if-eqz v11, :cond_1e

    .line 522
    .line 523
    invoke-virtual {v0, v8}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 524
    .line 525
    .line 526
    :cond_1e
    iget v10, v0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 527
    .line 528
    if-ne v10, v8, :cond_58

    .line 529
    .line 530
    iget-object v10, v0, Landroidx/recyclerview/widget/RecyclerView;->j0:[I

    .line 531
    .line 532
    aput v3, v10, v3

    .line 533
    .line 534
    aput v3, v10, v8

    .line 535
    .line 536
    if-eqz v2, :cond_1f

    .line 537
    .line 538
    move v15, v6

    .line 539
    goto :goto_7

    .line 540
    :cond_1f
    const/4 v15, 0x0

    .line 541
    :goto_7
    if-eqz v9, :cond_20

    .line 542
    .line 543
    move/from16 v16, v7

    .line 544
    .line 545
    goto :goto_8

    .line 546
    :cond_20
    const/16 v16, 0x0

    .line 547
    .line 548
    :goto_8
    const/16 v17, 0x0

    .line 549
    .line 550
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 551
    .line 552
    .line 553
    move-result-object v14

    .line 554
    iget-object v11, v0, Landroidx/recyclerview/widget/RecyclerView;->h0:[I

    .line 555
    .line 556
    move-object/from16 v18, v10

    .line 557
    .line 558
    move-object/from16 v19, v11

    .line 559
    .line 560
    invoke-virtual/range {v14 .. v19}, Lׅ/kx0;->х(III[I[I)Z

    .line 561
    .line 562
    .line 563
    move-result v10

    .line 564
    iget-object v11, v0, Landroidx/recyclerview/widget/RecyclerView;->h0:[I

    .line 565
    .line 566
    if-eqz v10, :cond_21

    .line 567
    .line 568
    aget v10, v18, v3

    .line 569
    .line 570
    sub-int/2addr v6, v10

    .line 571
    aget v10, v18, v8

    .line 572
    .line 573
    sub-int/2addr v7, v10

    .line 574
    aget v10, v12, v3

    .line 575
    .line 576
    aget v14, v11, v3

    .line 577
    .line 578
    add-int/2addr v10, v14

    .line 579
    aput v10, v12, v3

    .line 580
    .line 581
    aget v10, v12, v8

    .line 582
    .line 583
    aget v14, v11, v8

    .line 584
    .line 585
    add-int/2addr v10, v14

    .line 586
    aput v10, v12, v8

    .line 587
    .line 588
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 589
    .line 590
    .line 591
    move-result-object v10

    .line 592
    invoke-interface {v10, v8}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 593
    .line 594
    .line 595
    :cond_21
    aget v10, v11, v3

    .line 596
    .line 597
    sub-int/2addr v5, v10

    .line 598
    iput v5, v0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 599
    .line 600
    aget v5, v11, v8

    .line 601
    .line 602
    sub-int/2addr v4, v5

    .line 603
    iput v4, v0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 604
    .line 605
    if-eqz v2, :cond_22

    .line 606
    .line 607
    move v2, v6

    .line 608
    goto :goto_9

    .line 609
    :cond_22
    const/4 v2, 0x0

    .line 610
    :goto_9
    if-eqz v9, :cond_23

    .line 611
    .line 612
    move v4, v7

    .line 613
    goto :goto_a

    .line 614
    :cond_23
    const/4 v4, 0x0

    .line 615
    :goto_a
    invoke-virtual {v0, v2, v4, v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->G(IILandroid/view/MotionEvent;I)Z

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    if-eqz v1, :cond_24

    .line 620
    .line 621
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 622
    .line 623
    .line 624
    move-result-object v1

    .line 625
    invoke-interface {v1, v8}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 626
    .line 627
    .line 628
    :cond_24
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->U:Lׅ/m90;

    .line 629
    .line 630
    if-eqz v1, :cond_58

    .line 631
    .line 632
    if-nez v6, :cond_25

    .line 633
    .line 634
    if-eqz v7, :cond_58

    .line 635
    .line 636
    :cond_25
    invoke-virtual {v1, v0, v6, v7}, Lׅ/m90;->В(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 637
    .line 638
    .line 639
    goto/16 :goto_25

    .line 640
    .line 641
    :cond_26
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 642
    .line 643
    invoke-virtual {v1, v13}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 644
    .line 645
    .line 646
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 647
    .line 648
    const/16 v5, 0x3e8

    .line 649
    .line 650
    iget v10, v0, Landroidx/recyclerview/widget/RecyclerView;->N:I

    .line 651
    .line 652
    int-to-float v11, v10

    .line 653
    invoke-virtual {v1, v5, v11}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 654
    .line 655
    .line 656
    if-eqz v2, :cond_27

    .line 657
    .line 658
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 659
    .line 660
    iget v2, v0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 661
    .line 662
    invoke-virtual {v1, v2}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 663
    .line 664
    .line 665
    move-result v1

    .line 666
    neg-float v1, v1

    .line 667
    goto :goto_b

    .line 668
    :cond_27
    const/4 v1, 0x0

    .line 669
    :goto_b
    if-eqz v9, :cond_28

    .line 670
    .line 671
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 672
    .line 673
    iget v5, v0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 674
    .line 675
    invoke-virtual {v2, v5}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 676
    .line 677
    .line 678
    move-result v2

    .line 679
    neg-float v2, v2

    .line 680
    goto :goto_c

    .line 681
    :cond_28
    const/4 v2, 0x0

    .line 682
    :goto_c
    cmpl-float v5, v1, v7

    .line 683
    .line 684
    if-nez v5, :cond_29

    .line 685
    .line 686
    cmpl-float v5, v2, v7

    .line 687
    .line 688
    if-eqz v5, :cond_55

    .line 689
    .line 690
    :cond_29
    float-to-int v1, v1

    .line 691
    float-to-int v2, v2

    .line 692
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 693
    .line 694
    if-nez v5, :cond_2a

    .line 695
    .line 696
    const-string v1, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument."

    .line 697
    .line 698
    invoke-static {v15, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 699
    .line 700
    .line 701
    goto/16 :goto_23

    .line 702
    .line 703
    :cond_2a
    iget-boolean v9, v0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 704
    .line 705
    if-eqz v9, :cond_2b

    .line 706
    .line 707
    goto/16 :goto_23

    .line 708
    .line 709
    :cond_2b
    invoke-virtual {v5}, Lׅ/kc1;->A()Z

    .line 710
    .line 711
    .line 712
    move-result v5

    .line 713
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 714
    .line 715
    invoke-virtual {v9}, Lׅ/kc1;->х()Z

    .line 716
    .line 717
    .line 718
    move-result v9

    .line 719
    iget v11, v0, Landroidx/recyclerview/widget/RecyclerView;->M:I

    .line 720
    .line 721
    if-eqz v5, :cond_2c

    .line 722
    .line 723
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 724
    .line 725
    .line 726
    move-result v12

    .line 727
    if-ge v12, v11, :cond_2d

    .line 728
    .line 729
    :cond_2c
    const/4 v1, 0x0

    .line 730
    :cond_2d
    if-eqz v9, :cond_2e

    .line 731
    .line 732
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 733
    .line 734
    .line 735
    move-result v12

    .line 736
    if-ge v12, v11, :cond_2f

    .line 737
    .line 738
    :cond_2e
    const/4 v2, 0x0

    .line 739
    :cond_2f
    if-nez v1, :cond_30

    .line 740
    .line 741
    if-nez v2, :cond_30

    .line 742
    .line 743
    goto/16 :goto_23

    .line 744
    .line 745
    :cond_30
    int-to-float v11, v1

    .line 746
    int-to-float v12, v2

    .line 747
    invoke-virtual {v0, v11, v12}, Landroidx/recyclerview/widget/RecyclerView;->dispatchNestedPreFling(FF)Z

    .line 748
    .line 749
    .line 750
    move-result v14

    .line 751
    if-nez v14, :cond_54

    .line 752
    .line 753
    if-nez v5, :cond_32

    .line 754
    .line 755
    if-eqz v9, :cond_31

    .line 756
    .line 757
    goto :goto_d

    .line 758
    :cond_31
    const/4 v14, 0x0

    .line 759
    goto :goto_e

    .line 760
    :cond_32
    :goto_d
    const/4 v14, 0x1

    .line 761
    :goto_e
    invoke-virtual {v0, v11, v12, v14}, Landroidx/recyclerview/widget/RecyclerView;->dispatchNestedFling(FFZ)Z

    .line 762
    .line 763
    .line 764
    iget-object v11, v0, Landroidx/recyclerview/widget/RecyclerView;->L:Lׅ/s11;

    .line 765
    .line 766
    if-eqz v11, :cond_51

    .line 767
    .line 768
    iget-object v12, v11, Lׅ/s11;->A:Ljava/lang/Object;

    .line 769
    .line 770
    check-cast v12, Landroidx/recyclerview/widget/RecyclerView;

    .line 771
    .line 772
    iget-object v15, v12, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 773
    .line 774
    if-nez v15, :cond_33

    .line 775
    .line 776
    goto/16 :goto_20

    .line 777
    .line 778
    :cond_33
    iget-object v4, v12, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 779
    .line 780
    if-nez v4, :cond_34

    .line 781
    .line 782
    goto/16 :goto_20

    .line 783
    .line 784
    :cond_34
    iget v4, v12, Landroidx/recyclerview/widget/RecyclerView;->M:I

    .line 785
    .line 786
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 787
    .line 788
    .line 789
    move-result v12

    .line 790
    if-gt v12, v4, :cond_35

    .line 791
    .line 792
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 793
    .line 794
    .line 795
    move-result v12

    .line 796
    if-le v12, v4, :cond_51

    .line 797
    .line 798
    :cond_35
    instance-of v4, v15, Lׅ/pc1;

    .line 799
    .line 800
    if-nez v4, :cond_36

    .line 801
    .line 802
    goto/16 :goto_20

    .line 803
    .line 804
    :cond_36
    if-nez v4, :cond_37

    .line 805
    .line 806
    const/4 v12, 0x0

    .line 807
    const/16 v17, 0x0

    .line 808
    .line 809
    goto :goto_f

    .line 810
    :cond_37
    new-instance v12, Lׅ/j31;

    .line 811
    .line 812
    const/16 v17, 0x0

    .line 813
    .line 814
    iget-object v7, v11, Lׅ/s11;->A:Ljava/lang/Object;

    .line 815
    .line 816
    check-cast v7, Landroidx/recyclerview/widget/RecyclerView;

    .line 817
    .line 818
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 819
    .line 820
    .line 821
    move-result-object v7

    .line 822
    invoke-direct {v12, v11, v7}, Lׅ/j31;-><init>(Lׅ/s11;Landroid/content/Context;)V

    .line 823
    .line 824
    .line 825
    :goto_f
    if-nez v12, :cond_38

    .line 826
    .line 827
    goto/16 :goto_20

    .line 828
    .line 829
    :cond_38
    iget-object v7, v15, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 830
    .line 831
    if-eqz v7, :cond_39

    .line 832
    .line 833
    iget-object v7, v7, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 834
    .line 835
    goto :goto_10

    .line 836
    :cond_39
    const/4 v7, 0x0

    .line 837
    :goto_10
    if-eqz v7, :cond_3a

    .line 838
    .line 839
    invoke-virtual {v7}, Lׅ/ec1;->getItemCount()I

    .line 840
    .line 841
    .line 842
    move-result v7

    .line 843
    goto :goto_11

    .line 844
    :cond_3a
    const/4 v7, 0x0

    .line 845
    :goto_11
    if-nez v7, :cond_3b

    .line 846
    .line 847
    :goto_12
    move/from16 v24, v5

    .line 848
    .line 849
    const/4 v3, -0x1

    .line 850
    const/4 v4, -0x1

    .line 851
    const/16 v22, 0x1

    .line 852
    .line 853
    goto/16 :goto_1f

    .line 854
    .line 855
    :cond_3b
    invoke-virtual {v15}, Lׅ/kc1;->х()Z

    .line 856
    .line 857
    .line 858
    move-result v19

    .line 859
    if-eqz v19, :cond_3c

    .line 860
    .line 861
    invoke-virtual {v11, v15}, Lׅ/s11;->O(Lׅ/kc1;)Lׅ/rz;

    .line 862
    .line 863
    .line 864
    move-result-object v11

    .line 865
    goto :goto_13

    .line 866
    :cond_3c
    invoke-virtual {v15}, Lׅ/kc1;->A()Z

    .line 867
    .line 868
    .line 869
    move-result v19

    .line 870
    if-eqz v19, :cond_3d

    .line 871
    .line 872
    invoke-virtual {v11, v15}, Lׅ/s11;->p(Lׅ/kc1;)Lׅ/rz;

    .line 873
    .line 874
    .line 875
    move-result-object v11

    .line 876
    goto :goto_13

    .line 877
    :cond_3d
    const/4 v11, 0x0

    .line 878
    :goto_13
    if-nez v11, :cond_3e

    .line 879
    .line 880
    goto :goto_12

    .line 881
    :cond_3e
    invoke-virtual {v15}, Lׅ/kc1;->o()I

    .line 882
    .line 883
    .line 884
    move-result v6

    .line 885
    const/high16 v20, -0x80000000

    .line 886
    .line 887
    const v21, 0x7fffffff

    .line 888
    .line 889
    .line 890
    move/from16 v20, v4

    .line 891
    .line 892
    const/high16 v3, -0x80000000

    .line 893
    .line 894
    const v4, 0x7fffffff

    .line 895
    .line 896
    .line 897
    const/4 v8, 0x0

    .line 898
    const/16 v21, 0x0

    .line 899
    .line 900
    const/16 v22, 0x1

    .line 901
    .line 902
    const/16 v23, 0x0

    .line 903
    .line 904
    :goto_14
    if-ge v8, v6, :cond_42

    .line 905
    .line 906
    move/from16 v24, v5

    .line 907
    .line 908
    invoke-virtual {v15, v8}, Lׅ/kc1;->о(I)Landroid/view/View;

    .line 909
    .line 910
    .line 911
    move-result-object v5

    .line 912
    if-nez v5, :cond_3f

    .line 913
    .line 914
    move/from16 v25, v6

    .line 915
    .line 916
    goto :goto_15

    .line 917
    :cond_3f
    move/from16 v25, v6

    .line 918
    .line 919
    invoke-static {v5, v11}, Lׅ/s11;->x(Landroid/view/View;Lׅ/rz;)I

    .line 920
    .line 921
    .line 922
    move-result v6

    .line 923
    if-gtz v6, :cond_40

    .line 924
    .line 925
    if-le v6, v3, :cond_40

    .line 926
    .line 927
    move-object/from16 v23, v5

    .line 928
    .line 929
    move v3, v6

    .line 930
    :cond_40
    if-ltz v6, :cond_41

    .line 931
    .line 932
    if-ge v6, v4, :cond_41

    .line 933
    .line 934
    move-object/from16 v21, v5

    .line 935
    .line 936
    move v4, v6

    .line 937
    :cond_41
    :goto_15
    add-int/lit8 v8, v8, 0x1

    .line 938
    .line 939
    move/from16 v5, v24

    .line 940
    .line 941
    move/from16 v6, v25

    .line 942
    .line 943
    goto :goto_14

    .line 944
    :cond_42
    move/from16 v24, v5

    .line 945
    .line 946
    invoke-virtual {v15}, Lׅ/kc1;->A()Z

    .line 947
    .line 948
    .line 949
    move-result v3

    .line 950
    if-eqz v3, :cond_44

    .line 951
    .line 952
    if-lez v1, :cond_43

    .line 953
    .line 954
    :goto_16
    const/4 v3, 0x1

    .line 955
    goto :goto_17

    .line 956
    :cond_43
    const/4 v3, 0x0

    .line 957
    goto :goto_17

    .line 958
    :cond_44
    if-lez v2, :cond_43

    .line 959
    .line 960
    goto :goto_16

    .line 961
    :goto_17
    if-eqz v3, :cond_46

    .line 962
    .line 963
    if-eqz v21, :cond_46

    .line 964
    .line 965
    invoke-static/range {v21 .. v21}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 966
    .line 967
    .line 968
    move-result v3

    .line 969
    :cond_45
    :goto_18
    const/4 v4, -0x1

    .line 970
    goto :goto_1f

    .line 971
    :cond_46
    if-nez v3, :cond_47

    .line 972
    .line 973
    if-eqz v23, :cond_47

    .line 974
    .line 975
    invoke-static/range {v23 .. v23}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 976
    .line 977
    .line 978
    move-result v3

    .line 979
    goto :goto_18

    .line 980
    :cond_47
    if-eqz v3, :cond_48

    .line 981
    .line 982
    move-object/from16 v21, v23

    .line 983
    .line 984
    :cond_48
    if-nez v21, :cond_4a

    .line 985
    .line 986
    :cond_49
    :goto_19
    const/4 v3, -0x1

    .line 987
    goto :goto_18

    .line 988
    :cond_4a
    invoke-static/range {v21 .. v21}, Lׅ/kc1;->e(Landroid/view/View;)I

    .line 989
    .line 990
    .line 991
    move-result v4

    .line 992
    iget-object v5, v15, Lׅ/kc1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 993
    .line 994
    if-eqz v5, :cond_4b

    .line 995
    .line 996
    iget-object v5, v5, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 997
    .line 998
    move-object/from16 v16, v5

    .line 999
    .line 1000
    goto :goto_1a

    .line 1001
    :cond_4b
    const/16 v16, 0x0

    .line 1002
    .line 1003
    :goto_1a
    if-eqz v16, :cond_4c

    .line 1004
    .line 1005
    invoke-virtual/range {v16 .. v16}, Lׅ/ec1;->getItemCount()I

    .line 1006
    .line 1007
    .line 1008
    move-result v5

    .line 1009
    goto :goto_1b

    .line 1010
    :cond_4c
    const/4 v5, 0x0

    .line 1011
    :goto_1b
    if-eqz v20, :cond_4d

    .line 1012
    .line 1013
    move-object v6, v15

    .line 1014
    check-cast v6, Lׅ/pc1;

    .line 1015
    .line 1016
    add-int/lit8 v5, v5, -0x1

    .line 1017
    .line 1018
    invoke-interface {v6, v5}, Lׅ/pc1;->В(I)Landroid/graphics/PointF;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v5

    .line 1022
    if-eqz v5, :cond_4d

    .line 1023
    .line 1024
    iget v6, v5, Landroid/graphics/PointF;->x:F

    .line 1025
    .line 1026
    cmpg-float v6, v6, v17

    .line 1027
    .line 1028
    if-ltz v6, :cond_4e

    .line 1029
    .line 1030
    iget v5, v5, Landroid/graphics/PointF;->y:F

    .line 1031
    .line 1032
    cmpg-float v5, v5, v17

    .line 1033
    .line 1034
    if-gez v5, :cond_4d

    .line 1035
    .line 1036
    goto :goto_1c

    .line 1037
    :cond_4d
    const/4 v5, 0x0

    .line 1038
    goto :goto_1d

    .line 1039
    :cond_4e
    :goto_1c
    const/4 v5, 0x1

    .line 1040
    :goto_1d
    if-ne v5, v3, :cond_4f

    .line 1041
    .line 1042
    const/4 v3, -0x1

    .line 1043
    goto :goto_1e

    .line 1044
    :cond_4f
    const/4 v3, 0x1

    .line 1045
    :goto_1e
    add-int/2addr v3, v4

    .line 1046
    if-ltz v3, :cond_49

    .line 1047
    .line 1048
    if-lt v3, v7, :cond_45

    .line 1049
    .line 1050
    goto :goto_19

    .line 1051
    :goto_1f
    if-ne v3, v4, :cond_50

    .line 1052
    .line 1053
    goto :goto_21

    .line 1054
    :cond_50
    iput v3, v12, Lׅ/dl0;->В:I

    .line 1055
    .line 1056
    invoke-virtual {v15, v12}, Lׅ/kc1;->h0(Lׅ/dl0;)V

    .line 1057
    .line 1058
    .line 1059
    goto :goto_24

    .line 1060
    :cond_51
    :goto_20
    move/from16 v24, v5

    .line 1061
    .line 1062
    const/16 v22, 0x1

    .line 1063
    .line 1064
    :goto_21
    if-eqz v14, :cond_54

    .line 1065
    .line 1066
    if-eqz v9, :cond_52

    .line 1067
    .line 1068
    or-int/lit8 v5, v24, 0x2

    .line 1069
    .line 1070
    goto :goto_22

    .line 1071
    :cond_52
    move/from16 v5, v24

    .line 1072
    .line 1073
    :goto_22
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v3

    .line 1077
    const/4 v4, 0x1

    .line 1078
    invoke-virtual {v3, v5, v4}, Lׅ/kx0;->K(II)Z

    .line 1079
    .line 1080
    .line 1081
    neg-int v3, v10

    .line 1082
    invoke-static {v1, v10}, Ljava/lang/Math;->min(II)I

    .line 1083
    .line 1084
    .line 1085
    move-result v1

    .line 1086
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 1087
    .line 1088
    .line 1089
    move-result v26

    .line 1090
    invoke-static {v2, v10}, Ljava/lang/Math;->min(II)I

    .line 1091
    .line 1092
    .line 1093
    move-result v1

    .line 1094
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 1095
    .line 1096
    .line 1097
    move-result v27

    .line 1098
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 1099
    .line 1100
    iget-object v2, v1, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 1101
    .line 1102
    const/4 v3, 0x2

    .line 1103
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 1104
    .line 1105
    .line 1106
    const/4 v3, 0x0

    .line 1107
    iput v3, v1, Lׅ/rc1;->A:I

    .line 1108
    .line 1109
    iput v3, v1, Lׅ/rc1;->B:I

    .line 1110
    .line 1111
    iget-object v3, v1, Lׅ/rc1;->x:Landroid/view/animation/Interpolator;

    .line 1112
    .line 1113
    sget-object v4, Landroidx/recyclerview/widget/RecyclerView;->v0:Lׅ/bc1;

    .line 1114
    .line 1115
    if-eq v3, v4, :cond_53

    .line 1116
    .line 1117
    iput-object v4, v1, Lׅ/rc1;->x:Landroid/view/animation/Interpolator;

    .line 1118
    .line 1119
    new-instance v3, Landroid/widget/OverScroller;

    .line 1120
    .line 1121
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v2

    .line 1125
    invoke-direct {v3, v2, v4}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 1126
    .line 1127
    .line 1128
    iput-object v3, v1, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 1129
    .line 1130
    :cond_53
    iget-object v2, v1, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 1131
    .line 1132
    const/high16 v30, -0x80000000

    .line 1133
    .line 1134
    const v31, 0x7fffffff

    .line 1135
    .line 1136
    .line 1137
    const/16 v24, 0x0

    .line 1138
    .line 1139
    const/16 v25, 0x0

    .line 1140
    .line 1141
    const/high16 v28, -0x80000000

    .line 1142
    .line 1143
    const v29, 0x7fffffff

    .line 1144
    .line 1145
    .line 1146
    move-object/from16 v23, v2

    .line 1147
    .line 1148
    invoke-virtual/range {v23 .. v31}, Landroid/widget/OverScroller;->fling(IIIIIIII)V

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {v1}, Lׅ/rc1;->В()V

    .line 1152
    .line 1153
    .line 1154
    goto :goto_24

    .line 1155
    :cond_54
    :goto_23
    const/4 v3, 0x0

    .line 1156
    :cond_55
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 1157
    .line 1158
    .line 1159
    :goto_24
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->F()V

    .line 1160
    .line 1161
    .line 1162
    goto :goto_26

    .line 1163
    :cond_56
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 1164
    .line 1165
    .line 1166
    move-result v4

    .line 1167
    iput v4, v0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 1168
    .line 1169
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    .line 1170
    .line 1171
    .line 1172
    move-result v3

    .line 1173
    add-float/2addr v3, v14

    .line 1174
    float-to-int v3, v3

    .line 1175
    iput v3, v0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 1176
    .line 1177
    iput v3, v0, Landroidx/recyclerview/widget/RecyclerView;->E:I

    .line 1178
    .line 1179
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    .line 1180
    .line 1181
    .line 1182
    move-result v1

    .line 1183
    add-float/2addr v1, v14

    .line 1184
    float-to-int v1, v1

    .line 1185
    iput v1, v0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 1186
    .line 1187
    iput v1, v0, Landroidx/recyclerview/widget/RecyclerView;->F:I

    .line 1188
    .line 1189
    if-eqz v9, :cond_57

    .line 1190
    .line 1191
    or-int/lit8 v2, v2, 0x2

    .line 1192
    .line 1193
    :cond_57
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v1

    .line 1197
    const/4 v3, 0x0

    .line 1198
    invoke-virtual {v1, v2, v3}, Lׅ/kx0;->K(II)Z

    .line 1199
    .line 1200
    .line 1201
    :cond_58
    :goto_25
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->D:Landroid/view/VelocityTracker;

    .line 1202
    .line 1203
    invoke-virtual {v1, v13}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 1204
    .line 1205
    .line 1206
    :goto_26
    invoke-virtual {v13}, Landroid/view/MotionEvent;->recycle()V

    .line 1207
    .line 1208
    .line 1209
    const/16 v22, 0x1

    .line 1210
    .line 1211
    return v22

    .line 1212
    :cond_59
    :goto_27
    return v3
.end method

.method public final p(II)V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->n:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->n:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sub-int v2, v0, p1

    .line 16
    .line 17
    sub-int v3, v1, p2

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1, v2, v3}, Landroid/view/View;->onScrollChanged(IIII)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    add-int/lit8 v0, v0, -0x1

    .line 31
    .line 32
    :goto_0
    if-ltz v0, :cond_0

    .line 33
    .line 34
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lׅ/mc1;

    .line 41
    .line 42
    invoke-virtual {v1, p0, p1, p2}, Lׅ/mc1;->B(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v0, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView;->n:I

    .line 49
    .line 50
    add-int/lit8 p1, p1, -0x1

    .line 51
    .line 52
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->n:I

    .line 53
    .line 54
    return-void
.end method

.method public final q()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ft0;->g()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, 0x1

    .line 10
    if-ge v2, v0, :cond_0

    .line 11
    .line 12
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 13
    .line 14
    invoke-virtual {v4, v2}, Lׅ/ft0;->f(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Lׅ/lc1;

    .line 23
    .line 24
    iput-boolean v3, v4, Lׅ/lc1;->А:Z

    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :goto_1
    if-ge v1, v2, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Lׅ/sc1;

    .line 44
    .line 45
    iget-object v4, v4, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 46
    .line 47
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Lׅ/lc1;

    .line 52
    .line 53
    if-eqz v4, :cond_1

    .line 54
    .line 55
    iput-boolean v3, v4, Lׅ/lc1;->А:Z

    .line 56
    .line 57
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    return-void
.end method

.method public final r(IIZ)V
    .locals 9

    .line 1
    add-int v0, p1, p2

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ft0;->g()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    const/16 v3, 0x8

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-ge v2, v1, :cond_2

    .line 14
    .line 15
    iget-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 16
    .line 17
    invoke-virtual {v5, v2}, Lׅ/ft0;->f(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    if-eqz v5, :cond_1

    .line 26
    .line 27
    invoke-virtual {v5}, Lׅ/sc1;->K()Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-nez v6, :cond_1

    .line 32
    .line 33
    iget v6, v5, Lׅ/sc1;->B:I

    .line 34
    .line 35
    iget-object v7, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 36
    .line 37
    if-lt v6, v0, :cond_0

    .line 38
    .line 39
    neg-int v3, p2

    .line 40
    invoke-virtual {v5, v3, p3}, Lׅ/sc1;->у(IZ)V

    .line 41
    .line 42
    .line 43
    iput-boolean v4, v7, Lׅ/qc1;->Х:Z

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    if-lt v6, p1, :cond_1

    .line 47
    .line 48
    add-int/lit8 v6, p1, -0x1

    .line 49
    .line 50
    neg-int v8, p2

    .line 51
    invoke-virtual {v5, v3}, Lׅ/sc1;->В(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v8, p3}, Lׅ/sc1;->у(IZ)V

    .line 55
    .line 56
    .line 57
    iput v6, v5, Lׅ/sc1;->B:I

    .line 58
    .line 59
    iput-boolean v4, v7, Lׅ/qc1;->Х:Z

    .line 60
    .line 61
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 65
    .line 66
    iget-object v2, v1, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    sub-int/2addr v5, v4

    .line 73
    :goto_2
    if-ltz v5, :cond_5

    .line 74
    .line 75
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Lׅ/sc1;

    .line 80
    .line 81
    if-eqz v4, :cond_4

    .line 82
    .line 83
    iget v6, v4, Lׅ/sc1;->B:I

    .line 84
    .line 85
    if-lt v6, v0, :cond_3

    .line 86
    .line 87
    neg-int v6, p2

    .line 88
    invoke-virtual {v4, v6, p3}, Lׅ/sc1;->у(IZ)V

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    if-lt v6, p1, :cond_4

    .line 93
    .line 94
    invoke-virtual {v4, v3}, Lׅ/sc1;->В(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v5}, Lׅ/oc1;->х(I)V

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_3
    add-int/lit8 v5, v5, -0x1

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final removeDetachedView(Landroid/view/View;Z)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/sc1;->x()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v1, v0, Lׅ/sc1;->y:I

    .line 14
    .line 15
    and-int/lit16 v1, v1, -0x101

    .line 16
    .line 17
    iput v1, v0, Lׅ/sc1;->y:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0}, Lׅ/sc1;->K()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    new-instance p2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v1, "Called removeDetachedView with a view which is not flagged as tmp detached."

    .line 32
    .line 33
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->clearAnimation()V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 58
    .line 59
    .line 60
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->removeDetachedView(Landroid/view/View;Z)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final requestChildFocus(Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/kc1;->х:Lׅ/dl0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/dl0;->х:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->m()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-eqz p2, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->E(Landroid/view/View;Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    :cond_2
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->requestChildFocus(Landroid/view/View;Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move v4, p3

    .line 8
    invoke-virtual/range {v0 .. v5}, Lׅ/kc1;->S(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final requestDisallowInterceptTouchEvent(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->С:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    check-cast v3, Lׅ/v40;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->d:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Landroid/view/ViewGroup;->requestLayout()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 15
    .line 16
    return-void
.end method

.method public final s()V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 6
    .line 7
    return-void
.end method

.method public final scrollBy(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "RecyclerView"

    .line 6
    .line 7
    const-string p2, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument."

    .line 8
    .line 9
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {v0}, Lׅ/kc1;->A()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 23
    .line 24
    invoke-virtual {v1}, Lׅ/kc1;->х()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    :goto_0
    return-void

    .line 34
    :cond_3
    :goto_1
    const/4 v2, 0x0

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_4
    const/4 p1, 0x0

    .line 39
    :goto_2
    if-eqz v1, :cond_5

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_5
    const/4 p2, 0x0

    .line 43
    :goto_3
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p0, p1, p2, v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->G(IILandroid/view/MotionEvent;I)Z

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final scrollTo(II)V
    .locals 0

    .line 1
    const-string p1, "RecyclerView"

    .line 2
    .line 3
    const-string p2, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead"

    .line 4
    .line 5
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final sendAccessibilityEventUnchecked(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->m()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getContentChangeTypes()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move v0, p1

    .line 20
    :goto_1
    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView;->h:I

    .line 21
    .line 22
    or-int/2addr p1, v0

    .line 23
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->h:I

    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->sendAccessibilityEventUnchecked(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final setClipToPadding(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 7
    .line 8
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->s:Landroid/widget/EdgeEffect;

    .line 9
    .line 10
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 11
    .line 12
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->r:Landroid/widget/EdgeEffect;

    .line 13
    .line 14
    :cond_0
    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 15
    .line 16
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 17
    .line 18
    .line 19
    iget-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final setLayoutTransition(Landroid/animation/LayoutTransition;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setLayoutTransition(Landroid/animation/LayoutTransition;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final setNestedScrollingEnabled(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, v0, Lׅ/kx0;->В:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/kx0;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Landroid/view/ViewGroup;

    .line 12
    .line 13
    sget-object v2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 14
    .line 15
    invoke-static {v1}, Lׅ/k72;->H(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-boolean p1, v0, Lׅ/kx0;->В:Z

    .line 19
    .line 20
    return-void
.end method

.method public final startNestedScroll(I)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Lׅ/kx0;->K(II)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public final stopNestedScroll()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->k()Lׅ/kx0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lׅ/kx0;->Н(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final suppressLayout(Z)V
    .locals 9

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_2

    .line 4
    .line 5
    const-string v0, "Do not suppressLayout in layout or scroll"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->y(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 14
    .line 15
    iget-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 24
    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v1

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v5, 0x3

    .line 40
    const/4 v6, 0x0

    .line 41
    move-wide v3, v1

    .line 42
    invoke-static/range {v1 .. v8}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 47
    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->f:Z

    .line 51
    .line 52
    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->g:Z

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->Q(I)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 58
    .line 59
    iget-object v0, p1, Lׅ/rc1;->H:Landroidx/recyclerview/widget/RecyclerView;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 62
    .line 63
    .line 64
    iget-object p1, p1, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/widget/OverScroller;->abortAnimation()V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 70
    .line 71
    if-eqz p1, :cond_2

    .line 72
    .line 73
    iget-object p1, p1, Lׅ/kc1;->х:Lׅ/dl0;

    .line 74
    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    invoke-virtual {p1}, Lׅ/dl0;->X()V

    .line 78
    .line 79
    .line 80
    :cond_2
    return-void
.end method

.method public final t(Z)V
    .locals 6

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sub-int/2addr v0, v1

    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 6
    .line 7
    if-ge v0, v1, :cond_4

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->m:I

    .line 11
    .line 12
    if-eqz p1, :cond_4

    .line 13
    .line 14
    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView;->h:I

    .line 15
    .line 16
    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView;->h:I

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->j:Landroid/view/accessibility/AccessibilityManager;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-static {}, Landroid/view/accessibility/AccessibilityEvent;->obtain()Landroid/view/accessibility/AccessibilityEvent;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/16 v2, 0x800

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/view/accessibility/AccessibilityEvent;->setEventType(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->sendAccessibilityEventUnchecked(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->k0:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    sub-int/2addr v0, v1

    .line 52
    :goto_0
    if-ltz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lׅ/sc1;

    .line 59
    .line 60
    iget-object v2, v1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 61
    .line 62
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-ne v2, p0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v1}, Lׅ/sc1;->K()Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    iget v2, v1, Lׅ/sc1;->P:I

    .line 76
    .line 77
    const/4 v3, -0x1

    .line 78
    if-eq v2, v3, :cond_2

    .line 79
    .line 80
    iget-object v4, v1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 81
    .line 82
    sget-object v5, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 83
    .line 84
    invoke-virtual {v4, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 85
    .line 86
    .line 87
    iput v3, v1, Lׅ/sc1;->P:I

    .line 88
    .line 89
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, -0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 93
    .line 94
    .line 95
    :cond_4
    return-void
.end method

.method public final u(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 10
    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iput v1, p0, Landroidx/recyclerview/widget/RecyclerView;->z:I

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/high16 v2, 0x3f000000    # 0.5f

    .line 29
    .line 30
    add-float/2addr v1, v2

    .line 31
    float-to-int v1, v1

    .line 32
    iput v1, p0, Landroidx/recyclerview/widget/RecyclerView;->G:I

    .line 33
    .line 34
    iput v1, p0, Landroidx/recyclerview/widget/RecyclerView;->E:I

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    add-float/2addr p1, v2

    .line 41
    float-to-int p1, p1

    .line 42
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->I:I

    .line 43
    .line 44
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView;->F:I

    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->d0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->с:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 10
    .line 11
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->l0:Lׅ/ac1;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->d0:Z

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final w()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 7
    .line 8
    iget-object v2, v0, Lׅ/e3;->А:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lׅ/e3;->P(Ljava/util/ArrayList;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, Lׅ/e3;->A:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Lׅ/e3;->P(Ljava/util/ArrayList;)V

    .line 20
    .line 21
    .line 22
    iput v1, v0, Lׅ/e3;->В:I

    .line 23
    .line 24
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->l:Z

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/kc1;->w()V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 38
    .line 39
    invoke-virtual {v0}, Lׅ/kc1;->i0()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 46
    .line 47
    invoke-virtual {v0}, Lׅ/e3;->Р()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 52
    .line 53
    invoke-virtual {v0}, Lׅ/e3;->A()V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->b0:Z

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->c0:Z

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v0, 0x0

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 69
    :goto_2
    iget-boolean v3, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 70
    .line 71
    if-eqz v3, :cond_6

    .line 72
    .line 73
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 74
    .line 75
    if-eqz v3, :cond_6

    .line 76
    .line 77
    iget-boolean v3, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 78
    .line 79
    if-nez v3, :cond_4

    .line 80
    .line 81
    if-nez v0, :cond_4

    .line 82
    .line 83
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 84
    .line 85
    iget-boolean v4, v4, Lׅ/kc1;->Х:Z

    .line 86
    .line 87
    if-eqz v4, :cond_6

    .line 88
    .line 89
    :cond_4
    if-eqz v3, :cond_5

    .line 90
    .line 91
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 92
    .line 93
    iget-boolean v3, v3, Lׅ/ec1;->B:Z

    .line 94
    .line 95
    if-eqz v3, :cond_6

    .line 96
    .line 97
    :cond_5
    const/4 v3, 0x1

    .line 98
    goto :goto_3

    .line 99
    :cond_6
    const/4 v3, 0x0

    .line 100
    :goto_3
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 101
    .line 102
    iput-boolean v3, v4, Lׅ/qc1;->у:Z

    .line 103
    .line 104
    if-eqz v3, :cond_7

    .line 105
    .line 106
    if-eqz v0, :cond_7

    .line 107
    .line 108
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 109
    .line 110
    if-nez v0, :cond_7

    .line 111
    .line 112
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 113
    .line 114
    if-eqz v0, :cond_7

    .line 115
    .line 116
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 117
    .line 118
    invoke-virtual {v0}, Lׅ/kc1;->i0()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_7

    .line 123
    .line 124
    const/4 v1, 0x1

    .line 125
    :cond_7
    iput-boolean v1, v4, Lׅ/qc1;->К:Z

    .line 126
    .line 127
    return-void
.end method

.method public final x(Lׅ/mc1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final y(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->m()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "Cannot call this method while RecyclerView is computing a layout or scrolling"

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :cond_1
    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView;->n:I

    .line 40
    .line 41
    if-lez p1, :cond_2

    .line 42
    .line 43
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v1, ""

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "RecyclerView"

    .line 67
    .line 68
    const-string v1, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame."

    .line 69
    .line 70
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method

.method public final z(Z)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->l:Z

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->l:Z

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 8
    .line 9
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 10
    .line 11
    invoke-virtual {p1}, Lׅ/ft0;->g()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    const/4 v2, 0x6

    .line 18
    if-ge v1, p1, :cond_1

    .line 19
    .line 20
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 21
    .line 22
    invoke-virtual {v3, v1}, Lׅ/ft0;->f(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-static {v3}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v3}, Lׅ/sc1;->K()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_0

    .line 37
    .line 38
    invoke-virtual {v3, v2}, Lׅ/sc1;->В(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->q()V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 48
    .line 49
    iget-object v1, p1, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    :goto_1
    if-ge v0, v3, :cond_3

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Lׅ/sc1;

    .line 62
    .line 63
    if-eqz v4, :cond_2

    .line 64
    .line 65
    invoke-virtual {v4, v2}, Lׅ/sc1;->В(I)V

    .line 66
    .line 67
    .line 68
    const/16 v5, 0x400

    .line 69
    .line 70
    invoke-virtual {v4, v5}, Lׅ/sc1;->В(I)V

    .line 71
    .line 72
    .line 73
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    iget-object v0, p1, Lׅ/oc1;->x:Landroidx/recyclerview/widget/RecyclerView;

    .line 77
    .line 78
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 79
    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    iget-boolean v0, v0, Lׅ/ec1;->B:Z

    .line 83
    .line 84
    if-nez v0, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    return-void

    .line 88
    :cond_5
    :goto_2
    invoke-virtual {p1}, Lׅ/oc1;->A()V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final К()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ft0;->g()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, -0x1

    .line 10
    if-ge v2, v0, :cond_1

    .line 11
    .line 12
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 13
    .line 14
    invoke-virtual {v4, v2}, Lׅ/ft0;->f(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v4}, Lׅ/sc1;->K()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    iput v3, v4, Lׅ/sc1;->А:I

    .line 29
    .line 30
    iput v3, v4, Lׅ/sc1;->Х:I

    .line 31
    .line 32
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 36
    .line 37
    iget-object v2, v0, Lׅ/oc1;->В:Ljava/util/ArrayList;

    .line 38
    .line 39
    iget-object v4, v0, Lׅ/oc1;->А:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/4 v6, 0x0

    .line 46
    :goto_1
    if-ge v6, v5, :cond_2

    .line 47
    .line 48
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    check-cast v7, Lׅ/sc1;

    .line 53
    .line 54
    iput v3, v7, Lׅ/sc1;->А:I

    .line 55
    .line 56
    iput v3, v7, Lׅ/sc1;->Х:I

    .line 57
    .line 58
    add-int/lit8 v6, v6, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    const/4 v5, 0x0

    .line 66
    :goto_2
    if-ge v5, v4, :cond_3

    .line 67
    .line 68
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    check-cast v6, Lׅ/sc1;

    .line 73
    .line 74
    iput v3, v6, Lׅ/sc1;->А:I

    .line 75
    .line 76
    iput v3, v6, Lׅ/sc1;->Х:I

    .line 77
    .line 78
    add-int/lit8 v5, v5, 0x1

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    iget-object v2, v0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 82
    .line 83
    if-eqz v2, :cond_4

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    :goto_3
    if-ge v1, v2, :cond_4

    .line 90
    .line 91
    iget-object v4, v0, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    check-cast v4, Lׅ/sc1;

    .line 98
    .line 99
    iput v3, v4, Lׅ/sc1;->А:I

    .line 100
    .line 101
    iput v3, v4, Lׅ/sc1;->Х:I

    .line 102
    .line 103
    add-int/lit8 v1, v1, 0x1

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_4
    return-void
.end method

.method public final Н()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->b:Z

    .line 2
    .line 3
    const-string v1, "RV FullInvalidate"

    .line 4
    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/e3;->y()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    goto :goto_4

    .line 22
    :cond_1
    iget v2, v0, Lׅ/e3;->В:I

    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x4

    .line 25
    .line 26
    if-eqz v3, :cond_7

    .line 27
    .line 28
    and-int/lit8 v2, v2, 0xb

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_2
    sget v1, Lׅ/q22;->В:I

    .line 34
    .line 35
    const-string v1, "RV PartialInvalidate"

    .line 36
    .line 37
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->s()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/e3;->Р()V

    .line 47
    .line 48
    .line 49
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->e:Z

    .line 50
    .line 51
    if-nez v1, :cond_6

    .line 52
    .line 53
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 54
    .line 55
    invoke-virtual {v1}, Lׅ/ft0;->С()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    const/4 v3, 0x0

    .line 60
    :goto_0
    if-ge v3, v2, :cond_5

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Lׅ/ft0;->C(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v4, :cond_4

    .line 71
    .line 72
    invoke-virtual {v4}, Lׅ/sc1;->K()Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-virtual {v4}, Lׅ/sc1;->y()Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->Р()V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_5
    invoke-virtual {v0}, Lׅ/e3;->А()V

    .line 93
    .line 94
    .line 95
    :cond_6
    :goto_2
    const/4 v0, 0x1

    .line 96
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->t(Z)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_7
    :goto_3
    invoke-virtual {v0}, Lׅ/e3;->y()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_8

    .line 111
    .line 112
    sget v0, Lׅ/q22;->В:I

    .line 113
    .line 114
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->Р()V

    .line 118
    .line 119
    .line 120
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 121
    .line 122
    .line 123
    :cond_8
    :goto_4
    return-void

    .line 124
    :cond_9
    :goto_5
    sget v0, Lׅ/q22;->В:I

    .line 125
    .line 126
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->Р()V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public final О()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->q:Lׅ/cc0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroid/widget/EdgeEffect;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/widget/EdgeEffect;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->u:Landroid/widget/EdgeEffect;

    .line 21
    .line 22
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sub-int/2addr v1, v2

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    sub-int/2addr v1, v2

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sub-int/2addr v2, v3

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    sub-int/2addr v2, v3

    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final Р()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 4
    .line 5
    const-string v2, "RecyclerView"

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const-string v1, "No adapter attached; skipping layout"

    .line 10
    .line 11
    invoke-static {v2, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    const-string v1, "No layout manager attached; skipping layout"

    .line 20
    .line 21
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    iput-boolean v3, v1, Lׅ/qc1;->y:Z

    .line 29
    .line 30
    iget-boolean v4, v0, Landroidx/recyclerview/widget/RecyclerView;->m0:Z

    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    if-eqz v4, :cond_3

    .line 34
    .line 35
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView;->n0:I

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-ne v4, v6, :cond_2

    .line 42
    .line 43
    iget v4, v0, Landroidx/recyclerview/widget/RecyclerView;->o0:I

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eq v4, v6, :cond_3

    .line 50
    .line 51
    :cond_2
    const/4 v4, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const/4 v4, 0x0

    .line 54
    :goto_0
    iput v3, v0, Landroidx/recyclerview/widget/RecyclerView;->n0:I

    .line 55
    .line 56
    iput v3, v0, Landroidx/recyclerview/widget/RecyclerView;->o0:I

    .line 57
    .line 58
    iput-boolean v3, v0, Landroidx/recyclerview/widget/RecyclerView;->m0:Z

    .line 59
    .line 60
    iget v6, v1, Lׅ/qc1;->A:I

    .line 61
    .line 62
    if-ne v6, v5, :cond_4

    .line 63
    .line 64
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->P()V

    .line 65
    .line 66
    .line 67
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 68
    .line 69
    invoke-virtual {v4, v0}, Lׅ/kc1;->Y(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->р()V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    iget-object v6, v0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 77
    .line 78
    iget-object v7, v6, Lׅ/e3;->A:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v7, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-nez v7, :cond_5

    .line 87
    .line 88
    iget-object v6, v6, Lׅ/e3;->А:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v6, Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-nez v6, :cond_5

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_5
    if-nez v4, :cond_7

    .line 100
    .line 101
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 102
    .line 103
    iget v4, v4, Lׅ/kc1;->H:I

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-ne v4, v6, :cond_7

    .line 110
    .line 111
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 112
    .line 113
    iget v4, v4, Lׅ/kc1;->Р:I

    .line 114
    .line 115
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-eq v4, v6, :cond_6

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_6
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 123
    .line 124
    invoke-virtual {v4, v0}, Lׅ/kc1;->Y(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_7
    :goto_1
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 129
    .line 130
    invoke-virtual {v4, v0}, Lׅ/kc1;->Y(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->р()V

    .line 134
    .line 135
    .line 136
    :goto_2
    const/4 v4, 0x4

    .line 137
    invoke-virtual {v1, v4}, Lׅ/qc1;->В(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->s()V

    .line 144
    .line 145
    .line 146
    iput v5, v1, Lׅ/qc1;->A:I

    .line 147
    .line 148
    iget-boolean v6, v1, Lׅ/qc1;->у:Z

    .line 149
    .line 150
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 151
    .line 152
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->H:Lׅ/vb1;

    .line 153
    .line 154
    if-eqz v6, :cond_23

    .line 155
    .line 156
    iget-object v6, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 157
    .line 158
    invoke-virtual {v6}, Lׅ/ft0;->С()I

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    sub-int/2addr v6, v5

    .line 163
    :goto_3
    if-ltz v6, :cond_16

    .line 164
    .line 165
    iget-object v10, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 166
    .line 167
    invoke-virtual {v10, v6}, Lׅ/ft0;->C(I)Landroid/view/View;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    invoke-static {v10}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 172
    .line 173
    .line 174
    move-result-object v10

    .line 175
    invoke-virtual {v10}, Lׅ/sc1;->K()Z

    .line 176
    .line 177
    .line 178
    move-result v11

    .line 179
    if-eqz v11, :cond_8

    .line 180
    .line 181
    const/16 v17, 0x1

    .line 182
    .line 183
    goto/16 :goto_8

    .line 184
    .line 185
    :cond_8
    invoke-virtual {v0, v10}, Landroidx/recyclerview/widget/RecyclerView;->f(Lׅ/sc1;)J

    .line 186
    .line 187
    .line 188
    move-result-wide v11

    .line 189
    iget-object v13, v0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 190
    .line 191
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    new-instance v13, Lׅ/jg0;

    .line 195
    .line 196
    const/4 v14, 0x2

    .line 197
    invoke-direct {v13, v14}, Lׅ/jg0;-><init>(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v13, v10}, Lׅ/jg0;->В(Lׅ/sc1;)V

    .line 201
    .line 202
    .line 203
    iget-object v14, v9, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast v14, Lׅ/ao0;

    .line 206
    .line 207
    iget-object v15, v9, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v15, Lׅ/lv1;

    .line 210
    .line 211
    invoke-virtual {v14, v11, v12}, Lׅ/ao0;->A(J)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v14

    .line 215
    check-cast v14, Lׅ/sc1;

    .line 216
    .line 217
    if-eqz v14, :cond_14

    .line 218
    .line 219
    invoke-virtual {v14}, Lׅ/sc1;->K()Z

    .line 220
    .line 221
    .line 222
    move-result v16

    .line 223
    if-nez v16, :cond_14

    .line 224
    .line 225
    invoke-virtual {v15, v14}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v16

    .line 229
    const/16 v17, 0x1

    .line 230
    .line 231
    move-object/from16 v5, v16

    .line 232
    .line 233
    check-cast v5, Lׅ/z72;

    .line 234
    .line 235
    if-eqz v5, :cond_9

    .line 236
    .line 237
    iget v5, v5, Lׅ/z72;->В:I

    .line 238
    .line 239
    and-int/lit8 v5, v5, 0x1

    .line 240
    .line 241
    if-eqz v5, :cond_9

    .line 242
    .line 243
    const/4 v5, 0x1

    .line 244
    goto :goto_4

    .line 245
    :cond_9
    const/4 v5, 0x0

    .line 246
    :goto_4
    invoke-virtual {v15, v10}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v15

    .line 250
    check-cast v15, Lׅ/z72;

    .line 251
    .line 252
    if-eqz v15, :cond_a

    .line 253
    .line 254
    iget v15, v15, Lׅ/z72;->В:I

    .line 255
    .line 256
    and-int/lit8 v15, v15, 0x1

    .line 257
    .line 258
    if-eqz v15, :cond_a

    .line 259
    .line 260
    const/4 v15, 0x1

    .line 261
    goto :goto_5

    .line 262
    :cond_a
    const/4 v15, 0x0

    .line 263
    :goto_5
    if-eqz v5, :cond_b

    .line 264
    .line 265
    if-ne v14, v10, :cond_b

    .line 266
    .line 267
    invoke-virtual {v9, v10, v13}, Lׅ/vb1;->B(Lׅ/sc1;Lׅ/jg0;)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_8

    .line 271
    .line 272
    :cond_b
    invoke-virtual {v9, v14, v4}, Lׅ/vb1;->Р(Lׅ/sc1;I)Lׅ/jg0;

    .line 273
    .line 274
    .line 275
    move-result-object v7

    .line 276
    invoke-virtual {v9, v10, v13}, Lׅ/vb1;->B(Lׅ/sc1;Lׅ/jg0;)V

    .line 277
    .line 278
    .line 279
    const/16 v13, 0x8

    .line 280
    .line 281
    invoke-virtual {v9, v10, v13}, Lׅ/vb1;->Р(Lׅ/sc1;I)Lׅ/jg0;

    .line 282
    .line 283
    .line 284
    move-result-object v13

    .line 285
    if-nez v7, :cond_10

    .line 286
    .line 287
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 288
    .line 289
    invoke-virtual {v5}, Lׅ/ft0;->С()I

    .line 290
    .line 291
    .line 292
    move-result v5

    .line 293
    const/4 v7, 0x0

    .line 294
    :goto_6
    if-ge v7, v5, :cond_f

    .line 295
    .line 296
    iget-object v13, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 297
    .line 298
    invoke-virtual {v13, v7}, Lׅ/ft0;->C(I)Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v13

    .line 302
    invoke-static {v13}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 303
    .line 304
    .line 305
    move-result-object v13

    .line 306
    if-ne v13, v10, :cond_c

    .line 307
    .line 308
    goto :goto_7

    .line 309
    :cond_c
    invoke-virtual {v0, v13}, Landroidx/recyclerview/widget/RecyclerView;->f(Lׅ/sc1;)J

    .line 310
    .line 311
    .line 312
    move-result-wide v18

    .line 313
    cmp-long v15, v18, v11

    .line 314
    .line 315
    if-nez v15, :cond_e

    .line 316
    .line 317
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 318
    .line 319
    const-string v2, " \n View Holder 2:"

    .line 320
    .line 321
    if-eqz v1, :cond_d

    .line 322
    .line 323
    iget-boolean v1, v1, Lׅ/ec1;->B:Z

    .line 324
    .line 325
    if-eqz v1, :cond_d

    .line 326
    .line 327
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 328
    .line 329
    new-instance v3, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    const-string v4, "Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:"

    .line 332
    .line 333
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    throw v1

    .line 360
    :cond_d
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 361
    .line 362
    new-instance v3, Ljava/lang/StringBuilder;

    .line 363
    .line 364
    const-string v4, "Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:"

    .line 365
    .line 366
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    throw v1

    .line 393
    :cond_e
    :goto_7
    add-int/lit8 v7, v7, 0x1

    .line 394
    .line 395
    goto :goto_6

    .line 396
    :cond_f
    new-instance v5, Ljava/lang/StringBuilder;

    .line 397
    .line 398
    const-string v7, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder "

    .line 399
    .line 400
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    const-string v7, " cannot be found but it is necessary for "

    .line 407
    .line 408
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->C()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v7

    .line 418
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    invoke-static {v2, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 426
    .line 427
    .line 428
    goto :goto_8

    .line 429
    :cond_10
    invoke-virtual {v14, v3}, Lׅ/sc1;->setIsRecyclable(Z)V

    .line 430
    .line 431
    .line 432
    if-eqz v5, :cond_11

    .line 433
    .line 434
    invoke-virtual {v0, v14}, Landroidx/recyclerview/widget/RecyclerView;->Х(Lׅ/sc1;)V

    .line 435
    .line 436
    .line 437
    :cond_11
    if-eq v14, v10, :cond_13

    .line 438
    .line 439
    if-eqz v15, :cond_12

    .line 440
    .line 441
    invoke-virtual {v0, v10}, Landroidx/recyclerview/widget/RecyclerView;->Х(Lׅ/sc1;)V

    .line 442
    .line 443
    .line 444
    :cond_12
    iput-object v10, v14, Lׅ/sc1;->X:Lׅ/sc1;

    .line 445
    .line 446
    invoke-virtual {v0, v14}, Landroidx/recyclerview/widget/RecyclerView;->Х(Lׅ/sc1;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v8, v14}, Lׅ/oc1;->у(Lׅ/sc1;)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v10, v3}, Lׅ/sc1;->setIsRecyclable(Z)V

    .line 453
    .line 454
    .line 455
    iput-object v14, v10, Lׅ/sc1;->x:Lׅ/sc1;

    .line 456
    .line 457
    :cond_13
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 458
    .line 459
    invoke-virtual {v5, v14, v10, v7, v13}, Lׅ/jt;->В(Lׅ/sc1;Lׅ/sc1;Lׅ/jg0;Lׅ/jg0;)Z

    .line 460
    .line 461
    .line 462
    move-result v5

    .line 463
    if-eqz v5, :cond_15

    .line 464
    .line 465
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->v()V

    .line 466
    .line 467
    .line 468
    goto :goto_8

    .line 469
    :cond_14
    const/16 v17, 0x1

    .line 470
    .line 471
    invoke-virtual {v9, v10, v13}, Lׅ/vb1;->B(Lׅ/sc1;Lׅ/jg0;)V

    .line 472
    .line 473
    .line 474
    :cond_15
    :goto_8
    add-int/lit8 v6, v6, -0x1

    .line 475
    .line 476
    const/4 v5, 0x1

    .line 477
    goto/16 :goto_3

    .line 478
    .line 479
    :cond_16
    const/16 v17, 0x1

    .line 480
    .line 481
    iget-object v2, v9, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 482
    .line 483
    check-cast v2, Lׅ/lv1;

    .line 484
    .line 485
    iget v4, v2, Lׅ/lv1;->X:I

    .line 486
    .line 487
    add-int/lit8 v4, v4, -0x1

    .line 488
    .line 489
    :goto_9
    if-ltz v4, :cond_22

    .line 490
    .line 491
    invoke-virtual {v2, v4}, Lׅ/lv1;->Х(I)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v5

    .line 495
    move-object v11, v5

    .line 496
    check-cast v11, Lׅ/sc1;

    .line 497
    .line 498
    invoke-virtual {v2, v4}, Lׅ/lv1;->X(I)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v5

    .line 502
    check-cast v5, Lׅ/z72;

    .line 503
    .line 504
    iget v6, v5, Lׅ/z72;->В:I

    .line 505
    .line 506
    and-int/lit8 v7, v6, 0x3

    .line 507
    .line 508
    iget-object v10, v0, Landroidx/recyclerview/widget/RecyclerView;->p0:Lׅ/cc1;

    .line 509
    .line 510
    const/4 v12, 0x3

    .line 511
    if-ne v7, v12, :cond_17

    .line 512
    .line 513
    iget-object v6, v10, Lׅ/cc1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 514
    .line 515
    iget-object v7, v6, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 516
    .line 517
    iget-object v10, v11, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 518
    .line 519
    iget-object v6, v6, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 520
    .line 521
    invoke-virtual {v7, v10, v6}, Lׅ/kc1;->Q(Landroid/view/View;Lׅ/oc1;)V

    .line 522
    .line 523
    .line 524
    :goto_a
    const/4 v7, 0x0

    .line 525
    goto/16 :goto_f

    .line 526
    .line 527
    :cond_17
    and-int/lit8 v7, v6, 0x1

    .line 528
    .line 529
    if-eqz v7, :cond_19

    .line 530
    .line 531
    iget-object v6, v5, Lׅ/z72;->B:Lׅ/jg0;

    .line 532
    .line 533
    if-nez v6, :cond_18

    .line 534
    .line 535
    iget-object v6, v10, Lׅ/cc1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 536
    .line 537
    iget-object v7, v6, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 538
    .line 539
    iget-object v10, v11, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 540
    .line 541
    iget-object v6, v6, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 542
    .line 543
    invoke-virtual {v7, v10, v6}, Lׅ/kc1;->Q(Landroid/view/View;Lׅ/oc1;)V

    .line 544
    .line 545
    .line 546
    goto :goto_a

    .line 547
    :cond_18
    iget-object v7, v5, Lׅ/z72;->А:Lׅ/jg0;

    .line 548
    .line 549
    invoke-virtual {v10, v11, v6, v7}, Lׅ/cc1;->X(Lׅ/sc1;Lׅ/jg0;Lׅ/jg0;)V

    .line 550
    .line 551
    .line 552
    goto :goto_a

    .line 553
    :cond_19
    and-int/lit8 v7, v6, 0xe

    .line 554
    .line 555
    const/16 v12, 0xe

    .line 556
    .line 557
    if-ne v7, v12, :cond_1a

    .line 558
    .line 559
    iget-object v6, v5, Lׅ/z72;->B:Lׅ/jg0;

    .line 560
    .line 561
    iget-object v7, v5, Lׅ/z72;->А:Lׅ/jg0;

    .line 562
    .line 563
    invoke-virtual {v10, v11, v6, v7}, Lׅ/cc1;->Х(Lׅ/sc1;Lׅ/jg0;Lׅ/jg0;)V

    .line 564
    .line 565
    .line 566
    goto :goto_a

    .line 567
    :cond_1a
    and-int/lit8 v7, v6, 0xc

    .line 568
    .line 569
    const/16 v12, 0xc

    .line 570
    .line 571
    if-ne v7, v12, :cond_1f

    .line 572
    .line 573
    iget-object v6, v5, Lׅ/z72;->B:Lׅ/jg0;

    .line 574
    .line 575
    iget-object v7, v5, Lׅ/z72;->А:Lׅ/jg0;

    .line 576
    .line 577
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 578
    .line 579
    .line 580
    invoke-virtual {v11, v3}, Lׅ/sc1;->setIsRecyclable(Z)V

    .line 581
    .line 582
    .line 583
    iget-object v10, v10, Lׅ/cc1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 584
    .line 585
    iget-boolean v12, v10, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 586
    .line 587
    if-eqz v12, :cond_1b

    .line 588
    .line 589
    iget-object v12, v10, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 590
    .line 591
    invoke-virtual {v12, v11, v11, v6, v7}, Lׅ/jt;->В(Lׅ/sc1;Lׅ/sc1;Lׅ/jg0;Lׅ/jg0;)Z

    .line 592
    .line 593
    .line 594
    move-result v6

    .line 595
    if-eqz v6, :cond_1e

    .line 596
    .line 597
    invoke-virtual {v10}, Landroidx/recyclerview/widget/RecyclerView;->v()V

    .line 598
    .line 599
    .line 600
    goto :goto_d

    .line 601
    :cond_1b
    move-object v12, v10

    .line 602
    iget-object v10, v12, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 603
    .line 604
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 605
    .line 606
    .line 607
    move-object v13, v12

    .line 608
    iget v12, v6, Lׅ/jg0;->B:I

    .line 609
    .line 610
    iget v14, v7, Lׅ/jg0;->B:I

    .line 611
    .line 612
    if-ne v12, v14, :cond_1d

    .line 613
    .line 614
    iget v15, v6, Lׅ/jg0;->А:I

    .line 615
    .line 616
    iget v3, v7, Lׅ/jg0;->А:I

    .line 617
    .line 618
    if-eq v15, v3, :cond_1c

    .line 619
    .line 620
    goto :goto_b

    .line 621
    :cond_1c
    invoke-virtual {v10, v11}, Lׅ/jt;->х(Lׅ/sc1;)V

    .line 622
    .line 623
    .line 624
    move-object v3, v13

    .line 625
    const/4 v6, 0x0

    .line 626
    goto :goto_c

    .line 627
    :cond_1d
    :goto_b
    iget v3, v6, Lׅ/jg0;->А:I

    .line 628
    .line 629
    iget v15, v7, Lׅ/jg0;->А:I

    .line 630
    .line 631
    move-object/from16 v20, v13

    .line 632
    .line 633
    move v13, v3

    .line 634
    move-object/from16 v3, v20

    .line 635
    .line 636
    invoke-virtual/range {v10 .. v15}, Lׅ/jt;->B(Lׅ/sc1;IIII)Z

    .line 637
    .line 638
    .line 639
    move-result v6

    .line 640
    :goto_c
    if-eqz v6, :cond_1e

    .line 641
    .line 642
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->v()V

    .line 643
    .line 644
    .line 645
    :cond_1e
    :goto_d
    const/4 v3, 0x0

    .line 646
    goto :goto_a

    .line 647
    :cond_1f
    and-int/lit8 v3, v6, 0x4

    .line 648
    .line 649
    if-eqz v3, :cond_21

    .line 650
    .line 651
    iget-object v3, v5, Lׅ/z72;->B:Lׅ/jg0;

    .line 652
    .line 653
    const/4 v7, 0x0

    .line 654
    invoke-virtual {v10, v11, v3, v7}, Lׅ/cc1;->X(Lׅ/sc1;Lׅ/jg0;Lׅ/jg0;)V

    .line 655
    .line 656
    .line 657
    :cond_20
    :goto_e
    const/4 v3, 0x0

    .line 658
    goto :goto_f

    .line 659
    :cond_21
    const/4 v7, 0x0

    .line 660
    and-int/lit8 v3, v6, 0x8

    .line 661
    .line 662
    if-eqz v3, :cond_20

    .line 663
    .line 664
    iget-object v3, v5, Lׅ/z72;->B:Lׅ/jg0;

    .line 665
    .line 666
    iget-object v6, v5, Lׅ/z72;->А:Lׅ/jg0;

    .line 667
    .line 668
    invoke-virtual {v10, v11, v3, v6}, Lׅ/cc1;->Х(Lׅ/sc1;Lׅ/jg0;Lׅ/jg0;)V

    .line 669
    .line 670
    .line 671
    goto :goto_e

    .line 672
    :goto_f
    iput v3, v5, Lׅ/z72;->В:I

    .line 673
    .line 674
    iput-object v7, v5, Lׅ/z72;->B:Lׅ/jg0;

    .line 675
    .line 676
    iput-object v7, v5, Lׅ/z72;->А:Lׅ/jg0;

    .line 677
    .line 678
    sget-object v3, Lׅ/z72;->A:Lׅ/k61;

    .line 679
    .line 680
    invoke-virtual {v3, v5}, Lׅ/k61;->А(Ljava/lang/Object;)Z

    .line 681
    .line 682
    .line 683
    add-int/lit8 v4, v4, -0x1

    .line 684
    .line 685
    const/4 v3, 0x0

    .line 686
    goto/16 :goto_9

    .line 687
    .line 688
    :cond_22
    :goto_10
    const/4 v7, 0x0

    .line 689
    goto :goto_11

    .line 690
    :cond_23
    const/16 v17, 0x1

    .line 691
    .line 692
    goto :goto_10

    .line 693
    :goto_11
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 694
    .line 695
    invoke-virtual {v2, v8}, Lׅ/kc1;->N(Lׅ/oc1;)V

    .line 696
    .line 697
    .line 698
    iget v2, v1, Lׅ/qc1;->х:I

    .line 699
    .line 700
    iput v2, v1, Lׅ/qc1;->B:I

    .line 701
    .line 702
    const/4 v3, 0x0

    .line 703
    iput-boolean v3, v0, Landroidx/recyclerview/widget/RecyclerView;->k:Z

    .line 704
    .line 705
    iput-boolean v3, v0, Landroidx/recyclerview/widget/RecyclerView;->l:Z

    .line 706
    .line 707
    iput-boolean v3, v1, Lׅ/qc1;->у:Z

    .line 708
    .line 709
    iput-boolean v3, v1, Lׅ/qc1;->К:Z

    .line 710
    .line 711
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 712
    .line 713
    iput-boolean v3, v2, Lׅ/kc1;->Х:Z

    .line 714
    .line 715
    iget-object v2, v8, Lׅ/oc1;->B:Ljava/util/ArrayList;

    .line 716
    .line 717
    if-eqz v2, :cond_24

    .line 718
    .line 719
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 720
    .line 721
    .line 722
    :cond_24
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 723
    .line 724
    iget-boolean v4, v2, Lׅ/kc1;->К:Z

    .line 725
    .line 726
    if-eqz v4, :cond_25

    .line 727
    .line 728
    iput v3, v2, Lׅ/kc1;->у:I

    .line 729
    .line 730
    iput-boolean v3, v2, Lׅ/kc1;->К:Z

    .line 731
    .line 732
    invoke-virtual {v8}, Lׅ/oc1;->К()V

    .line 733
    .line 734
    .line 735
    :cond_25
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 736
    .line 737
    invoke-virtual {v2, v1}, Lׅ/kc1;->G(Lׅ/qc1;)V

    .line 738
    .line 739
    .line 740
    const/4 v2, 0x1

    .line 741
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->t(Z)V

    .line 742
    .line 743
    .line 744
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 745
    .line 746
    .line 747
    iget-object v4, v9, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 748
    .line 749
    check-cast v4, Lׅ/lv1;

    .line 750
    .line 751
    invoke-virtual {v4}, Lׅ/lv1;->clear()V

    .line 752
    .line 753
    .line 754
    iget-object v4, v9, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 755
    .line 756
    check-cast v4, Lׅ/ao0;

    .line 757
    .line 758
    invoke-virtual {v4}, Lׅ/ao0;->B()V

    .line 759
    .line 760
    .line 761
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->f0:[I

    .line 762
    .line 763
    aget v5, v4, v3

    .line 764
    .line 765
    aget v6, v4, v2

    .line 766
    .line 767
    invoke-virtual {v0, v4}, Landroidx/recyclerview/widget/RecyclerView;->a([I)V

    .line 768
    .line 769
    .line 770
    aget v8, v4, v3

    .line 771
    .line 772
    if-ne v8, v5, :cond_27

    .line 773
    .line 774
    aget v4, v4, v2

    .line 775
    .line 776
    if-eq v4, v6, :cond_26

    .line 777
    .line 778
    goto :goto_12

    .line 779
    :cond_26
    const/4 v2, 0x0

    .line 780
    goto :goto_13

    .line 781
    :cond_27
    :goto_12
    const/4 v2, 0x1

    .line 782
    :goto_13
    if-eqz v2, :cond_28

    .line 783
    .line 784
    invoke-virtual {v0, v3, v3}, Landroidx/recyclerview/widget/RecyclerView;->p(II)V

    .line 785
    .line 786
    .line 787
    :cond_28
    iget-boolean v2, v0, Landroidx/recyclerview/widget/RecyclerView;->S:Z

    .line 788
    .line 789
    const-wide/16 v4, -0x1

    .line 790
    .line 791
    const/4 v6, -0x1

    .line 792
    if-eqz v2, :cond_3a

    .line 793
    .line 794
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 795
    .line 796
    if-eqz v2, :cond_3a

    .line 797
    .line 798
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 799
    .line 800
    .line 801
    move-result v2

    .line 802
    if-eqz v2, :cond_3a

    .line 803
    .line 804
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getDescendantFocusability()I

    .line 805
    .line 806
    .line 807
    move-result v2

    .line 808
    const/high16 v8, 0x60000

    .line 809
    .line 810
    if-eq v2, v8, :cond_3a

    .line 811
    .line 812
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getDescendantFocusability()I

    .line 813
    .line 814
    .line 815
    move-result v2

    .line 816
    const/high16 v8, 0x20000

    .line 817
    .line 818
    if-ne v2, v8, :cond_29

    .line 819
    .line 820
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 821
    .line 822
    .line 823
    move-result v2

    .line 824
    if-eqz v2, :cond_29

    .line 825
    .line 826
    goto/16 :goto_1d

    .line 827
    .line 828
    :cond_29
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 829
    .line 830
    .line 831
    move-result v2

    .line 832
    if-nez v2, :cond_2a

    .line 833
    .line 834
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 835
    .line 836
    .line 837
    move-result-object v2

    .line 838
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 839
    .line 840
    iget-object v8, v8, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 841
    .line 842
    check-cast v8, Ljava/util/ArrayList;

    .line 843
    .line 844
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 845
    .line 846
    .line 847
    move-result v2

    .line 848
    if-nez v2, :cond_2a

    .line 849
    .line 850
    goto/16 :goto_1d

    .line 851
    .line 852
    :cond_2a
    iget-wide v8, v1, Lׅ/qc1;->Н:J

    .line 853
    .line 854
    cmp-long v2, v8, v4

    .line 855
    .line 856
    if-eqz v2, :cond_2e

    .line 857
    .line 858
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 859
    .line 860
    iget-boolean v2, v2, Lׅ/ec1;->B:Z

    .line 861
    .line 862
    if-eqz v2, :cond_2e

    .line 863
    .line 864
    if-nez v2, :cond_2b

    .line 865
    .line 866
    goto :goto_16

    .line 867
    :cond_2b
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 868
    .line 869
    invoke-virtual {v2}, Lׅ/ft0;->g()I

    .line 870
    .line 871
    .line 872
    move-result v2

    .line 873
    move-object v11, v7

    .line 874
    const/4 v10, 0x0

    .line 875
    :goto_14
    if-ge v10, v2, :cond_2f

    .line 876
    .line 877
    iget-object v12, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 878
    .line 879
    invoke-virtual {v12, v10}, Lׅ/ft0;->f(I)Landroid/view/View;

    .line 880
    .line 881
    .line 882
    move-result-object v12

    .line 883
    invoke-static {v12}, Landroidx/recyclerview/widget/RecyclerView;->h(Landroid/view/View;)Lׅ/sc1;

    .line 884
    .line 885
    .line 886
    move-result-object v12

    .line 887
    if-eqz v12, :cond_2d

    .line 888
    .line 889
    invoke-virtual {v12}, Lׅ/sc1;->Х()Z

    .line 890
    .line 891
    .line 892
    move-result v13

    .line 893
    if-nez v13, :cond_2d

    .line 894
    .line 895
    iget-wide v13, v12, Lׅ/sc1;->A:J

    .line 896
    .line 897
    cmp-long v15, v13, v8

    .line 898
    .line 899
    if-nez v15, :cond_2d

    .line 900
    .line 901
    iget-object v11, v12, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 902
    .line 903
    iget-object v13, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 904
    .line 905
    iget-object v13, v13, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 906
    .line 907
    check-cast v13, Ljava/util/ArrayList;

    .line 908
    .line 909
    invoke-virtual {v13, v11}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 910
    .line 911
    .line 912
    move-result v11

    .line 913
    if-eqz v11, :cond_2c

    .line 914
    .line 915
    move-object v11, v12

    .line 916
    goto :goto_15

    .line 917
    :cond_2c
    move-object v11, v12

    .line 918
    goto :goto_17

    .line 919
    :cond_2d
    :goto_15
    add-int/lit8 v10, v10, 0x1

    .line 920
    .line 921
    goto :goto_14

    .line 922
    :cond_2e
    :goto_16
    move-object v11, v7

    .line 923
    :cond_2f
    :goto_17
    if-eqz v11, :cond_31

    .line 924
    .line 925
    iget-object v2, v11, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 926
    .line 927
    iget-object v8, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 928
    .line 929
    iget-object v8, v8, Lׅ/ft0;->x:Ljava/lang/Object;

    .line 930
    .line 931
    check-cast v8, Ljava/util/ArrayList;

    .line 932
    .line 933
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 934
    .line 935
    .line 936
    move-result v2

    .line 937
    if-nez v2, :cond_31

    .line 938
    .line 939
    iget-object v2, v11, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 940
    .line 941
    invoke-virtual {v2}, Landroid/view/View;->hasFocusable()Z

    .line 942
    .line 943
    .line 944
    move-result v2

    .line 945
    if-nez v2, :cond_30

    .line 946
    .line 947
    goto :goto_18

    .line 948
    :cond_30
    iget-object v7, v11, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 949
    .line 950
    goto :goto_1c

    .line 951
    :cond_31
    :goto_18
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 952
    .line 953
    invoke-virtual {v2}, Lׅ/ft0;->С()I

    .line 954
    .line 955
    .line 956
    move-result v2

    .line 957
    if-lez v2, :cond_38

    .line 958
    .line 959
    iget v2, v1, Lׅ/qc1;->K:I

    .line 960
    .line 961
    if-eq v2, v6, :cond_32

    .line 962
    .line 963
    move v3, v2

    .line 964
    :cond_32
    invoke-virtual {v1}, Lׅ/qc1;->B()I

    .line 965
    .line 966
    .line 967
    move-result v2

    .line 968
    move v8, v3

    .line 969
    :goto_19
    if-ge v8, v2, :cond_35

    .line 970
    .line 971
    invoke-virtual {v0, v8}, Landroidx/recyclerview/widget/RecyclerView;->d(I)Lׅ/sc1;

    .line 972
    .line 973
    .line 974
    move-result-object v9

    .line 975
    if-nez v9, :cond_33

    .line 976
    .line 977
    goto :goto_1a

    .line 978
    :cond_33
    iget-object v10, v9, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 979
    .line 980
    invoke-virtual {v10}, Landroid/view/View;->hasFocusable()Z

    .line 981
    .line 982
    .line 983
    move-result v10

    .line 984
    if-eqz v10, :cond_34

    .line 985
    .line 986
    iget-object v7, v9, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 987
    .line 988
    goto :goto_1c

    .line 989
    :cond_34
    add-int/lit8 v8, v8, 0x1

    .line 990
    .line 991
    goto :goto_19

    .line 992
    :cond_35
    :goto_1a
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 993
    .line 994
    .line 995
    move-result v2

    .line 996
    const/16 v17, 0x1

    .line 997
    .line 998
    add-int/lit8 v2, v2, -0x1

    .line 999
    .line 1000
    :goto_1b
    if-ltz v2, :cond_38

    .line 1001
    .line 1002
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->d(I)Lׅ/sc1;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v3

    .line 1006
    if-nez v3, :cond_36

    .line 1007
    .line 1008
    goto :goto_1c

    .line 1009
    :cond_36
    iget-object v8, v3, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 1010
    .line 1011
    invoke-virtual {v8}, Landroid/view/View;->hasFocusable()Z

    .line 1012
    .line 1013
    .line 1014
    move-result v8

    .line 1015
    if-eqz v8, :cond_37

    .line 1016
    .line 1017
    iget-object v7, v3, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 1018
    .line 1019
    goto :goto_1c

    .line 1020
    :cond_37
    add-int/lit8 v2, v2, -0x1

    .line 1021
    .line 1022
    goto :goto_1b

    .line 1023
    :cond_38
    :goto_1c
    if-eqz v7, :cond_3a

    .line 1024
    .line 1025
    iget v2, v1, Lׅ/qc1;->H:I

    .line 1026
    .line 1027
    int-to-long v8, v2

    .line 1028
    cmp-long v3, v8, v4

    .line 1029
    .line 1030
    if-eqz v3, :cond_39

    .line 1031
    .line 1032
    invoke-virtual {v7, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v2

    .line 1036
    if-eqz v2, :cond_39

    .line 1037
    .line 1038
    invoke-virtual {v2}, Landroid/view/View;->isFocusable()Z

    .line 1039
    .line 1040
    .line 1041
    move-result v3

    .line 1042
    if-eqz v3, :cond_39

    .line 1043
    .line 1044
    move-object v7, v2

    .line 1045
    :cond_39
    invoke-virtual {v7}, Landroid/view/View;->requestFocus()Z

    .line 1046
    .line 1047
    .line 1048
    :cond_3a
    :goto_1d
    iput-wide v4, v1, Lׅ/qc1;->Н:J

    .line 1049
    .line 1050
    iput v6, v1, Lׅ/qc1;->K:I

    .line 1051
    .line 1052
    iput v6, v1, Lׅ/qc1;->H:I

    .line 1053
    .line 1054
    return-void
.end method

.method public final С(Lׅ/qc1;)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView;->w:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/rc1;->X:Landroid/widget/OverScroller;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getFinalX()I

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrX()I

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getFinalY()I

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/widget/OverScroller;->getCurrY()I

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final Х(Lׅ/sc1;)V
    .locals 5

    .line 1
    iget-object v0, p1, Lׅ/sc1;->itemView:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, p0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    iget-object v3, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroid/view/View;)Lׅ/sc1;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v3, v4}, Lׅ/oc1;->у(Lׅ/sc1;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lׅ/sc1;->x()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 v3, -0x1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p1, v0, v3, v1, v2}, Lׅ/ft0;->y(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    if-nez v1, :cond_2

    .line 40
    .line 41
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 42
    .line 43
    invoke-virtual {p1, v3, v0, v2}, Lׅ/ft0;->Х(ILandroid/view/View;Z)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ft0;

    .line 48
    .line 49
    iget-object v1, p1, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Lׅ/cc1;

    .line 52
    .line 53
    iget-object v1, v1, Lׅ/cc1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-ltz v1, :cond_3

    .line 60
    .line 61
    iget-object v2, p1, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, Lׅ/m51;

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Lׅ/m51;->у(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Lׅ/ft0;->j(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v2, "view is not a child, cannot hide "

    .line 77
    .line 78
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1
.end method

.method public final о()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->q:Lׅ/cc0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroid/widget/EdgeEffect;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/widget/EdgeEffect;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->t:Landroid/widget/EdgeEffect;

    .line 21
    .line 22
    iget-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView;->Р:Z

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    sub-int/2addr v1, v2

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    sub-int/2addr v1, v2

    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sub-int/2addr v2, v3

    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    sub-int/2addr v2, v3

    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {v0, v1, v2}, Landroid/widget/EdgeEffect;->setSize(II)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final р()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->T()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->s()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x6

    .line 8
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->W:Lׅ/qc1;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lׅ/qc1;->В(I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->y:Lׅ/e3;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/e3;->A()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/ec1;->getItemCount()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, v1, Lׅ/qc1;->х:I

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput v0, v1, Lׅ/qc1;->А:I

    .line 28
    .line 29
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->x:Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 35
    .line 36
    iget-object v4, v2, Lׅ/ec1;->А:Lׅ/dc1;

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eq v4, v3, :cond_0

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    if-eq v4, v2, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {v2}, Lׅ/ec1;->getItemCount()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-lez v2, :cond_2

    .line 53
    .line 54
    :goto_0
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->x:Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 55
    .line 56
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$SavedState;->X:Landroid/os/Parcelable;

    .line 57
    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 61
    .line 62
    invoke-virtual {v4, v2}, Lׅ/kc1;->I(Landroid/os/Parcelable;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    const/4 v2, 0x0

    .line 66
    iput-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->x:Landroidx/recyclerview/widget/RecyclerView$SavedState;

    .line 67
    .line 68
    :cond_2
    iput-boolean v0, v1, Lׅ/qc1;->X:Z

    .line 69
    .line 70
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 71
    .line 72
    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/oc1;

    .line 73
    .line 74
    invoke-virtual {v2, v4, v1}, Lׅ/kc1;->F(Lׅ/oc1;Lׅ/qc1;)V

    .line 75
    .line 76
    .line 77
    iput-boolean v0, v1, Lׅ/qc1;->Х:Z

    .line 78
    .line 79
    iget-boolean v2, v1, Lׅ/qc1;->у:Z

    .line 80
    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView;->v:Lׅ/jt;

    .line 84
    .line 85
    if-eqz v2, :cond_3

    .line 86
    .line 87
    const/4 v2, 0x1

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    const/4 v2, 0x0

    .line 90
    :goto_1
    iput-boolean v2, v1, Lׅ/qc1;->у:Z

    .line 91
    .line 92
    const/4 v2, 0x4

    .line 93
    iput v2, v1, Lׅ/qc1;->A:I

    .line 94
    .line 95
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView;->t(Z)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->U(Z)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final с(Landroid/view/MotionEvent;)Z
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView;->С:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_0
    if-ge v4, v2, :cond_5

    .line 14
    .line 15
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    check-cast v5, Lׅ/v40;

    .line 20
    .line 21
    iget v6, v5, Lׅ/v40;->o:I

    .line 22
    .line 23
    const/4 v7, 0x1

    .line 24
    const/4 v8, 0x2

    .line 25
    if-ne v6, v7, :cond_3

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    invoke-virtual {v5, v6, v9}, Lׅ/v40;->B(FF)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 40
    .line 41
    .line 42
    move-result v9

    .line 43
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    invoke-virtual {v5, v9, v10}, Lׅ/v40;->В(FF)Z

    .line 48
    .line 49
    .line 50
    move-result v9

    .line 51
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 52
    .line 53
    .line 54
    move-result v10

    .line 55
    if-nez v10, :cond_4

    .line 56
    .line 57
    if-nez v6, :cond_0

    .line 58
    .line 59
    if-eqz v9, :cond_4

    .line 60
    .line 61
    :cond_0
    if-eqz v9, :cond_1

    .line 62
    .line 63
    iput v7, v5, Lׅ/v40;->C:I

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    float-to-int v6, v6

    .line 70
    int-to-float v6, v6

    .line 71
    iput v6, v5, Lׅ/v40;->P:F

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    if-eqz v6, :cond_2

    .line 75
    .line 76
    iput v8, v5, Lׅ/v40;->C:I

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    float-to-int v6, v6

    .line 83
    int-to-float v6, v6

    .line 84
    iput v6, v5, Lׅ/v40;->Н:F

    .line 85
    .line 86
    :cond_2
    :goto_1
    invoke-virtual {v5, v8}, Lׅ/v40;->A(I)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    if-ne v6, v8, :cond_4

    .line 91
    .line 92
    :goto_2
    const/4 v6, 0x3

    .line 93
    if-eq v0, v6, :cond_4

    .line 94
    .line 95
    iput-object v5, p0, Landroidx/recyclerview/widget/RecyclerView;->c:Lׅ/v40;

    .line 96
    .line 97
    return v7

    .line 98
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_5
    return v3
.end method
