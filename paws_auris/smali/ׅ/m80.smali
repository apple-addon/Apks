.class public abstract Lׅ/m80;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public H:Ljava/util/ArrayList;

.field public K:I

.field public P:Z

.field public X:Z

.field public x:Z

.field public y:Ljava/lang/String;

.field public А:I

.field public В:Ljava/util/ArrayList;

.field public К:Ljava/lang/CharSequence;

.field public Н:Ljava/lang/CharSequence;

.field public Р:Ljava/util/ArrayList;

.field public Х:I

.field public р:Ljava/util/ArrayList;

.field public у:I

.field public х:I


# virtual methods
.method public final A(ILandroidx/fragment/app/B;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, p1, p2, p3, v0}, Lׅ/m80;->А(ILandroidx/fragment/app/B;Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string p2, "Must use non-zero containerViewId"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final B(Lׅ/l80;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lׅ/m80;->B:I

    .line 7
    .line 8
    iput v0, p1, Lׅ/l80;->A:I

    .line 9
    .line 10
    iget v0, p0, Lׅ/m80;->А:I

    .line 11
    .line 12
    iput v0, p1, Lׅ/l80;->х:I

    .line 13
    .line 14
    iget v0, p0, Lׅ/m80;->A:I

    .line 15
    .line 16
    iput v0, p1, Lׅ/l80;->Х:I

    .line 17
    .line 18
    iget v0, p0, Lׅ/m80;->х:I

    .line 19
    .line 20
    iput v0, p1, Lׅ/l80;->X:I

    .line 21
    .line 22
    return-void
.end method

.method public abstract А(ILandroidx/fragment/app/B;Ljava/lang/String;I)V
.end method
