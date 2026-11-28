.class public abstract Lcom/airbnb/epoxy/w;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/w$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static j:J = -0x1L


# instance fields
.field public a:J

.field public b:I

.field public c:Lcom/airbnb/epoxy/r;

.field public d:Lcom/airbnb/epoxy/r;

.field public e:Z

.field public f:I

.field public g:Z

.field public h:Lcom/airbnb/epoxy/w$b;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    sget-wide v0, Lcom/airbnb/epoxy/w;->j:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    sub-long v2, v0, v2

    .line 6
    .line 7
    sput-wide v2, Lcom/airbnb/epoxy/w;->j:J

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/airbnb/epoxy/w;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final B(ILjava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/w;->c:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/airbnb/epoxy/w;->e:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget v0, p0, Lcom/airbnb/epoxy/w;->f:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Lcom/airbnb/epoxy/T;

    .line 19
    .line 20
    invoke-direct {v0, p0, p2, p1}, Lcom/airbnb/epoxy/T;-><init>(Lcom/airbnb/epoxy/w;Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    throw v0

    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public d(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e(Lcom/airbnb/epoxy/r;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->isModelAddedMultipleTimes(Lcom/airbnb/epoxy/w;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/airbnb/epoxy/w;->c:Lcom/airbnb/epoxy/r;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, Lcom/airbnb/epoxy/w;->c:Lcom/airbnb/epoxy/r;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/airbnb/epoxy/w;->f:I

    .line 20
    .line 21
    new-instance v0, Lcom/airbnb/epoxy/w$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/w$a;-><init>(Lcom/airbnb/epoxy/w;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/airbnb/epoxy/r;->addAfterInterceptorCallback(Lcom/airbnb/epoxy/r$f;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    new-instance v0, Lcom/airbnb/epoxy/S;

    .line 31
    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v2, "This model was already added to the controller at position "

    .line 35
    .line 36
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->getFirstIndexOfModelInBuildingList(Lcom/airbnb/epoxy/w;)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 55
    .line 56
    const-string p1, "Controller cannot be null"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/airbnb/epoxy/w;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 11
    .line 12
    iget-wide v1, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 13
    .line 14
    iget-wide v3, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 15
    .line 16
    cmp-long v1, v1, v3

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->n()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {p1}, Lcom/airbnb/epoxy/w;->n()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eq p0, p1, :cond_3

    .line 30
    .line 31
    :goto_0
    const/4 p0, 0x0

    .line 32
    return p0

    .line 33
    :cond_3
    return v0
.end method

.method public f(Lcom/airbnb/epoxy/u;Lcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->i(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/u;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->i(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/w;->i(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 2
    .line 3
    const/16 v2, 0x20

    .line 4
    .line 5
    ushr-long v2, v0, v2

    .line 6
    .line 7
    xor-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->n()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    mul-int/lit8 p0, p0, 0x1f

    .line 17
    .line 18
    add-int/lit8 p0, p0, 0x1

    .line 19
    .line 20
    return p0
.end method

.method public i(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public j(Ljava/util/List;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/w;->i(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, Lcom/airbnb/epoxy/w;->b:I

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->l()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    invoke-virtual {v0, v1, p1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public abstract l()I
.end method

.method public m(III)I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/airbnb/epoxy/w;->b:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->l()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    return v0
.end method

.method public o(J)Lcom/airbnb/epoxy/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lcom/airbnb/epoxy/w<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/w;->c:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-wide v0, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 6
    .line 7
    cmp-long v0, p1, v0

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p0, Lcom/airbnb/epoxy/S;

    .line 13
    .line 14
    const-string p1, "Cannot change a model\'s id after it has been added to the adapter."

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/airbnb/epoxy/w;->g:Z

    .line 22
    .line 23
    iput-wide p1, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 24
    .line 25
    return-object p0
.end method

.method public final p(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    invoke-static {p1}, LFd/d;->k(Ljava/lang/CharSequence;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final varargs q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V
    .locals 6

    .line 1
    invoke-static {p1}, LFd/d;->k(Ljava/lang/CharSequence;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    array-length p1, p2

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, p1, :cond_0

    .line 10
    .line 11
    aget-object v3, p2, v2

    .line 12
    .line 13
    const-wide/16 v4, 0x1f

    .line 14
    .line 15
    mul-long/2addr v0, v4

    .line 16
    invoke-static {v3}, LFd/d;->k(Ljava/lang/CharSequence;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    add-long/2addr v0, v3

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0, v0, v1}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final varargs r([Ljava/lang/Number;)V
    .locals 10

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    const/4 v3, 0x0

    .line 7
    move-wide v4, v0

    .line 8
    :goto_0
    if-ge v3, v2, :cond_1

    .line 9
    .line 10
    aget-object v6, p1, v3

    .line 11
    .line 12
    const-wide/16 v7, 0x1f

    .line 13
    .line 14
    mul-long/2addr v4, v7

    .line 15
    if-nez v6, :cond_0

    .line 16
    .line 17
    move-wide v6, v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    int-to-long v6, v6

    .line 24
    :goto_1
    const/16 v8, 0x15

    .line 25
    .line 26
    shl-long v8, v6, v8

    .line 27
    .line 28
    xor-long/2addr v6, v8

    .line 29
    const/16 v8, 0x23

    .line 30
    .line 31
    ushr-long v8, v6, v8

    .line 32
    .line 33
    xor-long/2addr v6, v8

    .line 34
    const/4 v8, 0x4

    .line 35
    shl-long v8, v6, v8

    .line 36
    .line 37
    xor-long/2addr v6, v8

    .line 38
    add-long/2addr v4, v6

    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-wide v0, v4

    .line 43
    :cond_2
    invoke-virtual {p0, v0, v1}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public s(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final t()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/w;->c:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/airbnb/epoxy/w;->e:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    new-instance v0, Lcom/airbnb/epoxy/T;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/airbnb/epoxy/w;->c:Lcom/airbnb/epoxy/r;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, p0}, Lcom/airbnb/epoxy/r;->getFirstIndexOfModelInBuildingList(Lcom/airbnb/epoxy/w;)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, p0}, Lcom/airbnb/epoxy/s;->I(Lcom/airbnb/epoxy/w;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    :goto_0
    const-string v2, ""

    .line 33
    .line 34
    invoke-direct {v0, p0, v2, v1}, Lcom/airbnb/epoxy/T;-><init>(Lcom/airbnb/epoxy/w;Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    iget-object v0, p0, Lcom/airbnb/epoxy/w;->d:Lcom/airbnb/epoxy/r;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Lcom/airbnb/epoxy/r;->setStagedModel(Lcom/airbnb/epoxy/w;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "{id="

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-wide v1, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ", viewType="

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->n()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p0, ", shown=true, addedToAdapter=false}"

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public u(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public v(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public w(FFIILjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFIITT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public x(ILjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public y()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final z(III)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/airbnb/epoxy/w$b;->b(III)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/epoxy/w;->m(III)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method
