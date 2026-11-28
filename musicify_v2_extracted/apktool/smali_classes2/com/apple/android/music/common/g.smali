.class public Lcom/apple/android/music/common/g;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"

# interfaces
.implements Lf9/i;


# instance fields
.field public c:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 4

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/common/w0;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    .line 3
    instance-of v0, p0, Lcom/apple/android/music/common/g;

    if-eqz v0, :cond_2

    .line 4
    move-object v0, p0

    check-cast v0, Lcom/apple/android/music/common/g;

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v2, v0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/common/w0;

    if-nez v3, :cond_0

    const/4 v3, 0x0

    .line 7
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/music/common/w0;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/common/w0;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_1
    iput-object v1, v0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    :cond_2
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/g;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->p(I)Lw2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 8
    .line 9
    iget-object p0, p0, Lw2/b;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/w0;->f(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->p(I)Lw2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 10
    .line 11
    iget-object p0, p0, Lw2/b;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public final getItemCount()I
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/apple/android/music/common/w0;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v1, v0

    .line 35
    move v0, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return v0
.end method

.method public final getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/g;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-ne p1, v1, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, -0x1

    .line 19
    return p0
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->p(I)Lw2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 8
    .line 9
    iget-object p0, p0, Lw2/b;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-virtual {p1, p0, p2}, Lcom/apple/android/music/common/w0;->k(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final l(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->p(I)Lw2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 8
    .line 9
    iget-object p0, p0, Lw2/b;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/w0;->l(I)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final moveItemToIdx(II)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/g;->l(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->l(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->p(I)Lw2/b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/g;->p(I)Lw2/b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object p2, p1, Lw2/b;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p2, Lcom/apple/android/music/common/w0;

    .line 24
    .line 25
    iget-object p1, p1, Lw2/b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p2, v0}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-virtual {p2, p1}, Lcom/apple/android/music/common/w0;->removeItemAt(I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 47
    .line 48
    iget-object p0, p0, Lw2/b;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/common/w0;->k(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 57
    .line 58
    .line 59
    const/4 p0, 0x1

    .line 60
    return p0

    .line 61
    :cond_0
    const/4 p0, 0x0

    .line 62
    return p0
.end method

.method public final n(I)Lcom/apple/android/music/common/w0;
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ge p1, v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/common/w0;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final o(Lcom/apple/android/music/common/w0;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, -0x1

    .line 17
    return p0
.end method

.method public final p(I)Lw2/b;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lw2/b<",
            "Lcom/apple/android/music/common/w0;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    move-object v2, v1

    .line 4
    move v1, v0

    .line 5
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-ge v0, v3, :cond_2

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/apple/android/music/common/w0;

    .line 42
    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    add-int/2addr v3, v1

    .line 48
    if-ge p1, v3, :cond_0

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    add-int/2addr v3, v1

    .line 56
    move v1, v3

    .line 57
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    :goto_1
    new-instance p0, Lw2/b;

    .line 61
    .line 62
    sub-int/2addr p1, v1

    .line 63
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-direct {p0, v2, p1}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-object p0
.end method

.method public final removeItemAt(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->p(I)Lw2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 8
    .line 9
    iget-object p0, p0, Lw2/b;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/w0;->removeItemAt(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
