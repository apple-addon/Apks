.class public LI2/j;
.super LI2/h;
.source "SourceFile"

# interfaces
.implements LI2/a;
.implements LI2/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ModelType:",
        "Ljava/lang/Object;",
        ">",
        "LI2/h<",
        "TModelType;",
        "Ljava/io/InputStream;",
        "Lb3/b;",
        "Lb3/b;",
        ">;",
        "LI2/a;",
        "LI2/e;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lg3/f;Ljava/lang/Class;LI2/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg3/f<",
            "TModelType;",
            "Ljava/io/InputStream;",
            "Lb3/b;",
            "Lb3/b;",
            ">;",
            "Ljava/lang/Class<",
            "Lb3/b;",
            ">;",
            "LI2/h<",
            "TModelType;***>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LI2/h;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic A(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->q0(I)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public A0(F)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->R(F)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic B(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->r0(Landroid/graphics/drawable/Drawable;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public B0(Z)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->S(Z)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public C0(LM2/b;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/b<",
            "Ljava/io/InputStream;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->T(LM2/b;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public D0(F)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->U(F)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public E0(LI2/h;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/h<",
            "***",
            "Lb3/b;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->V(LI2/h;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public F0(LI2/j;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/j<",
            "*>;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->V(LI2/h;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final G0([LM2/g;)[Lb3/e;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LM2/g<",
            "Landroid/graphics/Bitmap;",
            ">;)[",
            "Lb3/e;"
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    new-array v0, v0, [Lb3/e;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    array-length v2, p1

    .line 6
    if-ge v1, v2, :cond_0

    .line 7
    .line 8
    new-instance v2, Lb3/e;

    .line 9
    .line 10
    aget-object v3, p1, v1

    .line 11
    .line 12
    iget-object v4, p0, LI2/h;->c:LI2/l;

    .line 13
    .line 14
    invoke-virtual {v4}, LI2/l;->r()LP2/c;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-direct {v2, v3, v4}, Lb3/e;-><init>(LM2/g;LP2/c;)V

    .line 19
    .line 20
    .line 21
    aput-object v2, v0, v1

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object v0
.end method

.method public bridge synthetic H(Lh3/f;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->t0(Lh3/f;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public H0(Ld3/f;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld3/f<",
            "Lb3/b;",
            "Lb3/b;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->W(Ld3/f;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic I(Ljava/lang/Object;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->u0(Ljava/lang/Object;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs I0([LM2/g;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LM2/g<",
            "Lb3/b;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->Y([LM2/g;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public varargs J0([LM2/g;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LM2/g<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->G0([LM2/g;)[Lb3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LI2/j;->I0([LM2/g;)LI2/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic K(II)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LI2/j;->v0(II)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs K0([LX2/e;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LX2/e;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->G0([LM2/g;)[Lb3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LI2/j;->I0([LM2/g;)LI2/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic L(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->w0(I)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic M(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->x0(Landroid/graphics/drawable/Drawable;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic P(LI2/p;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->y0(LI2/p;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Q(LM2/c;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->z0(LM2/c;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic R(F)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->A0(F)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic S(Z)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->B0(Z)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic T(LM2/b;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->C0(LM2/b;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic U(F)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->D0(F)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic V(LI2/h;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->E0(LI2/h;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic W(Ld3/f;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->H0(Ld3/f;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Y([LM2/g;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->I0([LM2/g;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Z(I)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->i(I)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic a()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/j;->s0()LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a0(Landroid/view/animation/Animation;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/animation/Animation;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->j(Landroid/view/animation/Animation;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic b(Landroid/view/animation/Animation;I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LI2/j;->i0(Landroid/view/animation/Animation;I)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b0(Li3/h$a;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li3/h$a;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->l(Li3/h$a;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic c(II)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LI2/j;->h0(II)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c0(LM2/e;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Ljava/io/File;",
            "Lb3/b;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->r(LM2/e;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/j;->e0()LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic d()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/j;->d0()LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0()LI2/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    invoke-virtual {v0}, LI2/l;->p()LX2/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [LX2/e;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object v0, v1, v2

    .line 12
    .line 13
    invoke-virtual {p0, v1}, LI2/j;->K0([LX2/e;)LI2/j;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public e0()LI2/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, LI2/h;->s()LI2/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LI2/j;

    .line 6
    .line 7
    return-object v0
.end method

.method public f0()LI2/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Li3/a;

    .line 2
    .line 3
    invoke-direct {v0}, Li3/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public bridge synthetic g(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->g0(I)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public g0(I)LI2/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Li3/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Li3/a;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public bridge synthetic h()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/j;->f0()LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h0(II)LI2/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Li3/a;

    .line 2
    .line 3
    iget-object v1, p0, LI2/h;->b:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2}, Li3/a;-><init>(Landroid/content/Context;II)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public bridge synthetic i(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->Z(I)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i0(Landroid/view/animation/Animation;I)LI2/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/animation/Animation;",
            "I)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Li3/a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Li3/a;-><init>(Landroid/view/animation/Animation;I)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, v0}, LI2/h;->k(Li3/d;)LI2/h;

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public bridge synthetic j(Landroid/view/animation/Animation;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->a0(Landroid/view/animation/Animation;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j0(LM2/e;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Ljava/io/InputStream;",
            "Lb3/b;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->t(LM2/e;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public k0(LO2/c;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/c;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->u(LO2/c;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic l(Li3/h$a;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->b0(Li3/h$a;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l0()LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, LI2/h;->v()LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/j;->d0()LI2/j;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m0()LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, LI2/h;->w()LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public n()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/j;->s0()LI2/j;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public n0(LM2/f;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/f<",
            "Lb3/b;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->x(LM2/f;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public o0(I)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->y(I)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public p0(Landroid/graphics/drawable/Drawable;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->z(Landroid/graphics/drawable/Drawable;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public q0(I)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->A(I)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic r(LM2/e;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->c0(LM2/e;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public r0(Landroid/graphics/drawable/Drawable;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->B(Landroid/graphics/drawable/Drawable;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic s()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/j;->e0()LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public s0()LI2/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    invoke-virtual {v0}, LI2/l;->q()LX2/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [LX2/e;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object v0, v1, v2

    .line 12
    .line 13
    invoke-virtual {p0, v1}, LI2/j;->K0([LX2/e;)LI2/j;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bridge synthetic t(LM2/e;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->j0(LM2/e;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t0(Lh3/f;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh3/f<",
            "-TModelType;",
            "Lb3/b;",
            ">;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->H(Lh3/f;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic u(LO2/c;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->k0(LO2/c;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u0(Ljava/lang/Object;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModelType;)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->I(Ljava/lang/Object;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic v()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/j;->l0()LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public v0(II)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, LI2/h;->K(II)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic w()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/j;->m0()LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public w0(I)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->L(I)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic x(LM2/f;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->n0(LM2/f;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x0(Landroid/graphics/drawable/Drawable;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->M(Landroid/graphics/drawable/Drawable;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic y(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->o0(I)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y0(LI2/p;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/p;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->P(LI2/p;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic z(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/j;->p0(Landroid/graphics/drawable/Drawable;)LI2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z0(LM2/c;)LI2/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            ")",
            "LI2/j<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->Q(LM2/c;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method
