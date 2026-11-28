.class public LO4/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final Z:I = 0x0

.field public static final b1:I = -0x333334

.field public static final g1:Landroid/graphics/Typeface;

.field public static final k0:I = -0x1000000


# instance fields
.field public C:[I

.field public D:F

.field public E:Z

.field public H:Z

.field public I:Z

.field public K:F

.field public L:Z

.field public M:F

.field public O:Z

.field public Q:I

.field public T:Z

.field public X:Z

.field public Y:F

.field public a:Ljava/lang/String;

.field public b:F

.field public c:Ljava/lang/String;

.field public d:I

.field public e:Landroid/graphics/Typeface;

.field public f:I

.field public g:Z

.field public h:Z

.field public i:I

.field public j:I

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:I

.field public o:F

.field public p:Z

.field public q:F

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:F

.field public v:Z

.field public w:Z

.field public x:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO4/d;",
            ">;"
        }
    .end annotation
.end field

.field public y:Z

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, LO4/b;->g1:Landroid/graphics/Typeface;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, LO4/b;->a:Ljava/lang/String;

    .line 7
    .line 8
    const/high16 v0, 0x41700000    # 15.0f

    .line 9
    .line 10
    iput v0, p0, LO4/b;->b:F

    .line 11
    .line 12
    sget-object v0, LO4/b;->g1:Landroid/graphics/Typeface;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LO4/b;->c:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput v0, p0, LO4/b;->d:I

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    iput-boolean v1, p0, LO4/b;->h:Z

    .line 25
    .line 26
    const v2, -0x333334

    .line 27
    .line 28
    .line 29
    iput v2, p0, LO4/b;->i:I

    .line 30
    .line 31
    iput v2, p0, LO4/b;->j:I

    .line 32
    .line 33
    iput-boolean v1, p0, LO4/b;->k:Z

    .line 34
    .line 35
    iput-boolean v1, p0, LO4/b;->l:Z

    .line 36
    .line 37
    iput-boolean v1, p0, LO4/b;->m:Z

    .line 38
    .line 39
    iput v2, p0, LO4/b;->n:I

    .line 40
    .line 41
    const/high16 v2, 0x41200000    # 10.0f

    .line 42
    .line 43
    iput v2, p0, LO4/b;->o:F

    .line 44
    .line 45
    iput-boolean v1, p0, LO4/b;->p:Z

    .line 46
    .line 47
    const/high16 v2, 0x41400000    # 12.0f

    .line 48
    .line 49
    iput v2, p0, LO4/b;->q:F

    .line 50
    .line 51
    iput-boolean v0, p0, LO4/b;->r:Z

    .line 52
    .line 53
    iput-boolean v0, p0, LO4/b;->s:Z

    .line 54
    .line 55
    iput-boolean v0, p0, LO4/b;->t:Z

    .line 56
    .line 57
    iput-boolean v0, p0, LO4/b;->v:Z

    .line 58
    .line 59
    iput-boolean v0, p0, LO4/b;->w:Z

    .line 60
    .line 61
    new-instance v2, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v2, p0, LO4/b;->x:Ljava/util/List;

    .line 67
    .line 68
    iput-boolean v1, p0, LO4/b;->y:Z

    .line 69
    .line 70
    iput v0, p0, LO4/b;->z:I

    .line 71
    .line 72
    const/16 v2, 0x1e

    .line 73
    .line 74
    const/16 v3, 0xa

    .line 75
    .line 76
    const/16 v4, 0x14

    .line 77
    .line 78
    filled-new-array {v4, v2, v3, v4}, [I

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iput-object v2, p0, LO4/b;->C:[I

    .line 83
    .line 84
    const/high16 v2, 0x3f800000    # 1.0f

    .line 85
    .line 86
    iput v2, p0, LO4/b;->D:F

    .line 87
    .line 88
    iput-boolean v1, p0, LO4/b;->E:Z

    .line 89
    .line 90
    iput-boolean v1, p0, LO4/b;->H:Z

    .line 91
    .line 92
    iput-boolean v0, p0, LO4/b;->I:Z

    .line 93
    .line 94
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 95
    .line 96
    iput v1, p0, LO4/b;->K:F

    .line 97
    .line 98
    iput-boolean v0, p0, LO4/b;->L:Z

    .line 99
    .line 100
    iput v2, p0, LO4/b;->M:F

    .line 101
    .line 102
    iput-boolean v0, p0, LO4/b;->O:Z

    .line 103
    .line 104
    const/16 v0, 0xf

    .line 105
    .line 106
    iput v0, p0, LO4/b;->Q:I

    .line 107
    .line 108
    const/4 v0, 0x0

    .line 109
    iput v0, p0, LO4/b;->Y:F

    .line 110
    .line 111
    return-void
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public A0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->k:Z

    .line 2
    .line 3
    iput-boolean p1, p0, LO4/b;->l:Z

    .line 4
    .line 5
    return-void
.end method

.method public B()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->O:Z

    .line 2
    .line 3
    return v0
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->T:Z

    .line 2
    .line 3
    return v0
.end method

.method public C0(ZZ)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->k:Z

    .line 2
    .line 3
    iput-boolean p2, p0, LO4/b;->l:Z

    .line 4
    .line 5
    return-void
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->L:Z

    .line 2
    .line 3
    return v0
.end method

.method public D0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->p:Z

    .line 2
    .line 3
    return-void
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->r:Z

    .line 2
    .line 3
    return v0
.end method

.method public E0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->m:Z

    .line 2
    .line 3
    return-void
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->X:Z

    .line 2
    .line 3
    return v0
.end method

.method public F0(F)V
    .locals 1

    .line 1
    :goto_0
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    const/high16 v0, 0x43b40000    # 360.0f

    .line 7
    .line 8
    add-float/2addr p1, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput p1, p0, LO4/b;->Y:F

    .line 11
    .line 12
    return-void
.end method

.method public G()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->E:Z

    .line 2
    .line 3
    return v0
.end method

.method public G0(Landroid/graphics/Typeface;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/b;->e:Landroid/graphics/Typeface;

    .line 2
    .line 3
    return-void
.end method

.method public H()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public H0(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, LO4/b;->d:I

    .line 4
    .line 5
    return-void
.end method

.method public I()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public I0(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->j:I

    .line 2
    .line 3
    return-void
.end method

.method public J0(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->i:I

    .line 2
    .line 3
    return-void
.end method

.method public K()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->w:Z

    .line 2
    .line 3
    return v0
.end method

.method public K0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->I:Z

    .line 2
    .line 3
    return-void
.end method

.method public L()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public L0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->H:Z

    .line 2
    .line 3
    return-void
.end method

.method public M()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->t:Z

    .line 2
    .line 3
    return v0
.end method

.method public M0(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->K:F

    .line 2
    .line 3
    return-void
.end method

.method public N()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, LO4/b;->l:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method

.method public O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->p:Z

    .line 2
    .line 3
    return v0
.end method

.method public P()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public Q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public R()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public S()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->I:Z

    .line 2
    .line 3
    return v0
.end method

.method public T()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->H:Z

    .line 2
    .line 3
    return v0
.end method

.method public U()V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public V(LO4/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public W(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public X(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->g:Z

    .line 2
    .line 3
    return-void
.end method

.method public Y(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO4/b;->I0(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LO4/b;->J0(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Z(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public a(ILO4/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LO4/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public c()I
    .locals 2

    .line 1
    iget v0, p0, LO4/b;->j:I

    .line 2
    .line 3
    const v1, -0x333334

    .line 4
    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget v0, p0, LO4/b;->i:I

    .line 10
    .line 11
    return v0
.end method

.method public c0(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->b:F

    .line 2
    .line 3
    return-void
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public d0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->O:Z

    .line 2
    .line 3
    return-void
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->T:Z

    .line 2
    .line 3
    return-void
.end method

.method public f()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->b:F

    .line 2
    .line 3
    return v0
.end method

.method public f0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->L:Z

    .line 2
    .line 3
    return-void
.end method

.method public g()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->u:F

    .line 2
    .line 3
    return v0
.end method

.method public g0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->r:Z

    .line 2
    .line 3
    return-void
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->n:I

    .line 2
    .line 3
    return v0
.end method

.method public h0(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->u:F

    .line 2
    .line 3
    return-void
.end method

.method public i()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->o:F

    .line 2
    .line 3
    return v0
.end method

.method public i0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->X:Z

    .line 2
    .line 3
    return-void
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->z:I

    .line 2
    .line 3
    return v0
.end method

.method public j0(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->n:I

    .line 2
    .line 3
    return-void
.end method

.method public k()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->q:F

    .line 2
    .line 3
    return v0
.end method

.method public k0(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->o:F

    .line 2
    .line 3
    return-void
.end method

.method public l()[I
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->C:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public l0(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->z:I

    .line 2
    .line 3
    return-void
.end method

.method public m()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->M:F

    .line 2
    .line 3
    return v0
.end method

.method public m0(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->q:F

    .line 2
    .line 3
    return-void
.end method

.method public n()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->D:F

    .line 2
    .line 3
    return v0
.end method

.method public n0([I)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/b;->C:[I

    .line 2
    .line 3
    return-void
.end method

.method public o()I
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->Q:I

    .line 2
    .line 3
    return v0
.end method

.method public o0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public p(I)LO4/d;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LO4/d;

    .line 8
    .line 9
    return-object p1
.end method

.method public q()I
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->x:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public q0(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->D:F

    .line 2
    .line 3
    return-void
.end method

.method public r()[LO4/d;
    .locals 2

    .line 1
    iget-object v0, p0, LO4/b;->x:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [LO4/d;

    .line 5
    .line 6
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, [LO4/d;

    .line 11
    .line 12
    return-object v0
.end method

.method public r0(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/b;->Q:I

    .line 2
    .line 3
    return-void
.end method

.method public s()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->Y:F

    .line 2
    .line 3
    return v0
.end method

.method public s0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public t()Landroid/graphics/Typeface;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->e:Landroid/graphics/Typeface;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public u0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO4/b;->v0(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LO4/b;->w0(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public v()I
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public v0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->v:Z

    .line 2
    .line 3
    return-void
.end method

.method public w()I
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public w0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->w:Z

    .line 2
    .line 3
    return-void
.end method

.method public x()I
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public x0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO4/b;->y0(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LO4/b;->z0(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public y()F
    .locals 1

    .line 1
    iget v0, p0, LO4/b;->K:F

    .line 2
    .line 3
    return v0
.end method

.method public y0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->s:Z

    .line 2
    .line 3
    return-void
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/b;->y:Z

    .line 2
    .line 3
    return v0
.end method

.method public z0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/b;->t:Z

    .line 2
    .line 3
    return-void
.end method
