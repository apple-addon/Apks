.class public Lf2/q;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "MusicApp"

# interfaces
.implements Lx2/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/q$i;,
        Lf2/q$e;,
        Lf2/q$f;,
        Lf2/q$d;,
        Lf2/q$h;,
        Lf2/q$g;,
        Lf2/q$j;
    }
.end annotation


# static fields
.field public static i1:Z


# instance fields
.field public A0:F

.field public B0:F

.field public C0:J

.field public D0:F

.field public E0:Z

.field public F0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lf2/o;",
            ">;"
        }
    .end annotation
.end field

.field public G0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lf2/o;",
            ">;"
        }
    .end annotation
.end field

.field public H0:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lf2/q$i;",
            ">;"
        }
    .end annotation
.end field

.field public I0:I

.field public J0:J

.field public K0:F

.field public L0:I

.field public M0:F

.field public N0:Z

.field public O0:I

.field public P0:I

.field public Q0:I

.field public R0:I

.field public S0:I

.field public T0:I

.field public U:Lf2/s;

.field public U0:F

.field public V:Lf2/p;

.field public final V0:LM0/k;

.field public W:Landroid/view/animation/Interpolator;

.field public W0:Z

.field public X0:Lf2/q$h;

.field public Y0:LA3/i;

.field public final Z0:Landroid/graphics/Rect;

.field public a0:F

.field public a1:Z

.field public b0:I

.field public b1:Lf2/q$j;

.field public c0:I

.field public final c1:Lf2/q$f;

.field public d0:I

.field public d1:Z

.field public e0:I

.field public final e1:Landroid/graphics/RectF;

.field public f0:I

.field public f1:Landroid/view/View;

.field public g0:Z

.field public g1:Landroid/graphics/Matrix;

.field public final h0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroid/view/View;",
            "Lf2/n;",
            ">;"
        }
    .end annotation
.end field

.field public final h1:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public i0:J

.field public j0:F

.field public k0:F

.field public l0:F

.field public m0:J

.field public n0:F

.field public o0:Z

.field public p0:Z

.field public q0:Lf2/q$i;

.field public r0:I

.field public s0:Lf2/q$e;

.field public t0:Z

.field public final u0:Le2/b;

.field public final v0:Lf2/q$d;

.field public w0:Lf2/b;

.field public x0:I

.field public y0:I

.field public z0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lf2/q;->a0:F

    const/4 v1, -0x1

    .line 4
    iput v1, p0, Lf2/q;->b0:I

    .line 5
    iput v1, p0, Lf2/q;->c0:I

    .line 6
    iput v1, p0, Lf2/q;->d0:I

    const/4 v1, 0x0

    .line 7
    iput v1, p0, Lf2/q;->e0:I

    .line 8
    iput v1, p0, Lf2/q;->f0:I

    const/4 v2, 0x1

    .line 9
    iput-boolean v2, p0, Lf2/q;->g0:Z

    .line 10
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iput-object v2, p0, Lf2/q;->h0:Ljava/util/HashMap;

    const-wide/16 v2, 0x0

    .line 11
    iput-wide v2, p0, Lf2/q;->i0:J

    const/high16 v2, 0x3f800000    # 1.0f

    .line 12
    iput v2, p0, Lf2/q;->j0:F

    .line 13
    iput v0, p0, Lf2/q;->k0:F

    .line 14
    iput v0, p0, Lf2/q;->l0:F

    .line 15
    iput v0, p0, Lf2/q;->n0:F

    .line 16
    iput-boolean v1, p0, Lf2/q;->p0:Z

    .line 17
    iput v1, p0, Lf2/q;->r0:I

    .line 18
    iput-boolean v1, p0, Lf2/q;->t0:Z

    .line 19
    new-instance v2, Le2/b;

    invoke-direct {v2}, Le2/b;-><init>()V

    iput-object v2, p0, Lf2/q;->u0:Le2/b;

    .line 20
    new-instance v2, Lf2/q$d;

    invoke-direct {v2, p0}, Lf2/q$d;-><init>(Lf2/q;)V

    iput-object v2, p0, Lf2/q;->v0:Lf2/q$d;

    .line 21
    iput-boolean v1, p0, Lf2/q;->z0:Z

    .line 22
    iput-boolean v1, p0, Lf2/q;->E0:Z

    .line 23
    iput-object p1, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 24
    iput-object p1, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 25
    iput-object p1, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 26
    iput v1, p0, Lf2/q;->I0:I

    const-wide/16 v2, -0x1

    .line 27
    iput-wide v2, p0, Lf2/q;->J0:J

    .line 28
    iput v0, p0, Lf2/q;->K0:F

    .line 29
    iput v1, p0, Lf2/q;->L0:I

    .line 30
    iput v0, p0, Lf2/q;->M0:F

    .line 31
    iput-boolean v1, p0, Lf2/q;->N0:Z

    .line 32
    new-instance v0, LM0/k;

    invoke-direct {v0}, LM0/k;-><init>()V

    iput-object v0, p0, Lf2/q;->V0:LM0/k;

    .line 33
    iput-boolean v1, p0, Lf2/q;->W0:Z

    .line 34
    iput-object p1, p0, Lf2/q;->Y0:LA3/i;

    .line 35
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 36
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lf2/q;->Z0:Landroid/graphics/Rect;

    .line 37
    iput-boolean v1, p0, Lf2/q;->a1:Z

    .line 38
    sget-object v0, Lf2/q$j;->UNDEFINED:Lf2/q$j;

    iput-object v0, p0, Lf2/q;->b1:Lf2/q$j;

    .line 39
    new-instance v0, Lf2/q$f;

    invoke-direct {v0, p0}, Lf2/q$f;-><init>(Lf2/q;)V

    iput-object v0, p0, Lf2/q;->c1:Lf2/q$f;

    .line 40
    iput-boolean v1, p0, Lf2/q;->d1:Z

    .line 41
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lf2/q;->e1:Landroid/graphics/RectF;

    .line 42
    iput-object p1, p0, Lf2/q;->f1:Landroid/view/View;

    .line 43
    iput-object p1, p0, Lf2/q;->g1:Landroid/graphics/Matrix;

    .line 44
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lf2/q;->h1:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {p0, p1}, Lf2/q;->y(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 46
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 47
    iput-object p1, p0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    const/4 v0, 0x0

    .line 48
    iput v0, p0, Lf2/q;->a0:F

    const/4 v1, -0x1

    .line 49
    iput v1, p0, Lf2/q;->b0:I

    .line 50
    iput v1, p0, Lf2/q;->c0:I

    .line 51
    iput v1, p0, Lf2/q;->d0:I

    const/4 v1, 0x0

    .line 52
    iput v1, p0, Lf2/q;->e0:I

    .line 53
    iput v1, p0, Lf2/q;->f0:I

    const/4 v2, 0x1

    .line 54
    iput-boolean v2, p0, Lf2/q;->g0:Z

    .line 55
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iput-object v2, p0, Lf2/q;->h0:Ljava/util/HashMap;

    const-wide/16 v2, 0x0

    .line 56
    iput-wide v2, p0, Lf2/q;->i0:J

    const/high16 v2, 0x3f800000    # 1.0f

    .line 57
    iput v2, p0, Lf2/q;->j0:F

    .line 58
    iput v0, p0, Lf2/q;->k0:F

    .line 59
    iput v0, p0, Lf2/q;->l0:F

    .line 60
    iput v0, p0, Lf2/q;->n0:F

    .line 61
    iput-boolean v1, p0, Lf2/q;->p0:Z

    .line 62
    iput v1, p0, Lf2/q;->r0:I

    .line 63
    iput-boolean v1, p0, Lf2/q;->t0:Z

    .line 64
    new-instance v2, Le2/b;

    invoke-direct {v2}, Le2/b;-><init>()V

    iput-object v2, p0, Lf2/q;->u0:Le2/b;

    .line 65
    new-instance v2, Lf2/q$d;

    invoke-direct {v2, p0}, Lf2/q$d;-><init>(Lf2/q;)V

    iput-object v2, p0, Lf2/q;->v0:Lf2/q$d;

    .line 66
    iput-boolean v1, p0, Lf2/q;->z0:Z

    .line 67
    iput-boolean v1, p0, Lf2/q;->E0:Z

    .line 68
    iput-object p1, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 69
    iput-object p1, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 70
    iput-object p1, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 71
    iput v1, p0, Lf2/q;->I0:I

    const-wide/16 v2, -0x1

    .line 72
    iput-wide v2, p0, Lf2/q;->J0:J

    .line 73
    iput v0, p0, Lf2/q;->K0:F

    .line 74
    iput v1, p0, Lf2/q;->L0:I

    .line 75
    iput v0, p0, Lf2/q;->M0:F

    .line 76
    iput-boolean v1, p0, Lf2/q;->N0:Z

    .line 77
    new-instance v0, LM0/k;

    invoke-direct {v0}, LM0/k;-><init>()V

    iput-object v0, p0, Lf2/q;->V0:LM0/k;

    .line 78
    iput-boolean v1, p0, Lf2/q;->W0:Z

    .line 79
    iput-object p1, p0, Lf2/q;->Y0:LA3/i;

    .line 80
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 81
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lf2/q;->Z0:Landroid/graphics/Rect;

    .line 82
    iput-boolean v1, p0, Lf2/q;->a1:Z

    .line 83
    sget-object v0, Lf2/q$j;->UNDEFINED:Lf2/q$j;

    iput-object v0, p0, Lf2/q;->b1:Lf2/q$j;

    .line 84
    new-instance v0, Lf2/q$f;

    invoke-direct {v0, p0}, Lf2/q$f;-><init>(Lf2/q;)V

    iput-object v0, p0, Lf2/q;->c1:Lf2/q$f;

    .line 85
    iput-boolean v1, p0, Lf2/q;->d1:Z

    .line 86
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lf2/q;->e1:Landroid/graphics/RectF;

    .line 87
    iput-object p1, p0, Lf2/q;->f1:Landroid/view/View;

    .line 88
    iput-object p1, p0, Lf2/q;->g1:Landroid/graphics/Matrix;

    .line 89
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lf2/q;->h1:Ljava/util/ArrayList;

    .line 90
    invoke-virtual {p0, p2}, Lf2/q;->y(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 91
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 92
    iput-object p1, p0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    const/4 p3, 0x0

    .line 93
    iput p3, p0, Lf2/q;->a0:F

    const/4 v0, -0x1

    .line 94
    iput v0, p0, Lf2/q;->b0:I

    .line 95
    iput v0, p0, Lf2/q;->c0:I

    .line 96
    iput v0, p0, Lf2/q;->d0:I

    const/4 v0, 0x0

    .line 97
    iput v0, p0, Lf2/q;->e0:I

    .line 98
    iput v0, p0, Lf2/q;->f0:I

    const/4 v1, 0x1

    .line 99
    iput-boolean v1, p0, Lf2/q;->g0:Z

    .line 100
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lf2/q;->h0:Ljava/util/HashMap;

    const-wide/16 v1, 0x0

    .line 101
    iput-wide v1, p0, Lf2/q;->i0:J

    const/high16 v1, 0x3f800000    # 1.0f

    .line 102
    iput v1, p0, Lf2/q;->j0:F

    .line 103
    iput p3, p0, Lf2/q;->k0:F

    .line 104
    iput p3, p0, Lf2/q;->l0:F

    .line 105
    iput p3, p0, Lf2/q;->n0:F

    .line 106
    iput-boolean v0, p0, Lf2/q;->p0:Z

    .line 107
    iput v0, p0, Lf2/q;->r0:I

    .line 108
    iput-boolean v0, p0, Lf2/q;->t0:Z

    .line 109
    new-instance v1, Le2/b;

    invoke-direct {v1}, Le2/b;-><init>()V

    iput-object v1, p0, Lf2/q;->u0:Le2/b;

    .line 110
    new-instance v1, Lf2/q$d;

    invoke-direct {v1, p0}, Lf2/q$d;-><init>(Lf2/q;)V

    iput-object v1, p0, Lf2/q;->v0:Lf2/q$d;

    .line 111
    iput-boolean v0, p0, Lf2/q;->z0:Z

    .line 112
    iput-boolean v0, p0, Lf2/q;->E0:Z

    .line 113
    iput-object p1, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 114
    iput-object p1, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 115
    iput-object p1, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 116
    iput v0, p0, Lf2/q;->I0:I

    const-wide/16 v1, -0x1

    .line 117
    iput-wide v1, p0, Lf2/q;->J0:J

    .line 118
    iput p3, p0, Lf2/q;->K0:F

    .line 119
    iput v0, p0, Lf2/q;->L0:I

    .line 120
    iput p3, p0, Lf2/q;->M0:F

    .line 121
    iput-boolean v0, p0, Lf2/q;->N0:Z

    .line 122
    new-instance p3, LM0/k;

    invoke-direct {p3}, LM0/k;-><init>()V

    iput-object p3, p0, Lf2/q;->V0:LM0/k;

    .line 123
    iput-boolean v0, p0, Lf2/q;->W0:Z

    .line 124
    iput-object p1, p0, Lf2/q;->Y0:LA3/i;

    .line 125
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    .line 126
    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Lf2/q;->Z0:Landroid/graphics/Rect;

    .line 127
    iput-boolean v0, p0, Lf2/q;->a1:Z

    .line 128
    sget-object p3, Lf2/q$j;->UNDEFINED:Lf2/q$j;

    iput-object p3, p0, Lf2/q;->b1:Lf2/q$j;

    .line 129
    new-instance p3, Lf2/q$f;

    invoke-direct {p3, p0}, Lf2/q$f;-><init>(Lf2/q;)V

    iput-object p3, p0, Lf2/q;->c1:Lf2/q$f;

    .line 130
    iput-boolean v0, p0, Lf2/q;->d1:Z

    .line 131
    new-instance p3, Landroid/graphics/RectF;

    invoke-direct {p3}, Landroid/graphics/RectF;-><init>()V

    iput-object p3, p0, Lf2/q;->e1:Landroid/graphics/RectF;

    .line 132
    iput-object p1, p0, Lf2/q;->f1:Landroid/view/View;

    .line 133
    iput-object p1, p0, Lf2/q;->g1:Landroid/graphics/Matrix;

    .line 134
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lf2/q;->h1:Ljava/util/ArrayList;

    .line 135
    invoke-virtual {p0, p2}, Lf2/q;->y(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static q(Lf2/q;Lc2/e;)Landroid/graphics/Rect;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lc2/e;->x()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, Lf2/q;->Z0:Landroid/graphics/Rect;

    .line 6
    .line 7
    iput v0, p0, Landroid/graphics/Rect;->top:I

    .line 8
    .line 9
    invoke-virtual {p1}, Lc2/e;->w()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    invoke-virtual {p1}, Lc2/e;->v()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget v1, p0, Landroid/graphics/Rect;->left:I

    .line 20
    .line 21
    add-int/2addr v0, v1

    .line 22
    iput v0, p0, Landroid/graphics/Rect;->right:I

    .line 23
    .line 24
    invoke-virtual {p1}, Lc2/e;->p()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget v0, p0, Landroid/graphics/Rect;->top:I

    .line 29
    .line 30
    add-int/2addr p1, v0

    .line 31
    iput p1, p0, Landroid/graphics/Rect;->bottom:I

    .line 32
    .line 33
    return-object p0
.end method


# virtual methods
.method public final A()V
    .locals 5

    .line 1
    iget-object v0, p0, Lf2/q;->q0:Lf2/q$i;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    iget-object v0, p0, Lf2/q;->h1:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_4

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/Integer;

    .line 33
    .line 34
    iget-object v3, p0, Lf2/q;->q0:Lf2/q$i;

    .line 35
    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    :cond_3
    iget-object v3, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 42
    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Lf2/q$i;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/q;->c1:Lf2/q$f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf2/q$f;->f()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final C(FF)V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lf2/q$h;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 19
    .line 20
    iput p1, p0, Lf2/q$h;->a:F

    .line 21
    .line 22
    iput p2, p0, Lf2/q$h;->b:F

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0, p1}, Lf2/q;->setProgress(F)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 31
    .line 32
    .line 33
    iput p2, p0, Lf2/q;->a0:F

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    cmpl-float p2, p2, v0

    .line 37
    .line 38
    const/high16 v1, 0x3f800000    # 1.0f

    .line 39
    .line 40
    if-eqz p2, :cond_3

    .line 41
    .line 42
    if-lez p2, :cond_2

    .line 43
    .line 44
    move v0, v1

    .line 45
    :cond_2
    invoke-virtual {p0, v0}, Lf2/q;->r(F)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_3
    cmpl-float p2, p1, v0

    .line 50
    .line 51
    if-eqz p2, :cond_5

    .line 52
    .line 53
    cmpl-float p2, p1, v1

    .line 54
    .line 55
    if-eqz p2, :cond_5

    .line 56
    .line 57
    const/high16 p2, 0x3f000000    # 0.5f

    .line 58
    .line 59
    cmpl-float p1, p1, p2

    .line 60
    .line 61
    if-lez p1, :cond_4

    .line 62
    .line 63
    move v0, v1

    .line 64
    :cond_4
    invoke-virtual {p0, v0}, Lf2/q;->r(F)V

    .line 65
    .line 66
    .line 67
    :cond_5
    return-void
.end method

.method public final D(I)V
    .locals 6

    .line 1
    sget-object v0, Lf2/q$j;->SETUP:Lf2/q$j;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lf2/q;->c0:I

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lf2/q;->b0:I

    .line 10
    .line 11
    iput v0, p0, Lf2/q;->d0:I

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    .line 14
    .line 15
    if-eqz v1, :cond_e

    .line 16
    .line 17
    int-to-float p0, v0

    .line 18
    iget v2, v1, Lg2/a;->b:I

    .line 19
    .line 20
    iget-object v3, v1, Lg2/a;->d:Landroid/util/SparseArray;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    iget-object v5, v1, Lg2/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 24
    .line 25
    if-ne v2, p1, :cond_8

    .line 26
    .line 27
    if-ne p1, v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lg2/a$a;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lg2/a$a;

    .line 41
    .line 42
    :goto_0
    iget v2, v1, Lg2/a;->c:I

    .line 43
    .line 44
    if-eq v2, v0, :cond_1

    .line 45
    .line 46
    iget-object v3, p1, Lg2/a$a;->b:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Lg2/a$b;

    .line 53
    .line 54
    invoke-virtual {v2, p0, p0}, Lg2/a$b;->a(FF)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    goto/16 :goto_9

    .line 61
    .line 62
    :cond_1
    :goto_1
    iget-object v2, p1, Lg2/a$a;->b:Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-ge v4, v3, :cond_3

    .line 69
    .line 70
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Lg2/a$b;

    .line 75
    .line 76
    invoke-virtual {v2, p0, p0}, Lg2/a$b;->a(FF)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    move v4, v0

    .line 87
    :goto_2
    iget p0, v1, Lg2/a;->c:I

    .line 88
    .line 89
    if-ne p0, v4, :cond_4

    .line 90
    .line 91
    goto/16 :goto_9

    .line 92
    .line 93
    :cond_4
    iget-object p0, p1, Lg2/a$a;->b:Ljava/util/ArrayList;

    .line 94
    .line 95
    if-ne v4, v0, :cond_5

    .line 96
    .line 97
    const/4 p1, 0x0

    .line 98
    goto :goto_3

    .line 99
    :cond_5
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Lg2/a$b;

    .line 104
    .line 105
    iget-object p1, p1, Lg2/a$b;->f:Landroidx/constraintlayout/widget/c;

    .line 106
    .line 107
    :goto_3
    if-ne v4, v0, :cond_6

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_6
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    check-cast p0, Lg2/a$b;

    .line 115
    .line 116
    iget p0, p0, Lg2/a$b;->e:I

    .line 117
    .line 118
    :goto_4
    if-nez p1, :cond_7

    .line 119
    .line 120
    goto :goto_9

    .line 121
    :cond_7
    iput v4, v1, Lg2/a;->c:I

    .line 122
    .line 123
    invoke-virtual {p1, v5}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_8
    iput p1, v1, Lg2/a;->b:I

    .line 128
    .line 129
    invoke-virtual {v3, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Lg2/a$a;

    .line 134
    .line 135
    :goto_5
    iget-object v2, p1, Lg2/a$a;->b:Ljava/util/ArrayList;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-ge v4, v3, :cond_a

    .line 142
    .line 143
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    check-cast v2, Lg2/a$b;

    .line 148
    .line 149
    invoke-virtual {v2, p0, p0}, Lg2/a$b;->a(FF)Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_9

    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_9
    add-int/lit8 v4, v4, 0x1

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_a
    move v4, v0

    .line 160
    :goto_6
    iget-object p0, p1, Lg2/a$a;->b:Ljava/util/ArrayList;

    .line 161
    .line 162
    if-ne v4, v0, :cond_b

    .line 163
    .line 164
    iget-object p1, p1, Lg2/a$a;->d:Landroidx/constraintlayout/widget/c;

    .line 165
    .line 166
    goto :goto_7

    .line 167
    :cond_b
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    check-cast p1, Lg2/a$b;

    .line 172
    .line 173
    iget-object p1, p1, Lg2/a$b;->f:Landroidx/constraintlayout/widget/c;

    .line 174
    .line 175
    :goto_7
    if-ne v4, v0, :cond_c

    .line 176
    .line 177
    goto :goto_8

    .line 178
    :cond_c
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    check-cast p0, Lg2/a$b;

    .line 183
    .line 184
    iget p0, p0, Lg2/a$b;->e:I

    .line 185
    .line 186
    :goto_8
    if-nez p1, :cond_d

    .line 187
    .line 188
    goto :goto_9

    .line 189
    :cond_d
    iput v4, v1, Lg2/a;->c:I

    .line 190
    .line 191
    invoke-virtual {p1, v5}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_e
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 196
    .line 197
    if-eqz v0, :cond_f

    .line 198
    .line 199
    invoke-virtual {v0, p1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 204
    .line 205
    .line 206
    :cond_f
    :goto_9
    return-void
.end method

.method public final E(II)V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lf2/q$h;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 19
    .line 20
    iput p1, p0, Lf2/q$h;->c:I

    .line 21
    .line 22
    iput p2, p0, Lf2/q$h;->d:I

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iput p1, p0, Lf2/q;->b0:I

    .line 30
    .line 31
    iput p2, p0, Lf2/q;->d0:I

    .line 32
    .line 33
    invoke-virtual {v0, p1, p2}, Lf2/s;->m(II)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 43
    .line 44
    invoke-virtual {v0, p2}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    iget-object v0, p0, Lf2/q;->c1:Lf2/q$f;

    .line 49
    .line 50
    invoke-virtual {v0, p1, p2}, Lf2/q$f;->e(Landroidx/constraintlayout/widget/c;Landroidx/constraintlayout/widget/c;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lf2/q;->B()V

    .line 54
    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
    iput p1, p0, Lf2/q;->l0:F

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lf2/q;->r(F)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
.end method

.method public final F(FFI)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v3, p1

    .line 4
    .line 5
    move/from16 v4, p2

    .line 6
    .line 7
    move/from16 v1, p3

    .line 8
    .line 9
    iget-object v2, v0, Lf2/q;->U:Lf2/s;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v2, v0, Lf2/q;->l0:F

    .line 15
    .line 16
    cmpl-float v2, v2, v3

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    :goto_0
    return-void

    .line 21
    :cond_1
    const/4 v2, 0x1

    .line 22
    iput-boolean v2, v0, Lf2/q;->t0:Z

    .line 23
    .line 24
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    iput-wide v5, v0, Lf2/q;->i0:J

    .line 29
    .line 30
    iget-object v5, v0, Lf2/q;->U:Lf2/s;

    .line 31
    .line 32
    iget-object v6, v5, Lf2/s;->c:Lf2/s$b;

    .line 33
    .line 34
    if-eqz v6, :cond_2

    .line 35
    .line 36
    iget v7, v6, Lf2/s$b;->h:I

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget v7, v5, Lf2/s;->j:I

    .line 40
    .line 41
    :goto_1
    int-to-float v7, v7

    .line 42
    const/high16 v8, 0x447a0000    # 1000.0f

    .line 43
    .line 44
    div-float/2addr v7, v8

    .line 45
    iput v7, v0, Lf2/q;->j0:F

    .line 46
    .line 47
    iput v3, v0, Lf2/q;->n0:F

    .line 48
    .line 49
    iput-boolean v2, v0, Lf2/q;->p0:Z

    .line 50
    .line 51
    iget-object v8, v0, Lf2/q;->u0:Le2/b;

    .line 52
    .line 53
    const/4 v9, 0x0

    .line 54
    const/4 v11, 0x7

    .line 55
    const/4 v12, 0x6

    .line 56
    const/4 v13, 0x2

    .line 57
    const/4 v14, 0x0

    .line 58
    if-eqz v1, :cond_8

    .line 59
    .line 60
    if-eq v1, v2, :cond_8

    .line 61
    .line 62
    if-eq v1, v13, :cond_8

    .line 63
    .line 64
    iget-object v15, v0, Lf2/q;->v0:Lf2/q$d;

    .line 65
    .line 66
    const/high16 v16, 0x3f800000    # 1.0f

    .line 67
    .line 68
    const/4 v10, 0x4

    .line 69
    if-eq v1, v10, :cond_7

    .line 70
    .line 71
    const/4 v10, 0x5

    .line 72
    if-eq v1, v10, :cond_3

    .line 73
    .line 74
    if-eq v1, v12, :cond_9

    .line 75
    .line 76
    if-eq v1, v11, :cond_9

    .line 77
    .line 78
    goto/16 :goto_d

    .line 79
    .line 80
    :cond_3
    iget v1, v0, Lf2/q;->l0:F

    .line 81
    .line 82
    invoke-virtual {v5}, Lf2/s;->f()F

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    cmpl-float v5, v4, v9

    .line 87
    .line 88
    const/high16 v6, 0x40000000    # 2.0f

    .line 89
    .line 90
    if-lez v5, :cond_4

    .line 91
    .line 92
    div-float v5, v4, v2

    .line 93
    .line 94
    mul-float v7, v4, v5

    .line 95
    .line 96
    mul-float/2addr v2, v5

    .line 97
    mul-float/2addr v2, v5

    .line 98
    div-float/2addr v2, v6

    .line 99
    sub-float/2addr v7, v2

    .line 100
    add-float/2addr v7, v1

    .line 101
    cmpl-float v1, v7, v16

    .line 102
    .line 103
    if-lez v1, :cond_5

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    neg-float v5, v4

    .line 107
    div-float/2addr v5, v2

    .line 108
    mul-float v7, v4, v5

    .line 109
    .line 110
    mul-float/2addr v2, v5

    .line 111
    mul-float/2addr v2, v5

    .line 112
    div-float/2addr v2, v6

    .line 113
    add-float/2addr v2, v7

    .line 114
    add-float/2addr v2, v1

    .line 115
    cmpg-float v1, v2, v9

    .line 116
    .line 117
    if-gez v1, :cond_5

    .line 118
    .line 119
    :goto_2
    iget v1, v0, Lf2/q;->l0:F

    .line 120
    .line 121
    iget-object v2, v0, Lf2/q;->U:Lf2/s;

    .line 122
    .line 123
    invoke-virtual {v2}, Lf2/s;->f()F

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    iput v4, v15, Lf2/q$d;->a:F

    .line 128
    .line 129
    iput v1, v15, Lf2/q$d;->b:F

    .line 130
    .line 131
    iput v2, v15, Lf2/q$d;->c:F

    .line 132
    .line 133
    iput-object v15, v0, Lf2/q;->V:Lf2/p;

    .line 134
    .line 135
    goto/16 :goto_d

    .line 136
    .line 137
    :cond_5
    iget v2, v0, Lf2/q;->l0:F

    .line 138
    .line 139
    iget v5, v0, Lf2/q;->j0:F

    .line 140
    .line 141
    iget-object v1, v0, Lf2/q;->U:Lf2/s;

    .line 142
    .line 143
    invoke-virtual {v1}, Lf2/s;->f()F

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    iget-object v1, v0, Lf2/q;->U:Lf2/s;

    .line 148
    .line 149
    iget-object v1, v1, Lf2/s;->c:Lf2/s$b;

    .line 150
    .line 151
    if-eqz v1, :cond_6

    .line 152
    .line 153
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    .line 154
    .line 155
    if-eqz v1, :cond_6

    .line 156
    .line 157
    iget v1, v1, Lf2/v;->s:F

    .line 158
    .line 159
    move v7, v1

    .line 160
    goto :goto_3

    .line 161
    :cond_6
    move v7, v9

    .line 162
    :goto_3
    iget-object v1, v0, Lf2/q;->u0:Le2/b;

    .line 163
    .line 164
    invoke-virtual/range {v1 .. v7}, Le2/b;->b(FFFFFF)V

    .line 165
    .line 166
    .line 167
    iput v9, v0, Lf2/q;->a0:F

    .line 168
    .line 169
    iget v1, v0, Lf2/q;->c0:I

    .line 170
    .line 171
    iput v3, v0, Lf2/q;->n0:F

    .line 172
    .line 173
    iput v1, v0, Lf2/q;->c0:I

    .line 174
    .line 175
    iput-object v8, v0, Lf2/q;->V:Lf2/p;

    .line 176
    .line 177
    goto/16 :goto_d

    .line 178
    .line 179
    :cond_7
    iget v1, v0, Lf2/q;->l0:F

    .line 180
    .line 181
    invoke-virtual {v5}, Lf2/s;->f()F

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    iput v4, v15, Lf2/q$d;->a:F

    .line 186
    .line 187
    iput v1, v15, Lf2/q$d;->b:F

    .line 188
    .line 189
    iput v2, v15, Lf2/q$d;->c:F

    .line 190
    .line 191
    iput-object v15, v0, Lf2/q;->V:Lf2/p;

    .line 192
    .line 193
    goto/16 :goto_d

    .line 194
    .line 195
    :cond_8
    const/high16 v16, 0x3f800000    # 1.0f

    .line 196
    .line 197
    :cond_9
    if-eq v1, v2, :cond_c

    .line 198
    .line 199
    if-ne v1, v11, :cond_a

    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_a
    if-eq v1, v13, :cond_b

    .line 203
    .line 204
    if-ne v1, v12, :cond_d

    .line 205
    .line 206
    :cond_b
    move/from16 v3, v16

    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_c
    :goto_4
    move v3, v9

    .line 210
    :cond_d
    :goto_5
    if-eqz v6, :cond_e

    .line 211
    .line 212
    iget-object v1, v6, Lf2/s$b;->l:Lf2/v;

    .line 213
    .line 214
    if-eqz v1, :cond_e

    .line 215
    .line 216
    iget v1, v1, Lf2/v;->D:I

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_e
    move v1, v14

    .line 220
    :goto_6
    if-nez v1, :cond_10

    .line 221
    .line 222
    iget v2, v0, Lf2/q;->l0:F

    .line 223
    .line 224
    invoke-virtual {v5}, Lf2/s;->f()F

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    iget-object v1, v0, Lf2/q;->U:Lf2/s;

    .line 229
    .line 230
    iget-object v1, v1, Lf2/s;->c:Lf2/s$b;

    .line 231
    .line 232
    if-eqz v1, :cond_f

    .line 233
    .line 234
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    .line 235
    .line 236
    if-eqz v1, :cond_f

    .line 237
    .line 238
    iget v9, v1, Lf2/v;->s:F

    .line 239
    .line 240
    :cond_f
    iget-object v1, v0, Lf2/q;->u0:Le2/b;

    .line 241
    .line 242
    move v5, v7

    .line 243
    move v7, v9

    .line 244
    invoke-virtual/range {v1 .. v7}, Le2/b;->b(FFFFFF)V

    .line 245
    .line 246
    .line 247
    goto :goto_c

    .line 248
    :cond_10
    iget v1, v0, Lf2/q;->l0:F

    .line 249
    .line 250
    if-eqz v6, :cond_11

    .line 251
    .line 252
    iget-object v2, v6, Lf2/s$b;->l:Lf2/v;

    .line 253
    .line 254
    if-eqz v2, :cond_11

    .line 255
    .line 256
    iget v2, v2, Lf2/v;->z:F

    .line 257
    .line 258
    goto :goto_7

    .line 259
    :cond_11
    move v2, v9

    .line 260
    :goto_7
    if-eqz v6, :cond_12

    .line 261
    .line 262
    iget-object v4, v6, Lf2/s$b;->l:Lf2/v;

    .line 263
    .line 264
    if-eqz v4, :cond_12

    .line 265
    .line 266
    iget v4, v4, Lf2/v;->A:F

    .line 267
    .line 268
    goto :goto_8

    .line 269
    :cond_12
    move v4, v9

    .line 270
    :goto_8
    if-eqz v6, :cond_13

    .line 271
    .line 272
    iget-object v5, v6, Lf2/s$b;->l:Lf2/v;

    .line 273
    .line 274
    if-eqz v5, :cond_13

    .line 275
    .line 276
    iget v5, v5, Lf2/v;->y:F

    .line 277
    .line 278
    goto :goto_9

    .line 279
    :cond_13
    move v5, v9

    .line 280
    :goto_9
    if-eqz v6, :cond_14

    .line 281
    .line 282
    iget-object v7, v6, Lf2/s$b;->l:Lf2/v;

    .line 283
    .line 284
    if-eqz v7, :cond_14

    .line 285
    .line 286
    iget v7, v7, Lf2/v;->B:F

    .line 287
    .line 288
    goto :goto_a

    .line 289
    :cond_14
    move v7, v9

    .line 290
    :goto_a
    if-eqz v6, :cond_15

    .line 291
    .line 292
    iget-object v6, v6, Lf2/s$b;->l:Lf2/v;

    .line 293
    .line 294
    if-eqz v6, :cond_15

    .line 295
    .line 296
    iget v6, v6, Lf2/v;->C:I

    .line 297
    .line 298
    goto :goto_b

    .line 299
    :cond_15
    move v6, v14

    .line 300
    :goto_b
    iget-object v10, v8, Le2/b;->b:LX1/k;

    .line 301
    .line 302
    if-nez v10, :cond_16

    .line 303
    .line 304
    new-instance v10, LX1/k;

    .line 305
    .line 306
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 307
    .line 308
    .line 309
    const-wide/high16 v11, 0x3fe0000000000000L    # 0.5

    .line 310
    .line 311
    iput-wide v11, v10, LX1/k;->a:D

    .line 312
    .line 313
    iput v14, v10, LX1/k;->i:I

    .line 314
    .line 315
    iput-object v10, v8, Le2/b;->b:LX1/k;

    .line 316
    .line 317
    :cond_16
    iget-object v10, v8, Le2/b;->b:LX1/k;

    .line 318
    .line 319
    iput-object v10, v8, Le2/b;->c:LX1/m;

    .line 320
    .line 321
    float-to-double v11, v3

    .line 322
    iput-wide v11, v10, LX1/k;->c:D

    .line 323
    .line 324
    float-to-double v11, v5

    .line 325
    iput-wide v11, v10, LX1/k;->a:D

    .line 326
    .line 327
    iput v1, v10, LX1/k;->e:F

    .line 328
    .line 329
    float-to-double v4, v4

    .line 330
    iput-wide v4, v10, LX1/k;->b:D

    .line 331
    .line 332
    iput v2, v10, LX1/k;->g:F

    .line 333
    .line 334
    iput v7, v10, LX1/k;->h:F

    .line 335
    .line 336
    iput v6, v10, LX1/k;->i:I

    .line 337
    .line 338
    iput v9, v10, LX1/k;->d:F

    .line 339
    .line 340
    :goto_c
    iget v1, v0, Lf2/q;->c0:I

    .line 341
    .line 342
    iput v3, v0, Lf2/q;->n0:F

    .line 343
    .line 344
    iput v1, v0, Lf2/q;->c0:I

    .line 345
    .line 346
    iput-object v8, v0, Lf2/q;->V:Lf2/p;

    .line 347
    .line 348
    :goto_d
    iput-boolean v14, v0, Lf2/q;->o0:Z

    .line 349
    .line 350
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 351
    .line 352
    .line 353
    move-result-wide v1

    .line 354
    iput-wide v1, v0, Lf2/q;->i0:J

    .line 355
    .line 356
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 357
    .line 358
    .line 359
    return-void
.end method

.method public final G(I)V
    .locals 14

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lf2/q$h;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 19
    .line 20
    iput p1, p0, Lf2/q$h;->d:I

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, -0x1

    .line 27
    if-eqz v0, :cond_b

    .line 28
    .line 29
    iget-object v0, v0, Lf2/s;->b:Lg2/f;

    .line 30
    .line 31
    if-eqz v0, :cond_b

    .line 32
    .line 33
    iget v3, p0, Lf2/q;->c0:I

    .line 34
    .line 35
    int-to-float v4, v2

    .line 36
    iget-object v0, v0, Lg2/f;->b:Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lg2/f$a;

    .line 43
    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    move v3, p1

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/high16 v5, -0x40800000    # -1.0f

    .line 49
    .line 50
    cmpl-float v5, v4, v5

    .line 51
    .line 52
    iget-object v6, v0, Lg2/f$a;->b:Ljava/util/ArrayList;

    .line 53
    .line 54
    iget v0, v0, Lg2/f$a;->c:I

    .line 55
    .line 56
    if-eqz v5, :cond_8

    .line 57
    .line 58
    if-nez v5, :cond_3

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    move-object v6, v1

    .line 66
    :cond_4
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_6

    .line 71
    .line 72
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    check-cast v7, Lg2/f$b;

    .line 77
    .line 78
    invoke-virtual {v7, v4, v4}, Lg2/f$b;->a(FF)Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-eqz v8, :cond_4

    .line 83
    .line 84
    iget v6, v7, Lg2/f$b;->e:I

    .line 85
    .line 86
    if-ne v3, v6, :cond_5

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_5
    move-object v6, v7

    .line 90
    goto :goto_0

    .line 91
    :cond_6
    if-eqz v6, :cond_7

    .line 92
    .line 93
    iget v3, v6, Lg2/f$b;->e:I

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_7
    move v3, v0

    .line 97
    goto :goto_2

    .line 98
    :cond_8
    :goto_1
    if-ne v0, v3, :cond_9

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_9
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    :cond_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_7

    .line 110
    .line 111
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    check-cast v5, Lg2/f$b;

    .line 116
    .line 117
    iget v5, v5, Lg2/f$b;->e:I

    .line 118
    .line 119
    if-ne v3, v5, :cond_a

    .line 120
    .line 121
    :goto_2
    if-eq v3, v2, :cond_b

    .line 122
    .line 123
    move p1, v3

    .line 124
    :cond_b
    iget v0, p0, Lf2/q;->c0:I

    .line 125
    .line 126
    if-ne v0, p1, :cond_c

    .line 127
    .line 128
    return-void

    .line 129
    :cond_c
    iget v3, p0, Lf2/q;->b0:I

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    if-ne v3, p1, :cond_d

    .line 133
    .line 134
    invoke-virtual {p0, v4}, Lf2/q;->r(F)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :cond_d
    iget v3, p0, Lf2/q;->d0:I

    .line 139
    .line 140
    const/high16 v5, 0x3f800000    # 1.0f

    .line 141
    .line 142
    if-ne v3, p1, :cond_e

    .line 143
    .line 144
    invoke-virtual {p0, v5}, Lf2/q;->r(F)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_e
    iput p1, p0, Lf2/q;->d0:I

    .line 149
    .line 150
    if-eq v0, v2, :cond_f

    .line 151
    .line 152
    invoke-virtual {p0, v0, p1}, Lf2/q;->E(II)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v5}, Lf2/q;->r(F)V

    .line 156
    .line 157
    .line 158
    iput v4, p0, Lf2/q;->l0:F

    .line 159
    .line 160
    invoke-virtual {p0, v5}, Lf2/q;->r(F)V

    .line 161
    .line 162
    .line 163
    iput-object v1, p0, Lf2/q;->Y0:LA3/i;

    .line 164
    .line 165
    return-void

    .line 166
    :cond_f
    const/4 v0, 0x0

    .line 167
    iput-boolean v0, p0, Lf2/q;->t0:Z

    .line 168
    .line 169
    iput v5, p0, Lf2/q;->n0:F

    .line 170
    .line 171
    iput v4, p0, Lf2/q;->k0:F

    .line 172
    .line 173
    iput v4, p0, Lf2/q;->l0:F

    .line 174
    .line 175
    invoke-virtual {p0}, Lf2/q;->getNanoTime()J

    .line 176
    .line 177
    .line 178
    move-result-wide v6

    .line 179
    iput-wide v6, p0, Lf2/q;->m0:J

    .line 180
    .line 181
    invoke-virtual {p0}, Lf2/q;->getNanoTime()J

    .line 182
    .line 183
    .line 184
    move-result-wide v6

    .line 185
    iput-wide v6, p0, Lf2/q;->i0:J

    .line 186
    .line 187
    iput-boolean v0, p0, Lf2/q;->o0:Z

    .line 188
    .line 189
    iput-object v1, p0, Lf2/q;->V:Lf2/p;

    .line 190
    .line 191
    iget-object v3, p0, Lf2/q;->U:Lf2/s;

    .line 192
    .line 193
    iget-object v6, v3, Lf2/s;->c:Lf2/s$b;

    .line 194
    .line 195
    if-eqz v6, :cond_10

    .line 196
    .line 197
    iget v6, v6, Lf2/s$b;->h:I

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_10
    iget v6, v3, Lf2/s;->j:I

    .line 201
    .line 202
    :goto_3
    int-to-float v6, v6

    .line 203
    const/high16 v7, 0x447a0000    # 1000.0f

    .line 204
    .line 205
    div-float/2addr v6, v7

    .line 206
    iput v6, p0, Lf2/q;->j0:F

    .line 207
    .line 208
    iput v2, p0, Lf2/q;->b0:I

    .line 209
    .line 210
    iget v6, p0, Lf2/q;->d0:I

    .line 211
    .line 212
    invoke-virtual {v3, v2, v6}, Lf2/s;->m(II)V

    .line 213
    .line 214
    .line 215
    new-instance v2, Landroid/util/SparseArray;

    .line 216
    .line 217
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    iget-object v6, p0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 225
    .line 226
    invoke-virtual {v6}, Ljava/util/HashMap;->clear()V

    .line 227
    .line 228
    .line 229
    move v7, v0

    .line 230
    :goto_4
    if-ge v7, v3, :cond_11

    .line 231
    .line 232
    invoke-virtual {p0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v8

    .line 236
    new-instance v9, Lf2/n;

    .line 237
    .line 238
    invoke-direct {v9, v8}, Lf2/n;-><init>(Landroid/view/View;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v6, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8}, Landroid/view/View;->getId()I

    .line 245
    .line 246
    .line 247
    move-result v9

    .line 248
    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v8

    .line 252
    check-cast v8, Lf2/n;

    .line 253
    .line 254
    invoke-virtual {v2, v9, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    add-int/lit8 v7, v7, 0x1

    .line 258
    .line 259
    goto :goto_4

    .line 260
    :cond_11
    const/4 v2, 0x1

    .line 261
    iput-boolean v2, p0, Lf2/q;->p0:Z

    .line 262
    .line 263
    iget-object v7, p0, Lf2/q;->U:Lf2/s;

    .line 264
    .line 265
    invoke-virtual {v7, p1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    iget-object v7, p0, Lf2/q;->c1:Lf2/q$f;

    .line 270
    .line 271
    invoke-virtual {v7, v1, p1}, Lf2/q$f;->e(Landroidx/constraintlayout/widget/c;Landroidx/constraintlayout/widget/c;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0}, Lf2/q;->B()V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v7}, Lf2/q$f;->a()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    move v1, v0

    .line 285
    :goto_5
    if-ge v1, p1, :cond_13

    .line 286
    .line 287
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 288
    .line 289
    .line 290
    move-result-object v7

    .line 291
    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    check-cast v8, Lf2/n;

    .line 296
    .line 297
    if-nez v8, :cond_12

    .line 298
    .line 299
    goto :goto_6

    .line 300
    :cond_12
    iget-object v9, v8, Lf2/n;->f:Lf2/r;

    .line 301
    .line 302
    iput v4, v9, Lf2/r;->c:F

    .line 303
    .line 304
    iput v4, v9, Lf2/r;->d:F

    .line 305
    .line 306
    invoke-virtual {v7}, Landroid/view/View;->getX()F

    .line 307
    .line 308
    .line 309
    move-result v10

    .line 310
    invoke-virtual {v7}, Landroid/view/View;->getY()F

    .line 311
    .line 312
    .line 313
    move-result v11

    .line 314
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 315
    .line 316
    .line 317
    move-result v12

    .line 318
    int-to-float v12, v12

    .line 319
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 320
    .line 321
    .line 322
    move-result v13

    .line 323
    int-to-float v13, v13

    .line 324
    invoke-virtual {v9, v10, v11, v12, v13}, Lf2/r;->n(FFFF)V

    .line 325
    .line 326
    .line 327
    iget-object v8, v8, Lf2/n;->h:Lf2/l;

    .line 328
    .line 329
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v7}, Landroid/view/View;->getX()F

    .line 333
    .line 334
    .line 335
    invoke-virtual {v7}, Landroid/view/View;->getY()F

    .line 336
    .line 337
    .line 338
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 339
    .line 340
    .line 341
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 342
    .line 343
    .line 344
    invoke-virtual {v8, v7}, Lf2/l;->e(Landroid/view/View;)V

    .line 345
    .line 346
    .line 347
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 348
    .line 349
    goto :goto_5

    .line 350
    :cond_13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 351
    .line 352
    .line 353
    move-result p1

    .line 354
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    move v7, v0

    .line 359
    :goto_7
    if-ge v7, v3, :cond_15

    .line 360
    .line 361
    invoke-virtual {p0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v8

    .line 369
    check-cast v8, Lf2/n;

    .line 370
    .line 371
    if-nez v8, :cond_14

    .line 372
    .line 373
    goto :goto_8

    .line 374
    :cond_14
    iget-object v9, p0, Lf2/q;->U:Lf2/s;

    .line 375
    .line 376
    invoke-virtual {v9, v8}, Lf2/s;->e(Lf2/n;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {p0}, Lf2/q;->getNanoTime()J

    .line 380
    .line 381
    .line 382
    invoke-virtual {v8, p1, v1}, Lf2/n;->g(II)V

    .line 383
    .line 384
    .line 385
    :goto_8
    add-int/lit8 v7, v7, 0x1

    .line 386
    .line 387
    goto :goto_7

    .line 388
    :cond_15
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 389
    .line 390
    iget-object p1, p1, Lf2/s;->c:Lf2/s$b;

    .line 391
    .line 392
    if-eqz p1, :cond_16

    .line 393
    .line 394
    iget p1, p1, Lf2/s$b;->i:F

    .line 395
    .line 396
    goto :goto_9

    .line 397
    :cond_16
    move p1, v4

    .line 398
    :goto_9
    cmpl-float v1, p1, v4

    .line 399
    .line 400
    if-eqz v1, :cond_18

    .line 401
    .line 402
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 403
    .line 404
    .line 405
    const v7, -0x800001

    .line 406
    .line 407
    .line 408
    move v8, v0

    .line 409
    :goto_a
    if-ge v8, v3, :cond_17

    .line 410
    .line 411
    invoke-virtual {p0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 412
    .line 413
    .line 414
    move-result-object v9

    .line 415
    invoke-virtual {v6, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v9

    .line 419
    check-cast v9, Lf2/n;

    .line 420
    .line 421
    iget-object v9, v9, Lf2/n;->g:Lf2/r;

    .line 422
    .line 423
    iget v10, v9, Lf2/r;->e:F

    .line 424
    .line 425
    iget v9, v9, Lf2/r;->f:F

    .line 426
    .line 427
    add-float/2addr v9, v10

    .line 428
    invoke-static {v1, v9}, Ljava/lang/Math;->min(FF)F

    .line 429
    .line 430
    .line 431
    move-result v1

    .line 432
    invoke-static {v7, v9}, Ljava/lang/Math;->max(FF)F

    .line 433
    .line 434
    .line 435
    move-result v7

    .line 436
    add-int/lit8 v8, v8, 0x1

    .line 437
    .line 438
    goto :goto_a

    .line 439
    :cond_17
    :goto_b
    if-ge v0, v3, :cond_18

    .line 440
    .line 441
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 442
    .line 443
    .line 444
    move-result-object v8

    .line 445
    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v8

    .line 449
    check-cast v8, Lf2/n;

    .line 450
    .line 451
    iget-object v9, v8, Lf2/n;->g:Lf2/r;

    .line 452
    .line 453
    iget v10, v9, Lf2/r;->e:F

    .line 454
    .line 455
    iget v9, v9, Lf2/r;->f:F

    .line 456
    .line 457
    sub-float v11, v5, p1

    .line 458
    .line 459
    div-float v11, v5, v11

    .line 460
    .line 461
    iput v11, v8, Lf2/n;->n:F

    .line 462
    .line 463
    add-float/2addr v10, v9

    .line 464
    sub-float/2addr v10, v1

    .line 465
    mul-float/2addr v10, p1

    .line 466
    sub-float v9, v7, v1

    .line 467
    .line 468
    div-float/2addr v10, v9

    .line 469
    sub-float v9, p1, v10

    .line 470
    .line 471
    iput v9, v8, Lf2/n;->m:F

    .line 472
    .line 473
    add-int/lit8 v0, v0, 0x1

    .line 474
    .line 475
    goto :goto_b

    .line 476
    :cond_18
    iput v4, p0, Lf2/q;->k0:F

    .line 477
    .line 478
    iput v4, p0, Lf2/q;->l0:F

    .line 479
    .line 480
    iput-boolean v2, p0, Lf2/q;->p0:Z

    .line 481
    .line 482
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 483
    .line 484
    .line 485
    return-void
.end method

.method public final H(ILandroidx/constraintlayout/widget/c;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lf2/s;->g:Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 11
    .line 12
    iget v1, p0, Lf2/q;->b0:I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lf2/q;->U:Lf2/s;

    .line 19
    .line 20
    iget v2, p0, Lf2/q;->d0:I

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p0, Lf2/q;->c1:Lf2/q$f;

    .line 27
    .line 28
    invoke-virtual {v2, v0, v1}, Lf2/q$f;->e(Landroidx/constraintlayout/widget/c;Landroidx/constraintlayout/widget/c;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lf2/q;->B()V

    .line 32
    .line 33
    .line 34
    iget v0, p0, Lf2/q;->c0:I

    .line 35
    .line 36
    if-ne v0, p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p2, p0}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final varargs I(I[Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object p0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-eqz p0, :cond_7

    .line 4
    .line 5
    iget-object v1, p0, Lf2/s;->q:Lf2/y;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance p0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v0, v1, Lf2/y;->b:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_7

    .line 26
    .line 27
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lf2/x;

    .line 32
    .line 33
    iget v2, v0, Lf2/x;->a:I

    .line 34
    .line 35
    if-ne v2, p1, :cond_0

    .line 36
    .line 37
    array-length v2, p2

    .line 38
    const/4 v3, 0x0

    .line 39
    move v4, v3

    .line 40
    :goto_1
    if-ge v4, v2, :cond_2

    .line 41
    .line 42
    aget-object v5, p2, v4

    .line 43
    .line 44
    invoke-virtual {v0, v5}, Lf2/x;->b(Landroid/view/View;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_0

    .line 61
    .line 62
    new-array v2, v3, [Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    move-object v5, v2

    .line 69
    check-cast v5, [Landroid/view/View;

    .line 70
    .line 71
    iget-object v2, v1, Lf2/y;->a:Lf2/q;

    .line 72
    .line 73
    invoke-virtual {v2}, Lf2/q;->getCurrentState()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    iget v4, v0, Lf2/x;->e:I

    .line 78
    .line 79
    const/4 v7, 0x2

    .line 80
    if-eq v4, v7, :cond_6

    .line 81
    .line 82
    const/4 v4, -0x1

    .line 83
    if-ne v3, v4, :cond_3

    .line 84
    .line 85
    invoke-virtual {v2}, Lf2/q;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_3
    iget-object v2, v2, Lf2/q;->U:Lf2/s;

    .line 90
    .line 91
    if-nez v2, :cond_4

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    :goto_2
    move-object v4, v2

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    invoke-virtual {v2, v3}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    goto :goto_2

    .line 101
    :goto_3
    if-nez v4, :cond_5

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_5
    iget-object v2, v1, Lf2/y;->a:Lf2/q;

    .line 105
    .line 106
    invoke-virtual/range {v0 .. v5}, Lf2/x;->a(Lf2/y;Lf2/q;ILandroidx/constraintlayout/widget/c;[Landroid/view/View;)V

    .line 107
    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_6
    iget-object v2, v1, Lf2/y;->a:Lf2/q;

    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    invoke-virtual/range {v0 .. v5}, Lf2/x;->a(Lf2/y;Lf2/q;ILandroidx/constraintlayout/widget/c;[Landroid/view/View;)V

    .line 114
    .line 115
    .line 116
    :goto_4
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    return-void
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 36

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v2}, Lf2/q;->t(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v3, v0, Lf2/q;->U:Lf2/s;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v3, :cond_2

    .line 13
    .line 14
    iget-object v3, v3, Lf2/s;->q:Lf2/y;

    .line 15
    .line 16
    if-eqz v3, :cond_2

    .line 17
    .line 18
    iget-object v5, v3, Lf2/y;->d:Ljava/util/ArrayList;

    .line 19
    .line 20
    if-nez v5, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Lf2/x$a;

    .line 38
    .line 39
    invoke-virtual {v6}, Lf2/x$a;->a()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v5, v3, Lf2/y;->d:Ljava/util/ArrayList;

    .line 44
    .line 45
    iget-object v6, v3, Lf2/y;->e:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    .line 51
    .line 52
    .line 53
    iget-object v5, v3, Lf2/y;->d:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_2

    .line 60
    .line 61
    iput-object v4, v3, Lf2/y;->d:Ljava/util/ArrayList;

    .line 62
    .line 63
    :cond_2
    :goto_1
    invoke-super/range {p0 .. p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 64
    .line 65
    .line 66
    iget-object v3, v0, Lf2/q;->U:Lf2/s;

    .line 67
    .line 68
    if-nez v3, :cond_3

    .line 69
    .line 70
    goto/16 :goto_1d

    .line 71
    .line 72
    :cond_3
    iget v3, v0, Lf2/q;->r0:I

    .line 73
    .line 74
    const/4 v5, 0x1

    .line 75
    and-int/2addr v3, v5

    .line 76
    const/high16 v6, 0x41300000    # 11.0f

    .line 77
    .line 78
    const/high16 v7, 0x41200000    # 10.0f

    .line 79
    .line 80
    if-ne v3, v5, :cond_a

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_a

    .line 87
    .line 88
    iget v3, v0, Lf2/q;->I0:I

    .line 89
    .line 90
    add-int/2addr v3, v5

    .line 91
    iput v3, v0, Lf2/q;->I0:I

    .line 92
    .line 93
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 94
    .line 95
    .line 96
    move-result-wide v8

    .line 97
    iget-wide v10, v0, Lf2/q;->J0:J

    .line 98
    .line 99
    const-wide/16 v12, -0x1

    .line 100
    .line 101
    cmp-long v3, v10, v12

    .line 102
    .line 103
    if-eqz v3, :cond_4

    .line 104
    .line 105
    sub-long v10, v8, v10

    .line 106
    .line 107
    const-wide/32 v12, 0xbebc200

    .line 108
    .line 109
    .line 110
    cmp-long v3, v10, v12

    .line 111
    .line 112
    if-lez v3, :cond_5

    .line 113
    .line 114
    iget v3, v0, Lf2/q;->I0:I

    .line 115
    .line 116
    int-to-float v3, v3

    .line 117
    long-to-float v10, v10

    .line 118
    const v11, 0x3089705f    # 1.0E-9f

    .line 119
    .line 120
    .line 121
    mul-float/2addr v10, v11

    .line 122
    div-float/2addr v3, v10

    .line 123
    const/high16 v10, 0x42c80000    # 100.0f

    .line 124
    .line 125
    mul-float/2addr v3, v10

    .line 126
    float-to-int v3, v3

    .line 127
    int-to-float v3, v3

    .line 128
    div-float/2addr v3, v10

    .line 129
    iput v3, v0, Lf2/q;->K0:F

    .line 130
    .line 131
    iput v2, v0, Lf2/q;->I0:I

    .line 132
    .line 133
    iput-wide v8, v0, Lf2/q;->J0:J

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_4
    iput-wide v8, v0, Lf2/q;->J0:J

    .line 137
    .line 138
    :cond_5
    :goto_2
    new-instance v3, Landroid/graphics/Paint;

    .line 139
    .line 140
    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    .line 141
    .line 142
    .line 143
    const/high16 v8, 0x42280000    # 42.0f

    .line 144
    .line 145
    invoke-virtual {v3, v8}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0}, Lf2/q;->getProgress()F

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    const/high16 v9, 0x447a0000    # 1000.0f

    .line 153
    .line 154
    mul-float/2addr v8, v9

    .line 155
    float-to-int v8, v8

    .line 156
    int-to-float v8, v8

    .line 157
    div-float/2addr v8, v7

    .line 158
    new-instance v9, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    iget v10, v0, Lf2/q;->K0:F

    .line 164
    .line 165
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v10, " fps "

    .line 169
    .line 170
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    iget v10, v0, Lf2/q;->b0:I

    .line 174
    .line 175
    const-string v11, "UNDEFINED"

    .line 176
    .line 177
    const/4 v12, -0x1

    .line 178
    if-ne v10, v12, :cond_6

    .line 179
    .line 180
    move-object v10, v11

    .line 181
    goto :goto_3

    .line 182
    :cond_6
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    invoke-virtual {v13, v10}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v10

    .line 194
    :goto_3
    const-string v13, " -> "

    .line 195
    .line 196
    invoke-static {v9, v10, v13}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    invoke-static {v9}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    iget v10, v0, Lf2/q;->d0:I

    .line 205
    .line 206
    if-ne v10, v12, :cond_7

    .line 207
    .line 208
    move-object v10, v11

    .line 209
    goto :goto_4

    .line 210
    :cond_7
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 211
    .line 212
    .line 213
    move-result-object v13

    .line 214
    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 215
    .line 216
    .line 217
    move-result-object v13

    .line 218
    invoke-virtual {v13, v10}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v10

    .line 222
    :goto_4
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v10, " (progress: "

    .line 226
    .line 227
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string v8, " ) state="

    .line 234
    .line 235
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    iget v8, v0, Lf2/q;->c0:I

    .line 239
    .line 240
    if-ne v8, v12, :cond_8

    .line 241
    .line 242
    const-string v8, "undefined"

    .line 243
    .line 244
    goto :goto_6

    .line 245
    :cond_8
    if-ne v8, v12, :cond_9

    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_9
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    invoke-virtual {v10, v8}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v11

    .line 260
    :goto_5
    move-object v8, v11

    .line 261
    :goto_6
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    const/high16 v9, -0x1000000

    .line 269
    .line 270
    invoke-virtual {v3, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 274
    .line 275
    .line 276
    move-result v9

    .line 277
    add-int/lit8 v9, v9, -0x1d

    .line 278
    .line 279
    int-to-float v9, v9

    .line 280
    invoke-virtual {v1, v8, v6, v9, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 281
    .line 282
    .line 283
    const v9, -0x77ff78

    .line 284
    .line 285
    .line 286
    invoke-virtual {v3, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 290
    .line 291
    .line 292
    move-result v9

    .line 293
    add-int/lit8 v9, v9, -0x1e

    .line 294
    .line 295
    int-to-float v9, v9

    .line 296
    invoke-virtual {v1, v8, v7, v9, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 297
    .line 298
    .line 299
    :cond_a
    iget v3, v0, Lf2/q;->r0:I

    .line 300
    .line 301
    if-le v3, v5, :cond_33

    .line 302
    .line 303
    iget-object v3, v0, Lf2/q;->s0:Lf2/q$e;

    .line 304
    .line 305
    if-nez v3, :cond_b

    .line 306
    .line 307
    new-instance v3, Lf2/q$e;

    .line 308
    .line 309
    invoke-direct {v3, v0}, Lf2/q$e;-><init>(Lf2/q;)V

    .line 310
    .line 311
    .line 312
    iput-object v3, v0, Lf2/q;->s0:Lf2/q$e;

    .line 313
    .line 314
    :cond_b
    iget-object v3, v0, Lf2/q;->s0:Lf2/q$e;

    .line 315
    .line 316
    iget-object v8, v0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 317
    .line 318
    iget-object v9, v0, Lf2/q;->U:Lf2/s;

    .line 319
    .line 320
    iget-object v10, v9, Lf2/s;->c:Lf2/s$b;

    .line 321
    .line 322
    if-eqz v10, :cond_c

    .line 323
    .line 324
    iget v9, v10, Lf2/s$b;->h:I

    .line 325
    .line 326
    goto :goto_7

    .line 327
    :cond_c
    iget v9, v9, Lf2/s;->j:I

    .line 328
    .line 329
    :goto_7
    iget v0, v0, Lf2/q;->r0:I

    .line 330
    .line 331
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    .line 333
    .line 334
    if-eqz v8, :cond_33

    .line 335
    .line 336
    invoke-virtual {v8}, Ljava/util/HashMap;->size()I

    .line 337
    .line 338
    .line 339
    move-result v10

    .line 340
    if-nez v10, :cond_d

    .line 341
    .line 342
    goto/16 :goto_1d

    .line 343
    .line 344
    :cond_d
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 345
    .line 346
    .line 347
    iget-object v10, v3, Lf2/q$e;->n:Lf2/q;

    .line 348
    .line 349
    invoke-virtual {v10}, Landroid/view/View;->isInEditMode()Z

    .line 350
    .line 351
    .line 352
    move-result v11

    .line 353
    iget-object v12, v3, Lf2/q$e;->e:Landroid/graphics/Paint;

    .line 354
    .line 355
    const/4 v13, 0x2

    .line 356
    if-nez v11, :cond_e

    .line 357
    .line 358
    and-int/lit8 v11, v0, 0x1

    .line 359
    .line 360
    if-ne v11, v13, :cond_e

    .line 361
    .line 362
    new-instance v11, Ljava/lang/StringBuilder;

    .line 363
    .line 364
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 368
    .line 369
    .line 370
    move-result-object v14

    .line 371
    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 372
    .line 373
    .line 374
    move-result-object v14

    .line 375
    iget v15, v10, Lf2/q;->d0:I

    .line 376
    .line 377
    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v14

    .line 381
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    const-string v14, ":"

    .line 385
    .line 386
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v10}, Lf2/q;->getProgress()F

    .line 390
    .line 391
    .line 392
    move-result v14

    .line 393
    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v11

    .line 400
    invoke-virtual {v10}, Landroid/view/View;->getHeight()I

    .line 401
    .line 402
    .line 403
    move-result v14

    .line 404
    add-int/lit8 v14, v14, -0x1e

    .line 405
    .line 406
    int-to-float v14, v14

    .line 407
    iget-object v15, v3, Lf2/q$e;->h:Landroid/graphics/Paint;

    .line 408
    .line 409
    invoke-virtual {v1, v11, v7, v14, v15}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v10}, Landroid/view/View;->getHeight()I

    .line 413
    .line 414
    .line 415
    move-result v7

    .line 416
    add-int/lit8 v7, v7, -0x1d

    .line 417
    .line 418
    int-to-float v7, v7

    .line 419
    invoke-virtual {v1, v11, v6, v7, v12}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 420
    .line 421
    .line 422
    :cond_e
    invoke-virtual {v8}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 423
    .line 424
    .line 425
    move-result-object v6

    .line 426
    invoke-interface {v6}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 427
    .line 428
    .line 429
    move-result-object v6

    .line 430
    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 431
    .line 432
    .line 433
    move-result v7

    .line 434
    if-eqz v7, :cond_32

    .line 435
    .line 436
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v7

    .line 440
    check-cast v7, Lf2/n;

    .line 441
    .line 442
    iget-object v8, v7, Lf2/n;->f:Lf2/r;

    .line 443
    .line 444
    iget v8, v8, Lf2/r;->b:I

    .line 445
    .line 446
    iget-object v10, v7, Lf2/n;->u:Ljava/util/ArrayList;

    .line 447
    .line 448
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 449
    .line 450
    .line 451
    move-result-object v11

    .line 452
    :goto_9
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 453
    .line 454
    .line 455
    move-result v14

    .line 456
    if-eqz v14, :cond_f

    .line 457
    .line 458
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v14

    .line 462
    check-cast v14, Lf2/r;

    .line 463
    .line 464
    iget v14, v14, Lf2/r;->b:I

    .line 465
    .line 466
    invoke-static {v8, v14}, Ljava/lang/Math;->max(II)I

    .line 467
    .line 468
    .line 469
    move-result v8

    .line 470
    goto :goto_9

    .line 471
    :cond_f
    iget-object v11, v7, Lf2/n;->g:Lf2/r;

    .line 472
    .line 473
    iget v11, v11, Lf2/r;->b:I

    .line 474
    .line 475
    invoke-static {v8, v11}, Ljava/lang/Math;->max(II)I

    .line 476
    .line 477
    .line 478
    move-result v8

    .line 479
    if-lez v0, :cond_10

    .line 480
    .line 481
    if-nez v8, :cond_10

    .line 482
    .line 483
    move v8, v5

    .line 484
    :cond_10
    if-nez v8, :cond_11

    .line 485
    .line 486
    goto :goto_8

    .line 487
    :cond_11
    iget-object v11, v3, Lf2/q$e;->c:[F

    .line 488
    .line 489
    if-eqz v11, :cond_14

    .line 490
    .line 491
    iget-object v14, v7, Lf2/n;->j:[LX1/b;

    .line 492
    .line 493
    aget-object v14, v14, v2

    .line 494
    .line 495
    invoke-virtual {v14}, LX1/b;->f()[D

    .line 496
    .line 497
    .line 498
    move-result-object v14

    .line 499
    iget-object v15, v3, Lf2/q$e;->b:[I

    .line 500
    .line 501
    if-eqz v15, :cond_12

    .line 502
    .line 503
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 504
    .line 505
    .line 506
    move-result-object v16

    .line 507
    move/from16 v17, v2

    .line 508
    .line 509
    :goto_a
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 510
    .line 511
    .line 512
    move-result v18

    .line 513
    if-eqz v18, :cond_12

    .line 514
    .line 515
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v18

    .line 519
    move/from16 v21, v2

    .line 520
    .line 521
    move-object/from16 v2, v18

    .line 522
    .line 523
    check-cast v2, Lf2/r;

    .line 524
    .line 525
    add-int/lit8 v18, v17, 0x1

    .line 526
    .line 527
    iget v2, v2, Lf2/r;->L:I

    .line 528
    .line 529
    aput v2, v15, v17

    .line 530
    .line 531
    move/from16 v17, v18

    .line 532
    .line 533
    move/from16 v2, v21

    .line 534
    .line 535
    goto :goto_a

    .line 536
    :cond_12
    move/from16 v21, v2

    .line 537
    .line 538
    move/from16 v2, v21

    .line 539
    .line 540
    move/from16 v20, v2

    .line 541
    .line 542
    :goto_b
    array-length v15, v14

    .line 543
    if-ge v2, v15, :cond_13

    .line 544
    .line 545
    iget-object v15, v7, Lf2/n;->j:[LX1/b;

    .line 546
    .line 547
    aget-object v15, v15, v21

    .line 548
    .line 549
    move-object/from16 v16, v14

    .line 550
    .line 551
    aget-wide v13, v16, v2

    .line 552
    .line 553
    iget-object v4, v7, Lf2/n;->p:[D

    .line 554
    .line 555
    invoke-virtual {v15, v13, v14, v4}, LX1/b;->c(D[D)V

    .line 556
    .line 557
    .line 558
    move-object/from16 v4, v16

    .line 559
    .line 560
    aget-wide v15, v4, v2

    .line 561
    .line 562
    iget-object v13, v7, Lf2/n;->o:[I

    .line 563
    .line 564
    iget-object v14, v7, Lf2/n;->p:[D

    .line 565
    .line 566
    move-object/from16 v18, v14

    .line 567
    .line 568
    iget-object v14, v7, Lf2/n;->f:Lf2/r;

    .line 569
    .line 570
    move-object/from16 v19, v11

    .line 571
    .line 572
    move-object/from16 v17, v13

    .line 573
    .line 574
    invoke-virtual/range {v14 .. v20}, Lf2/r;->g(D[I[D[FI)V

    .line 575
    .line 576
    .line 577
    add-int/lit8 v20, v20, 0x2

    .line 578
    .line 579
    add-int/lit8 v2, v2, 0x1

    .line 580
    .line 581
    move-object v14, v4

    .line 582
    const/4 v4, 0x0

    .line 583
    const/4 v13, 0x2

    .line 584
    goto :goto_b

    .line 585
    :cond_13
    div-int/lit8 v20, v20, 0x2

    .line 586
    .line 587
    move/from16 v2, v20

    .line 588
    .line 589
    goto :goto_c

    .line 590
    :cond_14
    move/from16 v21, v2

    .line 591
    .line 592
    :goto_c
    iput v2, v3, Lf2/q$e;->k:I

    .line 593
    .line 594
    if-lt v8, v5, :cond_31

    .line 595
    .line 596
    div-int/lit8 v2, v9, 0x10

    .line 597
    .line 598
    iget-object v4, v3, Lf2/q$e;->a:[F

    .line 599
    .line 600
    if-eqz v4, :cond_15

    .line 601
    .line 602
    array-length v4, v4

    .line 603
    mul-int/lit8 v11, v2, 0x2

    .line 604
    .line 605
    if-eq v4, v11, :cond_16

    .line 606
    .line 607
    :cond_15
    mul-int/lit8 v4, v2, 0x2

    .line 608
    .line 609
    new-array v4, v4, [F

    .line 610
    .line 611
    iput-object v4, v3, Lf2/q$e;->a:[F

    .line 612
    .line 613
    new-instance v4, Landroid/graphics/Path;

    .line 614
    .line 615
    invoke-direct {v4}, Landroid/graphics/Path;-><init>()V

    .line 616
    .line 617
    .line 618
    iput-object v4, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 619
    .line 620
    :cond_16
    iget v4, v3, Lf2/q$e;->m:I

    .line 621
    .line 622
    int-to-float v11, v4

    .line 623
    invoke-virtual {v1, v11, v11}, Landroid/graphics/Canvas;->translate(FF)V

    .line 624
    .line 625
    .line 626
    const/high16 v11, 0x77000000

    .line 627
    .line 628
    invoke-virtual {v12, v11}, Landroid/graphics/Paint;->setColor(I)V

    .line 629
    .line 630
    .line 631
    iget-object v13, v3, Lf2/q$e;->i:Landroid/graphics/Paint;

    .line 632
    .line 633
    invoke-virtual {v13, v11}, Landroid/graphics/Paint;->setColor(I)V

    .line 634
    .line 635
    .line 636
    iget-object v14, v3, Lf2/q$e;->f:Landroid/graphics/Paint;

    .line 637
    .line 638
    invoke-virtual {v14, v11}, Landroid/graphics/Paint;->setColor(I)V

    .line 639
    .line 640
    .line 641
    iget-object v15, v3, Lf2/q$e;->g:Landroid/graphics/Paint;

    .line 642
    .line 643
    invoke-virtual {v15, v11}, Landroid/graphics/Paint;->setColor(I)V

    .line 644
    .line 645
    .line 646
    iget-object v11, v3, Lf2/q$e;->a:[F

    .line 647
    .line 648
    add-int/lit8 v5, v2, -0x1

    .line 649
    .line 650
    int-to-float v5, v5

    .line 651
    move/from16 v17, v0

    .line 652
    .line 653
    const/high16 v0, 0x3f800000    # 1.0f

    .line 654
    .line 655
    div-float v5, v0, v5

    .line 656
    .line 657
    move/from16 v18, v0

    .line 658
    .line 659
    iget-object v0, v7, Lf2/n;->y:Ljava/util/HashMap;

    .line 660
    .line 661
    move/from16 v19, v5

    .line 662
    .line 663
    const-string v5, "translationX"

    .line 664
    .line 665
    if-nez v0, :cond_17

    .line 666
    .line 667
    const/4 v0, 0x0

    .line 668
    :goto_d
    move-object/from16 v20, v6

    .line 669
    .line 670
    goto :goto_e

    .line 671
    :cond_17
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    check-cast v0, LX1/j;

    .line 676
    .line 677
    goto :goto_d

    .line 678
    :goto_e
    iget-object v6, v7, Lf2/n;->y:Ljava/util/HashMap;

    .line 679
    .line 680
    move/from16 v29, v9

    .line 681
    .line 682
    const-string v9, "translationY"

    .line 683
    .line 684
    if-nez v6, :cond_18

    .line 685
    .line 686
    const/4 v6, 0x0

    .line 687
    :goto_f
    move-object/from16 v30, v10

    .line 688
    .line 689
    goto :goto_10

    .line 690
    :cond_18
    invoke-virtual {v6, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v6

    .line 694
    check-cast v6, LX1/j;

    .line 695
    .line 696
    goto :goto_f

    .line 697
    :goto_10
    iget-object v10, v7, Lf2/n;->z:Ljava/util/HashMap;

    .line 698
    .line 699
    if-nez v10, :cond_19

    .line 700
    .line 701
    const/4 v5, 0x0

    .line 702
    goto :goto_11

    .line 703
    :cond_19
    invoke-virtual {v10, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 704
    .line 705
    .line 706
    move-result-object v5

    .line 707
    check-cast v5, Le2/c;

    .line 708
    .line 709
    :goto_11
    iget-object v10, v7, Lf2/n;->z:Ljava/util/HashMap;

    .line 710
    .line 711
    if-nez v10, :cond_1a

    .line 712
    .line 713
    const/4 v9, 0x0

    .line 714
    goto :goto_12

    .line 715
    :cond_1a
    invoke-virtual {v10, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v9

    .line 719
    check-cast v9, Le2/c;

    .line 720
    .line 721
    :goto_12
    move-object/from16 v27, v11

    .line 722
    .line 723
    move/from16 v10, v21

    .line 724
    .line 725
    :goto_13
    iget-object v11, v7, Lf2/n;->f:Lf2/r;

    .line 726
    .line 727
    const/high16 v22, 0x7fc00000    # Float.NaN

    .line 728
    .line 729
    move/from16 v31, v4

    .line 730
    .line 731
    if-ge v10, v2, :cond_28

    .line 732
    .line 733
    int-to-float v4, v10

    .line 734
    mul-float v4, v4, v19

    .line 735
    .line 736
    move/from16 v32, v2

    .line 737
    .line 738
    iget v2, v7, Lf2/n;->n:F

    .line 739
    .line 740
    cmpl-float v24, v2, v18

    .line 741
    .line 742
    if-eqz v24, :cond_1c

    .line 743
    .line 744
    move/from16 v24, v2

    .line 745
    .line 746
    iget v2, v7, Lf2/n;->m:F

    .line 747
    .line 748
    cmpg-float v25, v4, v2

    .line 749
    .line 750
    if-gez v25, :cond_1b

    .line 751
    .line 752
    const/4 v4, 0x0

    .line 753
    :cond_1b
    cmpl-float v25, v4, v2

    .line 754
    .line 755
    if-lez v25, :cond_1c

    .line 756
    .line 757
    move-object/from16 v33, v13

    .line 758
    .line 759
    move-object/from16 v34, v14

    .line 760
    .line 761
    float-to-double v13, v4

    .line 762
    const-wide/high16 v25, 0x3ff0000000000000L    # 1.0

    .line 763
    .line 764
    cmpg-double v13, v13, v25

    .line 765
    .line 766
    if-gez v13, :cond_1d

    .line 767
    .line 768
    sub-float/2addr v4, v2

    .line 769
    mul-float v4, v4, v24

    .line 770
    .line 771
    move/from16 v2, v18

    .line 772
    .line 773
    invoke-static {v4, v2}, Ljava/lang/Math;->min(FF)F

    .line 774
    .line 775
    .line 776
    move-result v4

    .line 777
    goto :goto_14

    .line 778
    :cond_1c
    move-object/from16 v33, v13

    .line 779
    .line 780
    move-object/from16 v34, v14

    .line 781
    .line 782
    :cond_1d
    move/from16 v2, v18

    .line 783
    .line 784
    :goto_14
    float-to-double v13, v4

    .line 785
    iget-object v11, v11, Lf2/r;->a:LX1/c;

    .line 786
    .line 787
    invoke-virtual/range {v30 .. v30}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 788
    .line 789
    .line 790
    move-result-object v18

    .line 791
    const/16 v23, 0x0

    .line 792
    .line 793
    :goto_15
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    .line 794
    .line 795
    .line 796
    move-result v24

    .line 797
    if-eqz v24, :cond_20

    .line 798
    .line 799
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    move-result-object v24

    .line 803
    move-object/from16 v2, v24

    .line 804
    .line 805
    check-cast v2, Lf2/r;

    .line 806
    .line 807
    move/from16 v35, v10

    .line 808
    .line 809
    iget-object v10, v2, Lf2/r;->a:LX1/c;

    .line 810
    .line 811
    if-eqz v10, :cond_1f

    .line 812
    .line 813
    move-object/from16 v24, v10

    .line 814
    .line 815
    iget v10, v2, Lf2/r;->c:F

    .line 816
    .line 817
    cmpg-float v25, v10, v4

    .line 818
    .line 819
    if-gez v25, :cond_1e

    .line 820
    .line 821
    move/from16 v23, v10

    .line 822
    .line 823
    move-object/from16 v11, v24

    .line 824
    .line 825
    goto :goto_16

    .line 826
    :cond_1e
    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->isNaN(F)Z

    .line 827
    .line 828
    .line 829
    move-result v10

    .line 830
    if-eqz v10, :cond_1f

    .line 831
    .line 832
    iget v2, v2, Lf2/r;->c:F

    .line 833
    .line 834
    move/from16 v22, v2

    .line 835
    .line 836
    :cond_1f
    :goto_16
    move/from16 v10, v35

    .line 837
    .line 838
    const/high16 v2, 0x3f800000    # 1.0f

    .line 839
    .line 840
    goto :goto_15

    .line 841
    :cond_20
    move/from16 v35, v10

    .line 842
    .line 843
    if-eqz v11, :cond_22

    .line 844
    .line 845
    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->isNaN(F)Z

    .line 846
    .line 847
    .line 848
    move-result v2

    .line 849
    if-eqz v2, :cond_21

    .line 850
    .line 851
    const/high16 v22, 0x3f800000    # 1.0f

    .line 852
    .line 853
    :cond_21
    sub-float v2, v4, v23

    .line 854
    .line 855
    sub-float v22, v22, v23

    .line 856
    .line 857
    div-float v2, v2, v22

    .line 858
    .line 859
    float-to-double v13, v2

    .line 860
    invoke-virtual {v11, v13, v14}, LX1/c;->a(D)D

    .line 861
    .line 862
    .line 863
    move-result-wide v10

    .line 864
    double-to-float v2, v10

    .line 865
    mul-float v2, v2, v22

    .line 866
    .line 867
    add-float v2, v2, v23

    .line 868
    .line 869
    float-to-double v13, v2

    .line 870
    :cond_22
    iget-object v2, v7, Lf2/n;->j:[LX1/b;

    .line 871
    .line 872
    aget-object v2, v2, v21

    .line 873
    .line 874
    iget-object v10, v7, Lf2/n;->p:[D

    .line 875
    .line 876
    invoke-virtual {v2, v13, v14, v10}, LX1/b;->c(D[D)V

    .line 877
    .line 878
    .line 879
    iget-object v2, v7, Lf2/n;->k:LX1/a;

    .line 880
    .line 881
    if-eqz v2, :cond_23

    .line 882
    .line 883
    iget-object v10, v7, Lf2/n;->p:[D

    .line 884
    .line 885
    array-length v11, v10

    .line 886
    if-lez v11, :cond_23

    .line 887
    .line 888
    invoke-virtual {v2, v13, v14, v10}, LX1/a;->c(D[D)V

    .line 889
    .line 890
    .line 891
    :cond_23
    iget-object v2, v7, Lf2/n;->o:[I

    .line 892
    .line 893
    iget-object v10, v7, Lf2/n;->p:[D

    .line 894
    .line 895
    mul-int/lit8 v28, v35, 0x2

    .line 896
    .line 897
    iget-object v11, v7, Lf2/n;->f:Lf2/r;

    .line 898
    .line 899
    move-object/from16 v25, v2

    .line 900
    .line 901
    move-object/from16 v26, v10

    .line 902
    .line 903
    move-object/from16 v22, v11

    .line 904
    .line 905
    move-wide/from16 v23, v13

    .line 906
    .line 907
    invoke-virtual/range {v22 .. v28}, Lf2/r;->g(D[I[D[FI)V

    .line 908
    .line 909
    .line 910
    if-eqz v5, :cond_24

    .line 911
    .line 912
    aget v2, v27, v28

    .line 913
    .line 914
    invoke-virtual {v5, v4}, LX1/e;->a(F)F

    .line 915
    .line 916
    .line 917
    move-result v10

    .line 918
    add-float/2addr v10, v2

    .line 919
    aput v10, v27, v28

    .line 920
    .line 921
    goto :goto_17

    .line 922
    :cond_24
    if-eqz v0, :cond_25

    .line 923
    .line 924
    aget v2, v27, v28

    .line 925
    .line 926
    invoke-virtual {v0, v4}, LX1/j;->a(F)F

    .line 927
    .line 928
    .line 929
    move-result v10

    .line 930
    add-float/2addr v10, v2

    .line 931
    aput v10, v27, v28

    .line 932
    .line 933
    :cond_25
    :goto_17
    if-eqz v9, :cond_26

    .line 934
    .line 935
    add-int/lit8 v28, v28, 0x1

    .line 936
    .line 937
    aget v2, v27, v28

    .line 938
    .line 939
    invoke-virtual {v9, v4}, LX1/e;->a(F)F

    .line 940
    .line 941
    .line 942
    move-result v4

    .line 943
    add-float/2addr v4, v2

    .line 944
    aput v4, v27, v28

    .line 945
    .line 946
    goto :goto_18

    .line 947
    :cond_26
    if-eqz v6, :cond_27

    .line 948
    .line 949
    add-int/lit8 v28, v28, 0x1

    .line 950
    .line 951
    aget v2, v27, v28

    .line 952
    .line 953
    invoke-virtual {v6, v4}, LX1/j;->a(F)F

    .line 954
    .line 955
    .line 956
    move-result v4

    .line 957
    add-float/2addr v4, v2

    .line 958
    aput v4, v27, v28

    .line 959
    .line 960
    :cond_27
    :goto_18
    add-int/lit8 v10, v35, 0x1

    .line 961
    .line 962
    move/from16 v4, v31

    .line 963
    .line 964
    move/from16 v2, v32

    .line 965
    .line 966
    move-object/from16 v13, v33

    .line 967
    .line 968
    move-object/from16 v14, v34

    .line 969
    .line 970
    const/high16 v18, 0x3f800000    # 1.0f

    .line 971
    .line 972
    goto/16 :goto_13

    .line 973
    .line 974
    :cond_28
    move-object/from16 v33, v13

    .line 975
    .line 976
    move-object/from16 v34, v14

    .line 977
    .line 978
    iget v0, v3, Lf2/q$e;->k:I

    .line 979
    .line 980
    invoke-virtual {v3, v1, v8, v0, v7}, Lf2/q$e;->a(Landroid/graphics/Canvas;IILf2/n;)V

    .line 981
    .line 982
    .line 983
    const/16 v0, -0x55cd

    .line 984
    .line 985
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 986
    .line 987
    .line 988
    const v0, -0x1f8a66

    .line 989
    .line 990
    .line 991
    move-object/from16 v2, v34

    .line 992
    .line 993
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 994
    .line 995
    .line 996
    move-object/from16 v2, v33

    .line 997
    .line 998
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 999
    .line 1000
    .line 1001
    const v0, -0xcc5600

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual {v15, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 1005
    .line 1006
    .line 1007
    move/from16 v0, v31

    .line 1008
    .line 1009
    neg-int v0, v0

    .line 1010
    int-to-float v0, v0

    .line 1011
    invoke-virtual {v1, v0, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 1012
    .line 1013
    .line 1014
    iget v0, v3, Lf2/q$e;->k:I

    .line 1015
    .line 1016
    invoke-virtual {v3, v1, v8, v0, v7}, Lf2/q$e;->a(Landroid/graphics/Canvas;IILf2/n;)V

    .line 1017
    .line 1018
    .line 1019
    const/4 v0, 0x5

    .line 1020
    if-ne v8, v0, :cond_30

    .line 1021
    .line 1022
    iget-object v2, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1023
    .line 1024
    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    .line 1025
    .line 1026
    .line 1027
    move/from16 v2, v21

    .line 1028
    .line 1029
    :goto_19
    const/16 v5, 0x32

    .line 1030
    .line 1031
    if-gt v2, v5, :cond_2f

    .line 1032
    .line 1033
    int-to-float v6, v2

    .line 1034
    int-to-float v5, v5

    .line 1035
    div-float/2addr v6, v5

    .line 1036
    const/4 v5, 0x0

    .line 1037
    invoke-virtual {v7, v6, v5}, Lf2/n;->a(F[F)F

    .line 1038
    .line 1039
    .line 1040
    move-result v6

    .line 1041
    iget-object v8, v7, Lf2/n;->j:[LX1/b;

    .line 1042
    .line 1043
    aget-object v8, v8, v21

    .line 1044
    .line 1045
    float-to-double v9, v6

    .line 1046
    iget-object v6, v7, Lf2/n;->p:[D

    .line 1047
    .line 1048
    invoke-virtual {v8, v9, v10, v6}, LX1/b;->c(D[D)V

    .line 1049
    .line 1050
    .line 1051
    iget-object v6, v7, Lf2/n;->o:[I

    .line 1052
    .line 1053
    iget-object v8, v7, Lf2/n;->p:[D

    .line 1054
    .line 1055
    iget v9, v11, Lf2/r;->e:F

    .line 1056
    .line 1057
    iget v10, v11, Lf2/r;->f:F

    .line 1058
    .line 1059
    iget v13, v11, Lf2/r;->g:F

    .line 1060
    .line 1061
    iget v14, v11, Lf2/r;->h:F

    .line 1062
    .line 1063
    move/from16 v18, v0

    .line 1064
    .line 1065
    move/from16 v15, v21

    .line 1066
    .line 1067
    :goto_1a
    array-length v0, v6

    .line 1068
    const/high16 v19, 0x40000000    # 2.0f

    .line 1069
    .line 1070
    if-ge v15, v0, :cond_2d

    .line 1071
    .line 1072
    move-object v0, v6

    .line 1073
    aget-wide v5, v8, v15

    .line 1074
    .line 1075
    double-to-float v5, v5

    .line 1076
    aget v6, v0, v15

    .line 1077
    .line 1078
    const/4 v4, 0x1

    .line 1079
    if-eq v6, v4, :cond_2c

    .line 1080
    .line 1081
    const/4 v4, 0x2

    .line 1082
    if-eq v6, v4, :cond_2b

    .line 1083
    .line 1084
    const/4 v4, 0x3

    .line 1085
    if-eq v6, v4, :cond_2a

    .line 1086
    .line 1087
    const/4 v4, 0x4

    .line 1088
    if-eq v6, v4, :cond_29

    .line 1089
    .line 1090
    goto :goto_1b

    .line 1091
    :cond_29
    move v14, v5

    .line 1092
    goto :goto_1b

    .line 1093
    :cond_2a
    move v13, v5

    .line 1094
    goto :goto_1b

    .line 1095
    :cond_2b
    move v10, v5

    .line 1096
    goto :goto_1b

    .line 1097
    :cond_2c
    move v9, v5

    .line 1098
    :goto_1b
    add-int/lit8 v15, v15, 0x1

    .line 1099
    .line 1100
    move-object v6, v0

    .line 1101
    const/4 v5, 0x0

    .line 1102
    goto :goto_1a

    .line 1103
    :cond_2d
    iget-object v0, v11, Lf2/r;->y:Lf2/n;

    .line 1104
    .line 1105
    if-eqz v0, :cond_2e

    .line 1106
    .line 1107
    const/4 v0, 0x0

    .line 1108
    float-to-double v4, v0

    .line 1109
    float-to-double v8, v9

    .line 1110
    move-wide/from16 v26, v4

    .line 1111
    .line 1112
    float-to-double v4, v10

    .line 1113
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 1114
    .line 1115
    .line 1116
    move-result-wide v30

    .line 1117
    mul-double v30, v30, v8

    .line 1118
    .line 1119
    add-double v30, v30, v26

    .line 1120
    .line 1121
    div-float v0, v13, v19

    .line 1122
    .line 1123
    move-wide/from16 v32, v4

    .line 1124
    .line 1125
    float-to-double v4, v0

    .line 1126
    sub-double v4, v30, v4

    .line 1127
    .line 1128
    double-to-float v0, v4

    .line 1129
    invoke-static/range {v32 .. v33}, Ljava/lang/Math;->cos(D)D

    .line 1130
    .line 1131
    .line 1132
    move-result-wide v4

    .line 1133
    mul-double/2addr v4, v8

    .line 1134
    sub-double v4, v26, v4

    .line 1135
    .line 1136
    div-float v6, v14, v19

    .line 1137
    .line 1138
    float-to-double v8, v6

    .line 1139
    sub-double/2addr v4, v8

    .line 1140
    double-to-float v10, v4

    .line 1141
    move v9, v0

    .line 1142
    :cond_2e
    add-float/2addr v13, v9

    .line 1143
    add-float/2addr v14, v10

    .line 1144
    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->isNaN(F)Z

    .line 1145
    .line 1146
    .line 1147
    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->isNaN(F)Z

    .line 1148
    .line 1149
    .line 1150
    const/16 v23, 0x0

    .line 1151
    .line 1152
    add-float v9, v9, v23

    .line 1153
    .line 1154
    add-float v10, v10, v23

    .line 1155
    .line 1156
    add-float v13, v13, v23

    .line 1157
    .line 1158
    add-float v14, v14, v23

    .line 1159
    .line 1160
    iget-object v0, v3, Lf2/q$e;->j:[F

    .line 1161
    .line 1162
    aput v9, v0, v21

    .line 1163
    .line 1164
    const/16 v16, 0x1

    .line 1165
    .line 1166
    aput v10, v0, v16

    .line 1167
    .line 1168
    const/4 v4, 0x2

    .line 1169
    aput v13, v0, v4

    .line 1170
    .line 1171
    const/16 v25, 0x3

    .line 1172
    .line 1173
    aput v10, v0, v25

    .line 1174
    .line 1175
    const/16 v24, 0x4

    .line 1176
    .line 1177
    aput v13, v0, v24

    .line 1178
    .line 1179
    aput v14, v0, v18

    .line 1180
    .line 1181
    const/4 v4, 0x6

    .line 1182
    aput v9, v0, v4

    .line 1183
    .line 1184
    const/4 v5, 0x7

    .line 1185
    aput v14, v0, v5

    .line 1186
    .line 1187
    iget-object v6, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1188
    .line 1189
    invoke-virtual {v6, v9, v10}, Landroid/graphics/Path;->moveTo(FF)V

    .line 1190
    .line 1191
    .line 1192
    iget-object v6, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1193
    .line 1194
    const/4 v8, 0x2

    .line 1195
    aget v9, v0, v8

    .line 1196
    .line 1197
    const/16 v25, 0x3

    .line 1198
    .line 1199
    aget v10, v0, v25

    .line 1200
    .line 1201
    invoke-virtual {v6, v9, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 1202
    .line 1203
    .line 1204
    iget-object v6, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1205
    .line 1206
    const/16 v24, 0x4

    .line 1207
    .line 1208
    aget v9, v0, v24

    .line 1209
    .line 1210
    aget v10, v0, v18

    .line 1211
    .line 1212
    invoke-virtual {v6, v9, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 1213
    .line 1214
    .line 1215
    iget-object v6, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1216
    .line 1217
    aget v4, v0, v4

    .line 1218
    .line 1219
    aget v0, v0, v5

    .line 1220
    .line 1221
    invoke-virtual {v6, v4, v0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 1222
    .line 1223
    .line 1224
    iget-object v0, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1225
    .line 1226
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 1227
    .line 1228
    .line 1229
    add-int/lit8 v2, v2, 0x1

    .line 1230
    .line 1231
    move/from16 v0, v18

    .line 1232
    .line 1233
    goto/16 :goto_19

    .line 1234
    .line 1235
    :cond_2f
    const/4 v8, 0x2

    .line 1236
    const/16 v16, 0x1

    .line 1237
    .line 1238
    const/high16 v19, 0x40000000    # 2.0f

    .line 1239
    .line 1240
    const/high16 v0, 0x44000000    # 512.0f

    .line 1241
    .line 1242
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 1243
    .line 1244
    .line 1245
    move/from16 v0, v19

    .line 1246
    .line 1247
    invoke-virtual {v1, v0, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 1248
    .line 1249
    .line 1250
    iget-object v0, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1251
    .line 1252
    invoke-virtual {v1, v0, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1253
    .line 1254
    .line 1255
    const/high16 v0, -0x40000000    # -2.0f

    .line 1256
    .line 1257
    invoke-virtual {v1, v0, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 1258
    .line 1259
    .line 1260
    const/high16 v0, -0x10000

    .line 1261
    .line 1262
    invoke-virtual {v12, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 1263
    .line 1264
    .line 1265
    iget-object v0, v3, Lf2/q$e;->d:Landroid/graphics/Path;

    .line 1266
    .line 1267
    invoke-virtual {v1, v0, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1268
    .line 1269
    .line 1270
    goto :goto_1c

    .line 1271
    :cond_30
    const/4 v8, 0x2

    .line 1272
    const/16 v16, 0x1

    .line 1273
    .line 1274
    goto :goto_1c

    .line 1275
    :cond_31
    move/from16 v17, v0

    .line 1276
    .line 1277
    move/from16 v16, v5

    .line 1278
    .line 1279
    move-object/from16 v20, v6

    .line 1280
    .line 1281
    move/from16 v29, v9

    .line 1282
    .line 1283
    const/4 v8, 0x2

    .line 1284
    :goto_1c
    move v13, v8

    .line 1285
    move/from16 v5, v16

    .line 1286
    .line 1287
    move/from16 v0, v17

    .line 1288
    .line 1289
    move-object/from16 v6, v20

    .line 1290
    .line 1291
    move/from16 v2, v21

    .line 1292
    .line 1293
    move/from16 v9, v29

    .line 1294
    .line 1295
    const/4 v4, 0x0

    .line 1296
    goto/16 :goto_8

    .line 1297
    .line 1298
    :cond_32
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 1299
    .line 1300
    .line 1301
    :cond_33
    :goto_1d
    return-void
.end method

.method public final g(I)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->l:Lg2/a;

    .line 3
    .line 4
    return-void
.end method

.method public getConstraintSetIds()[I
    .locals 4

    .line 1
    iget-object p0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    iget-object p0, p0, Lf2/s;->g:Landroid/util/SparseArray;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    new-array v1, v0, [I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    aput v3, v1, v2

    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-object v1
.end method

.method public getCurrentState()I
    .locals 0

    .line 1
    iget p0, p0, Lf2/q;->c0:I

    .line 2
    .line 3
    return p0
.end method

.method public getDefinedTransitions()Ljava/util/ArrayList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lf2/s$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    iget-object p0, p0, Lf2/s;->d:Ljava/util/ArrayList;

    .line 8
    .line 9
    return-object p0
.end method

.method public getDesignTool()Lf2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/q;->w0:Lf2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lf2/b;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lf2/q;->w0:Lf2/b;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lf2/q;->w0:Lf2/b;

    .line 13
    .line 14
    return-object p0
.end method

.method public getEndState()I
    .locals 0

    .line 1
    iget p0, p0, Lf2/q;->d0:I

    .line 2
    .line 3
    return p0
.end method

.method public getNanoTime()J
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public getProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lf2/q;->l0:F

    .line 2
    .line 3
    return p0
.end method

.method public getScene()Lf2/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStartState()I
    .locals 0

    .line 1
    iget p0, p0, Lf2/q;->b0:I

    .line 2
    .line 3
    return p0
.end method

.method public getTargetPosition()F
    .locals 0

    .line 1
    iget p0, p0, Lf2/q;->n0:F

    .line 2
    .line 3
    return p0
.end method

.method public getTransitionState()Landroid/os/Bundle;
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lf2/q$h;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 13
    .line 14
    iget-object v1, v0, Lf2/q$h;->e:Lf2/q;

    .line 15
    .line 16
    iget v2, v1, Lf2/q;->d0:I

    .line 17
    .line 18
    iput v2, v0, Lf2/q$h;->d:I

    .line 19
    .line 20
    iget v2, v1, Lf2/q;->b0:I

    .line 21
    .line 22
    iput v2, v0, Lf2/q$h;->c:I

    .line 23
    .line 24
    invoke-virtual {v1}, Lf2/q;->getVelocity()F

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iput v2, v0, Lf2/q$h;->b:F

    .line 29
    .line 30
    invoke-virtual {v1}, Lf2/q;->getProgress()F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iput v1, v0, Lf2/q$h;->a:F

    .line 35
    .line 36
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance v0, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v1, "motion.progress"

    .line 47
    .line 48
    iget v2, p0, Lf2/q$h;->a:F

    .line 49
    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 51
    .line 52
    .line 53
    const-string v1, "motion.velocity"

    .line 54
    .line 55
    iget v2, p0, Lf2/q$h;->b:F

    .line 56
    .line 57
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 58
    .line 59
    .line 60
    const-string v1, "motion.StartState"

    .line 61
    .line 62
    iget v2, p0, Lf2/q$h;->c:I

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    const-string v1, "motion.EndState"

    .line 68
    .line 69
    iget p0, p0, Lf2/q$h;->d:I

    .line 70
    .line 71
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    return-object v0
.end method

.method public getTransitionTimeMs()J
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v2, v0, Lf2/s;->c:Lf2/s$b;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget v0, v2, Lf2/s$b;->h:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v0, v0, Lf2/s;->j:I

    .line 15
    .line 16
    :goto_0
    int-to-float v0, v0

    .line 17
    div-float/2addr v0, v1

    .line 18
    iput v0, p0, Lf2/q;->j0:F

    .line 19
    .line 20
    :cond_1
    iget p0, p0, Lf2/q;->j0:F

    .line 21
    .line 22
    mul-float/2addr p0, v1

    .line 23
    float-to-long v0, p0

    .line 24
    return-wide v0
.end method

.method public getVelocity()F
    .locals 0

    .line 1
    iget p0, p0, Lf2/q;->a0:F

    .line 2
    .line 3
    return p0
.end method

.method public final i(Landroid/view/View;Landroid/view/View;II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf2/q;->getNanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    iput-wide p1, p0, Lf2/q;->C0:J

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lf2/q;->D0:F

    .line 9
    .line 10
    iput p1, p0, Lf2/q;->A0:F

    .line 11
    .line 12
    iput p1, p0, Lf2/q;->B0:F

    .line 13
    .line 14
    return-void
.end method

.method public final j(Landroid/view/View;I)V
    .locals 10

    .line 1
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-eqz p1, :cond_6

    .line 4
    .line 5
    iget p2, p0, Lf2/q;->D0:F

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    cmpl-float v1, p2, v0

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    iget v1, p0, Lf2/q;->A0:F

    .line 15
    .line 16
    div-float/2addr v1, p2

    .line 17
    iget p0, p0, Lf2/q;->B0:F

    .line 18
    .line 19
    div-float/2addr p0, p2

    .line 20
    iget-object p1, p1, Lf2/s;->c:Lf2/s$b;

    .line 21
    .line 22
    if-eqz p1, :cond_6

    .line 23
    .line 24
    iget-object p1, p1, Lf2/s$b;->l:Lf2/v;

    .line 25
    .line 26
    if-eqz p1, :cond_6

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    iput-boolean p2, p1, Lf2/v;->m:Z

    .line 30
    .line 31
    iget-object v2, p1, Lf2/v;->r:Lf2/q;

    .line 32
    .line 33
    invoke-virtual {v2}, Lf2/q;->getProgress()F

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    iget v4, p1, Lf2/v;->d:I

    .line 38
    .line 39
    iget v6, p1, Lf2/v;->h:F

    .line 40
    .line 41
    iget v7, p1, Lf2/v;->g:F

    .line 42
    .line 43
    iget-object v8, p1, Lf2/v;->n:[F

    .line 44
    .line 45
    iget-object v3, p1, Lf2/v;->r:Lf2/q;

    .line 46
    .line 47
    invoke-virtual/range {v3 .. v8}, Lf2/q;->w(IFFF[F)V

    .line 48
    .line 49
    .line 50
    iget v3, p1, Lf2/v;->k:F

    .line 51
    .line 52
    iget-object v4, p1, Lf2/v;->n:[F

    .line 53
    .line 54
    aget v6, v4, p2

    .line 55
    .line 56
    iget v7, p1, Lf2/v;->l:F

    .line 57
    .line 58
    const/4 v8, 0x1

    .line 59
    aget v4, v4, v8

    .line 60
    .line 61
    cmpl-float v9, v3, v0

    .line 62
    .line 63
    if-eqz v9, :cond_1

    .line 64
    .line 65
    mul-float/2addr v1, v3

    .line 66
    div-float/2addr v1, v6

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    mul-float/2addr p0, v7

    .line 69
    div-float v1, p0, v4

    .line 70
    .line 71
    :goto_0
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-nez p0, :cond_2

    .line 76
    .line 77
    const/high16 p0, 0x40400000    # 3.0f

    .line 78
    .line 79
    div-float p0, v1, p0

    .line 80
    .line 81
    add-float/2addr v5, p0

    .line 82
    :cond_2
    cmpl-float p0, v5, v0

    .line 83
    .line 84
    if-eqz p0, :cond_6

    .line 85
    .line 86
    const/high16 p0, 0x3f800000    # 1.0f

    .line 87
    .line 88
    cmpl-float v3, v5, p0

    .line 89
    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    move v3, v8

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    move v3, p2

    .line 95
    :goto_1
    iget p1, p1, Lf2/v;->c:I

    .line 96
    .line 97
    const/4 v4, 0x3

    .line 98
    if-eq p1, v4, :cond_4

    .line 99
    .line 100
    move p2, v8

    .line 101
    :cond_4
    and-int/2addr p2, v3

    .line 102
    if-eqz p2, :cond_6

    .line 103
    .line 104
    float-to-double v3, v5

    .line 105
    const-wide/high16 v5, 0x3fe0000000000000L    # 0.5

    .line 106
    .line 107
    cmpg-double p2, v3, v5

    .line 108
    .line 109
    if-gez p2, :cond_5

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_5
    move v0, p0

    .line 113
    :goto_2
    invoke-virtual {v2, v0, v1, p1}, Lf2/q;->F(FFI)V

    .line 114
    .line 115
    .line 116
    :cond_6
    :goto_3
    return-void
.end method

.method public final k(Landroid/view/View;II[II)V
    .locals 19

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
    move/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, Lf2/q;->U:Lf2/s;

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_0
    iget-object v5, v4, Lf2/s;->c:Lf2/s$b;

    .line 16
    .line 17
    if-eqz v5, :cond_15

    .line 18
    .line 19
    iget-boolean v6, v5, Lf2/s$b;->o:Z

    .line 20
    .line 21
    if-eqz v6, :cond_1

    .line 22
    .line 23
    goto/16 :goto_3

    .line 24
    .line 25
    :cond_1
    const/4 v7, -0x1

    .line 26
    if-nez v6, :cond_2

    .line 27
    .line 28
    iget-object v6, v5, Lf2/s$b;->l:Lf2/v;

    .line 29
    .line 30
    if-eqz v6, :cond_2

    .line 31
    .line 32
    iget v6, v6, Lf2/v;->e:I

    .line 33
    .line 34
    if-eq v6, v7, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    if-eq v8, v6, :cond_2

    .line 41
    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_2
    iget-object v6, v4, Lf2/s;->c:Lf2/s$b;

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    if-eqz v6, :cond_3

    .line 48
    .line 49
    iget-object v6, v6, Lf2/s$b;->l:Lf2/v;

    .line 50
    .line 51
    if-eqz v6, :cond_3

    .line 52
    .line 53
    iget-boolean v6, v6, Lf2/v;->u:Z

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    move v6, v8

    .line 57
    :goto_0
    const/high16 v9, 0x3f800000    # 1.0f

    .line 58
    .line 59
    const/4 v10, 0x0

    .line 60
    if-eqz v6, :cond_6

    .line 61
    .line 62
    iget-object v6, v5, Lf2/s$b;->l:Lf2/v;

    .line 63
    .line 64
    if-eqz v6, :cond_4

    .line 65
    .line 66
    iget v6, v6, Lf2/v;->w:I

    .line 67
    .line 68
    and-int/lit8 v6, v6, 0x4

    .line 69
    .line 70
    if-eqz v6, :cond_4

    .line 71
    .line 72
    move v7, v3

    .line 73
    :cond_4
    iget v6, v0, Lf2/q;->k0:F

    .line 74
    .line 75
    cmpl-float v11, v6, v9

    .line 76
    .line 77
    if-eqz v11, :cond_5

    .line 78
    .line 79
    cmpl-float v6, v6, v10

    .line 80
    .line 81
    if-nez v6, :cond_6

    .line 82
    .line 83
    :cond_5
    invoke-virtual {v1, v7}, Landroid/view/View;->canScrollVertically(I)Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_6

    .line 88
    .line 89
    goto/16 :goto_3

    .line 90
    .line 91
    :cond_6
    iget-object v5, v5, Lf2/s$b;->l:Lf2/v;

    .line 92
    .line 93
    const/4 v6, 0x1

    .line 94
    if-eqz v5, :cond_d

    .line 95
    .line 96
    iget v5, v5, Lf2/v;->w:I

    .line 97
    .line 98
    and-int/2addr v5, v6

    .line 99
    if-eqz v5, :cond_d

    .line 100
    .line 101
    int-to-float v5, v2

    .line 102
    int-to-float v7, v3

    .line 103
    iget-object v11, v4, Lf2/s;->c:Lf2/s$b;

    .line 104
    .line 105
    if-eqz v11, :cond_a

    .line 106
    .line 107
    iget-object v11, v11, Lf2/s$b;->l:Lf2/v;

    .line 108
    .line 109
    if-eqz v11, :cond_a

    .line 110
    .line 111
    iget-object v12, v11, Lf2/v;->r:Lf2/q;

    .line 112
    .line 113
    invoke-virtual {v12}, Lf2/q;->getProgress()F

    .line 114
    .line 115
    .line 116
    move-result v15

    .line 117
    iget v14, v11, Lf2/v;->d:I

    .line 118
    .line 119
    iget v12, v11, Lf2/v;->h:F

    .line 120
    .line 121
    iget v13, v11, Lf2/v;->g:F

    .line 122
    .line 123
    move/from16 p5, v10

    .line 124
    .line 125
    iget-object v10, v11, Lf2/v;->n:[F

    .line 126
    .line 127
    move/from16 v17, v13

    .line 128
    .line 129
    iget-object v13, v11, Lf2/v;->r:Lf2/q;

    .line 130
    .line 131
    move-object/from16 v18, v10

    .line 132
    .line 133
    move/from16 v16, v12

    .line 134
    .line 135
    invoke-virtual/range {v13 .. v18}, Lf2/q;->w(IFFF[F)V

    .line 136
    .line 137
    .line 138
    iget v10, v11, Lf2/v;->k:F

    .line 139
    .line 140
    cmpl-float v12, v10, p5

    .line 141
    .line 142
    iget-object v13, v11, Lf2/v;->n:[F

    .line 143
    .line 144
    const v14, 0x33d6bf95    # 1.0E-7f

    .line 145
    .line 146
    .line 147
    if-eqz v12, :cond_8

    .line 148
    .line 149
    aget v7, v13, v8

    .line 150
    .line 151
    cmpl-float v7, v7, p5

    .line 152
    .line 153
    if-nez v7, :cond_7

    .line 154
    .line 155
    aput v14, v13, v8

    .line 156
    .line 157
    :cond_7
    mul-float/2addr v5, v10

    .line 158
    aget v7, v13, v8

    .line 159
    .line 160
    div-float/2addr v5, v7

    .line 161
    goto :goto_1

    .line 162
    :cond_8
    aget v5, v13, v6

    .line 163
    .line 164
    cmpl-float v5, v5, p5

    .line 165
    .line 166
    if-nez v5, :cond_9

    .line 167
    .line 168
    aput v14, v13, v6

    .line 169
    .line 170
    :cond_9
    iget v5, v11, Lf2/v;->l:F

    .line 171
    .line 172
    mul-float/2addr v7, v5

    .line 173
    aget v5, v13, v6

    .line 174
    .line 175
    div-float v5, v7, v5

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_a
    move/from16 p5, v10

    .line 179
    .line 180
    move/from16 v5, p5

    .line 181
    .line 182
    :goto_1
    iget v7, v0, Lf2/q;->l0:F

    .line 183
    .line 184
    cmpg-float v10, v7, p5

    .line 185
    .line 186
    if-gtz v10, :cond_b

    .line 187
    .line 188
    cmpg-float v10, v5, p5

    .line 189
    .line 190
    if-ltz v10, :cond_c

    .line 191
    .line 192
    :cond_b
    cmpl-float v7, v7, v9

    .line 193
    .line 194
    if-ltz v7, :cond_e

    .line 195
    .line 196
    cmpl-float v5, v5, p5

    .line 197
    .line 198
    if-lez v5, :cond_e

    .line 199
    .line 200
    :cond_c
    invoke-virtual {v1, v8}, Landroid/view/View;->setNestedScrollingEnabled(Z)V

    .line 201
    .line 202
    .line 203
    new-instance v0, Lf2/q$a;

    .line 204
    .line 205
    invoke-direct {v0, v1}, Lf2/q$a;-><init>(Landroid/view/View;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :cond_d
    move/from16 p5, v10

    .line 213
    .line 214
    :cond_e
    iget v1, v0, Lf2/q;->k0:F

    .line 215
    .line 216
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 217
    .line 218
    .line 219
    move-result-wide v10

    .line 220
    int-to-float v5, v2

    .line 221
    iput v5, v0, Lf2/q;->A0:F

    .line 222
    .line 223
    int-to-float v7, v3

    .line 224
    iput v7, v0, Lf2/q;->B0:F

    .line 225
    .line 226
    iget-wide v12, v0, Lf2/q;->C0:J

    .line 227
    .line 228
    sub-long v12, v10, v12

    .line 229
    .line 230
    long-to-double v12, v12

    .line 231
    const-wide v14, 0x3e112e0be826d695L    # 1.0E-9

    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    mul-double/2addr v12, v14

    .line 237
    double-to-float v12, v12

    .line 238
    iput v12, v0, Lf2/q;->D0:F

    .line 239
    .line 240
    iput-wide v10, v0, Lf2/q;->C0:J

    .line 241
    .line 242
    iget-object v4, v4, Lf2/s;->c:Lf2/s$b;

    .line 243
    .line 244
    if-eqz v4, :cond_12

    .line 245
    .line 246
    iget-object v4, v4, Lf2/s$b;->l:Lf2/v;

    .line 247
    .line 248
    if-eqz v4, :cond_12

    .line 249
    .line 250
    iget-object v10, v4, Lf2/v;->r:Lf2/q;

    .line 251
    .line 252
    invoke-virtual {v10}, Lf2/q;->getProgress()F

    .line 253
    .line 254
    .line 255
    move-result v13

    .line 256
    iget-boolean v11, v4, Lf2/v;->m:Z

    .line 257
    .line 258
    if-nez v11, :cond_f

    .line 259
    .line 260
    iput-boolean v6, v4, Lf2/v;->m:Z

    .line 261
    .line 262
    invoke-virtual {v10, v13}, Lf2/q;->setProgress(F)V

    .line 263
    .line 264
    .line 265
    :cond_f
    iget v12, v4, Lf2/v;->d:I

    .line 266
    .line 267
    iget v14, v4, Lf2/v;->h:F

    .line 268
    .line 269
    iget v15, v4, Lf2/v;->g:F

    .line 270
    .line 271
    iget-object v11, v4, Lf2/v;->n:[F

    .line 272
    .line 273
    move-object/from16 v16, v11

    .line 274
    .line 275
    iget-object v11, v4, Lf2/v;->r:Lf2/q;

    .line 276
    .line 277
    invoke-virtual/range {v11 .. v16}, Lf2/q;->w(IFFF[F)V

    .line 278
    .line 279
    .line 280
    iget v11, v4, Lf2/v;->k:F

    .line 281
    .line 282
    iget-object v12, v4, Lf2/v;->n:[F

    .line 283
    .line 284
    aget v14, v12, v8

    .line 285
    .line 286
    mul-float/2addr v11, v14

    .line 287
    iget v14, v4, Lf2/v;->l:F

    .line 288
    .line 289
    aget v15, v12, v6

    .line 290
    .line 291
    mul-float/2addr v14, v15

    .line 292
    add-float/2addr v14, v11

    .line 293
    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    .line 294
    .line 295
    .line 296
    move-result v11

    .line 297
    float-to-double v14, v11

    .line 298
    const-wide v16, 0x3f847ae147ae147bL    # 0.01

    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    cmpg-double v11, v14, v16

    .line 304
    .line 305
    if-gez v11, :cond_10

    .line 306
    .line 307
    const v11, 0x3c23d70a    # 0.01f

    .line 308
    .line 309
    .line 310
    aput v11, v12, v8

    .line 311
    .line 312
    aput v11, v12, v6

    .line 313
    .line 314
    :cond_10
    iget v11, v4, Lf2/v;->k:F

    .line 315
    .line 316
    cmpl-float v14, v11, p5

    .line 317
    .line 318
    if-eqz v14, :cond_11

    .line 319
    .line 320
    mul-float/2addr v5, v11

    .line 321
    aget v4, v12, v8

    .line 322
    .line 323
    div-float/2addr v5, v4

    .line 324
    goto :goto_2

    .line 325
    :cond_11
    iget v4, v4, Lf2/v;->l:F

    .line 326
    .line 327
    mul-float/2addr v7, v4

    .line 328
    aget v4, v12, v6

    .line 329
    .line 330
    div-float v5, v7, v4

    .line 331
    .line 332
    :goto_2
    add-float/2addr v13, v5

    .line 333
    invoke-static {v13, v9}, Ljava/lang/Math;->min(FF)F

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    move/from16 v5, p5

    .line 338
    .line 339
    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    invoke-virtual {v10}, Lf2/q;->getProgress()F

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    cmpl-float v5, v4, v5

    .line 348
    .line 349
    if-eqz v5, :cond_12

    .line 350
    .line 351
    invoke-virtual {v10, v4}, Lf2/q;->setProgress(F)V

    .line 352
    .line 353
    .line 354
    :cond_12
    iget v4, v0, Lf2/q;->k0:F

    .line 355
    .line 356
    cmpl-float v1, v1, v4

    .line 357
    .line 358
    if-eqz v1, :cond_13

    .line 359
    .line 360
    aput v2, p4, v8

    .line 361
    .line 362
    aput v3, p4, v6

    .line 363
    .line 364
    :cond_13
    invoke-virtual {v0, v8}, Lf2/q;->t(Z)V

    .line 365
    .line 366
    .line 367
    aget v1, p4, v8

    .line 368
    .line 369
    if-nez v1, :cond_14

    .line 370
    .line 371
    aget v1, p4, v6

    .line 372
    .line 373
    if-eqz v1, :cond_15

    .line 374
    .line 375
    :cond_14
    iput-boolean v6, v0, Lf2/q;->z0:Z

    .line 376
    .line 377
    :cond_15
    :goto_3
    return-void
.end method

.method public final m(Landroid/view/View;IIIII[I)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lf2/q;->z0:Z

    .line 2
    .line 3
    const/4 p6, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    :cond_0
    aget p1, p7, p6

    .line 11
    .line 12
    add-int/2addr p1, p4

    .line 13
    aput p1, p7, p6

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    aget p2, p7, p1

    .line 17
    .line 18
    add-int/2addr p2, p5

    .line 19
    aput p2, p7, p1

    .line 20
    .line 21
    :cond_1
    iput-boolean p6, p0, Lf2/q;->z0:Z

    .line 22
    .line 23
    return-void
.end method

.method public final n(Landroid/view/View;IIIII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final o(Landroid/view/View;Landroid/view/View;II)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lf2/s;->c:Lf2/s$b;

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lf2/s$b;->l:Lf2/v;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    iget p0, p0, Lf2/v;->w:I

    .line 14
    .line 15
    and-int/lit8 p0, p0, 0x2

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final onAttachedToWindow()V
    .locals 8

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getDisplay()Landroid/view/Display;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 14
    .line 15
    if-eqz v0, :cond_6

    .line 16
    .line 17
    iget v1, p0, Lf2/q;->c0:I

    .line 18
    .line 19
    const/4 v2, -0x1

    .line 20
    if-eq v1, v2, :cond_6

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lf2/q;->U:Lf2/s;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    iget-object v3, v1, Lf2/s;->g:Landroid/util/SparseArray;

    .line 30
    .line 31
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-ge v2, v4, :cond_4

    .line 36
    .line 37
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    iget-object v4, v1, Lf2/s;->i:Landroid/util/SparseIntArray;

    .line 42
    .line 43
    invoke-virtual {v4, v3}, Landroid/util/SparseIntArray;->get(I)I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-virtual {v4}, Landroid/util/SparseIntArray;->size()I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    :goto_1
    if-lez v5, :cond_3

    .line 52
    .line 53
    if-ne v5, v3, :cond_1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    add-int/lit8 v7, v6, -0x1

    .line 57
    .line 58
    if-gez v6, :cond_2

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    invoke-virtual {v4, v5}, Landroid/util/SparseIntArray;->get(I)I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    move v6, v7

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-virtual {v1, v3, p0}, Lf2/s;->l(ILf2/q;)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    :goto_2
    if-eqz v0, :cond_5

    .line 74
    .line 75
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 76
    .line 77
    .line 78
    :cond_5
    iget v0, p0, Lf2/q;->c0:I

    .line 79
    .line 80
    iput v0, p0, Lf2/q;->b0:I

    .line 81
    .line 82
    :cond_6
    invoke-virtual {p0}, Lf2/q;->z()V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 86
    .line 87
    if-eqz v0, :cond_8

    .line 88
    .line 89
    iget-boolean v1, p0, Lf2/q;->a1:Z

    .line 90
    .line 91
    if-eqz v1, :cond_7

    .line 92
    .line 93
    new-instance v0, Lf2/q$b;

    .line 94
    .line 95
    invoke-direct {v0, p0}, Lf2/q$b;-><init>(Lf2/q;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_7
    invoke-virtual {v0}, Lf2/q$h;->a()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_8
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 107
    .line 108
    if-eqz v0, :cond_9

    .line 109
    .line 110
    iget-object v0, v0, Lf2/s;->c:Lf2/s$b;

    .line 111
    .line 112
    if-eqz v0, :cond_9

    .line 113
    .line 114
    iget v0, v0, Lf2/s$b;->n:I

    .line 115
    .line 116
    const/4 v1, 0x4

    .line 117
    if-ne v0, v1, :cond_9

    .line 118
    .line 119
    const/high16 v0, 0x3f800000    # 1.0f

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Lf2/q;->r(F)V

    .line 122
    .line 123
    .line 124
    const/4 v0, 0x0

    .line 125
    iput-object v0, p0, Lf2/q;->Y0:LA3/i;

    .line 126
    .line 127
    sget-object v0, Lf2/q$j;->SETUP:Lf2/q$j;

    .line 128
    .line 129
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 130
    .line 131
    .line 132
    sget-object v0, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 133
    .line 134
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 135
    .line 136
    .line 137
    :cond_9
    return-void
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lf2/q;->U:Lf2/s;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-boolean v3, v0, Lf2/q;->g0:Z

    .line 8
    .line 9
    if-nez v3, :cond_1

    .line 10
    .line 11
    :cond_0
    const/16 v16, 0x0

    .line 12
    .line 13
    goto/16 :goto_9

    .line 14
    .line 15
    :cond_1
    iget-object v5, v1, Lf2/s;->q:Lf2/y;

    .line 16
    .line 17
    const/4 v1, -0x1

    .line 18
    if-eqz v5, :cond_11

    .line 19
    .line 20
    iget-object v3, v5, Lf2/y;->a:Lf2/q;

    .line 21
    .line 22
    invoke-virtual {v3}, Lf2/q;->getCurrentState()I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    if-ne v7, v1, :cond_2

    .line 27
    .line 28
    goto/16 :goto_7

    .line 29
    .line 30
    :cond_2
    iget-object v4, v5, Lf2/y;->c:Ljava/util/HashSet;

    .line 31
    .line 32
    iget-object v6, v5, Lf2/y;->b:Ljava/util/ArrayList;

    .line 33
    .line 34
    if-nez v4, :cond_5

    .line 35
    .line 36
    new-instance v4, Ljava/util/HashSet;

    .line 37
    .line 38
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v4, v5, Lf2/y;->c:Ljava/util/HashSet;

    .line 42
    .line 43
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    :cond_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    if-eqz v8, :cond_5

    .line 52
    .line 53
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    check-cast v8, Lf2/x;

    .line 58
    .line 59
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    const/4 v10, 0x0

    .line 64
    :goto_0
    if-ge v10, v9, :cond_3

    .line 65
    .line 66
    invoke-virtual {v3, v10}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    invoke-virtual {v8, v11}, Lf2/x;->c(Landroid/view/View;)Z

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    if-eqz v12, :cond_4

    .line 75
    .line 76
    invoke-virtual {v11}, Landroid/view/View;->getId()I

    .line 77
    .line 78
    .line 79
    iget-object v12, v5, Lf2/y;->c:Ljava/util/HashSet;

    .line 80
    .line 81
    invoke-virtual {v12, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    :cond_4
    add-int/lit8 v10, v10, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_5
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 92
    .line 93
    .line 94
    move-result v11

    .line 95
    new-instance v12, Landroid/graphics/Rect;

    .line 96
    .line 97
    invoke-direct {v12}, Landroid/graphics/Rect;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 101
    .line 102
    .line 103
    move-result v13

    .line 104
    iget-object v4, v5, Lf2/y;->d:Ljava/util/ArrayList;

    .line 105
    .line 106
    const/4 v14, 0x1

    .line 107
    const/4 v15, 0x2

    .line 108
    if-eqz v4, :cond_9

    .line 109
    .line 110
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-nez v4, :cond_9

    .line 115
    .line 116
    iget-object v4, v5, Lf2/y;->d:Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    if-eqz v8, :cond_9

    .line 127
    .line 128
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    check-cast v8, Lf2/x$a;

    .line 133
    .line 134
    if-eq v13, v14, :cond_7

    .line 135
    .line 136
    if-eq v13, v15, :cond_6

    .line 137
    .line 138
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    const/16 v16, 0x0

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    iget-object v9, v8, Lf2/x$a;->c:Lf2/n;

    .line 145
    .line 146
    iget-object v9, v9, Lf2/n;->b:Landroid/view/View;

    .line 147
    .line 148
    const/16 v16, 0x0

    .line 149
    .line 150
    iget-object v2, v8, Lf2/x$a;->l:Landroid/graphics/Rect;

    .line 151
    .line 152
    invoke-virtual {v9, v2}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 153
    .line 154
    .line 155
    float-to-int v9, v10

    .line 156
    float-to-int v1, v11

    .line 157
    invoke-virtual {v2, v9, v1}, Landroid/graphics/Rect;->contains(II)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-nez v1, :cond_8

    .line 162
    .line 163
    iget-boolean v1, v8, Lf2/x$a;->h:Z

    .line 164
    .line 165
    if-nez v1, :cond_8

    .line 166
    .line 167
    invoke-virtual {v8}, Lf2/x$a;->b()V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_7
    const/16 v16, 0x0

    .line 172
    .line 173
    iget-boolean v1, v8, Lf2/x$a;->h:Z

    .line 174
    .line 175
    if-nez v1, :cond_8

    .line 176
    .line 177
    invoke-virtual {v8}, Lf2/x$a;->b()V

    .line 178
    .line 179
    .line 180
    :cond_8
    :goto_2
    const/4 v1, -0x1

    .line 181
    goto :goto_1

    .line 182
    :cond_9
    const/16 v16, 0x0

    .line 183
    .line 184
    if-eqz v13, :cond_a

    .line 185
    .line 186
    if-eq v13, v14, :cond_a

    .line 187
    .line 188
    goto :goto_8

    .line 189
    :cond_a
    iget-object v1, v3, Lf2/q;->U:Lf2/s;

    .line 190
    .line 191
    if-nez v1, :cond_b

    .line 192
    .line 193
    const/4 v1, 0x0

    .line 194
    :goto_3
    move-object v8, v1

    .line 195
    goto :goto_4

    .line 196
    :cond_b
    invoke-virtual {v1, v7}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    goto :goto_3

    .line 201
    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    :cond_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-eqz v2, :cond_12

    .line 210
    .line 211
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    move-object v4, v2

    .line 216
    check-cast v4, Lf2/x;

    .line 217
    .line 218
    iget v2, v4, Lf2/x;->b:I

    .line 219
    .line 220
    if-ne v2, v14, :cond_d

    .line 221
    .line 222
    if-nez v13, :cond_c

    .line 223
    .line 224
    goto :goto_5

    .line 225
    :cond_d
    if-ne v2, v15, :cond_e

    .line 226
    .line 227
    if-ne v13, v14, :cond_c

    .line 228
    .line 229
    goto :goto_5

    .line 230
    :cond_e
    const/4 v3, 0x3

    .line 231
    if-ne v2, v3, :cond_c

    .line 232
    .line 233
    if-nez v13, :cond_c

    .line 234
    .line 235
    :goto_5
    iget-object v2, v5, Lf2/y;->c:Ljava/util/HashSet;

    .line 236
    .line 237
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    :cond_f
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result v3

    .line 245
    if-eqz v3, :cond_c

    .line 246
    .line 247
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    check-cast v3, Landroid/view/View;

    .line 252
    .line 253
    invoke-virtual {v4, v3}, Lf2/x;->c(Landroid/view/View;)Z

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    if-nez v6, :cond_10

    .line 258
    .line 259
    goto :goto_6

    .line 260
    :cond_10
    invoke-virtual {v3, v12}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 261
    .line 262
    .line 263
    float-to-int v6, v10

    .line 264
    float-to-int v9, v11

    .line 265
    invoke-virtual {v12, v6, v9}, Landroid/graphics/Rect;->contains(II)Z

    .line 266
    .line 267
    .line 268
    move-result v6

    .line 269
    if-eqz v6, :cond_f

    .line 270
    .line 271
    iget-object v6, v5, Lf2/y;->a:Lf2/q;

    .line 272
    .line 273
    filled-new-array {v3}, [Landroid/view/View;

    .line 274
    .line 275
    .line 276
    move-result-object v9

    .line 277
    invoke-virtual/range {v4 .. v9}, Lf2/x;->a(Lf2/y;Lf2/q;ILandroidx/constraintlayout/widget/c;[Landroid/view/View;)V

    .line 278
    .line 279
    .line 280
    goto :goto_6

    .line 281
    :cond_11
    :goto_7
    const/16 v16, 0x0

    .line 282
    .line 283
    :cond_12
    :goto_8
    iget-object v1, v0, Lf2/q;->U:Lf2/s;

    .line 284
    .line 285
    iget-object v1, v1, Lf2/s;->c:Lf2/s$b;

    .line 286
    .line 287
    if-eqz v1, :cond_16

    .line 288
    .line 289
    iget-boolean v2, v1, Lf2/s$b;->o:Z

    .line 290
    .line 291
    if-nez v2, :cond_16

    .line 292
    .line 293
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    .line 294
    .line 295
    if-eqz v1, :cond_16

    .line 296
    .line 297
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getAction()I

    .line 298
    .line 299
    .line 300
    move-result v2

    .line 301
    if-nez v2, :cond_13

    .line 302
    .line 303
    new-instance v2, Landroid/graphics/RectF;

    .line 304
    .line 305
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v0, v2}, Lf2/v;->b(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    if-eqz v2, :cond_13

    .line 313
    .line 314
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 315
    .line 316
    .line 317
    move-result v3

    .line 318
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    invoke-virtual {v2, v3, v4}, Landroid/graphics/RectF;->contains(FF)Z

    .line 323
    .line 324
    .line 325
    move-result v2

    .line 326
    if-nez v2, :cond_13

    .line 327
    .line 328
    goto :goto_9

    .line 329
    :cond_13
    iget v1, v1, Lf2/v;->e:I

    .line 330
    .line 331
    const/4 v2, -0x1

    .line 332
    if-eq v1, v2, :cond_16

    .line 333
    .line 334
    iget-object v2, v0, Lf2/q;->f1:Landroid/view/View;

    .line 335
    .line 336
    if-eqz v2, :cond_14

    .line 337
    .line 338
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    if-eq v2, v1, :cond_15

    .line 343
    .line 344
    :cond_14
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    iput-object v1, v0, Lf2/q;->f1:Landroid/view/View;

    .line 349
    .line 350
    :cond_15
    iget-object v1, v0, Lf2/q;->f1:Landroid/view/View;

    .line 351
    .line 352
    if-eqz v1, :cond_16

    .line 353
    .line 354
    iget-object v2, v0, Lf2/q;->e1:Landroid/graphics/RectF;

    .line 355
    .line 356
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    int-to-float v1, v1

    .line 361
    iget-object v3, v0, Lf2/q;->f1:Landroid/view/View;

    .line 362
    .line 363
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 364
    .line 365
    .line 366
    move-result v3

    .line 367
    int-to-float v3, v3

    .line 368
    iget-object v4, v0, Lf2/q;->f1:Landroid/view/View;

    .line 369
    .line 370
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 371
    .line 372
    .line 373
    move-result v4

    .line 374
    int-to-float v4, v4

    .line 375
    iget-object v5, v0, Lf2/q;->f1:Landroid/view/View;

    .line 376
    .line 377
    invoke-virtual {v5}, Landroid/view/View;->getBottom()I

    .line 378
    .line 379
    .line 380
    move-result v5

    .line 381
    int-to-float v5, v5

    .line 382
    invoke-virtual {v2, v1, v3, v4, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 383
    .line 384
    .line 385
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 390
    .line 391
    .line 392
    move-result v3

    .line 393
    invoke-virtual {v2, v1, v3}, Landroid/graphics/RectF;->contains(FF)Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    if-eqz v1, :cond_16

    .line 398
    .line 399
    iget-object v1, v0, Lf2/q;->f1:Landroid/view/View;

    .line 400
    .line 401
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 402
    .line 403
    .line 404
    move-result v1

    .line 405
    int-to-float v1, v1

    .line 406
    iget-object v2, v0, Lf2/q;->f1:Landroid/view/View;

    .line 407
    .line 408
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 409
    .line 410
    .line 411
    move-result v2

    .line 412
    int-to-float v2, v2

    .line 413
    iget-object v3, v0, Lf2/q;->f1:Landroid/view/View;

    .line 414
    .line 415
    move-object/from16 v4, p1

    .line 416
    .line 417
    invoke-virtual {v0, v1, v2, v3, v4}, Lf2/q;->x(FFLandroid/view/View;Landroid/view/MotionEvent;)Z

    .line 418
    .line 419
    .line 420
    move-result v1

    .line 421
    if-nez v1, :cond_16

    .line 422
    .line 423
    invoke-virtual/range {p0 .. p1}, Lf2/q;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 424
    .line 425
    .line 426
    move-result v0

    .line 427
    return v0

    .line 428
    :cond_16
    :goto_9
    return v16
.end method

.method public final onLayout(ZIIII)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lf2/q;->W0:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iget-object v2, p0, Lf2/q;->U:Lf2/s;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    invoke-super/range {p0 .. p5}, Landroidx/constraintlayout/widget/ConstraintLayout;->onLayout(ZIIII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    iput-boolean v1, p0, Lf2/q;->W0:Z

    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object p1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sub-int/2addr p4, p2

    .line 19
    sub-int/2addr p5, p3

    .line 20
    :try_start_1
    iget p1, p0, Lf2/q;->x0:I

    .line 21
    .line 22
    if-ne p1, p4, :cond_1

    .line 23
    .line 24
    iget p1, p0, Lf2/q;->y0:I

    .line 25
    .line 26
    if-eq p1, p5, :cond_2

    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Lf2/q;->B()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lf2/q;->t(Z)V

    .line 32
    .line 33
    .line 34
    :cond_2
    iput p4, p0, Lf2/q;->x0:I

    .line 35
    .line 36
    iput p5, p0, Lf2/q;->y0:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    iput-boolean v1, p0, Lf2/q;->W0:Z

    .line 39
    .line 40
    return-void

    .line 41
    :goto_0
    iput-boolean v1, p0, Lf2/q;->W0:Z

    .line 42
    .line 43
    throw p1
.end method

.method public final onMeasure(II)V
    .locals 17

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
    iget-object v3, v0, Lf2/q;->U:Lf2/s;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    invoke-super/range {p0 .. p2}, Landroidx/constraintlayout/widget/ConstraintLayout;->onMeasure(II)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget v3, v0, Lf2/q;->e0:I

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    const/4 v5, 0x0

    .line 19
    if-ne v3, v1, :cond_2

    .line 20
    .line 21
    iget v3, v0, Lf2/q;->f0:I

    .line 22
    .line 23
    if-eq v3, v2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move v3, v5

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    :goto_0
    move v3, v4

    .line 29
    :goto_1
    iget-boolean v6, v0, Lf2/q;->d1:Z

    .line 30
    .line 31
    if-eqz v6, :cond_3

    .line 32
    .line 33
    iput-boolean v5, v0, Lf2/q;->d1:Z

    .line 34
    .line 35
    invoke-virtual {v0}, Lf2/q;->z()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lf2/q;->A()V

    .line 39
    .line 40
    .line 41
    move v3, v4

    .line 42
    :cond_3
    iget-boolean v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->h:Z

    .line 43
    .line 44
    if-eqz v6, :cond_4

    .line 45
    .line 46
    move v3, v4

    .line 47
    :cond_4
    iput v1, v0, Lf2/q;->e0:I

    .line 48
    .line 49
    iput v2, v0, Lf2/q;->f0:I

    .line 50
    .line 51
    iget-object v6, v0, Lf2/q;->U:Lf2/s;

    .line 52
    .line 53
    invoke-virtual {v6}, Lf2/s;->g()I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    iget-object v7, v0, Lf2/q;->U:Lf2/s;

    .line 58
    .line 59
    iget-object v7, v7, Lf2/s;->c:Lf2/s$b;

    .line 60
    .line 61
    const/4 v8, -0x1

    .line 62
    if-nez v7, :cond_5

    .line 63
    .line 64
    move v7, v8

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    iget v7, v7, Lf2/s$b;->c:I

    .line 67
    .line 68
    :goto_2
    iget-object v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->c:Lc2/f;

    .line 69
    .line 70
    iget-object v10, v0, Lf2/q;->c1:Lf2/q$f;

    .line 71
    .line 72
    if-nez v3, :cond_6

    .line 73
    .line 74
    iget v11, v10, Lf2/q$f;->e:I

    .line 75
    .line 76
    if-ne v6, v11, :cond_6

    .line 77
    .line 78
    iget v11, v10, Lf2/q$f;->f:I

    .line 79
    .line 80
    if-eq v7, v11, :cond_7

    .line 81
    .line 82
    :cond_6
    iget v11, v0, Lf2/q;->b0:I

    .line 83
    .line 84
    if-eq v11, v8, :cond_7

    .line 85
    .line 86
    invoke-super/range {p0 .. p2}, Landroidx/constraintlayout/widget/ConstraintLayout;->onMeasure(II)V

    .line 87
    .line 88
    .line 89
    iget-object v1, v0, Lf2/q;->U:Lf2/s;

    .line 90
    .line 91
    invoke-virtual {v1, v6}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object v2, v0, Lf2/q;->U:Lf2/s;

    .line 96
    .line 97
    invoke-virtual {v2, v7}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v10, v1, v2}, Lf2/q$f;->e(Landroidx/constraintlayout/widget/c;Landroidx/constraintlayout/widget/c;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v10}, Lf2/q$f;->f()V

    .line 105
    .line 106
    .line 107
    iput v6, v10, Lf2/q$f;->e:I

    .line 108
    .line 109
    iput v7, v10, Lf2/q$f;->f:I

    .line 110
    .line 111
    move v1, v5

    .line 112
    goto :goto_3

    .line 113
    :cond_7
    if-eqz v3, :cond_8

    .line 114
    .line 115
    invoke-super/range {p0 .. p2}, Landroidx/constraintlayout/widget/ConstraintLayout;->onMeasure(II)V

    .line 116
    .line 117
    .line 118
    :cond_8
    move v1, v4

    .line 119
    :goto_3
    iget-boolean v2, v0, Lf2/q;->N0:Z

    .line 120
    .line 121
    if-nez v2, :cond_9

    .line 122
    .line 123
    if-eqz v1, :cond_e

    .line 124
    .line 125
    :cond_9
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    add-int/2addr v2, v1

    .line 134
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    add-int/2addr v3, v1

    .line 143
    invoke-virtual {v9}, Lc2/e;->v()I

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    add-int/2addr v1, v3

    .line 148
    invoke-virtual {v9}, Lc2/e;->p()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    add-int/2addr v3, v2

    .line 153
    iget v2, v0, Lf2/q;->S0:I

    .line 154
    .line 155
    const/high16 v6, -0x80000000

    .line 156
    .line 157
    if-eq v2, v6, :cond_a

    .line 158
    .line 159
    if-nez v2, :cond_b

    .line 160
    .line 161
    :cond_a
    iget v1, v0, Lf2/q;->O0:I

    .line 162
    .line 163
    int-to-float v2, v1

    .line 164
    iget v7, v0, Lf2/q;->U0:F

    .line 165
    .line 166
    iget v8, v0, Lf2/q;->Q0:I

    .line 167
    .line 168
    sub-int/2addr v8, v1

    .line 169
    int-to-float v1, v8

    .line 170
    mul-float/2addr v7, v1

    .line 171
    add-float/2addr v7, v2

    .line 172
    float-to-int v1, v7

    .line 173
    invoke-virtual {v0}, Lf2/q;->requestLayout()V

    .line 174
    .line 175
    .line 176
    :cond_b
    iget v2, v0, Lf2/q;->T0:I

    .line 177
    .line 178
    if-eq v2, v6, :cond_c

    .line 179
    .line 180
    if-nez v2, :cond_d

    .line 181
    .line 182
    :cond_c
    iget v2, v0, Lf2/q;->P0:I

    .line 183
    .line 184
    int-to-float v3, v2

    .line 185
    iget v6, v0, Lf2/q;->U0:F

    .line 186
    .line 187
    iget v7, v0, Lf2/q;->R0:I

    .line 188
    .line 189
    sub-int/2addr v7, v2

    .line 190
    int-to-float v2, v7

    .line 191
    mul-float/2addr v6, v2

    .line 192
    add-float/2addr v6, v3

    .line 193
    float-to-int v3, v6

    .line 194
    invoke-virtual {v0}, Lf2/q;->requestLayout()V

    .line 195
    .line 196
    .line 197
    :cond_d
    invoke-virtual {v0, v1, v3}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 198
    .line 199
    .line 200
    :cond_e
    iget v1, v0, Lf2/q;->n0:F

    .line 201
    .line 202
    iget v2, v0, Lf2/q;->l0:F

    .line 203
    .line 204
    sub-float/2addr v1, v2

    .line 205
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 210
    .line 211
    .line 212
    move-result-wide v2

    .line 213
    iget-object v6, v0, Lf2/q;->V:Lf2/p;

    .line 214
    .line 215
    instance-of v7, v6, Le2/b;

    .line 216
    .line 217
    const v8, 0x3089705f    # 1.0E-9f

    .line 218
    .line 219
    .line 220
    const/4 v9, 0x0

    .line 221
    if-nez v7, :cond_f

    .line 222
    .line 223
    iget-wide v10, v0, Lf2/q;->m0:J

    .line 224
    .line 225
    sub-long v10, v2, v10

    .line 226
    .line 227
    long-to-float v7, v10

    .line 228
    mul-float/2addr v7, v1

    .line 229
    mul-float/2addr v7, v8

    .line 230
    iget v10, v0, Lf2/q;->j0:F

    .line 231
    .line 232
    div-float/2addr v7, v10

    .line 233
    goto :goto_4

    .line 234
    :cond_f
    move v7, v9

    .line 235
    :goto_4
    iget v10, v0, Lf2/q;->l0:F

    .line 236
    .line 237
    add-float/2addr v10, v7

    .line 238
    iget-boolean v7, v0, Lf2/q;->o0:Z

    .line 239
    .line 240
    if-eqz v7, :cond_10

    .line 241
    .line 242
    iget v10, v0, Lf2/q;->n0:F

    .line 243
    .line 244
    :cond_10
    cmpl-float v7, v1, v9

    .line 245
    .line 246
    if-lez v7, :cond_11

    .line 247
    .line 248
    iget v11, v0, Lf2/q;->n0:F

    .line 249
    .line 250
    cmpl-float v11, v10, v11

    .line 251
    .line 252
    if-gez v11, :cond_12

    .line 253
    .line 254
    :cond_11
    cmpg-float v11, v1, v9

    .line 255
    .line 256
    if-gtz v11, :cond_13

    .line 257
    .line 258
    iget v11, v0, Lf2/q;->n0:F

    .line 259
    .line 260
    cmpg-float v11, v10, v11

    .line 261
    .line 262
    if-gtz v11, :cond_13

    .line 263
    .line 264
    :cond_12
    iget v10, v0, Lf2/q;->n0:F

    .line 265
    .line 266
    goto :goto_5

    .line 267
    :cond_13
    move v4, v5

    .line 268
    :goto_5
    if-eqz v6, :cond_15

    .line 269
    .line 270
    if-nez v4, :cond_15

    .line 271
    .line 272
    iget-boolean v4, v0, Lf2/q;->t0:Z

    .line 273
    .line 274
    if-eqz v4, :cond_14

    .line 275
    .line 276
    iget-wide v10, v0, Lf2/q;->i0:J

    .line 277
    .line 278
    sub-long/2addr v2, v10

    .line 279
    long-to-float v2, v2

    .line 280
    mul-float/2addr v2, v8

    .line 281
    invoke-interface {v6, v2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 282
    .line 283
    .line 284
    move-result v10

    .line 285
    goto :goto_6

    .line 286
    :cond_14
    invoke-interface {v6, v10}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 287
    .line 288
    .line 289
    move-result v10

    .line 290
    :cond_15
    :goto_6
    if-lez v7, :cond_16

    .line 291
    .line 292
    iget v2, v0, Lf2/q;->n0:F

    .line 293
    .line 294
    cmpl-float v2, v10, v2

    .line 295
    .line 296
    if-gez v2, :cond_17

    .line 297
    .line 298
    :cond_16
    cmpg-float v1, v1, v9

    .line 299
    .line 300
    if-gtz v1, :cond_18

    .line 301
    .line 302
    iget v1, v0, Lf2/q;->n0:F

    .line 303
    .line 304
    cmpg-float v1, v10, v1

    .line 305
    .line 306
    if-gtz v1, :cond_18

    .line 307
    .line 308
    :cond_17
    iget v10, v0, Lf2/q;->n0:F

    .line 309
    .line 310
    :cond_18
    iput v10, v0, Lf2/q;->U0:F

    .line 311
    .line 312
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 317
    .line 318
    .line 319
    move-result-wide v13

    .line 320
    iget-object v2, v0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    .line 321
    .line 322
    if-nez v2, :cond_19

    .line 323
    .line 324
    :goto_7
    move v12, v10

    .line 325
    goto :goto_8

    .line 326
    :cond_19
    invoke-interface {v2, v10}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 327
    .line 328
    .line 329
    move-result v10

    .line 330
    goto :goto_7

    .line 331
    :goto_8
    if-ge v5, v1, :cond_1b

    .line 332
    .line 333
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    iget-object v3, v0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 338
    .line 339
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    move-object v11, v3

    .line 344
    check-cast v11, Lf2/n;

    .line 345
    .line 346
    if-eqz v11, :cond_1a

    .line 347
    .line 348
    iget-object v15, v0, Lf2/q;->V0:LM0/k;

    .line 349
    .line 350
    move-object/from16 v16, v2

    .line 351
    .line 352
    invoke-virtual/range {v11 .. v16}, Lf2/n;->d(FJLM0/k;Landroid/view/View;)Z

    .line 353
    .line 354
    .line 355
    :cond_1a
    add-int/lit8 v5, v5, 0x1

    .line 356
    .line 357
    goto :goto_8

    .line 358
    :cond_1b
    iget-boolean v1, v0, Lf2/q;->N0:Z

    .line 359
    .line 360
    if-eqz v1, :cond_1c

    .line 361
    .line 362
    invoke-virtual {v0}, Lf2/q;->requestLayout()V

    .line 363
    .line 364
    .line 365
    :cond_1c
    return-void
.end method

.method public final onNestedFling(Landroid/view/View;FFZ)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final onNestedPreFling(Landroid/view/View;FF)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final onRtlPropertiesChanged(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->f()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    iput-boolean p0, p1, Lf2/s;->p:Z

    .line 10
    .line 11
    iget-object p1, p1, Lf2/s;->c:Lf2/s$b;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p1, Lf2/s$b;->l:Lf2/v;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Lf2/v;->c(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lf2/q;->U:Lf2/s;

    .line 6
    .line 7
    if-eqz v2, :cond_63

    .line 8
    .line 9
    iget-boolean v3, v0, Lf2/q;->g0:Z

    .line 10
    .line 11
    if-eqz v3, :cond_63

    .line 12
    .line 13
    invoke-virtual {v2}, Lf2/s;->n()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_63

    .line 18
    .line 19
    iget-object v2, v0, Lf2/q;->U:Lf2/s;

    .line 20
    .line 21
    iget-object v3, v2, Lf2/s;->c:Lf2/s$b;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    iget-boolean v3, v3, Lf2/s$b;->o:Z

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_0
    invoke-virtual {v0}, Lf2/q;->getCurrentState()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    new-instance v4, Landroid/graphics/RectF;

    .line 39
    .line 40
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 41
    .line 42
    .line 43
    iget-object v5, v2, Lf2/s;->o:Lf2/q$g;

    .line 44
    .line 45
    iget-object v6, v2, Lf2/s;->a:Lf2/q;

    .line 46
    .line 47
    if-nez v5, :cond_1

    .line 48
    .line 49
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sget-object v5, Lf2/q$g;->b:Lf2/q$g;

    .line 53
    .line 54
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    iput-object v7, v5, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 59
    .line 60
    iput-object v5, v2, Lf2/s;->o:Lf2/q$g;

    .line 61
    .line 62
    :cond_1
    iget-object v5, v2, Lf2/s;->o:Lf2/q$g;

    .line 63
    .line 64
    iget-object v5, v5, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 65
    .line 66
    if-eqz v5, :cond_2

    .line 67
    .line 68
    invoke-virtual {v5, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    const/4 v8, 0x2

    .line 72
    const/4 v10, -0x1

    .line 73
    if-eq v3, v10, :cond_19

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 76
    .line 77
    .line 78
    move-result v12

    .line 79
    if-eqz v12, :cond_16

    .line 80
    .line 81
    if-eq v12, v8, :cond_3

    .line 82
    .line 83
    goto/16 :goto_b

    .line 84
    .line 85
    :cond_3
    iget-boolean v12, v2, Lf2/s;->m:Z

    .line 86
    .line 87
    if-eqz v12, :cond_4

    .line 88
    .line 89
    goto/16 :goto_b

    .line 90
    .line 91
    :cond_4
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 92
    .line 93
    .line 94
    move-result v12

    .line 95
    iget v13, v2, Lf2/s;->s:F

    .line 96
    .line 97
    sub-float/2addr v12, v13

    .line 98
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 99
    .line 100
    .line 101
    move-result v13

    .line 102
    iget v14, v2, Lf2/s;->r:F

    .line 103
    .line 104
    sub-float/2addr v13, v14

    .line 105
    float-to-double v14, v13

    .line 106
    const-wide/16 v16, 0x0

    .line 107
    .line 108
    cmpl-double v14, v14, v16

    .line 109
    .line 110
    if-nez v14, :cond_5

    .line 111
    .line 112
    float-to-double v14, v12

    .line 113
    cmpl-double v14, v14, v16

    .line 114
    .line 115
    if-eqz v14, :cond_61

    .line 116
    .line 117
    :cond_5
    iget-object v14, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 118
    .line 119
    if-nez v14, :cond_6

    .line 120
    .line 121
    goto/16 :goto_2e

    .line 122
    .line 123
    :cond_6
    if-eq v3, v10, :cond_14

    .line 124
    .line 125
    iget-object v15, v2, Lf2/s;->b:Lg2/f;

    .line 126
    .line 127
    if-eqz v15, :cond_7

    .line 128
    .line 129
    invoke-virtual {v15, v3}, Lg2/f;->a(I)I

    .line 130
    .line 131
    .line 132
    move-result v15

    .line 133
    if-eq v15, v10, :cond_7

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_7
    move v15, v3

    .line 137
    :goto_0
    new-instance v5, Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 140
    .line 141
    .line 142
    iget-object v10, v2, Lf2/s;->d:Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v18

    .line 152
    if-eqz v18, :cond_a

    .line 153
    .line 154
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v18

    .line 158
    move-object/from16 v8, v18

    .line 159
    .line 160
    check-cast v8, Lf2/s$b;

    .line 161
    .line 162
    iget v7, v8, Lf2/s$b;->d:I

    .line 163
    .line 164
    if-eq v7, v15, :cond_8

    .line 165
    .line 166
    iget v7, v8, Lf2/s$b;->c:I

    .line 167
    .line 168
    if-ne v7, v15, :cond_9

    .line 169
    .line 170
    :cond_8
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    :cond_9
    const/4 v8, 0x2

    .line 174
    goto :goto_1

    .line 175
    :cond_a
    new-instance v7, Landroid/graphics/RectF;

    .line 176
    .line 177
    invoke-direct {v7}, Landroid/graphics/RectF;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    const/4 v8, 0x0

    .line 185
    const/4 v10, 0x0

    .line 186
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 187
    .line 188
    .line 189
    move-result v15

    .line 190
    if-eqz v15, :cond_13

    .line 191
    .line 192
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v15

    .line 196
    check-cast v15, Lf2/s$b;

    .line 197
    .line 198
    iget-boolean v9, v15, Lf2/s$b;->o:Z

    .line 199
    .line 200
    if-eqz v9, :cond_b

    .line 201
    .line 202
    move-object/from16 v21, v5

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_b
    iget-object v9, v15, Lf2/s$b;->l:Lf2/v;

    .line 206
    .line 207
    if-eqz v9, :cond_11

    .line 208
    .line 209
    iget-boolean v11, v2, Lf2/s;->p:Z

    .line 210
    .line 211
    invoke-virtual {v9, v11}, Lf2/v;->c(Z)V

    .line 212
    .line 213
    .line 214
    iget-object v9, v15, Lf2/s$b;->l:Lf2/v;

    .line 215
    .line 216
    invoke-virtual {v9, v6, v7}, Lf2/v;->b(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 217
    .line 218
    .line 219
    move-result-object v9

    .line 220
    if-eqz v9, :cond_c

    .line 221
    .line 222
    invoke-virtual {v14}, Landroid/view/MotionEvent;->getX()F

    .line 223
    .line 224
    .line 225
    move-result v11

    .line 226
    move-object/from16 v21, v5

    .line 227
    .line 228
    invoke-virtual {v14}, Landroid/view/MotionEvent;->getY()F

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    invoke-virtual {v9, v11, v5}, Landroid/graphics/RectF;->contains(FF)Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    if-nez v5, :cond_d

    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_c
    move-object/from16 v21, v5

    .line 240
    .line 241
    :cond_d
    iget-object v5, v15, Lf2/s$b;->l:Lf2/v;

    .line 242
    .line 243
    invoke-virtual {v5, v6, v7}, Lf2/v;->a(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    if-eqz v5, :cond_e

    .line 248
    .line 249
    invoke-virtual {v14}, Landroid/view/MotionEvent;->getX()F

    .line 250
    .line 251
    .line 252
    move-result v9

    .line 253
    invoke-virtual {v14}, Landroid/view/MotionEvent;->getY()F

    .line 254
    .line 255
    .line 256
    move-result v11

    .line 257
    invoke-virtual {v5, v9, v11}, Landroid/graphics/RectF;->contains(FF)Z

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    if-nez v5, :cond_e

    .line 262
    .line 263
    :goto_3
    move-object/from16 v5, v21

    .line 264
    .line 265
    goto :goto_2

    .line 266
    :cond_e
    iget-object v5, v15, Lf2/s$b;->l:Lf2/v;

    .line 267
    .line 268
    iget v9, v5, Lf2/v;->k:F

    .line 269
    .line 270
    mul-float/2addr v9, v13

    .line 271
    iget v11, v5, Lf2/v;->l:F

    .line 272
    .line 273
    mul-float/2addr v11, v12

    .line 274
    add-float/2addr v11, v9

    .line 275
    iget-boolean v5, v5, Lf2/v;->j:Z

    .line 276
    .line 277
    if-eqz v5, :cond_f

    .line 278
    .line 279
    invoke-virtual {v14}, Landroid/view/MotionEvent;->getX()F

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    iget-object v9, v15, Lf2/s$b;->l:Lf2/v;

    .line 284
    .line 285
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    const/high16 v9, 0x3f000000    # 0.5f

    .line 289
    .line 290
    sub-float/2addr v5, v9

    .line 291
    invoke-virtual {v14}, Landroid/view/MotionEvent;->getY()F

    .line 292
    .line 293
    .line 294
    move-result v11

    .line 295
    move/from16 v22, v9

    .line 296
    .line 297
    iget-object v9, v15, Lf2/s$b;->l:Lf2/v;

    .line 298
    .line 299
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    sub-float v11, v11, v22

    .line 303
    .line 304
    add-float v9, v13, v5

    .line 305
    .line 306
    move-object/from16 v22, v7

    .line 307
    .line 308
    add-float v7, v12, v11

    .line 309
    .line 310
    move/from16 v23, v8

    .line 311
    .line 312
    float-to-double v7, v7

    .line 313
    move-object/from16 v24, v10

    .line 314
    .line 315
    float-to-double v9, v9

    .line 316
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->atan2(DD)D

    .line 317
    .line 318
    .line 319
    move-result-wide v7

    .line 320
    float-to-double v9, v5

    .line 321
    move-wide/from16 v25, v7

    .line 322
    .line 323
    float-to-double v7, v11

    .line 324
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->atan2(DD)D

    .line 325
    .line 326
    .line 327
    move-result-wide v7

    .line 328
    sub-double v7, v25, v7

    .line 329
    .line 330
    double-to-float v5, v7

    .line 331
    const/high16 v7, 0x41200000    # 10.0f

    .line 332
    .line 333
    mul-float v11, v5, v7

    .line 334
    .line 335
    goto :goto_4

    .line 336
    :cond_f
    move-object/from16 v22, v7

    .line 337
    .line 338
    move/from16 v23, v8

    .line 339
    .line 340
    move-object/from16 v24, v10

    .line 341
    .line 342
    :goto_4
    iget v5, v15, Lf2/s$b;->c:I

    .line 343
    .line 344
    if-ne v5, v3, :cond_10

    .line 345
    .line 346
    const/high16 v5, -0x40800000    # -1.0f

    .line 347
    .line 348
    :goto_5
    mul-float/2addr v11, v5

    .line 349
    goto :goto_6

    .line 350
    :cond_10
    const v5, 0x3f8ccccd    # 1.1f

    .line 351
    .line 352
    .line 353
    goto :goto_5

    .line 354
    :goto_6
    cmpl-float v5, v11, v23

    .line 355
    .line 356
    if-lez v5, :cond_12

    .line 357
    .line 358
    move v8, v11

    .line 359
    move-object v10, v15

    .line 360
    goto :goto_7

    .line 361
    :cond_11
    move-object/from16 v21, v5

    .line 362
    .line 363
    move-object/from16 v22, v7

    .line 364
    .line 365
    move/from16 v23, v8

    .line 366
    .line 367
    move-object/from16 v24, v10

    .line 368
    .line 369
    :cond_12
    move/from16 v8, v23

    .line 370
    .line 371
    move-object/from16 v10, v24

    .line 372
    .line 373
    :goto_7
    move-object/from16 v5, v21

    .line 374
    .line 375
    move-object/from16 v7, v22

    .line 376
    .line 377
    goto/16 :goto_2

    .line 378
    .line 379
    :cond_13
    move-object/from16 v24, v10

    .line 380
    .line 381
    goto :goto_8

    .line 382
    :cond_14
    iget-object v10, v2, Lf2/s;->c:Lf2/s$b;

    .line 383
    .line 384
    :goto_8
    if-eqz v10, :cond_19

    .line 385
    .line 386
    invoke-virtual {v0, v10}, Lf2/q;->setTransition(Lf2/s$b;)V

    .line 387
    .line 388
    .line 389
    iget-object v3, v2, Lf2/s;->c:Lf2/s$b;

    .line 390
    .line 391
    iget-object v3, v3, Lf2/s$b;->l:Lf2/v;

    .line 392
    .line 393
    invoke-virtual {v3, v6, v4}, Lf2/v;->b(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    if-eqz v3, :cond_15

    .line 398
    .line 399
    iget-object v4, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 400
    .line 401
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getX()F

    .line 402
    .line 403
    .line 404
    move-result v4

    .line 405
    iget-object v5, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 406
    .line 407
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getY()F

    .line 408
    .line 409
    .line 410
    move-result v5

    .line 411
    invoke-virtual {v3, v4, v5}, Landroid/graphics/RectF;->contains(FF)Z

    .line 412
    .line 413
    .line 414
    move-result v3

    .line 415
    if-nez v3, :cond_15

    .line 416
    .line 417
    const/4 v3, 0x1

    .line 418
    goto :goto_9

    .line 419
    :cond_15
    const/4 v3, 0x0

    .line 420
    :goto_9
    iput-boolean v3, v2, Lf2/s;->n:Z

    .line 421
    .line 422
    iget-object v3, v2, Lf2/s;->c:Lf2/s$b;

    .line 423
    .line 424
    iget-object v3, v3, Lf2/s$b;->l:Lf2/v;

    .line 425
    .line 426
    iget v4, v2, Lf2/s;->r:F

    .line 427
    .line 428
    iget v5, v2, Lf2/s;->s:F

    .line 429
    .line 430
    iput v4, v3, Lf2/v;->p:F

    .line 431
    .line 432
    iput v5, v3, Lf2/v;->q:F

    .line 433
    .line 434
    const/4 v5, 0x0

    .line 435
    iput-boolean v5, v3, Lf2/v;->m:Z

    .line 436
    .line 437
    goto :goto_b

    .line 438
    :cond_16
    const/4 v5, 0x0

    .line 439
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 440
    .line 441
    .line 442
    move-result v3

    .line 443
    iput v3, v2, Lf2/s;->r:F

    .line 444
    .line 445
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    iput v3, v2, Lf2/s;->s:F

    .line 450
    .line 451
    iput-object v1, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 452
    .line 453
    iput-boolean v5, v2, Lf2/s;->m:Z

    .line 454
    .line 455
    iget-object v1, v2, Lf2/s;->c:Lf2/s$b;

    .line 456
    .line 457
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    .line 458
    .line 459
    if-eqz v1, :cond_61

    .line 460
    .line 461
    invoke-virtual {v1, v6, v4}, Lf2/v;->a(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    if-eqz v1, :cond_17

    .line 466
    .line 467
    iget-object v3, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 468
    .line 469
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getX()F

    .line 470
    .line 471
    .line 472
    move-result v3

    .line 473
    iget-object v5, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 474
    .line 475
    invoke-virtual {v5}, Landroid/view/MotionEvent;->getY()F

    .line 476
    .line 477
    .line 478
    move-result v5

    .line 479
    invoke-virtual {v1, v3, v5}, Landroid/graphics/RectF;->contains(FF)Z

    .line 480
    .line 481
    .line 482
    move-result v1

    .line 483
    if-nez v1, :cond_17

    .line 484
    .line 485
    const/4 v1, 0x0

    .line 486
    iput-object v1, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 487
    .line 488
    const/4 v1, 0x1

    .line 489
    iput-boolean v1, v2, Lf2/s;->m:Z

    .line 490
    .line 491
    goto/16 :goto_2e

    .line 492
    .line 493
    :cond_17
    iget-object v1, v2, Lf2/s;->c:Lf2/s$b;

    .line 494
    .line 495
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    .line 496
    .line 497
    invoke-virtual {v1, v6, v4}, Lf2/v;->b(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    if-eqz v1, :cond_18

    .line 502
    .line 503
    iget-object v3, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 504
    .line 505
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getX()F

    .line 506
    .line 507
    .line 508
    move-result v3

    .line 509
    iget-object v4, v2, Lf2/s;->l:Landroid/view/MotionEvent;

    .line 510
    .line 511
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getY()F

    .line 512
    .line 513
    .line 514
    move-result v4

    .line 515
    invoke-virtual {v1, v3, v4}, Landroid/graphics/RectF;->contains(FF)Z

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    if-nez v1, :cond_18

    .line 520
    .line 521
    const/4 v1, 0x1

    .line 522
    iput-boolean v1, v2, Lf2/s;->n:Z

    .line 523
    .line 524
    goto :goto_a

    .line 525
    :cond_18
    const/4 v5, 0x0

    .line 526
    iput-boolean v5, v2, Lf2/s;->n:Z

    .line 527
    .line 528
    :goto_a
    iget-object v1, v2, Lf2/s;->c:Lf2/s$b;

    .line 529
    .line 530
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    .line 531
    .line 532
    iget v3, v2, Lf2/s;->r:F

    .line 533
    .line 534
    iget v2, v2, Lf2/s;->s:F

    .line 535
    .line 536
    iput v3, v1, Lf2/v;->p:F

    .line 537
    .line 538
    iput v2, v1, Lf2/v;->q:F

    .line 539
    .line 540
    goto/16 :goto_2e

    .line 541
    .line 542
    :cond_19
    :goto_b
    iget-boolean v3, v2, Lf2/s;->m:Z

    .line 543
    .line 544
    if-eqz v3, :cond_1a

    .line 545
    .line 546
    goto/16 :goto_2e

    .line 547
    .line 548
    :cond_1a
    iget-object v3, v2, Lf2/s;->c:Lf2/s$b;

    .line 549
    .line 550
    if-eqz v3, :cond_5f

    .line 551
    .line 552
    iget-object v3, v3, Lf2/s$b;->l:Lf2/v;

    .line 553
    .line 554
    if-eqz v3, :cond_5f

    .line 555
    .line 556
    iget-boolean v4, v2, Lf2/s;->n:Z

    .line 557
    .line 558
    if-nez v4, :cond_5f

    .line 559
    .line 560
    iget-object v4, v2, Lf2/s;->o:Lf2/q$g;

    .line 561
    .line 562
    iget-boolean v5, v3, Lf2/v;->j:Z

    .line 563
    .line 564
    iget-object v6, v3, Lf2/v;->n:[F

    .line 565
    .line 566
    const-wide/high16 v21, 0x3fe0000000000000L    # 0.5

    .line 567
    .line 568
    iget-object v8, v3, Lf2/v;->r:Lf2/q;

    .line 569
    .line 570
    if-eqz v5, :cond_3d

    .line 571
    .line 572
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 573
    .line 574
    if-eqz v5, :cond_1b

    .line 575
    .line 576
    invoke-virtual {v5, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 577
    .line 578
    .line 579
    :cond_1b
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 580
    .line 581
    .line 582
    move-result v5

    .line 583
    if-eqz v5, :cond_3c

    .line 584
    .line 585
    const/high16 v23, 0x40400000    # 3.0f

    .line 586
    .line 587
    iget-object v10, v3, Lf2/v;->o:[I

    .line 588
    .line 589
    const/high16 v24, 0x43b40000    # 360.0f

    .line 590
    .line 591
    const/high16 v25, 0x40000000    # 2.0f

    .line 592
    .line 593
    const/4 v11, 0x1

    .line 594
    const-wide v26, 0x3f847ae147ae147bL    # 0.01

    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    if-eq v5, v11, :cond_2c

    .line 600
    .line 601
    const/4 v11, 0x2

    .line 602
    if-eq v5, v11, :cond_1c

    .line 603
    .line 604
    goto/16 :goto_2c

    .line 605
    .line 606
    :cond_1c
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 607
    .line 608
    .line 609
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 610
    .line 611
    .line 612
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 613
    .line 614
    .line 615
    move-result v5

    .line 616
    int-to-float v5, v5

    .line 617
    div-float v5, v5, v25

    .line 618
    .line 619
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 620
    .line 621
    .line 622
    move-result v9

    .line 623
    int-to-float v9, v9

    .line 624
    div-float v9, v9, v25

    .line 625
    .line 626
    iget v11, v3, Lf2/v;->i:I

    .line 627
    .line 628
    const/4 v12, -0x1

    .line 629
    if-eq v11, v12, :cond_1d

    .line 630
    .line 631
    invoke-virtual {v8, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 632
    .line 633
    .line 634
    move-result-object v5

    .line 635
    invoke-virtual {v8, v10}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 636
    .line 637
    .line 638
    const/16 v20, 0x0

    .line 639
    .line 640
    aget v9, v10, v20

    .line 641
    .line 642
    int-to-float v9, v9

    .line 643
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 644
    .line 645
    .line 646
    move-result v11

    .line 647
    invoke-virtual {v5}, Landroid/view/View;->getRight()I

    .line 648
    .line 649
    .line 650
    move-result v12

    .line 651
    add-int/2addr v12, v11

    .line 652
    int-to-float v11, v12

    .line 653
    div-float v11, v11, v25

    .line 654
    .line 655
    add-float/2addr v9, v11

    .line 656
    const/16 v18, 0x1

    .line 657
    .line 658
    aget v10, v10, v18

    .line 659
    .line 660
    int-to-float v10, v10

    .line 661
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 662
    .line 663
    .line 664
    move-result v11

    .line 665
    invoke-virtual {v5}, Landroid/view/View;->getBottom()I

    .line 666
    .line 667
    .line 668
    move-result v5

    .line 669
    add-int/2addr v5, v11

    .line 670
    int-to-float v5, v5

    .line 671
    div-float v5, v5, v25

    .line 672
    .line 673
    add-float/2addr v5, v10

    .line 674
    move/from16 v37, v9

    .line 675
    .line 676
    move v9, v5

    .line 677
    move/from16 v5, v37

    .line 678
    .line 679
    goto :goto_c

    .line 680
    :cond_1d
    iget v11, v3, Lf2/v;->d:I

    .line 681
    .line 682
    const/4 v12, -0x1

    .line 683
    if-eq v11, v12, :cond_1f

    .line 684
    .line 685
    iget-object v12, v8, Lf2/q;->h0:Ljava/util/HashMap;

    .line 686
    .line 687
    invoke-virtual {v8, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 688
    .line 689
    .line 690
    move-result-object v11

    .line 691
    invoke-virtual {v12, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v11

    .line 695
    check-cast v11, Lf2/n;

    .line 696
    .line 697
    iget-object v11, v11, Lf2/n;->f:Lf2/r;

    .line 698
    .line 699
    iget v11, v11, Lf2/r;->l:I

    .line 700
    .line 701
    invoke-virtual {v8, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 702
    .line 703
    .line 704
    move-result-object v11

    .line 705
    if-nez v11, :cond_1e

    .line 706
    .line 707
    goto :goto_c

    .line 708
    :cond_1e
    invoke-virtual {v8, v10}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 709
    .line 710
    .line 711
    const/16 v20, 0x0

    .line 712
    .line 713
    aget v5, v10, v20

    .line 714
    .line 715
    int-to-float v5, v5

    .line 716
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 717
    .line 718
    .line 719
    move-result v9

    .line 720
    invoke-virtual {v11}, Landroid/view/View;->getRight()I

    .line 721
    .line 722
    .line 723
    move-result v12

    .line 724
    add-int/2addr v12, v9

    .line 725
    int-to-float v9, v12

    .line 726
    div-float v9, v9, v25

    .line 727
    .line 728
    add-float/2addr v5, v9

    .line 729
    const/16 v18, 0x1

    .line 730
    .line 731
    aget v9, v10, v18

    .line 732
    .line 733
    int-to-float v9, v9

    .line 734
    invoke-virtual {v11}, Landroid/view/View;->getTop()I

    .line 735
    .line 736
    .line 737
    move-result v10

    .line 738
    invoke-virtual {v11}, Landroid/view/View;->getBottom()I

    .line 739
    .line 740
    .line 741
    move-result v11

    .line 742
    add-int/2addr v11, v10

    .line 743
    int-to-float v10, v11

    .line 744
    div-float v10, v10, v25

    .line 745
    .line 746
    add-float/2addr v9, v10

    .line 747
    :cond_1f
    :goto_c
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 748
    .line 749
    .line 750
    move-result v10

    .line 751
    sub-float/2addr v10, v5

    .line 752
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 753
    .line 754
    .line 755
    move-result v11

    .line 756
    sub-float/2addr v11, v9

    .line 757
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 758
    .line 759
    .line 760
    move-result v12

    .line 761
    sub-float/2addr v12, v9

    .line 762
    float-to-double v12, v12

    .line 763
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 764
    .line 765
    .line 766
    move-result v14

    .line 767
    sub-float/2addr v14, v5

    .line 768
    move-object/from16 v29, v8

    .line 769
    .line 770
    float-to-double v7, v14

    .line 771
    invoke-static {v12, v13, v7, v8}, Ljava/lang/Math;->atan2(DD)D

    .line 772
    .line 773
    .line 774
    move-result-wide v7

    .line 775
    iget v12, v3, Lf2/v;->q:F

    .line 776
    .line 777
    sub-float/2addr v12, v9

    .line 778
    float-to-double v12, v12

    .line 779
    iget v9, v3, Lf2/v;->p:F

    .line 780
    .line 781
    sub-float/2addr v9, v5

    .line 782
    move-object/from16 v30, v6

    .line 783
    .line 784
    float-to-double v5, v9

    .line 785
    invoke-static {v12, v13, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    .line 786
    .line 787
    .line 788
    move-result-wide v5

    .line 789
    sub-double v5, v7, v5

    .line 790
    .line 791
    const-wide v12, 0x4066800000000000L    # 180.0

    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    mul-double/2addr v5, v12

    .line 797
    const-wide v12, 0x400921fb54442d18L    # Math.PI

    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    div-double/2addr v5, v12

    .line 803
    double-to-float v5, v5

    .line 804
    const/high16 v6, 0x43a50000    # 330.0f

    .line 805
    .line 806
    cmpl-float v6, v5, v6

    .line 807
    .line 808
    if-lez v6, :cond_20

    .line 809
    .line 810
    sub-float v5, v5, v24

    .line 811
    .line 812
    goto :goto_d

    .line 813
    :cond_20
    const/high16 v6, -0x3c5b0000    # -330.0f

    .line 814
    .line 815
    cmpg-float v6, v5, v6

    .line 816
    .line 817
    if-gez v6, :cond_21

    .line 818
    .line 819
    add-float v5, v5, v24

    .line 820
    .line 821
    :cond_21
    :goto_d
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 822
    .line 823
    .line 824
    move-result v6

    .line 825
    float-to-double v12, v6

    .line 826
    cmpl-double v6, v12, v26

    .line 827
    .line 828
    if-gtz v6, :cond_22

    .line 829
    .line 830
    iget-boolean v6, v3, Lf2/v;->m:Z

    .line 831
    .line 832
    if-eqz v6, :cond_5f

    .line 833
    .line 834
    :cond_22
    invoke-virtual/range {v29 .. v29}, Lf2/q;->getProgress()F

    .line 835
    .line 836
    .line 837
    move-result v6

    .line 838
    iget-boolean v9, v3, Lf2/v;->m:Z

    .line 839
    .line 840
    if-nez v9, :cond_23

    .line 841
    .line 842
    const/4 v9, 0x1

    .line 843
    iput-boolean v9, v3, Lf2/v;->m:Z

    .line 844
    .line 845
    move-object/from16 v12, v29

    .line 846
    .line 847
    invoke-virtual {v12, v6}, Lf2/q;->setProgress(F)V

    .line 848
    .line 849
    .line 850
    goto :goto_e

    .line 851
    :cond_23
    move-object/from16 v12, v29

    .line 852
    .line 853
    const/4 v9, 0x1

    .line 854
    :goto_e
    iget v13, v3, Lf2/v;->d:I

    .line 855
    .line 856
    const/4 v14, -0x1

    .line 857
    if-eq v13, v14, :cond_24

    .line 858
    .line 859
    iget v14, v3, Lf2/v;->h:F

    .line 860
    .line 861
    move/from16 v18, v9

    .line 862
    .line 863
    iget v9, v3, Lf2/v;->g:F

    .line 864
    .line 865
    iget-object v15, v3, Lf2/v;->n:[F

    .line 866
    .line 867
    move/from16 v19, v5

    .line 868
    .line 869
    iget-object v5, v3, Lf2/v;->r:Lf2/q;

    .line 870
    .line 871
    move-object/from16 v31, v5

    .line 872
    .line 873
    move/from16 v33, v6

    .line 874
    .line 875
    move/from16 v35, v9

    .line 876
    .line 877
    move/from16 v32, v13

    .line 878
    .line 879
    move/from16 v34, v14

    .line 880
    .line 881
    move-object/from16 v36, v15

    .line 882
    .line 883
    invoke-virtual/range {v31 .. v36}, Lf2/q;->w(IFFF[F)V

    .line 884
    .line 885
    .line 886
    aget v5, v30, v18

    .line 887
    .line 888
    float-to-double v5, v5

    .line 889
    invoke-static {v5, v6}, Ljava/lang/Math;->toDegrees(D)D

    .line 890
    .line 891
    .line 892
    move-result-wide v5

    .line 893
    double-to-float v5, v5

    .line 894
    aput v5, v30, v18

    .line 895
    .line 896
    goto :goto_f

    .line 897
    :cond_24
    move/from16 v19, v5

    .line 898
    .line 899
    move/from16 v33, v6

    .line 900
    .line 901
    move/from16 v18, v9

    .line 902
    .line 903
    aput v24, v30, v18

    .line 904
    .line 905
    :goto_f
    iget v5, v3, Lf2/v;->v:F

    .line 906
    .line 907
    mul-float v5, v5, v19

    .line 908
    .line 909
    aget v6, v30, v18

    .line 910
    .line 911
    div-float/2addr v5, v6

    .line 912
    add-float v5, v5, v33

    .line 913
    .line 914
    const/high16 v6, 0x3f800000    # 1.0f

    .line 915
    .line 916
    invoke-static {v5, v6}, Ljava/lang/Math;->min(FF)F

    .line 917
    .line 918
    .line 919
    move-result v5

    .line 920
    const/4 v9, 0x0

    .line 921
    invoke-static {v5, v9}, Ljava/lang/Math;->max(FF)F

    .line 922
    .line 923
    .line 924
    move-result v5

    .line 925
    invoke-virtual {v12}, Lf2/q;->getProgress()F

    .line 926
    .line 927
    .line 928
    move-result v13

    .line 929
    cmpl-float v14, v5, v13

    .line 930
    .line 931
    if-eqz v14, :cond_2b

    .line 932
    .line 933
    cmpl-float v14, v13, v9

    .line 934
    .line 935
    if-eqz v14, :cond_25

    .line 936
    .line 937
    cmpl-float v6, v13, v6

    .line 938
    .line 939
    if-nez v6, :cond_27

    .line 940
    .line 941
    :cond_25
    if-nez v14, :cond_26

    .line 942
    .line 943
    const/4 v6, 0x1

    .line 944
    goto :goto_10

    .line 945
    :cond_26
    const/4 v6, 0x0

    .line 946
    :goto_10
    invoke-virtual {v12, v6}, Lf2/q;->s(Z)V

    .line 947
    .line 948
    .line 949
    :cond_27
    invoke-virtual {v12, v5}, Lf2/q;->setProgress(F)V

    .line 950
    .line 951
    .line 952
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 953
    .line 954
    if-eqz v5, :cond_28

    .line 955
    .line 956
    const/16 v6, 0x3e8

    .line 957
    .line 958
    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    .line 959
    .line 960
    .line 961
    :cond_28
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 962
    .line 963
    if-eqz v5, :cond_29

    .line 964
    .line 965
    invoke-virtual {v5}, Landroid/view/VelocityTracker;->getXVelocity()F

    .line 966
    .line 967
    .line 968
    move-result v5

    .line 969
    goto :goto_11

    .line 970
    :cond_29
    const/4 v5, 0x0

    .line 971
    :goto_11
    iget-object v4, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 972
    .line 973
    if-eqz v4, :cond_2a

    .line 974
    .line 975
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->getYVelocity()F

    .line 976
    .line 977
    .line 978
    move-result v4

    .line 979
    goto :goto_12

    .line 980
    :cond_2a
    const/4 v4, 0x0

    .line 981
    :goto_12
    float-to-double v13, v4

    .line 982
    float-to-double v4, v5

    .line 983
    invoke-static {v13, v14, v4, v5}, Ljava/lang/Math;->hypot(DD)D

    .line 984
    .line 985
    .line 986
    move-result-wide v15

    .line 987
    invoke-static {v13, v14, v4, v5}, Ljava/lang/Math;->atan2(DD)D

    .line 988
    .line 989
    .line 990
    move-result-wide v4

    .line 991
    sub-double/2addr v4, v7

    .line 992
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 993
    .line 994
    .line 995
    move-result-wide v4

    .line 996
    mul-double/2addr v4, v15

    .line 997
    float-to-double v6, v10

    .line 998
    float-to-double v8, v11

    .line 999
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->hypot(DD)D

    .line 1000
    .line 1001
    .line 1002
    move-result-wide v6

    .line 1003
    div-double/2addr v4, v6

    .line 1004
    double-to-float v4, v4

    .line 1005
    float-to-double v4, v4

    .line 1006
    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    .line 1007
    .line 1008
    .line 1009
    move-result-wide v4

    .line 1010
    double-to-float v4, v4

    .line 1011
    iput v4, v12, Lf2/q;->a0:F

    .line 1012
    .line 1013
    goto :goto_13

    .line 1014
    :cond_2b
    iput v9, v12, Lf2/q;->a0:F

    .line 1015
    .line 1016
    :goto_13
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 1017
    .line 1018
    .line 1019
    move-result v4

    .line 1020
    iput v4, v3, Lf2/v;->p:F

    .line 1021
    .line 1022
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 1023
    .line 1024
    .line 1025
    move-result v4

    .line 1026
    iput v4, v3, Lf2/v;->q:F

    .line 1027
    .line 1028
    goto/16 :goto_2c

    .line 1029
    .line 1030
    :cond_2c
    move-object/from16 v30, v6

    .line 1031
    .line 1032
    move-object v12, v8

    .line 1033
    const/4 v5, 0x0

    .line 1034
    iput-boolean v5, v3, Lf2/v;->m:Z

    .line 1035
    .line 1036
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1037
    .line 1038
    if-eqz v5, :cond_2d

    .line 1039
    .line 1040
    const/16 v6, 0x10

    .line 1041
    .line 1042
    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    .line 1043
    .line 1044
    .line 1045
    :cond_2d
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1046
    .line 1047
    if-eqz v5, :cond_2e

    .line 1048
    .line 1049
    invoke-virtual {v5}, Landroid/view/VelocityTracker;->getXVelocity()F

    .line 1050
    .line 1051
    .line 1052
    move-result v5

    .line 1053
    goto :goto_14

    .line 1054
    :cond_2e
    const/4 v5, 0x0

    .line 1055
    :goto_14
    iget-object v4, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1056
    .line 1057
    if-eqz v4, :cond_2f

    .line 1058
    .line 1059
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->getYVelocity()F

    .line 1060
    .line 1061
    .line 1062
    move-result v4

    .line 1063
    goto :goto_15

    .line 1064
    :cond_2f
    const/4 v4, 0x0

    .line 1065
    :goto_15
    invoke-virtual {v12}, Lf2/q;->getProgress()F

    .line 1066
    .line 1067
    .line 1068
    move-result v33

    .line 1069
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 1070
    .line 1071
    .line 1072
    move-result v6

    .line 1073
    int-to-float v6, v6

    .line 1074
    div-float v6, v6, v25

    .line 1075
    .line 1076
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 1077
    .line 1078
    .line 1079
    move-result v7

    .line 1080
    int-to-float v7, v7

    .line 1081
    div-float v7, v7, v25

    .line 1082
    .line 1083
    iget v8, v3, Lf2/v;->i:I

    .line 1084
    .line 1085
    const/4 v11, -0x1

    .line 1086
    if-eq v8, v11, :cond_30

    .line 1087
    .line 1088
    invoke-virtual {v12, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v6

    .line 1092
    invoke-virtual {v12, v10}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 1093
    .line 1094
    .line 1095
    const/16 v20, 0x0

    .line 1096
    .line 1097
    aget v7, v10, v20

    .line 1098
    .line 1099
    int-to-float v7, v7

    .line 1100
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 1101
    .line 1102
    .line 1103
    move-result v8

    .line 1104
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 1105
    .line 1106
    .line 1107
    move-result v11

    .line 1108
    add-int/2addr v11, v8

    .line 1109
    int-to-float v8, v11

    .line 1110
    div-float v8, v8, v25

    .line 1111
    .line 1112
    add-float/2addr v7, v8

    .line 1113
    const/16 v18, 0x1

    .line 1114
    .line 1115
    aget v8, v10, v18

    .line 1116
    .line 1117
    int-to-float v8, v8

    .line 1118
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 1119
    .line 1120
    .line 1121
    move-result v10

    .line 1122
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 1123
    .line 1124
    .line 1125
    move-result v6

    .line 1126
    :goto_16
    add-int/2addr v6, v10

    .line 1127
    int-to-float v6, v6

    .line 1128
    div-float v6, v6, v25

    .line 1129
    .line 1130
    add-float/2addr v6, v8

    .line 1131
    move/from16 v37, v7

    .line 1132
    .line 1133
    move v7, v6

    .line 1134
    move/from16 v6, v37

    .line 1135
    .line 1136
    goto :goto_17

    .line 1137
    :cond_30
    iget v8, v3, Lf2/v;->d:I

    .line 1138
    .line 1139
    const/4 v11, -0x1

    .line 1140
    if-eq v8, v11, :cond_31

    .line 1141
    .line 1142
    iget-object v6, v12, Lf2/q;->h0:Ljava/util/HashMap;

    .line 1143
    .line 1144
    invoke-virtual {v12, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v7

    .line 1148
    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v6

    .line 1152
    check-cast v6, Lf2/n;

    .line 1153
    .line 1154
    iget-object v6, v6, Lf2/n;->f:Lf2/r;

    .line 1155
    .line 1156
    iget v6, v6, Lf2/r;->l:I

    .line 1157
    .line 1158
    invoke-virtual {v12, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v6

    .line 1162
    invoke-virtual {v12, v10}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 1163
    .line 1164
    .line 1165
    const/16 v20, 0x0

    .line 1166
    .line 1167
    aget v7, v10, v20

    .line 1168
    .line 1169
    int-to-float v7, v7

    .line 1170
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 1171
    .line 1172
    .line 1173
    move-result v8

    .line 1174
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 1175
    .line 1176
    .line 1177
    move-result v11

    .line 1178
    add-int/2addr v11, v8

    .line 1179
    int-to-float v8, v11

    .line 1180
    div-float v8, v8, v25

    .line 1181
    .line 1182
    add-float/2addr v7, v8

    .line 1183
    const/16 v18, 0x1

    .line 1184
    .line 1185
    aget v8, v10, v18

    .line 1186
    .line 1187
    int-to-float v8, v8

    .line 1188
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 1189
    .line 1190
    .line 1191
    move-result v10

    .line 1192
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 1193
    .line 1194
    .line 1195
    move-result v6

    .line 1196
    goto :goto_16

    .line 1197
    :cond_31
    :goto_17
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 1198
    .line 1199
    .line 1200
    move-result v8

    .line 1201
    sub-float/2addr v8, v6

    .line 1202
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 1203
    .line 1204
    .line 1205
    move-result v6

    .line 1206
    sub-float/2addr v6, v7

    .line 1207
    float-to-double v10, v6

    .line 1208
    float-to-double v13, v8

    .line 1209
    invoke-static {v10, v11, v13, v14}, Ljava/lang/Math;->atan2(DD)D

    .line 1210
    .line 1211
    .line 1212
    move-result-wide v10

    .line 1213
    invoke-static {v10, v11}, Ljava/lang/Math;->toDegrees(D)D

    .line 1214
    .line 1215
    .line 1216
    move-result-wide v10

    .line 1217
    iget v13, v3, Lf2/v;->d:I

    .line 1218
    .line 1219
    const/4 v14, -0x1

    .line 1220
    if-eq v13, v14, :cond_32

    .line 1221
    .line 1222
    iget v14, v3, Lf2/v;->h:F

    .line 1223
    .line 1224
    iget v7, v3, Lf2/v;->g:F

    .line 1225
    .line 1226
    iget-object v15, v3, Lf2/v;->n:[F

    .line 1227
    .line 1228
    iget-object v9, v3, Lf2/v;->r:Lf2/q;

    .line 1229
    .line 1230
    move/from16 v35, v7

    .line 1231
    .line 1232
    move-object/from16 v31, v9

    .line 1233
    .line 1234
    move/from16 v32, v13

    .line 1235
    .line 1236
    move/from16 v34, v14

    .line 1237
    .line 1238
    move-object/from16 v36, v15

    .line 1239
    .line 1240
    invoke-virtual/range {v31 .. v36}, Lf2/q;->w(IFFF[F)V

    .line 1241
    .line 1242
    .line 1243
    const/16 v18, 0x1

    .line 1244
    .line 1245
    aget v7, v30, v18

    .line 1246
    .line 1247
    float-to-double v13, v7

    .line 1248
    invoke-static {v13, v14}, Ljava/lang/Math;->toDegrees(D)D

    .line 1249
    .line 1250
    .line 1251
    move-result-wide v13

    .line 1252
    double-to-float v7, v13

    .line 1253
    aput v7, v30, v18

    .line 1254
    .line 1255
    goto :goto_18

    .line 1256
    :cond_32
    const/16 v18, 0x1

    .line 1257
    .line 1258
    aput v24, v30, v18

    .line 1259
    .line 1260
    :goto_18
    add-float/2addr v4, v6

    .line 1261
    float-to-double v6, v4

    .line 1262
    add-float/2addr v5, v8

    .line 1263
    float-to-double v4, v5

    .line 1264
    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->atan2(DD)D

    .line 1265
    .line 1266
    .line 1267
    move-result-wide v4

    .line 1268
    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    .line 1269
    .line 1270
    .line 1271
    move-result-wide v4

    .line 1272
    sub-double/2addr v4, v10

    .line 1273
    double-to-float v4, v4

    .line 1274
    const/high16 v5, 0x427a0000    # 62.5f

    .line 1275
    .line 1276
    mul-float/2addr v4, v5

    .line 1277
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 1278
    .line 1279
    .line 1280
    move-result v5

    .line 1281
    if-nez v5, :cond_33

    .line 1282
    .line 1283
    mul-float v10, v4, v23

    .line 1284
    .line 1285
    iget v5, v3, Lf2/v;->v:F

    .line 1286
    .line 1287
    mul-float/2addr v10, v5

    .line 1288
    const/16 v18, 0x1

    .line 1289
    .line 1290
    aget v5, v30, v18

    .line 1291
    .line 1292
    div-float/2addr v10, v5

    .line 1293
    add-float v5, v10, v33

    .line 1294
    .line 1295
    :goto_19
    const/16 v16, 0x0

    .line 1296
    .line 1297
    goto :goto_1a

    .line 1298
    :cond_33
    move/from16 v5, v33

    .line 1299
    .line 1300
    goto :goto_19

    .line 1301
    :goto_1a
    cmpl-float v6, v5, v16

    .line 1302
    .line 1303
    if-eqz v6, :cond_3a

    .line 1304
    .line 1305
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1306
    .line 1307
    cmpl-float v6, v5, v28

    .line 1308
    .line 1309
    if-eqz v6, :cond_3a

    .line 1310
    .line 1311
    iget v6, v3, Lf2/v;->c:I

    .line 1312
    .line 1313
    const/4 v7, 0x3

    .line 1314
    if-eq v6, v7, :cond_3a

    .line 1315
    .line 1316
    iget v7, v3, Lf2/v;->v:F

    .line 1317
    .line 1318
    mul-float/2addr v4, v7

    .line 1319
    const/16 v18, 0x1

    .line 1320
    .line 1321
    aget v7, v30, v18

    .line 1322
    .line 1323
    div-float/2addr v4, v7

    .line 1324
    float-to-double v7, v5

    .line 1325
    cmpg-double v5, v7, v21

    .line 1326
    .line 1327
    if-gez v5, :cond_34

    .line 1328
    .line 1329
    const/4 v5, 0x0

    .line 1330
    :goto_1b
    const/4 v15, 0x6

    .line 1331
    goto :goto_1c

    .line 1332
    :cond_34
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1333
    .line 1334
    goto :goto_1b

    .line 1335
    :goto_1c
    if-ne v6, v15, :cond_36

    .line 1336
    .line 1337
    add-float v5, v33, v4

    .line 1338
    .line 1339
    const/16 v16, 0x0

    .line 1340
    .line 1341
    cmpg-float v5, v5, v16

    .line 1342
    .line 1343
    if-gez v5, :cond_35

    .line 1344
    .line 1345
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 1346
    .line 1347
    .line 1348
    move-result v4

    .line 1349
    :cond_35
    const/high16 v5, 0x3f800000    # 1.0f

    .line 1350
    .line 1351
    :cond_36
    iget v6, v3, Lf2/v;->c:I

    .line 1352
    .line 1353
    const/4 v7, 0x7

    .line 1354
    if-ne v6, v7, :cond_38

    .line 1355
    .line 1356
    add-float v5, v33, v4

    .line 1357
    .line 1358
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1359
    .line 1360
    cmpl-float v5, v5, v28

    .line 1361
    .line 1362
    if-lez v5, :cond_37

    .line 1363
    .line 1364
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 1365
    .line 1366
    .line 1367
    move-result v4

    .line 1368
    neg-float v4, v4

    .line 1369
    :cond_37
    const/4 v5, 0x0

    .line 1370
    :cond_38
    iget v3, v3, Lf2/v;->c:I

    .line 1371
    .line 1372
    mul-float v4, v4, v23

    .line 1373
    .line 1374
    invoke-virtual {v12, v5, v4, v3}, Lf2/q;->F(FFI)V

    .line 1375
    .line 1376
    .line 1377
    const/16 v16, 0x0

    .line 1378
    .line 1379
    cmpl-float v3, v16, v33

    .line 1380
    .line 1381
    if-gez v3, :cond_39

    .line 1382
    .line 1383
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1384
    .line 1385
    cmpg-float v3, v28, v33

    .line 1386
    .line 1387
    if-gtz v3, :cond_5f

    .line 1388
    .line 1389
    :cond_39
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 1390
    .line 1391
    invoke-virtual {v12, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 1392
    .line 1393
    .line 1394
    goto/16 :goto_2c

    .line 1395
    .line 1396
    :cond_3a
    const/16 v16, 0x0

    .line 1397
    .line 1398
    cmpl-float v3, v16, v5

    .line 1399
    .line 1400
    if-gez v3, :cond_3b

    .line 1401
    .line 1402
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1403
    .line 1404
    cmpg-float v3, v28, v5

    .line 1405
    .line 1406
    if-gtz v3, :cond_5f

    .line 1407
    .line 1408
    :cond_3b
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 1409
    .line 1410
    invoke-virtual {v12, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 1411
    .line 1412
    .line 1413
    goto/16 :goto_2c

    .line 1414
    .line 1415
    :cond_3c
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 1416
    .line 1417
    .line 1418
    move-result v4

    .line 1419
    iput v4, v3, Lf2/v;->p:F

    .line 1420
    .line 1421
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 1422
    .line 1423
    .line 1424
    move-result v4

    .line 1425
    iput v4, v3, Lf2/v;->q:F

    .line 1426
    .line 1427
    const/4 v5, 0x0

    .line 1428
    iput-boolean v5, v3, Lf2/v;->m:Z

    .line 1429
    .line 1430
    goto/16 :goto_2c

    .line 1431
    .line 1432
    :cond_3d
    move-object/from16 v30, v6

    .line 1433
    .line 1434
    move-object v12, v8

    .line 1435
    const/high16 v23, 0x40400000    # 3.0f

    .line 1436
    .line 1437
    const-wide v26, 0x3f847ae147ae147bL    # 0.01

    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1443
    .line 1444
    if-eqz v5, :cond_3e

    .line 1445
    .line 1446
    invoke-virtual {v5, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 1447
    .line 1448
    .line 1449
    :cond_3e
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 1450
    .line 1451
    .line 1452
    move-result v5

    .line 1453
    if-eqz v5, :cond_5e

    .line 1454
    .line 1455
    const/4 v9, 0x1

    .line 1456
    if-eq v5, v9, :cond_4f

    .line 1457
    .line 1458
    const/4 v11, 0x2

    .line 1459
    if-eq v5, v11, :cond_3f

    .line 1460
    .line 1461
    goto/16 :goto_2c

    .line 1462
    .line 1463
    :cond_3f
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 1464
    .line 1465
    .line 1466
    move-result v5

    .line 1467
    iget v6, v3, Lf2/v;->q:F

    .line 1468
    .line 1469
    sub-float/2addr v5, v6

    .line 1470
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 1471
    .line 1472
    .line 1473
    move-result v6

    .line 1474
    iget v8, v3, Lf2/v;->p:F

    .line 1475
    .line 1476
    sub-float/2addr v6, v8

    .line 1477
    iget v8, v3, Lf2/v;->k:F

    .line 1478
    .line 1479
    mul-float/2addr v8, v6

    .line 1480
    iget v9, v3, Lf2/v;->l:F

    .line 1481
    .line 1482
    mul-float/2addr v9, v5

    .line 1483
    add-float/2addr v9, v8

    .line 1484
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 1485
    .line 1486
    .line 1487
    move-result v8

    .line 1488
    iget v9, v3, Lf2/v;->x:F

    .line 1489
    .line 1490
    cmpl-float v8, v8, v9

    .line 1491
    .line 1492
    if-gtz v8, :cond_40

    .line 1493
    .line 1494
    iget-boolean v8, v3, Lf2/v;->m:Z

    .line 1495
    .line 1496
    if-eqz v8, :cond_5f

    .line 1497
    .line 1498
    :cond_40
    invoke-virtual {v12}, Lf2/q;->getProgress()F

    .line 1499
    .line 1500
    .line 1501
    move-result v8

    .line 1502
    iget-boolean v9, v3, Lf2/v;->m:Z

    .line 1503
    .line 1504
    if-nez v9, :cond_41

    .line 1505
    .line 1506
    const/4 v9, 0x1

    .line 1507
    iput-boolean v9, v3, Lf2/v;->m:Z

    .line 1508
    .line 1509
    invoke-virtual {v12, v8}, Lf2/q;->setProgress(F)V

    .line 1510
    .line 1511
    .line 1512
    :cond_41
    iget v9, v3, Lf2/v;->d:I

    .line 1513
    .line 1514
    const/4 v14, -0x1

    .line 1515
    if-eq v9, v14, :cond_42

    .line 1516
    .line 1517
    iget v10, v3, Lf2/v;->h:F

    .line 1518
    .line 1519
    iget v11, v3, Lf2/v;->g:F

    .line 1520
    .line 1521
    iget-object v13, v3, Lf2/v;->n:[F

    .line 1522
    .line 1523
    iget-object v14, v3, Lf2/v;->r:Lf2/q;

    .line 1524
    .line 1525
    move/from16 v33, v8

    .line 1526
    .line 1527
    move/from16 v32, v9

    .line 1528
    .line 1529
    move/from16 v34, v10

    .line 1530
    .line 1531
    move/from16 v35, v11

    .line 1532
    .line 1533
    move-object/from16 v36, v13

    .line 1534
    .line 1535
    move-object/from16 v31, v14

    .line 1536
    .line 1537
    invoke-virtual/range {v31 .. v36}, Lf2/q;->w(IFFF[F)V

    .line 1538
    .line 1539
    .line 1540
    const/16 v18, 0x1

    .line 1541
    .line 1542
    const/16 v20, 0x0

    .line 1543
    .line 1544
    goto :goto_1d

    .line 1545
    :cond_42
    move/from16 v33, v8

    .line 1546
    .line 1547
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 1548
    .line 1549
    .line 1550
    move-result v8

    .line 1551
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 1552
    .line 1553
    .line 1554
    move-result v9

    .line 1555
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 1556
    .line 1557
    .line 1558
    move-result v8

    .line 1559
    int-to-float v8, v8

    .line 1560
    iget v9, v3, Lf2/v;->l:F

    .line 1561
    .line 1562
    mul-float/2addr v9, v8

    .line 1563
    const/16 v18, 0x1

    .line 1564
    .line 1565
    aput v9, v30, v18

    .line 1566
    .line 1567
    iget v9, v3, Lf2/v;->k:F

    .line 1568
    .line 1569
    mul-float/2addr v8, v9

    .line 1570
    const/16 v20, 0x0

    .line 1571
    .line 1572
    aput v8, v30, v20

    .line 1573
    .line 1574
    :goto_1d
    iget v8, v3, Lf2/v;->k:F

    .line 1575
    .line 1576
    aget v9, v30, v20

    .line 1577
    .line 1578
    mul-float/2addr v8, v9

    .line 1579
    iget v9, v3, Lf2/v;->l:F

    .line 1580
    .line 1581
    aget v10, v30, v18

    .line 1582
    .line 1583
    mul-float/2addr v9, v10

    .line 1584
    add-float/2addr v9, v8

    .line 1585
    iget v8, v3, Lf2/v;->v:F

    .line 1586
    .line 1587
    mul-float/2addr v9, v8

    .line 1588
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 1589
    .line 1590
    .line 1591
    move-result v8

    .line 1592
    float-to-double v8, v8

    .line 1593
    cmpg-double v8, v8, v26

    .line 1594
    .line 1595
    const v9, 0x3c23d70a    # 0.01f

    .line 1596
    .line 1597
    .line 1598
    const/16 v20, 0x0

    .line 1599
    .line 1600
    if-gez v8, :cond_43

    .line 1601
    .line 1602
    aput v9, v30, v20

    .line 1603
    .line 1604
    aput v9, v30, v18

    .line 1605
    .line 1606
    :cond_43
    iget v8, v3, Lf2/v;->k:F

    .line 1607
    .line 1608
    const/4 v10, 0x0

    .line 1609
    cmpl-float v8, v8, v10

    .line 1610
    .line 1611
    if-eqz v8, :cond_44

    .line 1612
    .line 1613
    aget v5, v30, v20

    .line 1614
    .line 1615
    div-float/2addr v6, v5

    .line 1616
    goto :goto_1e

    .line 1617
    :cond_44
    aget v6, v30, v18

    .line 1618
    .line 1619
    div-float v6, v5, v6

    .line 1620
    .line 1621
    :goto_1e
    add-float v8, v33, v6

    .line 1622
    .line 1623
    const/high16 v6, 0x3f800000    # 1.0f

    .line 1624
    .line 1625
    invoke-static {v8, v6}, Ljava/lang/Math;->min(FF)F

    .line 1626
    .line 1627
    .line 1628
    move-result v5

    .line 1629
    invoke-static {v5, v10}, Ljava/lang/Math;->max(FF)F

    .line 1630
    .line 1631
    .line 1632
    move-result v5

    .line 1633
    iget v6, v3, Lf2/v;->c:I

    .line 1634
    .line 1635
    const/4 v15, 0x6

    .line 1636
    if-ne v6, v15, :cond_45

    .line 1637
    .line 1638
    invoke-static {v5, v9}, Ljava/lang/Math;->max(FF)F

    .line 1639
    .line 1640
    .line 1641
    move-result v5

    .line 1642
    :cond_45
    iget v6, v3, Lf2/v;->c:I

    .line 1643
    .line 1644
    const/4 v7, 0x7

    .line 1645
    if-ne v6, v7, :cond_46

    .line 1646
    .line 1647
    const v6, 0x3f7d70a4    # 0.99f

    .line 1648
    .line 1649
    .line 1650
    invoke-static {v5, v6}, Ljava/lang/Math;->min(FF)F

    .line 1651
    .line 1652
    .line 1653
    move-result v5

    .line 1654
    :cond_46
    invoke-virtual {v12}, Lf2/q;->getProgress()F

    .line 1655
    .line 1656
    .line 1657
    move-result v6

    .line 1658
    cmpl-float v7, v5, v6

    .line 1659
    .line 1660
    if-eqz v7, :cond_4e

    .line 1661
    .line 1662
    const/16 v16, 0x0

    .line 1663
    .line 1664
    cmpl-float v7, v6, v16

    .line 1665
    .line 1666
    if-eqz v7, :cond_47

    .line 1667
    .line 1668
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1669
    .line 1670
    cmpl-float v6, v6, v28

    .line 1671
    .line 1672
    if-nez v6, :cond_49

    .line 1673
    .line 1674
    :cond_47
    if-nez v7, :cond_48

    .line 1675
    .line 1676
    const/4 v6, 0x1

    .line 1677
    goto :goto_1f

    .line 1678
    :cond_48
    const/4 v6, 0x0

    .line 1679
    :goto_1f
    invoke-virtual {v12, v6}, Lf2/q;->s(Z)V

    .line 1680
    .line 1681
    .line 1682
    :cond_49
    invoke-virtual {v12, v5}, Lf2/q;->setProgress(F)V

    .line 1683
    .line 1684
    .line 1685
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1686
    .line 1687
    if-eqz v5, :cond_4a

    .line 1688
    .line 1689
    const/16 v6, 0x3e8

    .line 1690
    .line 1691
    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    .line 1692
    .line 1693
    .line 1694
    :cond_4a
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1695
    .line 1696
    if-eqz v5, :cond_4b

    .line 1697
    .line 1698
    invoke-virtual {v5}, Landroid/view/VelocityTracker;->getXVelocity()F

    .line 1699
    .line 1700
    .line 1701
    move-result v5

    .line 1702
    goto :goto_20

    .line 1703
    :cond_4b
    const/4 v5, 0x0

    .line 1704
    :goto_20
    iget-object v4, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1705
    .line 1706
    if-eqz v4, :cond_4c

    .line 1707
    .line 1708
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->getYVelocity()F

    .line 1709
    .line 1710
    .line 1711
    move-result v4

    .line 1712
    goto :goto_21

    .line 1713
    :cond_4c
    const/4 v4, 0x0

    .line 1714
    :goto_21
    iget v6, v3, Lf2/v;->k:F

    .line 1715
    .line 1716
    const/4 v9, 0x0

    .line 1717
    cmpl-float v6, v6, v9

    .line 1718
    .line 1719
    if-eqz v6, :cond_4d

    .line 1720
    .line 1721
    const/16 v20, 0x0

    .line 1722
    .line 1723
    aget v4, v30, v20

    .line 1724
    .line 1725
    div-float/2addr v5, v4

    .line 1726
    goto :goto_22

    .line 1727
    :cond_4d
    const/16 v18, 0x1

    .line 1728
    .line 1729
    aget v5, v30, v18

    .line 1730
    .line 1731
    div-float v5, v4, v5

    .line 1732
    .line 1733
    :goto_22
    iput v5, v12, Lf2/q;->a0:F

    .line 1734
    .line 1735
    goto :goto_23

    .line 1736
    :cond_4e
    const/4 v9, 0x0

    .line 1737
    iput v9, v12, Lf2/q;->a0:F

    .line 1738
    .line 1739
    :goto_23
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 1740
    .line 1741
    .line 1742
    move-result v4

    .line 1743
    iput v4, v3, Lf2/v;->p:F

    .line 1744
    .line 1745
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 1746
    .line 1747
    .line 1748
    move-result v4

    .line 1749
    iput v4, v3, Lf2/v;->q:F

    .line 1750
    .line 1751
    goto/16 :goto_2c

    .line 1752
    .line 1753
    :cond_4f
    const/4 v5, 0x0

    .line 1754
    iput-boolean v5, v3, Lf2/v;->m:Z

    .line 1755
    .line 1756
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1757
    .line 1758
    if-eqz v5, :cond_50

    .line 1759
    .line 1760
    const/16 v6, 0x3e8

    .line 1761
    .line 1762
    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    .line 1763
    .line 1764
    .line 1765
    :cond_50
    iget-object v5, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1766
    .line 1767
    if-eqz v5, :cond_51

    .line 1768
    .line 1769
    invoke-virtual {v5}, Landroid/view/VelocityTracker;->getXVelocity()F

    .line 1770
    .line 1771
    .line 1772
    move-result v5

    .line 1773
    goto :goto_24

    .line 1774
    :cond_51
    const/4 v5, 0x0

    .line 1775
    :goto_24
    iget-object v4, v4, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 1776
    .line 1777
    if-eqz v4, :cond_52

    .line 1778
    .line 1779
    invoke-virtual {v4}, Landroid/view/VelocityTracker;->getYVelocity()F

    .line 1780
    .line 1781
    .line 1782
    move-result v4

    .line 1783
    goto :goto_25

    .line 1784
    :cond_52
    const/4 v4, 0x0

    .line 1785
    :goto_25
    invoke-virtual {v12}, Lf2/q;->getProgress()F

    .line 1786
    .line 1787
    .line 1788
    move-result v33

    .line 1789
    iget v6, v3, Lf2/v;->d:I

    .line 1790
    .line 1791
    const/4 v14, -0x1

    .line 1792
    if-eq v6, v14, :cond_53

    .line 1793
    .line 1794
    iget v8, v3, Lf2/v;->h:F

    .line 1795
    .line 1796
    iget v9, v3, Lf2/v;->g:F

    .line 1797
    .line 1798
    iget-object v10, v3, Lf2/v;->n:[F

    .line 1799
    .line 1800
    iget-object v11, v3, Lf2/v;->r:Lf2/q;

    .line 1801
    .line 1802
    move/from16 v32, v6

    .line 1803
    .line 1804
    move/from16 v34, v8

    .line 1805
    .line 1806
    move/from16 v35, v9

    .line 1807
    .line 1808
    move-object/from16 v36, v10

    .line 1809
    .line 1810
    move-object/from16 v31, v11

    .line 1811
    .line 1812
    invoke-virtual/range {v31 .. v36}, Lf2/q;->w(IFFF[F)V

    .line 1813
    .line 1814
    .line 1815
    const/16 v18, 0x1

    .line 1816
    .line 1817
    const/16 v20, 0x0

    .line 1818
    .line 1819
    goto :goto_26

    .line 1820
    :cond_53
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 1821
    .line 1822
    .line 1823
    move-result v6

    .line 1824
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 1825
    .line 1826
    .line 1827
    move-result v8

    .line 1828
    invoke-static {v6, v8}, Ljava/lang/Math;->min(II)I

    .line 1829
    .line 1830
    .line 1831
    move-result v6

    .line 1832
    int-to-float v6, v6

    .line 1833
    iget v8, v3, Lf2/v;->l:F

    .line 1834
    .line 1835
    mul-float/2addr v8, v6

    .line 1836
    const/16 v18, 0x1

    .line 1837
    .line 1838
    aput v8, v30, v18

    .line 1839
    .line 1840
    iget v8, v3, Lf2/v;->k:F

    .line 1841
    .line 1842
    mul-float/2addr v6, v8

    .line 1843
    const/16 v20, 0x0

    .line 1844
    .line 1845
    aput v6, v30, v20

    .line 1846
    .line 1847
    :goto_26
    iget v6, v3, Lf2/v;->k:F

    .line 1848
    .line 1849
    aget v8, v30, v20

    .line 1850
    .line 1851
    aget v9, v30, v18

    .line 1852
    .line 1853
    const/16 v16, 0x0

    .line 1854
    .line 1855
    cmpl-float v6, v6, v16

    .line 1856
    .line 1857
    if-eqz v6, :cond_54

    .line 1858
    .line 1859
    div-float/2addr v5, v8

    .line 1860
    goto :goto_27

    .line 1861
    :cond_54
    div-float v5, v4, v9

    .line 1862
    .line 1863
    :goto_27
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 1864
    .line 1865
    .line 1866
    move-result v4

    .line 1867
    if-nez v4, :cond_55

    .line 1868
    .line 1869
    div-float v4, v5, v23

    .line 1870
    .line 1871
    add-float v4, v4, v33

    .line 1872
    .line 1873
    :goto_28
    const/16 v16, 0x0

    .line 1874
    .line 1875
    goto :goto_29

    .line 1876
    :cond_55
    move/from16 v4, v33

    .line 1877
    .line 1878
    goto :goto_28

    .line 1879
    :goto_29
    cmpl-float v6, v4, v16

    .line 1880
    .line 1881
    if-eqz v6, :cond_5c

    .line 1882
    .line 1883
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1884
    .line 1885
    cmpl-float v6, v4, v28

    .line 1886
    .line 1887
    if-eqz v6, :cond_5c

    .line 1888
    .line 1889
    iget v6, v3, Lf2/v;->c:I

    .line 1890
    .line 1891
    const/4 v8, 0x3

    .line 1892
    if-eq v6, v8, :cond_5c

    .line 1893
    .line 1894
    float-to-double v8, v4

    .line 1895
    cmpg-double v4, v8, v21

    .line 1896
    .line 1897
    if-gez v4, :cond_56

    .line 1898
    .line 1899
    const/4 v4, 0x0

    .line 1900
    :goto_2a
    const/4 v15, 0x6

    .line 1901
    goto :goto_2b

    .line 1902
    :cond_56
    const/high16 v4, 0x3f800000    # 1.0f

    .line 1903
    .line 1904
    goto :goto_2a

    .line 1905
    :goto_2b
    if-ne v6, v15, :cond_58

    .line 1906
    .line 1907
    add-float v4, v33, v5

    .line 1908
    .line 1909
    const/16 v16, 0x0

    .line 1910
    .line 1911
    cmpg-float v4, v4, v16

    .line 1912
    .line 1913
    if-gez v4, :cond_57

    .line 1914
    .line 1915
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 1916
    .line 1917
    .line 1918
    move-result v5

    .line 1919
    :cond_57
    const/high16 v4, 0x3f800000    # 1.0f

    .line 1920
    .line 1921
    :cond_58
    iget v6, v3, Lf2/v;->c:I

    .line 1922
    .line 1923
    const/4 v7, 0x7

    .line 1924
    if-ne v6, v7, :cond_5a

    .line 1925
    .line 1926
    add-float v4, v33, v5

    .line 1927
    .line 1928
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1929
    .line 1930
    cmpl-float v4, v4, v28

    .line 1931
    .line 1932
    if-lez v4, :cond_59

    .line 1933
    .line 1934
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 1935
    .line 1936
    .line 1937
    move-result v4

    .line 1938
    neg-float v5, v4

    .line 1939
    :cond_59
    const/4 v4, 0x0

    .line 1940
    :cond_5a
    iget v3, v3, Lf2/v;->c:I

    .line 1941
    .line 1942
    invoke-virtual {v12, v4, v5, v3}, Lf2/q;->F(FFI)V

    .line 1943
    .line 1944
    .line 1945
    const/16 v16, 0x0

    .line 1946
    .line 1947
    cmpl-float v3, v16, v33

    .line 1948
    .line 1949
    if-gez v3, :cond_5b

    .line 1950
    .line 1951
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1952
    .line 1953
    cmpg-float v3, v28, v33

    .line 1954
    .line 1955
    if-gtz v3, :cond_5f

    .line 1956
    .line 1957
    :cond_5b
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 1958
    .line 1959
    invoke-virtual {v12, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 1960
    .line 1961
    .line 1962
    goto :goto_2c

    .line 1963
    :cond_5c
    const/16 v16, 0x0

    .line 1964
    .line 1965
    cmpl-float v3, v16, v4

    .line 1966
    .line 1967
    if-gez v3, :cond_5d

    .line 1968
    .line 1969
    const/high16 v28, 0x3f800000    # 1.0f

    .line 1970
    .line 1971
    cmpg-float v3, v28, v4

    .line 1972
    .line 1973
    if-gtz v3, :cond_5f

    .line 1974
    .line 1975
    :cond_5d
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 1976
    .line 1977
    invoke-virtual {v12, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 1978
    .line 1979
    .line 1980
    goto :goto_2c

    .line 1981
    :cond_5e
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 1982
    .line 1983
    .line 1984
    move-result v4

    .line 1985
    iput v4, v3, Lf2/v;->p:F

    .line 1986
    .line 1987
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 1988
    .line 1989
    .line 1990
    move-result v4

    .line 1991
    iput v4, v3, Lf2/v;->q:F

    .line 1992
    .line 1993
    const/4 v5, 0x0

    .line 1994
    iput-boolean v5, v3, Lf2/v;->m:Z

    .line 1995
    .line 1996
    :cond_5f
    :goto_2c
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 1997
    .line 1998
    .line 1999
    move-result v3

    .line 2000
    iput v3, v2, Lf2/s;->r:F

    .line 2001
    .line 2002
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 2003
    .line 2004
    .line 2005
    move-result v3

    .line 2006
    iput v3, v2, Lf2/s;->s:F

    .line 2007
    .line 2008
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getAction()I

    .line 2009
    .line 2010
    .line 2011
    move-result v1

    .line 2012
    const/4 v9, 0x1

    .line 2013
    if-ne v1, v9, :cond_61

    .line 2014
    .line 2015
    iget-object v1, v2, Lf2/s;->o:Lf2/q$g;

    .line 2016
    .line 2017
    if-eqz v1, :cond_61

    .line 2018
    .line 2019
    iget-object v3, v1, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 2020
    .line 2021
    if-eqz v3, :cond_60

    .line 2022
    .line 2023
    invoke-virtual {v3}, Landroid/view/VelocityTracker;->recycle()V

    .line 2024
    .line 2025
    .line 2026
    const/4 v3, 0x0

    .line 2027
    iput-object v3, v1, Lf2/q$g;->a:Landroid/view/VelocityTracker;

    .line 2028
    .line 2029
    goto :goto_2d

    .line 2030
    :cond_60
    const/4 v3, 0x0

    .line 2031
    :goto_2d
    iput-object v3, v2, Lf2/s;->o:Lf2/q$g;

    .line 2032
    .line 2033
    iget v1, v0, Lf2/q;->c0:I

    .line 2034
    .line 2035
    const/4 v14, -0x1

    .line 2036
    if-eq v1, v14, :cond_61

    .line 2037
    .line 2038
    invoke-virtual {v2, v1, v0}, Lf2/s;->a(ILf2/q;)Z

    .line 2039
    .line 2040
    .line 2041
    :cond_61
    :goto_2e
    iget-object v0, v0, Lf2/q;->U:Lf2/s;

    .line 2042
    .line 2043
    iget-object v0, v0, Lf2/s;->c:Lf2/s$b;

    .line 2044
    .line 2045
    iget v1, v0, Lf2/s$b;->r:I

    .line 2046
    .line 2047
    and-int/lit8 v1, v1, 0x4

    .line 2048
    .line 2049
    if-eqz v1, :cond_62

    .line 2050
    .line 2051
    iget-object v0, v0, Lf2/s$b;->l:Lf2/v;

    .line 2052
    .line 2053
    iget-boolean v0, v0, Lf2/v;->m:Z

    .line 2054
    .line 2055
    return v0

    .line 2056
    :cond_62
    const/16 v18, 0x1

    .line 2057
    .line 2058
    return v18

    .line 2059
    :cond_63
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2060
    .line 2061
    .line 2062
    move-result v0

    .line 2063
    return v0
.end method

.method public final onViewAdded(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewAdded(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lf2/o;

    .line 5
    .line 6
    if-eqz v0, :cond_4

    .line 7
    .line 8
    check-cast p1, Lf2/o;

    .line 9
    .line 10
    iget-object v0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    iget-boolean v0, p1, Lf2/o;->j:Z

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-boolean v0, p1, Lf2/o;->k:Z

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    iget-object v0, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 51
    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    new-instance v0, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 60
    .line 61
    :cond_3
    iget-object p0, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :cond_4
    return-void
.end method

.method public final onViewRemoved(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->onViewRemoved(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final r(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v1, p0, Lf2/q;->l0:F

    .line 7
    .line 8
    iget v2, p0, Lf2/q;->k0:F

    .line 9
    .line 10
    cmpl-float v1, v1, v2

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-boolean v1, p0, Lf2/q;->o0:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iput v2, p0, Lf2/q;->l0:F

    .line 19
    .line 20
    :cond_1
    iget v1, p0, Lf2/q;->l0:F

    .line 21
    .line 22
    cmpl-float v2, v1, p1

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    :goto_0
    return-void

    .line 27
    :cond_2
    const/4 v2, 0x0

    .line 28
    iput-boolean v2, p0, Lf2/q;->t0:Z

    .line 29
    .line 30
    iput p1, p0, Lf2/q;->n0:F

    .line 31
    .line 32
    iget-object v3, v0, Lf2/s;->c:Lf2/s$b;

    .line 33
    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    iget v0, v3, Lf2/s$b;->h:I

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    iget v0, v0, Lf2/s;->j:I

    .line 40
    .line 41
    :goto_1
    int-to-float v0, v0

    .line 42
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 43
    .line 44
    div-float/2addr v0, v3

    .line 45
    iput v0, p0, Lf2/q;->j0:F

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lf2/q;->setProgress(F)V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    iput-object p1, p0, Lf2/q;->V:Lf2/p;

    .line 52
    .line 53
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 54
    .line 55
    invoke-virtual {p1}, Lf2/s;->d()Landroid/view/animation/Interpolator;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    .line 60
    .line 61
    iput-boolean v2, p0, Lf2/q;->o0:Z

    .line 62
    .line 63
    invoke-virtual {p0}, Lf2/q;->getNanoTime()J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    iput-wide v2, p0, Lf2/q;->i0:J

    .line 68
    .line 69
    const/4 p1, 0x1

    .line 70
    iput-boolean p1, p0, Lf2/q;->p0:Z

    .line 71
    .line 72
    iput v1, p0, Lf2/q;->k0:F

    .line 73
    .line 74
    iput v1, p0, Lf2/q;->l0:F

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final requestLayout()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lf2/q;->N0:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget v0, p0, Lf2/q;->c0:I

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v0, v0, Lf2/s;->c:Lf2/s$b;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget v0, v0, Lf2/s$b;->q:I

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v1, 0x2

    .line 24
    if-ne v0, v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    if-ge v1, v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object v3, p0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lf2/n;

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    iput-boolean v3, v2, Lf2/n;->d:Z

    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :goto_1
    return-void

    .line 52
    :cond_2
    invoke-super {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final s(Z)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, p0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lf2/n;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    iget-object v4, v3, Lf2/n;->b:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {v4}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const-string v5, "button"

    .line 30
    .line 31
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    iget-object v4, v3, Lf2/n;->A:[Lf2/k;

    .line 38
    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    move v4, v1

    .line 42
    :goto_1
    iget-object v5, v3, Lf2/n;->A:[Lf2/k;

    .line 43
    .line 44
    array-length v6, v5

    .line 45
    if-ge v4, v6, :cond_1

    .line 46
    .line 47
    aget-object v5, v5, v4

    .line 48
    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    const/high16 v6, -0x3d380000    # -100.0f

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_0
    const/high16 v6, 0x42c80000    # 100.0f

    .line 55
    .line 56
    :goto_2
    iget-object v7, v3, Lf2/n;->b:Landroid/view/View;

    .line 57
    .line 58
    invoke-virtual {v5, v7, v6}, Lf2/k;->g(Landroid/view/View;F)V

    .line 59
    .line 60
    .line 61
    add-int/lit8 v4, v4, 0x1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    return-void
.end method

.method public setDebugMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lf2/q;->r0:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDelayedApplicationOfInitialState(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lf2/q;->a1:Z

    .line 2
    .line 3
    return-void
.end method

.method public setInteractionEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lf2/q;->g0:Z

    .line 2
    .line 3
    return-void
.end method

.method public setInterpolatedProgress(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 11
    .line 12
    invoke-virtual {v0}, Lf2/s;->d()Landroid/view/animation/Interpolator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v0, p1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lf2/q;->setProgress(F)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p0, p1}, Lf2/q;->setProgress(F)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setOnHide(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lf2/q;->G0:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lf2/o;

    .line 19
    .line 20
    invoke-virtual {v2, p1}, Lf2/o;->setProgress(F)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public setOnShow(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lf2/q;->F0:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lf2/o;

    .line 19
    .line 20
    invoke-virtual {v2, p1}, Lf2/o;->setProgress(F)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public setProgress(F)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    const/high16 v2, 0x3f800000    # 1.0f

    .line 5
    .line 6
    if-ltz v1, :cond_0

    .line 7
    .line 8
    cmpl-float v3, p1, v2

    .line 9
    .line 10
    :cond_0
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    new-instance v0, Lf2/q$h;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 28
    .line 29
    iput p1, p0, Lf2/q$h;->a:F

    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    if-gtz v1, :cond_4

    .line 33
    .line 34
    iget v1, p0, Lf2/q;->l0:F

    .line 35
    .line 36
    cmpl-float v1, v1, v2

    .line 37
    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    iget v1, p0, Lf2/q;->c0:I

    .line 41
    .line 42
    iget v2, p0, Lf2/q;->d0:I

    .line 43
    .line 44
    if-ne v1, v2, :cond_3

    .line 45
    .line 46
    sget-object v1, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lf2/q;->setState(Lf2/q$j;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    iget v1, p0, Lf2/q;->b0:I

    .line 52
    .line 53
    iput v1, p0, Lf2/q;->c0:I

    .line 54
    .line 55
    iget v1, p0, Lf2/q;->l0:F

    .line 56
    .line 57
    cmpl-float v0, v1, v0

    .line 58
    .line 59
    if-nez v0, :cond_7

    .line 60
    .line 61
    sget-object v0, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    cmpl-float v1, p1, v2

    .line 68
    .line 69
    if-ltz v1, :cond_6

    .line 70
    .line 71
    iget v1, p0, Lf2/q;->l0:F

    .line 72
    .line 73
    cmpl-float v0, v1, v0

    .line 74
    .line 75
    if-nez v0, :cond_5

    .line 76
    .line 77
    iget v0, p0, Lf2/q;->c0:I

    .line 78
    .line 79
    iget v1, p0, Lf2/q;->b0:I

    .line 80
    .line 81
    if-ne v0, v1, :cond_5

    .line 82
    .line 83
    sget-object v0, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 86
    .line 87
    .line 88
    :cond_5
    iget v0, p0, Lf2/q;->d0:I

    .line 89
    .line 90
    iput v0, p0, Lf2/q;->c0:I

    .line 91
    .line 92
    iget v0, p0, Lf2/q;->l0:F

    .line 93
    .line 94
    cmpl-float v0, v0, v2

    .line 95
    .line 96
    if-nez v0, :cond_7

    .line 97
    .line 98
    sget-object v0, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_6
    const/4 v0, -0x1

    .line 105
    iput v0, p0, Lf2/q;->c0:I

    .line 106
    .line 107
    sget-object v0, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 108
    .line 109
    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 110
    .line 111
    .line 112
    :cond_7
    :goto_0
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 113
    .line 114
    if-nez v0, :cond_8

    .line 115
    .line 116
    return-void

    .line 117
    :cond_8
    const/4 v0, 0x1

    .line 118
    iput-boolean v0, p0, Lf2/q;->o0:Z

    .line 119
    .line 120
    iput p1, p0, Lf2/q;->n0:F

    .line 121
    .line 122
    iput p1, p0, Lf2/q;->k0:F

    .line 123
    .line 124
    const-wide/16 v1, -0x1

    .line 125
    .line 126
    iput-wide v1, p0, Lf2/q;->m0:J

    .line 127
    .line 128
    iput-wide v1, p0, Lf2/q;->i0:J

    .line 129
    .line 130
    const/4 p1, 0x0

    .line 131
    iput-object p1, p0, Lf2/q;->V:Lf2/p;

    .line 132
    .line 133
    iput-boolean v0, p0, Lf2/q;->p0:Z

    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public setScene(Lf2/s;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/ConstraintLayout;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput-boolean v0, p1, Lf2/s;->p:Z

    .line 8
    .line 9
    iget-object p1, p1, Lf2/s;->c:Lf2/s$b;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, Lf2/s$b;->l:Lf2/v;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lf2/v;->c(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lf2/q;->B()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public setStartState(I)V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lf2/q$h;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 19
    .line 20
    iput p1, p0, Lf2/q$h;->c:I

    .line 21
    .line 22
    iput p1, p0, Lf2/q$h;->d:I

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iput p1, p0, Lf2/q;->c0:I

    .line 26
    .line 27
    return-void
.end method

.method public setState(Lf2/q$j;)V
    .locals 4

    .line 1
    sget-object v0, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lf2/q;->c0:I

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v1, p0, Lf2/q;->b1:Lf2/q$j;

    .line 12
    .line 13
    iput-object p1, p0, Lf2/q;->b1:Lf2/q$j;

    .line 14
    .line 15
    sget-object v2, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 16
    .line 17
    if-ne v1, v2, :cond_1

    .line 18
    .line 19
    if-ne p1, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lf2/q;->u()V

    .line 22
    .line 23
    .line 24
    :cond_1
    sget-object v3, Lf2/q$c;->a:[I

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    aget v1, v3, v1

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq v1, v3, :cond_3

    .line 34
    .line 35
    const/4 v3, 0x2

    .line 36
    if-eq v1, v3, :cond_3

    .line 37
    .line 38
    const/4 v2, 0x3

    .line 39
    if-eq v1, v2, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    if-ne p1, v0, :cond_5

    .line 43
    .line 44
    invoke-virtual {p0}, Lf2/q;->v()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    if-ne p1, v2, :cond_4

    .line 49
    .line 50
    invoke-virtual {p0}, Lf2/q;->u()V

    .line 51
    .line 52
    .line 53
    :cond_4
    if-ne p1, v0, :cond_5

    .line 54
    .line 55
    invoke-virtual {p0}, Lf2/q;->v()V

    .line 56
    .line 57
    .line 58
    :cond_5
    :goto_0
    return-void
.end method

.method public setTransition(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    if-eqz v0, :cond_b

    .line 2
    iget-object v0, v0, Lf2/s;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf2/s$b;

    .line 4
    iget v2, v1, Lf2/s$b;->a:I

    if-ne v2, p1, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    .line 5
    :goto_0
    iget p1, v1, Lf2/s$b;->d:I

    .line 6
    iput p1, p0, Lf2/q;->b0:I

    .line 7
    iget p1, v1, Lf2/s$b;->c:I

    .line 8
    iput p1, p0, Lf2/q;->d0:I

    .line 9
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p1

    if-nez p1, :cond_3

    .line 10
    iget-object p1, p0, Lf2/q;->X0:Lf2/q$h;

    if-nez p1, :cond_2

    .line 11
    new-instance p1, Lf2/q$h;

    invoke-direct {p1, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    iput-object p1, p0, Lf2/q;->X0:Lf2/q$h;

    .line 12
    :cond_2
    iget-object p1, p0, Lf2/q;->X0:Lf2/q$h;

    iget v0, p0, Lf2/q;->b0:I

    .line 13
    iput v0, p1, Lf2/q$h;->c:I

    .line 14
    iget p0, p0, Lf2/q;->d0:I

    .line 15
    iput p0, p1, Lf2/q$h;->d:I

    return-void

    .line 16
    :cond_3
    iget p1, p0, Lf2/q;->c0:I

    iget v0, p0, Lf2/q;->b0:I

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    if-ne p1, v0, :cond_4

    move p1, v2

    goto :goto_1

    .line 17
    :cond_4
    iget v0, p0, Lf2/q;->d0:I

    if-ne p1, v0, :cond_5

    move p1, v3

    goto :goto_1

    :cond_5
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 18
    :goto_1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 19
    iput-object v1, v0, Lf2/s;->c:Lf2/s$b;

    .line 20
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    if-eqz v1, :cond_6

    .line 21
    iget-boolean v0, v0, Lf2/s;->p:Z

    invoke-virtual {v1, v0}, Lf2/v;->c(Z)V

    .line 22
    :cond_6
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    iget v1, p0, Lf2/q;->b0:I

    invoke-virtual {v0, v1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    move-result-object v0

    iget-object v1, p0, Lf2/q;->U:Lf2/s;

    iget v4, p0, Lf2/q;->d0:I

    invoke-virtual {v1, v4}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    move-result-object v1

    iget-object v4, p0, Lf2/q;->c1:Lf2/q$f;

    invoke-virtual {v4, v0, v1}, Lf2/q$f;->e(Landroidx/constraintlayout/widget/c;Landroidx/constraintlayout/widget/c;)V

    .line 23
    invoke-virtual {p0}, Lf2/q;->B()V

    .line 24
    iget v0, p0, Lf2/q;->l0:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_8

    cmpl-float v0, p1, v2

    if-nez v0, :cond_7

    const/4 v0, 0x1

    .line 25
    invoke-virtual {p0, v0}, Lf2/q;->s(Z)V

    .line 26
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    iget v1, p0, Lf2/q;->b0:I

    invoke-virtual {v0, v1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    goto :goto_2

    :cond_7
    cmpl-float v0, p1, v3

    if-nez v0, :cond_8

    const/4 v0, 0x0

    .line 27
    invoke-virtual {p0, v0}, Lf2/q;->s(Z)V

    .line 28
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    iget v1, p0, Lf2/q;->d0:I

    invoke-virtual {v0, v1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 29
    :cond_8
    :goto_2
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_9

    move v0, v2

    goto :goto_3

    :cond_9
    move v0, p1

    :goto_3
    iput v0, p0, Lf2/q;->l0:F

    .line 30
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_a

    .line 31
    invoke-static {}, Lf2/a;->a()V

    .line 32
    invoke-virtual {p0, v2}, Lf2/q;->r(F)V

    return-void

    .line 33
    :cond_a
    invoke-virtual {p0, p1}, Lf2/q;->setProgress(F)V

    :cond_b
    return-void
.end method

.method public setTransition(Lf2/s$b;)V
    .locals 3

    .line 34
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 35
    iput-object p1, v0, Lf2/s;->c:Lf2/s$b;

    if-eqz p1, :cond_0

    .line 36
    iget-object v1, p1, Lf2/s$b;->l:Lf2/v;

    if-eqz v1, :cond_0

    .line 37
    iget-boolean v0, v0, Lf2/s;->p:Z

    invoke-virtual {v1, v0}, Lf2/v;->c(Z)V

    .line 38
    :cond_0
    sget-object v0, Lf2/q$j;->SETUP:Lf2/q$j;

    invoke-virtual {p0, v0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 39
    iget v0, p0, Lf2/q;->c0:I

    iget-object v1, p0, Lf2/q;->U:Lf2/s;

    .line 40
    iget-object v1, v1, Lf2/s;->c:Lf2/s$b;

    const/4 v2, -0x1

    if-nez v1, :cond_1

    move v1, v2

    goto :goto_0

    .line 41
    :cond_1
    iget v1, v1, Lf2/s$b;->c:I

    :goto_0
    if-ne v0, v1, :cond_2

    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    iput v0, p0, Lf2/q;->l0:F

    .line 43
    iput v0, p0, Lf2/q;->k0:F

    .line 44
    iput v0, p0, Lf2/q;->n0:F

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    .line 45
    iput v0, p0, Lf2/q;->l0:F

    .line 46
    iput v0, p0, Lf2/q;->k0:F

    .line 47
    iput v0, p0, Lf2/q;->n0:F

    .line 48
    :goto_1
    iget p1, p1, Lf2/s$b;->r:I

    and-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_3

    const-wide/16 v0, -0x1

    goto :goto_2

    .line 49
    :cond_3
    invoke-virtual {p0}, Lf2/q;->getNanoTime()J

    move-result-wide v0

    :goto_2
    iput-wide v0, p0, Lf2/q;->m0:J

    .line 50
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    invoke-virtual {p1}, Lf2/s;->g()I

    move-result p1

    .line 51
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 52
    iget-object v1, v0, Lf2/s;->c:Lf2/s$b;

    if-nez v1, :cond_4

    goto :goto_3

    .line 53
    :cond_4
    iget v2, v1, Lf2/s$b;->c:I

    .line 54
    :goto_3
    iget v1, p0, Lf2/q;->b0:I

    if-ne p1, v1, :cond_5

    iget v1, p0, Lf2/q;->d0:I

    if-ne v2, v1, :cond_5

    return-void

    .line 55
    :cond_5
    iput p1, p0, Lf2/q;->b0:I

    .line 56
    iput v2, p0, Lf2/q;->d0:I

    .line 57
    invoke-virtual {v0, p1, v2}, Lf2/s;->m(II)V

    .line 58
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    iget v0, p0, Lf2/q;->b0:I

    invoke-virtual {p1, v0}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    move-result-object p1

    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    iget v1, p0, Lf2/q;->d0:I

    invoke-virtual {v0, v1}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    move-result-object v0

    iget-object v1, p0, Lf2/q;->c1:Lf2/q$f;

    invoke-virtual {v1, p1, v0}, Lf2/q$f;->e(Landroidx/constraintlayout/widget/c;Landroidx/constraintlayout/widget/c;)V

    .line 59
    iget p1, p0, Lf2/q;->b0:I

    iget v0, p0, Lf2/q;->d0:I

    .line 60
    iput p1, v1, Lf2/q$f;->e:I

    .line 61
    iput v0, v1, Lf2/q$f;->f:I

    .line 62
    invoke-virtual {v1}, Lf2/q$f;->f()V

    .line 63
    invoke-virtual {p0}, Lf2/q;->B()V

    return-void
.end method

.method public setTransitionDuration(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lf2/s;->c:Lf2/s$b;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const/16 p0, 0x8

    .line 11
    .line 12
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    iput p0, v0, Lf2/s$b;->h:I

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iput p1, p0, Lf2/s;->j:I

    .line 20
    .line 21
    return-void
.end method

.method public setTransitionListener(Lf2/q$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/q;->q0:Lf2/q$i;

    .line 2
    .line 3
    return-void
.end method

.method public setTransitionState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lf2/q$h;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lf2/q$h;-><init>(Lf2/q;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v1, "motion.progress"

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iput v1, v0, Lf2/q$h;->a:F

    .line 24
    .line 25
    const-string v1, "motion.velocity"

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iput v1, v0, Lf2/q$h;->b:F

    .line 32
    .line 33
    const-string v1, "motion.StartState"

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    iput v1, v0, Lf2/q$h;->c:I

    .line 40
    .line 41
    const-string v1, "motion.EndState"

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iput p1, v0, Lf2/q$h;->d:I

    .line 48
    .line 49
    invoke-super {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 56
    .line 57
    invoke-virtual {p0}, Lf2/q$h;->a()V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method public final t(Z)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, Lf2/q;->m0:J

    .line 4
    .line 5
    const-wide/16 v3, -0x1

    .line 6
    .line 7
    cmp-long v1, v1, v3

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    iput-wide v1, v0, Lf2/q;->m0:J

    .line 16
    .line 17
    :cond_0
    iget v1, v0, Lf2/q;->l0:F

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    cmpl-float v3, v1, v2

    .line 21
    .line 22
    const/4 v4, -0x1

    .line 23
    const/high16 v5, 0x3f800000    # 1.0f

    .line 24
    .line 25
    if-lez v3, :cond_1

    .line 26
    .line 27
    cmpg-float v3, v1, v5

    .line 28
    .line 29
    if-gez v3, :cond_1

    .line 30
    .line 31
    iput v4, v0, Lf2/q;->c0:I

    .line 32
    .line 33
    :cond_1
    iget-boolean v3, v0, Lf2/q;->E0:Z

    .line 34
    .line 35
    const/4 v6, 0x1

    .line 36
    const/4 v7, 0x0

    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    iget-boolean v3, v0, Lf2/q;->p0:Z

    .line 40
    .line 41
    if-eqz v3, :cond_28

    .line 42
    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    iget v3, v0, Lf2/q;->n0:F

    .line 46
    .line 47
    cmpl-float v3, v3, v1

    .line 48
    .line 49
    if-eqz v3, :cond_28

    .line 50
    .line 51
    :cond_2
    iget v3, v0, Lf2/q;->n0:F

    .line 52
    .line 53
    sub-float/2addr v3, v1

    .line 54
    invoke-static {v3}, Ljava/lang/Math;->signum(F)F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 59
    .line 60
    .line 61
    move-result-wide v8

    .line 62
    iget-object v3, v0, Lf2/q;->V:Lf2/p;

    .line 63
    .line 64
    const v10, 0x3089705f    # 1.0E-9f

    .line 65
    .line 66
    .line 67
    if-nez v3, :cond_3

    .line 68
    .line 69
    iget-wide v11, v0, Lf2/q;->m0:J

    .line 70
    .line 71
    sub-long v11, v8, v11

    .line 72
    .line 73
    long-to-float v11, v11

    .line 74
    mul-float/2addr v11, v1

    .line 75
    mul-float/2addr v11, v10

    .line 76
    iget v12, v0, Lf2/q;->j0:F

    .line 77
    .line 78
    div-float/2addr v11, v12

    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move v11, v2

    .line 81
    :goto_0
    iget v12, v0, Lf2/q;->l0:F

    .line 82
    .line 83
    add-float/2addr v12, v11

    .line 84
    iget-boolean v13, v0, Lf2/q;->o0:Z

    .line 85
    .line 86
    if-eqz v13, :cond_4

    .line 87
    .line 88
    iget v12, v0, Lf2/q;->n0:F

    .line 89
    .line 90
    :cond_4
    cmpl-float v13, v1, v2

    .line 91
    .line 92
    if-lez v13, :cond_5

    .line 93
    .line 94
    iget v14, v0, Lf2/q;->n0:F

    .line 95
    .line 96
    cmpl-float v14, v12, v14

    .line 97
    .line 98
    if-gez v14, :cond_6

    .line 99
    .line 100
    :cond_5
    cmpg-float v14, v1, v2

    .line 101
    .line 102
    if-gtz v14, :cond_7

    .line 103
    .line 104
    iget v14, v0, Lf2/q;->n0:F

    .line 105
    .line 106
    cmpg-float v14, v12, v14

    .line 107
    .line 108
    if-gtz v14, :cond_7

    .line 109
    .line 110
    :cond_6
    iget v12, v0, Lf2/q;->n0:F

    .line 111
    .line 112
    iput-boolean v7, v0, Lf2/q;->p0:Z

    .line 113
    .line 114
    move v14, v6

    .line 115
    goto :goto_1

    .line 116
    :cond_7
    move v14, v7

    .line 117
    :goto_1
    iput v12, v0, Lf2/q;->l0:F

    .line 118
    .line 119
    iput v12, v0, Lf2/q;->k0:F

    .line 120
    .line 121
    iput-wide v8, v0, Lf2/q;->m0:J

    .line 122
    .line 123
    const v15, 0x3727c5ac    # 1.0E-5f

    .line 124
    .line 125
    .line 126
    if-eqz v3, :cond_f

    .line 127
    .line 128
    if-nez v14, :cond_f

    .line 129
    .line 130
    iget-boolean v14, v0, Lf2/q;->t0:Z

    .line 131
    .line 132
    if-eqz v14, :cond_d

    .line 133
    .line 134
    iget-wide v11, v0, Lf2/q;->i0:J

    .line 135
    .line 136
    sub-long v11, v8, v11

    .line 137
    .line 138
    long-to-float v11, v11

    .line 139
    mul-float/2addr v11, v10

    .line 140
    invoke-interface {v3, v11}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    iget-object v10, v0, Lf2/q;->V:Lf2/p;

    .line 145
    .line 146
    iget-object v11, v0, Lf2/q;->u0:Le2/b;

    .line 147
    .line 148
    const/4 v12, 0x2

    .line 149
    if-ne v10, v11, :cond_9

    .line 150
    .line 151
    iget-object v10, v11, Le2/b;->c:LX1/m;

    .line 152
    .line 153
    invoke-interface {v10}, LX1/m;->b()Z

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-eqz v10, :cond_8

    .line 158
    .line 159
    move v10, v12

    .line 160
    goto :goto_2

    .line 161
    :cond_8
    move v10, v6

    .line 162
    goto :goto_2

    .line 163
    :cond_9
    move v10, v7

    .line 164
    :goto_2
    iput v3, v0, Lf2/q;->l0:F

    .line 165
    .line 166
    iput-wide v8, v0, Lf2/q;->m0:J

    .line 167
    .line 168
    iget-object v8, v0, Lf2/q;->V:Lf2/p;

    .line 169
    .line 170
    if-eqz v8, :cond_c

    .line 171
    .line 172
    invoke-virtual {v8}, Lf2/p;->a()F

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    iput v8, v0, Lf2/q;->a0:F

    .line 177
    .line 178
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 179
    .line 180
    .line 181
    move-result v9

    .line 182
    iget v11, v0, Lf2/q;->j0:F

    .line 183
    .line 184
    mul-float/2addr v9, v11

    .line 185
    cmpg-float v9, v9, v15

    .line 186
    .line 187
    if-gtz v9, :cond_a

    .line 188
    .line 189
    if-ne v10, v12, :cond_a

    .line 190
    .line 191
    iput-boolean v7, v0, Lf2/q;->p0:Z

    .line 192
    .line 193
    :cond_a
    cmpl-float v9, v8, v2

    .line 194
    .line 195
    if-lez v9, :cond_b

    .line 196
    .line 197
    cmpl-float v9, v3, v5

    .line 198
    .line 199
    if-ltz v9, :cond_b

    .line 200
    .line 201
    iput v5, v0, Lf2/q;->l0:F

    .line 202
    .line 203
    iput-boolean v7, v0, Lf2/q;->p0:Z

    .line 204
    .line 205
    move v3, v5

    .line 206
    :cond_b
    cmpg-float v8, v8, v2

    .line 207
    .line 208
    if-gez v8, :cond_c

    .line 209
    .line 210
    cmpg-float v8, v3, v2

    .line 211
    .line 212
    if-gtz v8, :cond_c

    .line 213
    .line 214
    iput v2, v0, Lf2/q;->l0:F

    .line 215
    .line 216
    iput-boolean v7, v0, Lf2/q;->p0:Z

    .line 217
    .line 218
    move v12, v2

    .line 219
    goto :goto_5

    .line 220
    :cond_c
    move v12, v3

    .line 221
    goto :goto_5

    .line 222
    :cond_d
    invoke-interface {v3, v12}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    iget-object v8, v0, Lf2/q;->V:Lf2/p;

    .line 227
    .line 228
    if-eqz v8, :cond_e

    .line 229
    .line 230
    invoke-virtual {v8}, Lf2/p;->a()F

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    iput v8, v0, Lf2/q;->a0:F

    .line 235
    .line 236
    goto :goto_3

    .line 237
    :cond_e
    add-float/2addr v12, v11

    .line 238
    invoke-interface {v8, v12}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    sub-float/2addr v8, v3

    .line 243
    mul-float/2addr v8, v1

    .line 244
    div-float/2addr v8, v11

    .line 245
    iput v8, v0, Lf2/q;->a0:F

    .line 246
    .line 247
    :goto_3
    move v12, v3

    .line 248
    :goto_4
    move v10, v7

    .line 249
    goto :goto_5

    .line 250
    :cond_f
    iput v11, v0, Lf2/q;->a0:F

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :goto_5
    iget v3, v0, Lf2/q;->a0:F

    .line 254
    .line 255
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    cmpl-float v3, v3, v15

    .line 260
    .line 261
    if-lez v3, :cond_10

    .line 262
    .line 263
    sget-object v3, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 264
    .line 265
    invoke-virtual {v0, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 266
    .line 267
    .line 268
    :cond_10
    if-eq v10, v6, :cond_15

    .line 269
    .line 270
    if-lez v13, :cond_11

    .line 271
    .line 272
    iget v3, v0, Lf2/q;->n0:F

    .line 273
    .line 274
    cmpl-float v3, v12, v3

    .line 275
    .line 276
    if-gez v3, :cond_12

    .line 277
    .line 278
    :cond_11
    cmpg-float v3, v1, v2

    .line 279
    .line 280
    if-gtz v3, :cond_13

    .line 281
    .line 282
    iget v3, v0, Lf2/q;->n0:F

    .line 283
    .line 284
    cmpg-float v3, v12, v3

    .line 285
    .line 286
    if-gtz v3, :cond_13

    .line 287
    .line 288
    :cond_12
    iget v12, v0, Lf2/q;->n0:F

    .line 289
    .line 290
    iput-boolean v7, v0, Lf2/q;->p0:Z

    .line 291
    .line 292
    :cond_13
    cmpl-float v3, v12, v5

    .line 293
    .line 294
    if-gez v3, :cond_14

    .line 295
    .line 296
    cmpg-float v3, v12, v2

    .line 297
    .line 298
    if-gtz v3, :cond_15

    .line 299
    .line 300
    :cond_14
    iput-boolean v7, v0, Lf2/q;->p0:Z

    .line 301
    .line 302
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 303
    .line 304
    invoke-virtual {v0, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 305
    .line 306
    .line 307
    :cond_15
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 308
    .line 309
    .line 310
    move-result v3

    .line 311
    iput-boolean v7, v0, Lf2/q;->E0:Z

    .line 312
    .line 313
    invoke-virtual {v0}, Lf2/q;->getNanoTime()J

    .line 314
    .line 315
    .line 316
    move-result-wide v16

    .line 317
    iput v12, v0, Lf2/q;->U0:F

    .line 318
    .line 319
    iget-object v8, v0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    .line 320
    .line 321
    if-nez v8, :cond_16

    .line 322
    .line 323
    move v15, v12

    .line 324
    goto :goto_6

    .line 325
    :cond_16
    invoke-interface {v8, v12}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    move v15, v8

    .line 330
    :goto_6
    iget-object v8, v0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    .line 331
    .line 332
    if-eqz v8, :cond_17

    .line 333
    .line 334
    iget v9, v0, Lf2/q;->j0:F

    .line 335
    .line 336
    div-float v9, v1, v9

    .line 337
    .line 338
    add-float/2addr v9, v12

    .line 339
    invoke-interface {v8, v9}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    iput v8, v0, Lf2/q;->a0:F

    .line 344
    .line 345
    iget-object v9, v0, Lf2/q;->W:Landroid/view/animation/Interpolator;

    .line 346
    .line 347
    invoke-interface {v9, v12}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 348
    .line 349
    .line 350
    move-result v9

    .line 351
    sub-float/2addr v8, v9

    .line 352
    iput v8, v0, Lf2/q;->a0:F

    .line 353
    .line 354
    :cond_17
    move v8, v7

    .line 355
    :goto_7
    if-ge v8, v3, :cond_19

    .line 356
    .line 357
    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    iget-object v10, v0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 362
    .line 363
    invoke-virtual {v10, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    move-object v14, v10

    .line 368
    check-cast v14, Lf2/n;

    .line 369
    .line 370
    if-eqz v14, :cond_18

    .line 371
    .line 372
    iget-boolean v10, v0, Lf2/q;->E0:Z

    .line 373
    .line 374
    iget-object v11, v0, Lf2/q;->V0:LM0/k;

    .line 375
    .line 376
    move-object/from16 v19, v9

    .line 377
    .line 378
    move-object/from16 v18, v11

    .line 379
    .line 380
    invoke-virtual/range {v14 .. v19}, Lf2/n;->d(FJLM0/k;Landroid/view/View;)Z

    .line 381
    .line 382
    .line 383
    move-result v9

    .line 384
    or-int/2addr v9, v10

    .line 385
    iput-boolean v9, v0, Lf2/q;->E0:Z

    .line 386
    .line 387
    :cond_18
    add-int/lit8 v8, v8, 0x1

    .line 388
    .line 389
    goto :goto_7

    .line 390
    :cond_19
    if-lez v13, :cond_1a

    .line 391
    .line 392
    iget v3, v0, Lf2/q;->n0:F

    .line 393
    .line 394
    cmpl-float v3, v12, v3

    .line 395
    .line 396
    if-gez v3, :cond_1b

    .line 397
    .line 398
    :cond_1a
    cmpg-float v3, v1, v2

    .line 399
    .line 400
    if-gtz v3, :cond_1c

    .line 401
    .line 402
    iget v3, v0, Lf2/q;->n0:F

    .line 403
    .line 404
    cmpg-float v3, v12, v3

    .line 405
    .line 406
    if-gtz v3, :cond_1c

    .line 407
    .line 408
    :cond_1b
    move v3, v6

    .line 409
    goto :goto_8

    .line 410
    :cond_1c
    move v3, v7

    .line 411
    :goto_8
    iget-boolean v8, v0, Lf2/q;->E0:Z

    .line 412
    .line 413
    if-nez v8, :cond_1d

    .line 414
    .line 415
    iget-boolean v8, v0, Lf2/q;->p0:Z

    .line 416
    .line 417
    if-nez v8, :cond_1d

    .line 418
    .line 419
    if-eqz v3, :cond_1d

    .line 420
    .line 421
    sget-object v8, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 422
    .line 423
    invoke-virtual {v0, v8}, Lf2/q;->setState(Lf2/q$j;)V

    .line 424
    .line 425
    .line 426
    :cond_1d
    iget-boolean v8, v0, Lf2/q;->N0:Z

    .line 427
    .line 428
    if-eqz v8, :cond_1e

    .line 429
    .line 430
    invoke-virtual {v0}, Lf2/q;->requestLayout()V

    .line 431
    .line 432
    .line 433
    :cond_1e
    iget-boolean v8, v0, Lf2/q;->E0:Z

    .line 434
    .line 435
    xor-int/2addr v3, v6

    .line 436
    or-int/2addr v3, v8

    .line 437
    iput-boolean v3, v0, Lf2/q;->E0:Z

    .line 438
    .line 439
    cmpg-float v3, v12, v2

    .line 440
    .line 441
    if-gtz v3, :cond_1f

    .line 442
    .line 443
    iget v3, v0, Lf2/q;->b0:I

    .line 444
    .line 445
    if-eq v3, v4, :cond_1f

    .line 446
    .line 447
    iget v4, v0, Lf2/q;->c0:I

    .line 448
    .line 449
    if-eq v4, v3, :cond_1f

    .line 450
    .line 451
    iput v3, v0, Lf2/q;->c0:I

    .line 452
    .line 453
    iget-object v4, v0, Lf2/q;->U:Lf2/s;

    .line 454
    .line 455
    invoke-virtual {v4, v3}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/widget/c;->a(Lf2/q;)V

    .line 460
    .line 461
    .line 462
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 463
    .line 464
    invoke-virtual {v0, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 465
    .line 466
    .line 467
    move v7, v6

    .line 468
    :cond_1f
    float-to-double v3, v12

    .line 469
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 470
    .line 471
    cmpl-double v3, v3, v8

    .line 472
    .line 473
    if-ltz v3, :cond_20

    .line 474
    .line 475
    iget v3, v0, Lf2/q;->c0:I

    .line 476
    .line 477
    iget v4, v0, Lf2/q;->d0:I

    .line 478
    .line 479
    if-eq v3, v4, :cond_20

    .line 480
    .line 481
    iput v4, v0, Lf2/q;->c0:I

    .line 482
    .line 483
    iget-object v3, v0, Lf2/q;->U:Lf2/s;

    .line 484
    .line 485
    invoke-virtual {v3, v4}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/widget/c;->a(Lf2/q;)V

    .line 490
    .line 491
    .line 492
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 493
    .line 494
    invoke-virtual {v0, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 495
    .line 496
    .line 497
    move v7, v6

    .line 498
    :cond_20
    iget-boolean v3, v0, Lf2/q;->E0:Z

    .line 499
    .line 500
    if-nez v3, :cond_24

    .line 501
    .line 502
    iget-boolean v3, v0, Lf2/q;->p0:Z

    .line 503
    .line 504
    if-eqz v3, :cond_21

    .line 505
    .line 506
    goto :goto_9

    .line 507
    :cond_21
    if-lez v13, :cond_22

    .line 508
    .line 509
    cmpl-float v3, v12, v5

    .line 510
    .line 511
    if-eqz v3, :cond_23

    .line 512
    .line 513
    :cond_22
    cmpg-float v3, v1, v2

    .line 514
    .line 515
    if-gez v3, :cond_25

    .line 516
    .line 517
    cmpl-float v3, v12, v2

    .line 518
    .line 519
    if-nez v3, :cond_25

    .line 520
    .line 521
    :cond_23
    sget-object v3, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 522
    .line 523
    invoke-virtual {v0, v3}, Lf2/q;->setState(Lf2/q$j;)V

    .line 524
    .line 525
    .line 526
    goto :goto_a

    .line 527
    :cond_24
    :goto_9
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 528
    .line 529
    .line 530
    :cond_25
    :goto_a
    iget-boolean v3, v0, Lf2/q;->E0:Z

    .line 531
    .line 532
    if-nez v3, :cond_28

    .line 533
    .line 534
    iget-boolean v3, v0, Lf2/q;->p0:Z

    .line 535
    .line 536
    if-nez v3, :cond_28

    .line 537
    .line 538
    if-lez v13, :cond_26

    .line 539
    .line 540
    cmpl-float v3, v12, v5

    .line 541
    .line 542
    if-eqz v3, :cond_27

    .line 543
    .line 544
    :cond_26
    cmpg-float v1, v1, v2

    .line 545
    .line 546
    if-gez v1, :cond_28

    .line 547
    .line 548
    cmpl-float v1, v12, v2

    .line 549
    .line 550
    if-nez v1, :cond_28

    .line 551
    .line 552
    :cond_27
    invoke-virtual {v0}, Lf2/q;->z()V

    .line 553
    .line 554
    .line 555
    :cond_28
    iget v1, v0, Lf2/q;->l0:F

    .line 556
    .line 557
    cmpl-float v3, v1, v5

    .line 558
    .line 559
    if-ltz v3, :cond_2a

    .line 560
    .line 561
    iget v1, v0, Lf2/q;->c0:I

    .line 562
    .line 563
    iget v2, v0, Lf2/q;->d0:I

    .line 564
    .line 565
    if-eq v1, v2, :cond_29

    .line 566
    .line 567
    goto :goto_b

    .line 568
    :cond_29
    move v6, v7

    .line 569
    :goto_b
    iput v2, v0, Lf2/q;->c0:I

    .line 570
    .line 571
    :goto_c
    move v7, v6

    .line 572
    goto :goto_e

    .line 573
    :cond_2a
    cmpg-float v1, v1, v2

    .line 574
    .line 575
    if-gtz v1, :cond_2c

    .line 576
    .line 577
    iget v1, v0, Lf2/q;->c0:I

    .line 578
    .line 579
    iget v2, v0, Lf2/q;->b0:I

    .line 580
    .line 581
    if-eq v1, v2, :cond_2b

    .line 582
    .line 583
    goto :goto_d

    .line 584
    :cond_2b
    move v6, v7

    .line 585
    :goto_d
    iput v2, v0, Lf2/q;->c0:I

    .line 586
    .line 587
    goto :goto_c

    .line 588
    :cond_2c
    :goto_e
    iget-boolean v1, v0, Lf2/q;->d1:Z

    .line 589
    .line 590
    or-int/2addr v1, v7

    .line 591
    iput-boolean v1, v0, Lf2/q;->d1:Z

    .line 592
    .line 593
    if-eqz v7, :cond_2d

    .line 594
    .line 595
    iget-boolean v1, v0, Lf2/q;->W0:Z

    .line 596
    .line 597
    if-nez v1, :cond_2d

    .line 598
    .line 599
    invoke-virtual {v0}, Lf2/q;->requestLayout()V

    .line 600
    .line 601
    .line 602
    :cond_2d
    iget v1, v0, Lf2/q;->l0:F

    .line 603
    .line 604
    iput v1, v0, Lf2/q;->k0:F

    .line 605
    .line 606
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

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
    iget v2, p0, Lf2/q;->b0:I

    .line 11
    .line 12
    invoke-static {v0, v2}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, "->"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v2, p0, Lf2/q;->d0:I

    .line 25
    .line 26
    invoke-static {v0, v2}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, " (pos:"

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v0, p0, Lf2/q;->l0:F

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, " Dpos/Dt:"

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget p0, p0, Lf2/q;->a0:F

    .line 49
    .line 50
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public final u()V
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/q;->q0:Lf2/q$i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lf2/q;->M0:F

    .line 16
    .line 17
    iget v1, p0, Lf2/q;->k0:F

    .line 18
    .line 19
    cmpl-float v0, v0, v1

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget v0, p0, Lf2/q;->L0:I

    .line 24
    .line 25
    const/4 v1, -0x1

    .line 26
    if-eq v0, v1, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lf2/q$i;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iput v1, p0, Lf2/q;->L0:I

    .line 53
    .line 54
    iget v0, p0, Lf2/q;->k0:F

    .line 55
    .line 56
    iput v0, p0, Lf2/q;->M0:F

    .line 57
    .line 58
    iget-object p0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 59
    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lf2/q$i;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    return-void
.end method

.method public final v()V
    .locals 4

    .line 1
    iget-object v0, p0, Lf2/q;->q0:Lf2/q$i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lf2/q;->H0:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lf2/q;->L0:I

    .line 16
    .line 17
    const/4 v1, -0x1

    .line 18
    if-ne v0, v1, :cond_2

    .line 19
    .line 20
    iget v0, p0, Lf2/q;->c0:I

    .line 21
    .line 22
    iput v0, p0, Lf2/q;->L0:I

    .line 23
    .line 24
    iget-object v0, p0, Lf2/q;->h1:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-static {v2, v0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move v2, v1

    .line 45
    :goto_0
    iget v3, p0, Lf2/q;->c0:I

    .line 46
    .line 47
    if-eq v2, v3, :cond_2

    .line 48
    .line 49
    if-eq v3, v1, :cond_2

    .line 50
    .line 51
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-virtual {p0}, Lf2/q;->A()V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Lf2/q;->Y0:LA3/i;

    .line 62
    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0}, LA3/i;->run()V

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void
.end method

.method public final w(IFFF[F)V
    .locals 12

    .line 1
    invoke-virtual/range {p0 .. p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->c(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lf2/q;->h0:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lf2/n;

    .line 12
    .line 13
    if-eqz p0, :cond_4

    .line 14
    .line 15
    iget-object p1, p0, Lf2/n;->v:[F

    .line 16
    .line 17
    invoke-virtual {p0, p2, p1}, Lf2/n;->a(F[F)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lf2/n;->j:[LX1/b;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    aget-object v2, v2, v3

    .line 27
    .line 28
    float-to-double v4, v1

    .line 29
    iget-object v1, p0, Lf2/n;->q:[D

    .line 30
    .line 31
    invoke-virtual {v2, v4, v5, v1}, LX1/b;->e(D[D)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lf2/n;->j:[LX1/b;

    .line 35
    .line 36
    aget-object v1, v1, v3

    .line 37
    .line 38
    iget-object v2, p0, Lf2/n;->p:[D

    .line 39
    .line 40
    invoke-virtual {v1, v4, v5, v2}, LX1/b;->c(D[D)V

    .line 41
    .line 42
    .line 43
    aget p1, p1, v3

    .line 44
    .line 45
    :goto_0
    iget-object v10, p0, Lf2/n;->q:[D

    .line 46
    .line 47
    array-length v1, v10

    .line 48
    if-ge v3, v1, :cond_0

    .line 49
    .line 50
    aget-wide v1, v10, v3

    .line 51
    .line 52
    float-to-double v6, p1

    .line 53
    mul-double/2addr v1, v6

    .line 54
    aput-wide v1, v10, v3

    .line 55
    .line 56
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iget-object p1, p0, Lf2/n;->k:LX1/a;

    .line 60
    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    iget-object v1, p0, Lf2/n;->p:[D

    .line 64
    .line 65
    array-length v2, v1

    .line 66
    if-lez v2, :cond_3

    .line 67
    .line 68
    invoke-virtual {p1, v4, v5, v1}, LX1/a;->c(D[D)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lf2/n;->k:LX1/a;

    .line 72
    .line 73
    iget-object v1, p0, Lf2/n;->q:[D

    .line 74
    .line 75
    invoke-virtual {p1, v4, v5, v1}, LX1/a;->e(D[D)V

    .line 76
    .line 77
    .line 78
    iget-object v9, p0, Lf2/n;->o:[I

    .line 79
    .line 80
    iget-object v10, p0, Lf2/n;->q:[D

    .line 81
    .line 82
    iget-object v11, p0, Lf2/n;->p:[D

    .line 83
    .line 84
    iget-object p0, p0, Lf2/n;->f:Lf2/r;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move v6, p3

    .line 90
    move/from16 v7, p4

    .line 91
    .line 92
    move-object/from16 v8, p5

    .line 93
    .line 94
    invoke-static/range {v6 .. v11}, Lf2/r;->o(FF[F[I[D[D)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    iget-object v9, p0, Lf2/n;->o:[I

    .line 99
    .line 100
    iget-object v11, p0, Lf2/n;->p:[D

    .line 101
    .line 102
    iget-object p0, p0, Lf2/n;->f:Lf2/r;

    .line 103
    .line 104
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    move v6, p3

    .line 108
    move/from16 v7, p4

    .line 109
    .line 110
    move-object/from16 v8, p5

    .line 111
    .line 112
    invoke-static/range {v6 .. v11}, Lf2/r;->o(FF[F[I[D[D)V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_2
    iget-object p1, p0, Lf2/n;->g:Lf2/r;

    .line 117
    .line 118
    iget v1, p1, Lf2/r;->e:F

    .line 119
    .line 120
    iget-object p0, p0, Lf2/n;->f:Lf2/r;

    .line 121
    .line 122
    iget v2, p0, Lf2/r;->e:F

    .line 123
    .line 124
    sub-float/2addr v1, v2

    .line 125
    iget v2, p1, Lf2/r;->f:F

    .line 126
    .line 127
    iget v4, p0, Lf2/r;->f:F

    .line 128
    .line 129
    sub-float/2addr v2, v4

    .line 130
    iget v4, p1, Lf2/r;->g:F

    .line 131
    .line 132
    iget v5, p0, Lf2/r;->g:F

    .line 133
    .line 134
    sub-float/2addr v4, v5

    .line 135
    iget p1, p1, Lf2/r;->h:F

    .line 136
    .line 137
    iget p0, p0, Lf2/r;->h:F

    .line 138
    .line 139
    sub-float/2addr p1, p0

    .line 140
    add-float/2addr v4, v1

    .line 141
    add-float/2addr p1, v2

    .line 142
    const/high16 p0, 0x3f800000    # 1.0f

    .line 143
    .line 144
    sub-float v5, p0, p3

    .line 145
    .line 146
    mul-float/2addr v5, v1

    .line 147
    mul-float/2addr v4, p3

    .line 148
    add-float/2addr v4, v5

    .line 149
    aput v4, p5, v3

    .line 150
    .line 151
    sub-float p0, p0, p4

    .line 152
    .line 153
    mul-float/2addr p0, v2

    .line 154
    mul-float p1, p1, p4

    .line 155
    .line 156
    add-float/2addr p1, p0

    .line 157
    const/4 p0, 0x1

    .line 158
    aput p1, p5, p0

    .line 159
    .line 160
    :cond_3
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_4
    if-nez v0, :cond_5

    .line 165
    .line 166
    return-void

    .line 167
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    return-void
.end method

.method public final x(FFLandroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    instance-of v0, p3, Landroid/view/ViewGroup;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    move-object v0, p3

    .line 7
    check-cast v0, Landroid/view/ViewGroup;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sub-int/2addr v2, v1

    .line 14
    :goto_0
    if-ltz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    int-to-float v4, v4

    .line 25
    add-float/2addr v4, p1

    .line 26
    invoke-virtual {p3}, Landroid/view/View;->getScrollX()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    int-to-float v5, v5

    .line 31
    sub-float/2addr v4, v5

    .line 32
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    int-to-float v5, v5

    .line 37
    add-float/2addr v5, p2

    .line 38
    invoke-virtual {p3}, Landroid/view/View;->getScrollY()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    int-to-float v6, v6

    .line 43
    sub-float/2addr v5, v6

    .line 44
    invoke-virtual {p0, v4, v5, v3, p4}, Lf2/q;->x(FFLandroid/view/View;Landroid/view/MotionEvent;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    move v0, v1

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    :goto_1
    if-nez v0, :cond_5

    .line 57
    .line 58
    invoke-virtual {p3}, Landroid/view/View;->getRight()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    int-to-float v2, v2

    .line 63
    add-float/2addr v2, p1

    .line 64
    invoke-virtual {p3}, Landroid/view/View;->getLeft()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    int-to-float v3, v3

    .line 69
    sub-float/2addr v2, v3

    .line 70
    invoke-virtual {p3}, Landroid/view/View;->getBottom()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    int-to-float v3, v3

    .line 75
    add-float/2addr v3, p2

    .line 76
    invoke-virtual {p3}, Landroid/view/View;->getTop()I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    int-to-float v4, v4

    .line 81
    sub-float/2addr v3, v4

    .line 82
    iget-object v4, p0, Lf2/q;->e1:Landroid/graphics/RectF;

    .line 83
    .line 84
    invoke-virtual {v4, p1, p2, v2, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p4}, Landroid/view/MotionEvent;->getAction()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-nez v2, :cond_2

    .line 92
    .line 93
    invoke-virtual {p4}, Landroid/view/MotionEvent;->getX()F

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    invoke-virtual {p4}, Landroid/view/MotionEvent;->getY()F

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    invoke-virtual {v4, v2, v3}, Landroid/graphics/RectF;->contains(FF)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    :cond_2
    neg-float p1, p1

    .line 108
    neg-float p2, p2

    .line 109
    invoke-virtual {p3}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2}, Landroid/graphics/Matrix;->isIdentity()Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_3

    .line 118
    .line 119
    invoke-virtual {p4, p1, p2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p3, p4}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    neg-float p1, p1

    .line 127
    neg-float p2, p2

    .line 128
    invoke-virtual {p4, p1, p2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    invoke-static {p4}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 133
    .line 134
    .line 135
    move-result-object p4

    .line 136
    invoke-virtual {p4, p1, p2}, Landroid/view/MotionEvent;->offsetLocation(FF)V

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lf2/q;->g1:Landroid/graphics/Matrix;

    .line 140
    .line 141
    if-nez p1, :cond_4

    .line 142
    .line 143
    new-instance p1, Landroid/graphics/Matrix;

    .line 144
    .line 145
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 146
    .line 147
    .line 148
    iput-object p1, p0, Lf2/q;->g1:Landroid/graphics/Matrix;

    .line 149
    .line 150
    :cond_4
    iget-object p1, p0, Lf2/q;->g1:Landroid/graphics/Matrix;

    .line 151
    .line 152
    invoke-virtual {v2, p1}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 153
    .line 154
    .line 155
    iget-object p0, p0, Lf2/q;->g1:Landroid/graphics/Matrix;

    .line 156
    .line 157
    invoke-virtual {p4, p0}, Landroid/view/MotionEvent;->transform(Landroid/graphics/Matrix;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p3, p4}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    invoke-virtual {p4}, Landroid/view/MotionEvent;->recycle()V

    .line 165
    .line 166
    .line 167
    :goto_2
    if-eqz p0, :cond_5

    .line 168
    .line 169
    return v1

    .line 170
    :cond_5
    return v0
.end method

.method public final y(Landroid/util/AttributeSet;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput-boolean v0, Lf2/q;->i1:Z

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p1, :cond_8

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Lg2/d;->o:[I

    .line 16
    .line 17
    invoke-virtual {v2, p1, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x1

    .line 26
    move v4, v1

    .line 27
    move v5, v3

    .line 28
    :goto_0
    if-ge v4, v2, :cond_7

    .line 29
    .line 30
    invoke-virtual {p1, v4}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const/4 v7, 0x2

    .line 35
    if-ne v6, v7, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1, v6, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    new-instance v7, Lf2/s;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    invoke-direct {v7, v8, p0, v6}, Lf2/s;-><init>(Landroid/content/Context;Lf2/q;I)V

    .line 48
    .line 49
    .line 50
    iput-object v7, p0, Lf2/q;->U:Lf2/s;

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_0
    if-ne v6, v3, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1, v6, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    iput v6, p0, Lf2/q;->c0:I

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_1
    const/4 v8, 0x4

    .line 63
    if-ne v6, v8, :cond_2

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    invoke-virtual {p1, v6, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    iput v6, p0, Lf2/q;->n0:F

    .line 71
    .line 72
    iput-boolean v3, p0, Lf2/q;->p0:Z

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    if-nez v6, :cond_3

    .line 76
    .line 77
    invoke-virtual {p1, v6, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    const/4 v8, 0x5

    .line 83
    if-ne v6, v8, :cond_5

    .line 84
    .line 85
    iget v8, p0, Lf2/q;->r0:I

    .line 86
    .line 87
    if-nez v8, :cond_6

    .line 88
    .line 89
    invoke-virtual {p1, v6, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_4

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    move v7, v1

    .line 97
    :goto_1
    iput v7, p0, Lf2/q;->r0:I

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_5
    const/4 v7, 0x3

    .line 101
    if-ne v6, v7, :cond_6

    .line 102
    .line 103
    invoke-virtual {p1, v6, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    iput v6, p0, Lf2/q;->r0:I

    .line 108
    .line 109
    :cond_6
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 113
    .line 114
    .line 115
    if-nez v5, :cond_8

    .line 116
    .line 117
    const/4 p1, 0x0

    .line 118
    iput-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 119
    .line 120
    :cond_8
    iget p1, p0, Lf2/q;->r0:I

    .line 121
    .line 122
    if-eqz p1, :cond_e

    .line 123
    .line 124
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 125
    .line 126
    if-nez p1, :cond_9

    .line 127
    .line 128
    goto/16 :goto_7

    .line 129
    .line 130
    :cond_9
    invoke-virtual {p1}, Lf2/s;->g()I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    iget-object v2, p0, Lf2/q;->U:Lf2/s;

    .line 135
    .line 136
    invoke-virtual {v2}, Lf2/s;->g()I

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    invoke-virtual {v2, v3}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-static {v3, p1}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    move v3, v1

    .line 156
    :goto_3
    if-ge v3, p1, :cond_b

    .line 157
    .line 158
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-virtual {v4}, Landroid/view/View;->getId()I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    invoke-virtual {v2, v5}, Landroidx/constraintlayout/widget/c;->j(I)Landroidx/constraintlayout/widget/c$a;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    if-nez v5, :cond_a

    .line 171
    .line 172
    invoke-static {v4}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_b
    iget-object p1, v2, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 179
    .line 180
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    new-array v3, v1, [Ljava/lang/Integer;

    .line 185
    .line 186
    invoke-interface {p1, v3}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    check-cast p1, [Ljava/lang/Integer;

    .line 191
    .line 192
    array-length v3, p1

    .line 193
    new-array v4, v3, [I

    .line 194
    .line 195
    move v5, v1

    .line 196
    :goto_4
    if-ge v5, v3, :cond_c

    .line 197
    .line 198
    aget-object v6, p1, v5

    .line 199
    .line 200
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    aput v6, v4, v5

    .line 205
    .line 206
    add-int/lit8 v5, v5, 0x1

    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_c
    :goto_5
    if-ge v1, v3, :cond_d

    .line 210
    .line 211
    aget p1, v4, v1

    .line 212
    .line 213
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    invoke-static {v5, p1}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    aget v5, v4, v1

    .line 221
    .line 222
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    iget-object v5, v5, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 230
    .line 231
    iget v5, v5, Landroidx/constraintlayout/widget/c$b;->d:I

    .line 232
    .line 233
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/widget/c;->i(I)Landroidx/constraintlayout/widget/c$a;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    iget-object p1, p1, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 238
    .line 239
    iget p1, p1, Landroidx/constraintlayout/widget/c$b;->c:I

    .line 240
    .line 241
    add-int/lit8 v1, v1, 0x1

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_d
    new-instance p1, Landroid/util/SparseIntArray;

    .line 245
    .line 246
    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    .line 247
    .line 248
    .line 249
    new-instance v1, Landroid/util/SparseIntArray;

    .line 250
    .line 251
    invoke-direct {v1}, Landroid/util/SparseIntArray;-><init>()V

    .line 252
    .line 253
    .line 254
    iget-object v2, p0, Lf2/q;->U:Lf2/s;

    .line 255
    .line 256
    iget-object v2, v2, Lf2/s;->d:Ljava/util/ArrayList;

    .line 257
    .line 258
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    if-eqz v3, :cond_e

    .line 267
    .line 268
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    check-cast v3, Lf2/s$b;

    .line 273
    .line 274
    iget-object v4, p0, Lf2/q;->U:Lf2/s;

    .line 275
    .line 276
    iget-object v4, v4, Lf2/s;->c:Lf2/s$b;

    .line 277
    .line 278
    iget v4, v3, Lf2/s$b;->d:I

    .line 279
    .line 280
    iget v3, v3, Lf2/s$b;->c:I

    .line 281
    .line 282
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    invoke-static {v5, v4}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    invoke-static {v5, v3}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    invoke-virtual {p1, v4}, Landroid/util/SparseIntArray;->get(I)I

    .line 297
    .line 298
    .line 299
    invoke-virtual {v1, v3}, Landroid/util/SparseIntArray;->get(I)I

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1, v4, v3}, Landroid/util/SparseIntArray;->put(II)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1, v3, v4}, Landroid/util/SparseIntArray;->put(II)V

    .line 306
    .line 307
    .line 308
    iget-object v5, p0, Lf2/q;->U:Lf2/s;

    .line 309
    .line 310
    invoke-virtual {v5, v4}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 311
    .line 312
    .line 313
    iget-object v4, p0, Lf2/q;->U:Lf2/s;

    .line 314
    .line 315
    invoke-virtual {v4, v3}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 316
    .line 317
    .line 318
    goto :goto_6

    .line 319
    :cond_e
    :goto_7
    iget p1, p0, Lf2/q;->c0:I

    .line 320
    .line 321
    if-ne p1, v0, :cond_10

    .line 322
    .line 323
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 324
    .line 325
    if-eqz p1, :cond_10

    .line 326
    .line 327
    invoke-virtual {p1}, Lf2/s;->g()I

    .line 328
    .line 329
    .line 330
    move-result p1

    .line 331
    iput p1, p0, Lf2/q;->c0:I

    .line 332
    .line 333
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 334
    .line 335
    invoke-virtual {p1}, Lf2/s;->g()I

    .line 336
    .line 337
    .line 338
    move-result p1

    .line 339
    iput p1, p0, Lf2/q;->b0:I

    .line 340
    .line 341
    iget-object p1, p0, Lf2/q;->U:Lf2/s;

    .line 342
    .line 343
    iget-object p1, p1, Lf2/s;->c:Lf2/s$b;

    .line 344
    .line 345
    if-nez p1, :cond_f

    .line 346
    .line 347
    goto :goto_8

    .line 348
    :cond_f
    iget v0, p1, Lf2/s$b;->c:I

    .line 349
    .line 350
    :goto_8
    iput v0, p0, Lf2/q;->d0:I

    .line 351
    .line 352
    :cond_10
    return-void
.end method

.method public final z()V
    .locals 8

    .line 1
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    iget v1, p0, Lf2/q;->c0:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0}, Lf2/s;->a(ILf2/q;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lf2/q;->requestLayout()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget v0, p0, Lf2/q;->c0:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, -0x1

    .line 23
    if-eq v0, v2, :cond_d

    .line 24
    .line 25
    iget-object v3, p0, Lf2/q;->U:Lf2/s;

    .line 26
    .line 27
    iget-object v4, v3, Lf2/s;->d:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_5

    .line 38
    .line 39
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Lf2/s$b;

    .line 44
    .line 45
    iget-object v7, v6, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-lez v7, :cond_2

    .line 52
    .line 53
    iget-object v6, v6, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_2

    .line 64
    .line 65
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    check-cast v7, Lf2/s$b$a;

    .line 70
    .line 71
    iget v7, v7, Lf2/s$b$a;->b:I

    .line 72
    .line 73
    if-ne v7, v2, :cond_3

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    invoke-virtual {p0, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    if-nez v7, :cond_4

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    invoke-virtual {v7, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_5
    iget-object v3, v3, Lf2/s;->f:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    :cond_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_9

    .line 98
    .line 99
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    check-cast v6, Lf2/s$b;

    .line 104
    .line 105
    iget-object v7, v6, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    if-lez v7, :cond_6

    .line 112
    .line 113
    iget-object v6, v6, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-eqz v7, :cond_6

    .line 124
    .line 125
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    check-cast v7, Lf2/s$b$a;

    .line 130
    .line 131
    iget v7, v7, Lf2/s$b$a;->b:I

    .line 132
    .line 133
    if-ne v7, v2, :cond_7

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_7
    invoke-virtual {p0, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    if-nez v7, :cond_8

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_8
    invoke-virtual {v7, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_9
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    :cond_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v5

    .line 155
    if-eqz v5, :cond_b

    .line 156
    .line 157
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    check-cast v5, Lf2/s$b;

    .line 162
    .line 163
    iget-object v6, v5, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 164
    .line 165
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-lez v6, :cond_a

    .line 170
    .line 171
    iget-object v6, v5, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 172
    .line 173
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    if-eqz v7, :cond_a

    .line 182
    .line 183
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    check-cast v7, Lf2/s$b$a;

    .line 188
    .line 189
    invoke-virtual {v7, p0, v0, v5}, Lf2/s$b$a;->a(Lf2/q;ILf2/s$b;)V

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_b
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    :cond_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    if-eqz v4, :cond_d

    .line 202
    .line 203
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    check-cast v4, Lf2/s$b;

    .line 208
    .line 209
    iget-object v5, v4, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    if-lez v5, :cond_c

    .line 216
    .line 217
    iget-object v5, v4, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 218
    .line 219
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-eqz v6, :cond_c

    .line 228
    .line 229
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    check-cast v6, Lf2/s$b$a;

    .line 234
    .line 235
    invoke-virtual {v6, p0, v0, v4}, Lf2/s$b$a;->a(Lf2/q;ILf2/s$b;)V

    .line 236
    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_d
    iget-object v0, p0, Lf2/q;->U:Lf2/s;

    .line 240
    .line 241
    invoke-virtual {v0}, Lf2/s;->n()Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_10

    .line 246
    .line 247
    iget-object p0, p0, Lf2/q;->U:Lf2/s;

    .line 248
    .line 249
    iget-object p0, p0, Lf2/s;->c:Lf2/s$b;

    .line 250
    .line 251
    if-eqz p0, :cond_10

    .line 252
    .line 253
    iget-object p0, p0, Lf2/s$b;->l:Lf2/v;

    .line 254
    .line 255
    if-eqz p0, :cond_10

    .line 256
    .line 257
    iget v0, p0, Lf2/v;->d:I

    .line 258
    .line 259
    if-eq v0, v2, :cond_f

    .line 260
    .line 261
    iget-object v1, p0, Lf2/v;->r:Lf2/q;

    .line 262
    .line 263
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    if-nez v0, :cond_e

    .line 268
    .line 269
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    iget p0, p0, Lf2/v;->d:I

    .line 274
    .line 275
    invoke-static {v1, p0}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    :cond_e
    move-object v1, v0

    .line 279
    :cond_f
    instance-of p0, v1, Landroidx/core/widget/NestedScrollView;

    .line 280
    .line 281
    if-eqz p0, :cond_10

    .line 282
    .line 283
    check-cast v1, Landroidx/core/widget/NestedScrollView;

    .line 284
    .line 285
    new-instance p0, Lf2/t;

    .line 286
    .line 287
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 291
    .line 292
    .line 293
    new-instance p0, Lf2/u;

    .line 294
    .line 295
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v1, p0}, Landroidx/core/widget/NestedScrollView;->setOnScrollChangeListener(Landroidx/core/widget/NestedScrollView$d;)V

    .line 299
    .line 300
    .line 301
    :cond_10
    :goto_4
    return-void
.end method
