.class public LI2/f;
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
        "LT2/g;",
        "Lc3/a;",
        "LZ2/b;",
        ">;",
        "LI2/a;",
        "LI2/e;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/Class;Lg3/f;LI2/l;Le3/m;Le3/g;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/Class<",
            "TModelType;>;",
            "Lg3/f<",
            "TModelType;",
            "LT2/g;",
            "Lc3/a;",
            "LZ2/b;",
            ">;",
            "LI2/l;",
            "Le3/m;",
            "Le3/g;",
            ")V"
        }
    .end annotation

    .line 1
    const-class v4, LZ2/b;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object v7, p6

    .line 10
    invoke-direct/range {v0 .. v7}, LI2/h;-><init>(Landroid/content/Context;Ljava/lang/Class;Lg3/f;Ljava/lang/Class;LI2/l;Le3/m;Le3/g;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LI2/f;->g0()LI2/f;

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public bridge synthetic A(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->r0(I)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public A0(LM2/c;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            ")",
            "LI2/f<",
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

.method public bridge synthetic B(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->s0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public B0(F)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/f<",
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

.method public C0(Z)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LI2/f<",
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

.method public D0(LM2/b;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/b<",
            "LT2/g;",
            ">;)",
            "LI2/f<",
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

.method public E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/ImageView;",
            ")",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public E0(F)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/f<",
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

.method public F0(LI2/f;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/f<",
            "*>;)",
            "LI2/f<",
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

.method public G0(LI2/h;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/h<",
            "***",
            "LZ2/b;",
            ">;)",
            "LI2/f<",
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

.method public bridge synthetic H(Lh3/f;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public H0(Ld3/f;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld3/f<",
            "Lc3/a;",
            "LZ2/b;",
            ">;)",
            "LI2/f<",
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
    invoke-virtual {p0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs I0([LM2/g;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LM2/g<",
            "Lc3/a;",
            ">;)",
            "LI2/f<",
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

.method public varargs J0([LX2/e;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LX2/e;",
            ")",
            "LI2/f<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->c0([LM2/g;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic K(II)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LI2/f;->w0(II)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic L(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->x0(I)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->z0(LI2/p;)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->A0(LM2/c;)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->B0(F)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->C0(Z)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->D0(LM2/b;)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->E0(F)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->G0(LI2/h;)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->H0(Ld3/f;)LI2/f;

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
    invoke-virtual {p0, p1}, LI2/f;->I0([LM2/g;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Z(I)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/f<",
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
    invoke-virtual {p0}, LI2/f;->t0()LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a0(Landroid/view/animation/Animation;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/animation/Animation;",
            ")",
            "LI2/f<",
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
    invoke-virtual {p0, p1, p2}, LI2/f;->j0(Landroid/view/animation/Animation;I)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b0(Li3/h$a;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li3/h$a;",
            ")",
            "LI2/f<",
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
    invoke-virtual {p0, p1, p2}, LI2/f;->i0(II)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs c0([LM2/g;)LI2/f;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LM2/g<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/f<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    new-array v0, v0, [Lc3/f;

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
    new-instance v2, Lc3/f;

    .line 9
    .line 10
    iget-object v3, p0, LI2/h;->c:LI2/l;

    .line 11
    .line 12
    invoke-virtual {v3}, LI2/l;->r()LP2/c;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    aget-object v4, p1, v1

    .line 17
    .line 18
    invoke-direct {v2, v3, v4}, Lc3/f;-><init>(LP2/c;LM2/g;)V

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
    invoke-virtual {p0, v0}, LI2/f;->I0([LM2/g;)LI2/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/f;->f0()LI2/f;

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
    invoke-virtual {p0}, LI2/f;->e0()LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0(LM2/e;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Ljava/io/File;",
            "Lc3/a;",
            ">;)",
            "LI2/f<",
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

.method public e0()LI2/f;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/f<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    invoke-virtual {v0}, LI2/l;->t()Lc3/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [LM2/g;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object v0, v1, v2

    .line 12
    .line 13
    invoke-virtual {p0, v1}, LI2/f;->I0([LM2/g;)LI2/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public f0()LI2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/f<",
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
    check-cast v0, LI2/f;

    .line 6
    .line 7
    return-object v0
.end method

.method public bridge synthetic g(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->h0(I)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g0()LI2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/f<",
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

.method public bridge synthetic h()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/f;->g0()LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h0(I)LI2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/f<",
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

.method public bridge synthetic i(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->Z(I)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i0(II)LI2/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "LI2/f<",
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

.method public bridge synthetic j(Landroid/view/animation/Animation;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->a0(Landroid/view/animation/Animation;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j0(Landroid/view/animation/Animation;I)LI2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/animation/Animation;",
            "I)",
            "LI2/f<",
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

.method public k0(LM2/e;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "LT2/g;",
            "Lc3/a;",
            ">;)",
            "LI2/f<",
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

.method public bridge synthetic l(Li3/h$a;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->b0(Li3/h$a;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l0(LO2/c;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/c;",
            ")",
            "LI2/f<",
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

.method public m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/f;->e0()LI2/f;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m0()LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/f<",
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

.method public n()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/f;->t0()LI2/f;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public n0()LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/f<",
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

.method public o0(LM2/f;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/f<",
            "Lc3/a;",
            ">;)",
            "LI2/f<",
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

.method public p0(I)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/f<",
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

.method public q0(Landroid/graphics/drawable/Drawable;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/f<",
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

.method public bridge synthetic r(LM2/e;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->d0(LM2/e;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public r0(I)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/f<",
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

.method public bridge synthetic s()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/f;->f0()LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public s0(Landroid/graphics/drawable/Drawable;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/f<",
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

.method public bridge synthetic t(LM2/e;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->k0(LM2/e;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t0()LI2/f;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/f<",
            "TModelType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/h;->c:LI2/l;

    .line 2
    .line 3
    invoke-virtual {v0}, LI2/l;->u()Lc3/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [LM2/g;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object v0, v1, v2

    .line 12
    .line 13
    invoke-virtual {p0, v1}, LI2/f;->I0([LM2/g;)LI2/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bridge synthetic u(LO2/c;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u0(Lh3/f;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh3/f<",
            "-TModelType;",
            "LZ2/b;",
            ">;)",
            "LI2/f<",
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

.method public bridge synthetic v()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/f;->m0()LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public v0(Ljava/lang/Object;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModelType;)",
            "LI2/f<",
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

.method public bridge synthetic w()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/f;->n0()LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public w0(II)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "LI2/f<",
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

.method public bridge synthetic x(LM2/f;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->o0(LM2/f;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x0(I)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/f<",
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

.method public bridge synthetic y(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->p0(I)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y0(Landroid/graphics/drawable/Drawable;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/f<",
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

.method public bridge synthetic z(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/f;->q0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z0(LI2/p;)LI2/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/p;",
            ")",
            "LI2/f<",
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
