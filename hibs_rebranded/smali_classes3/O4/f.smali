.class public LO4/f;
.super LO4/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/f$a;
    }
.end annotation


# instance fields
.field public l:Z

.field public m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO4/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public n:LM4/m;

.field public o:F

.field public p:F

.field public q:Z

.field public r:I

.field public s:F

.field public t:Landroid/graphics/Paint$Align;

.field public u:F

.field public v:F

.field public w:Landroid/graphics/Paint$Align;

.field public x:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, LO4/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LO4/f;->l:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LO4/f;->m:Ljava/util/List;

    .line 13
    .line 14
    sget-object v0, LM4/m;->g:LM4/m;

    .line 15
    .line 16
    iput-object v0, p0, LO4/f;->n:LM4/m;

    .line 17
    .line 18
    const/high16 v0, 0x3f800000    # 1.0f

    .line 19
    .line 20
    iput v0, p0, LO4/f;->o:F

    .line 21
    .line 22
    iput v0, p0, LO4/f;->p:F

    .line 23
    .line 24
    const/16 v0, 0x64

    .line 25
    .line 26
    iput v0, p0, LO4/f;->r:I

    .line 27
    .line 28
    const/high16 v0, 0x41200000    # 10.0f

    .line 29
    .line 30
    iput v0, p0, LO4/f;->s:F

    .line 31
    .line 32
    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 33
    .line 34
    iput-object v1, p0, LO4/f;->t:Landroid/graphics/Paint$Align;

    .line 35
    .line 36
    const/high16 v2, 0x40a00000    # 5.0f

    .line 37
    .line 38
    iput v2, p0, LO4/f;->u:F

    .line 39
    .line 40
    iput v0, p0, LO4/f;->v:F

    .line 41
    .line 42
    iput-object v1, p0, LO4/f;->w:Landroid/graphics/Paint$Align;

    .line 43
    .line 44
    const v0, -0x333334

    .line 45
    .line 46
    .line 47
    iput v0, p0, LO4/f;->x:I

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public A()F
    .locals 1

    .line 1
    iget v0, p0, LO4/f;->s:F

    .line 2
    .line 3
    return v0
.end method

.method public B()I
    .locals 1

    .line 1
    iget v0, p0, LO4/f;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public C()[LO4/f$a;
    .locals 2

    .line 1
    iget-object v0, p0, LO4/f;->m:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [LO4/f$a;

    .line 5
    .line 6
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, [LO4/f$a;

    .line 11
    .line 12
    return-object v0
.end method

.method public D()F
    .locals 1

    .line 1
    iget v0, p0, LO4/f;->p:F

    .line 2
    .line 3
    return v0
.end method

.method public E()F
    .locals 1

    .line 1
    iget v0, p0, LO4/f;->o:F

    .line 2
    .line 3
    return v0
.end method

.method public F()LM4/m;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/f;->n:LM4/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public G()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/f;->q:Z

    .line 2
    .line 3
    return v0
.end method

.method public H()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/f;->m:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public I()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/f;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public K(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f;->x:I

    .line 2
    .line 3
    return-void
.end method

.method public L(Landroid/graphics/Paint$Align;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/f;->w:Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    return-void
.end method

.method public M(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f;->v:F

    .line 2
    .line 3
    return-void
.end method

.method public N(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f;->u:F

    .line 2
    .line 3
    return-void
.end method

.method public O(Landroid/graphics/Paint$Align;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/f;->t:Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    return-void
.end method

.method public P(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f;->s:F

    .line 2
    .line 3
    return-void
.end method

.method public Q(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/f;->q:Z

    .line 2
    .line 3
    return-void
.end method

.method public R(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public S(Z)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/f;->m:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, LO4/f;->m:Ljava/util/List;

    .line 9
    .line 10
    new-instance v0, LO4/f$a;

    .line 11
    .line 12
    sget-object v1, LO4/f$a$a;->b:LO4/f$a$a;

    .line 13
    .line 14
    invoke-direct {v0, v1}, LO4/f$a;-><init>(LO4/f$a$a;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, LO4/f;->m:Ljava/util/List;

    .line 22
    .line 23
    new-instance v0, LO4/f$a;

    .line 24
    .line 25
    sget-object v1, LO4/f$a$a;->a:LO4/f$a$a;

    .line 26
    .line 27
    invoke-direct {v0, v1}, LO4/f$a;-><init>(LO4/f$a$a;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public T(I)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/f;->m:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO4/f;->m:Ljava/util/List;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LO4/f$a;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LO4/f$a;->d(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public U(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/f;->l:Z

    .line 2
    .line 3
    return-void
.end method

.method public V(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f;->p:F

    .line 2
    .line 3
    return-void
.end method

.method public W(F)V
    .locals 0

    .line 1
    iput p1, p0, LO4/f;->o:F

    .line 2
    .line 3
    return-void
.end method

.method public X(LM4/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/f;->n:LM4/m;

    .line 2
    .line 3
    return-void
.end method

.method public u(LO4/f$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO4/f;->m:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v()I
    .locals 1

    .line 1
    iget v0, p0, LO4/f;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public w()Landroid/graphics/Paint$Align;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/f;->w:Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()F
    .locals 1

    .line 1
    iget v0, p0, LO4/f;->v:F

    .line 2
    .line 3
    return v0
.end method

.method public y()F
    .locals 1

    .line 1
    iget v0, p0, LO4/f;->u:F

    .line 2
    .line 3
    return v0
.end method

.method public z()Landroid/graphics/Paint$Align;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/f;->t:Landroid/graphics/Paint$Align;

    .line 2
    .line 3
    return-object v0
.end method
