.class public LL6/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:Lw/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw/j<",
            "LL6/a<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lw/j;

    .line 5
    .line 6
    invoke-direct {v0}, Lw/j;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LL6/b;->a:Lw/j;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(ILL6/a;)LL6/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LL6/a<",
            "TT;>;)",
            "LL6/b<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw/j;->h(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Lw/j;->n(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "An ItemViewDelegate is already registered for the viewType = "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ". Already registered ItemViewDelegate is "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LL6/b;->a:Lw/j;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Lw/j;->h(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p2
.end method

.method public b(LL6/a;)LL6/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/a<",
            "TT;>;)",
            "LL6/b<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/j;->y()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LL6/b;->a:Lw/j;

    .line 10
    .line 11
    invoke-virtual {v1, v0, p1}, Lw/j;->n(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public c(LL6/c;Ljava/lang/Object;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/c;",
            "TT;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/j;->y()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 9
    .line 10
    iget-object v2, p0, LL6/b;->a:Lw/j;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Lw/j;->z(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, LL6/a;

    .line 17
    .line 18
    invoke-interface {v2, p2, p3}, LL6/a;->b(Ljava/lang/Object;I)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    invoke-interface {v2, p1, p2, p3}, LL6/a;->c(LL6/c;Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    new-instance p2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v0, "No ItemViewDelegateManager added that matches position="

    .line 39
    .line 40
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string p3, " in data source"

    .line 47
    .line 48
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method

.method public d(I)LL6/a;
    .locals 1

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw/j;->h(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LL6/a;

    .line 8
    .line 9
    return-object p1
.end method

.method public e()I
    .locals 1

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/j;->y()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LL6/b;->d(I)LL6/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, LL6/a;->a()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public g(LL6/a;)I
    .locals 1

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw/j;->k(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public h(Ljava/lang/Object;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/j;->y()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, LL6/b;->a:Lw/j;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lw/j;->z(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, LL6/a;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, LL6/a;->b(Ljava/lang/Object;I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, LL6/b;->a:Lw/j;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lw/j;->m(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v1, "No ItemViewDelegate added that matches position="

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p2, " in data source"

    .line 51
    .line 52
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public i(I)LL6/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LL6/b<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw/j;->j(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ltz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lw/j;->t(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-object p0
.end method

.method public j(LL6/a;)LL6/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/a<",
            "TT;>;)",
            "LL6/b<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lw/j;->k(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-ltz p1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LL6/b;->a:Lw/j;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lw/j;->t(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object p0

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    .line 18
    .line 19
    const-string v0, "ItemViewDelegate is null"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method
