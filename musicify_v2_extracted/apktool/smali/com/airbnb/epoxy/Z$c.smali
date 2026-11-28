.class public final Lcom/airbnb/epoxy/Z$c;
.super Ljava/util/AbstractList;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/Z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/Z$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractList<",
        "Lcom/airbnb/epoxy/w<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/Z;

.field public final b:I

.field public c:I


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/Z;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/airbnb/epoxy/Z;->J(Lcom/airbnb/epoxy/Z;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    .line 11
    .line 12
    iput p2, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    .line 13
    .line 14
    sub-int/2addr p3, p2

    .line 15
    iput p3, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final add(ILjava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->K(Lcom/airbnb/epoxy/Z;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ne v0, v2, :cond_1

    .line 12
    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 16
    .line 17
    if-gt p1, v0, :cond_0

    .line 18
    .line 19
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    .line 20
    .line 21
    add-int/2addr p1, v0

    .line 22
    invoke-virtual {v1, p1, p2}, Lcom/airbnb/epoxy/Z;->P(ILcom/airbnb/epoxy/w;)V

    .line 23
    .line 24
    .line 25
    iget p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 26
    .line 27
    add-int/lit8 p1, p1, 0x1

    .line 28
    .line 29
    iput p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 30
    .line 31
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->M(Lcom/airbnb/epoxy/Z;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 39
    .line 40
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method public final addAll(ILjava/util/Collection;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Collection<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)Z"
        }
    .end annotation

    .line 1
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->N(Lcom/airbnb/epoxy/Z;)I

    move-result v2

    if-ne v0, v2, :cond_2

    if-ltz p1, :cond_1

    .line 2
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    if-gt p1, v0, :cond_1

    .line 3
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    add-int/2addr p1, v0

    invoke-virtual {v1, p1, p2}, Lcom/airbnb/epoxy/Z;->addAll(ILjava/util/Collection;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result p2

    add-int/2addr p2, v0

    iput p2, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 5
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->O(Lcom/airbnb/epoxy/Z;)I

    move-result p2

    iput p2, p0, Ljava/util/AbstractList;->modCount:I

    :cond_0
    return p1

    .line 6
    :cond_1
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p0

    .line 7
    :cond_2
    new-instance p0, Ljava/util/ConcurrentModificationException;

    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p0
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)Z"
        }
    .end annotation

    .line 8
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->f(Lcom/airbnb/epoxy/Z;)I

    move-result v2

    if-ne v0, v2, :cond_1

    .line 9
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    iget v2, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    add-int/2addr v0, v2

    invoke-virtual {v1, v0, p1}, Lcom/airbnb/epoxy/Z;->addAll(ILjava/util/Collection;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 10
    iget v2, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result p1

    add-int/2addr p1, v2

    iput p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 11
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->g(Lcom/airbnb/epoxy/Z;)I

    move-result p1

    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    :cond_0
    return v0

    .line 12
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw p0
.end method

.method public final d(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 11
    .line 12
    add-int/lit8 p1, p1, -0x1

    .line 13
    .line 14
    iput p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 15
    .line 16
    :goto_0
    iget-object p1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/airbnb/epoxy/Z;->F(Lcom/airbnb/epoxy/Z;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    .line 23
    .line 24
    return-void
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->n(Lcom/airbnb/epoxy/Z;)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ne v0, v2, :cond_1

    .line 10
    .line 11
    if-ltz p1, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 14
    .line 15
    if-ge p1, v0, :cond_0

    .line 16
    .line 17
    iget p0, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    .line 18
    .line 19
    add-int/2addr p1, p0

    .line 20
    invoke-virtual {v1, p1}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/airbnb/epoxy/w;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/Z$c;->listIterator(I)Ljava/util/ListIterator;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public final listIterator(I)Ljava/util/ListIterator;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/ListIterator<",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->q(Lcom/airbnb/epoxy/Z;)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ne v0, v2, :cond_1

    .line 10
    .line 11
    if-ltz p1, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 14
    .line 15
    if-gt p1, v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lcom/airbnb/epoxy/Z$c$a;

    .line 18
    .line 19
    iget v2, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    .line 20
    .line 21
    add-int/2addr p1, v2

    .line 22
    new-instance v3, Lcom/airbnb/epoxy/Z$b;

    .line 23
    .line 24
    invoke-direct {v3, v1, p1}, Lcom/airbnb/epoxy/Z$b;-><init>(Lcom/airbnb/epoxy/Z;I)V

    .line 25
    .line 26
    .line 27
    iget p1, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 28
    .line 29
    invoke-direct {v0, v3, p0, v2, p1}, Lcom/airbnb/epoxy/Z$c$a;-><init>(Lcom/airbnb/epoxy/Z$b;Lcom/airbnb/epoxy/Z$c;II)V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 40
    .line 41
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public final remove(I)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->r(Lcom/airbnb/epoxy/Z;)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ne v0, v2, :cond_1

    .line 10
    .line 11
    if-ltz p1, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 14
    .line 15
    if-ge p1, v0, :cond_0

    .line 16
    .line 17
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    .line 18
    .line 19
    add-int/2addr p1, v0

    .line 20
    invoke-virtual {v1, p1}, Lcom/airbnb/epoxy/Z;->T(I)Lcom/airbnb/epoxy/w;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 25
    .line 26
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    iput v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 29
    .line 30
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->s(Lcom/airbnb/epoxy/Z;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 44
    .line 45
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public final removeRange(II)V
    .locals 3

    .line 1
    if-eq p1, p2, :cond_1

    .line 2
    .line 3
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->y(Lcom/airbnb/epoxy/Z;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    .line 14
    .line 15
    add-int v2, p1, v0

    .line 16
    .line 17
    add-int/2addr v0, p2

    .line 18
    invoke-virtual {v1, v2, v0}, Lcom/airbnb/epoxy/Z;->removeRange(II)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 22
    .line 23
    sub-int/2addr p2, p1

    .line 24
    sub-int/2addr v0, p2

    .line 25
    iput v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 26
    .line 27
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->A(Lcom/airbnb/epoxy/Z;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Ljava/util/AbstractList;->modCount:I

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 35
    .line 36
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    return-void
.end method

.method public final set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->B(Lcom/airbnb/epoxy/Z;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ne v0, v2, :cond_1

    .line 12
    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    iget v0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 16
    .line 17
    if-ge p1, v0, :cond_0

    .line 18
    .line 19
    iget p0, p0, Lcom/airbnb/epoxy/Z$c;->b:I

    .line 20
    .line 21
    add-int/2addr p1, p0

    .line 22
    invoke-virtual {v1, p1, p2}, Lcom/airbnb/epoxy/Z;->U(ILcom/airbnb/epoxy/w;)Lcom/airbnb/epoxy/w;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 28
    .line 29
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method public final size()I
    .locals 2

    .line 1
    iget v0, p0, Ljava/util/AbstractList;->modCount:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/airbnb/epoxy/Z$c;->a:Lcom/airbnb/epoxy/Z;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/airbnb/epoxy/Z;->D(Lcom/airbnb/epoxy/Z;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget p0, p0, Lcom/airbnb/epoxy/Z$c;->c:I

    .line 12
    .line 13
    return p0

    .line 14
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p0
.end method
