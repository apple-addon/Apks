.class public LI2/b;
.super LI2/h;
.source "SourceFile"

# interfaces
.implements LI2/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<ModelType:",
        "Ljava/lang/Object;",
        "TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "LI2/h<",
        "TModelType;",
        "LT2/g;",
        "Landroid/graphics/Bitmap;",
        "TTranscodeType;>;",
        "LI2/a;"
    }
.end annotation


# instance fields
.field public final H:LP2/c;

.field public I:Lcom/bumptech/glide/load/resource/bitmap/a;

.field public K:LM2/a;

.field public L:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "Ljava/io/InputStream;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public M:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "Landroid/os/ParcelFileDescriptor;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lg3/f;Ljava/lang/Class;LI2/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg3/f<",
            "TModelType;",
            "LT2/g;",
            "Landroid/graphics/Bitmap;",
            "TTranscodeType;>;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "LI2/h<",
            "TModelType;***>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LI2/h;-><init>(Lg3/f;Ljava/lang/Class;LI2/h;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/bumptech/glide/load/resource/bitmap/a;->d:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 5
    .line 6
    iput-object p1, p0, LI2/b;->I:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 7
    .line 8
    iget-object p1, p3, LI2/h;->c:LI2/l;

    .line 9
    .line 10
    invoke-virtual {p1}, LI2/l;->r()LP2/c;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LI2/b;->H:LP2/c;

    .line 15
    .line 16
    iget-object p2, p3, LI2/h;->c:LI2/l;

    .line 17
    .line 18
    invoke-virtual {p2}, LI2/l;->s()LM2/a;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p0, LI2/b;->K:LM2/a;

    .line 23
    .line 24
    new-instance p3, LX2/p;

    .line 25
    .line 26
    invoke-direct {p3, p1, p2}, LX2/p;-><init>(LP2/c;LM2/a;)V

    .line 27
    .line 28
    .line 29
    iput-object p3, p0, LI2/b;->L:LM2/e;

    .line 30
    .line 31
    new-instance p2, LX2/h;

    .line 32
    .line 33
    iget-object p3, p0, LI2/b;->K:LM2/a;

    .line 34
    .line 35
    invoke-direct {p2, p1, p3}, LX2/h;-><init>(LP2/c;LM2/a;)V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, LI2/b;->M:LM2/e;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public bridge synthetic A(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->q0(I)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public A0(LI2/p;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/p;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->P(LI2/p;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic B(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->r0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public B0(LM2/c;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->Q(LM2/c;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public C0(F)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->R(F)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public D0(Z)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->S(Z)LI2/h;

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
            "TTranscodeType;>;"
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

.method public E0(LM2/b;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/b<",
            "LT2/g;",
            ">;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->T(LM2/b;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public F0(F)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->U(F)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public G0(LI2/b;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/b<",
            "*TTranscodeType;>;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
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
    invoke-virtual {p0, p1}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public H0(LI2/h;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/h<",
            "***TTranscodeType;>;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->V(LI2/h;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic I(Ljava/lang/Object;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public I0(Ld3/f;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld3/f<",
            "Landroid/graphics/Bitmap;",
            "TTranscodeType;>;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->W(Ld3/f;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public varargs J0([LM2/g;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LM2/g<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->Y([LM2/g;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic K(II)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LI2/b;->x0(II)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs K0([LX2/e;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LX2/e;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->Y([LM2/g;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic L(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->y0(I)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public L0(LM2/e;)LI2/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Landroid/os/ParcelFileDescriptor;",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/b;->M:LM2/e;

    .line 2
    .line 3
    new-instance v0, LX2/l;

    .line 4
    .line 5
    iget-object v1, p0, LI2/b;->L:LM2/e;

    .line 6
    .line 7
    invoke-direct {v0, v1, p1}, LX2/l;-><init>(LM2/e;LM2/e;)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, v0}, LI2/h;->t(LM2/e;)LI2/h;

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public bridge synthetic M(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->A0(LI2/p;)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->B0(LM2/c;)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->C0(F)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->D0(Z)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->E0(LM2/b;)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->F0(F)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->H0(LI2/h;)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->I0(Ld3/f;)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->J0([LM2/g;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Z(I)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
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
    invoke-virtual {p0}, LI2/b;->s0()LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a0(Landroid/view/animation/Animation;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/animation/Animation;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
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

.method public b0(Li3/h$a;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li3/h$a;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->l(Li3/h$a;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public c0()LI2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/a;->d:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/b;->m0(Lcom/bumptech/glide/load/resource/bitmap/a;)LI2/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/b;->h0()LI2/b;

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
    invoke-virtual {p0}, LI2/b;->g0()LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0()LI2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/a;->f:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/b;->m0(Lcom/bumptech/glide/load/resource/bitmap/a;)LI2/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e0()LI2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/a;->e:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/b;->m0(Lcom/bumptech/glide/load/resource/bitmap/a;)LI2/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f0(LM2/e;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Ljava/io/File;",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->r(LM2/e;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public g0()LI2/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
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
    invoke-virtual {p0, v1}, LI2/b;->K0([LX2/e;)LI2/b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public h0()LI2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, LI2/h;->s()LI2/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LI2/b;

    .line 6
    .line 7
    return-object v0
.end method

.method public bridge synthetic i(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->Z(I)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i0(LM2/e;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "LT2/g;",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->t(LM2/e;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic j(Landroid/view/animation/Animation;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->a0(Landroid/view/animation/Animation;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j0(LO2/c;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/c;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->u(LO2/c;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public k0()LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, LI2/h;->v()LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic l(Li3/h$a;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->b0(Li3/h$a;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l0()LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, LI2/h;->w()LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/b;->g0()LI2/b;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m0(Lcom/bumptech/glide/load/resource/bitmap/a;)LI2/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/load/resource/bitmap/a;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/b;->I:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 2
    .line 3
    new-instance v0, LX2/p;

    .line 4
    .line 5
    iget-object v1, p0, LI2/b;->H:LP2/c;

    .line 6
    .line 7
    iget-object v2, p0, LI2/b;->K:LM2/a;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2}, LX2/p;-><init>(Lcom/bumptech/glide/load/resource/bitmap/a;LP2/c;LM2/a;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LI2/b;->L:LM2/e;

    .line 13
    .line 14
    new-instance p1, LX2/l;

    .line 15
    .line 16
    iget-object v1, p0, LI2/b;->M:LM2/e;

    .line 17
    .line 18
    invoke-direct {p1, v0, v1}, LX2/l;-><init>(LM2/e;LM2/e;)V

    .line 19
    .line 20
    .line 21
    invoke-super {p0, p1}, LI2/h;->t(LM2/e;)LI2/h;

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public n()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/b;->s0()LI2/b;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public n0(LM2/f;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/f<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->x(LM2/f;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public o0(I)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->y(I)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public p0(Landroid/graphics/drawable/Drawable;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->z(Landroid/graphics/drawable/Drawable;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public q0(I)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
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
    invoke-virtual {p0, p1}, LI2/b;->f0(LM2/e;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public r0(Landroid/graphics/drawable/Drawable;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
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
    invoke-virtual {p0}, LI2/b;->h0()LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public s0()LI2/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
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
    invoke-virtual {p0, v1}, LI2/b;->K0([LX2/e;)LI2/b;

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
    invoke-virtual {p0, p1}, LI2/b;->i0(LM2/e;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t0(LM2/a;)LI2/b;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/a;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/b;->K:LM2/a;

    .line 2
    .line 3
    new-instance v0, LX2/p;

    .line 4
    .line 5
    iget-object v1, p0, LI2/b;->I:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 6
    .line 7
    iget-object v2, p0, LI2/b;->H:LP2/c;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p1}, LX2/p;-><init>(Lcom/bumptech/glide/load/resource/bitmap/a;LP2/c;LM2/a;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LI2/b;->L:LM2/e;

    .line 13
    .line 14
    new-instance v0, LX2/h;

    .line 15
    .line 16
    new-instance v1, LX2/r;

    .line 17
    .line 18
    invoke-direct {v1}, LX2/r;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, LI2/b;->H:LP2/c;

    .line 22
    .line 23
    invoke-direct {v0, v1, v2, p1}, LX2/h;-><init>(LX2/r;LP2/c;LM2/a;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, LI2/b;->M:LM2/e;

    .line 27
    .line 28
    new-instance v0, La3/c;

    .line 29
    .line 30
    new-instance v1, LX2/p;

    .line 31
    .line 32
    iget-object v2, p0, LI2/b;->I:Lcom/bumptech/glide/load/resource/bitmap/a;

    .line 33
    .line 34
    iget-object v3, p0, LI2/b;->H:LP2/c;

    .line 35
    .line 36
    invoke-direct {v1, v2, v3, p1}, LX2/p;-><init>(Lcom/bumptech/glide/load/resource/bitmap/a;LP2/c;LM2/a;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v0, v1}, La3/c;-><init>(LM2/e;)V

    .line 40
    .line 41
    .line 42
    invoke-super {p0, v0}, LI2/h;->r(LM2/e;)LI2/h;

    .line 43
    .line 44
    .line 45
    new-instance p1, LX2/l;

    .line 46
    .line 47
    iget-object v0, p0, LI2/b;->L:LM2/e;

    .line 48
    .line 49
    iget-object v1, p0, LI2/b;->M:LM2/e;

    .line 50
    .line 51
    invoke-direct {p1, v0, v1}, LX2/l;-><init>(LM2/e;LM2/e;)V

    .line 52
    .line 53
    .line 54
    invoke-super {p0, p1}, LI2/h;->t(LM2/e;)LI2/h;

    .line 55
    .line 56
    .line 57
    return-object p0
.end method

.method public bridge synthetic u(LO2/c;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u0(LM2/e;)LI2/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Ljava/io/InputStream;",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/b;->L:LM2/e;

    .line 2
    .line 3
    new-instance v0, LX2/l;

    .line 4
    .line 5
    iget-object v1, p0, LI2/b;->M:LM2/e;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1}, LX2/l;-><init>(LM2/e;LM2/e;)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, v0}, LI2/h;->t(LM2/e;)LI2/h;

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public bridge synthetic v()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/b;->k0()LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public v0(Lh3/f;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh3/f<",
            "-TModelType;TTranscodeType;>;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->H(Lh3/f;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic w()LI2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/b;->l0()LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public w0(Ljava/lang/Object;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModelType;)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->I(Ljava/lang/Object;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic x(LM2/f;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->n0(LM2/f;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x0(II)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, LI2/h;->K(II)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic y(I)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->o0(I)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y0(I)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->L(I)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public bridge synthetic z(Landroid/graphics/drawable/Drawable;)LI2/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/b;->p0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z0(Landroid/graphics/drawable/Drawable;)LI2/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "LI2/b<",
            "TModelType;TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LI2/h;->M(Landroid/graphics/drawable/Drawable;)LI2/h;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method
