.class public final Lcom/apple/android/music/j1;
.super Lcom/airbnb/epoxy/l;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/N;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/l;",
        "Lcom/airbnb/epoxy/N<",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public k:Lcom/apple/android/music/model/CollectionItemView;

.field public l:Lcom/apple/android/music/common/R0;

.field public x:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/l;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic G(FFIILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p5, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic H(ILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    return-void
.end method

.method public final I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/l;->M(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K(Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    const/16 v0, 0x5c

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    const/16 v0, 0x5f

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget p0, p0, Lcom/apple/android/music/j1;->x:I

    .line 22
    .line 23
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/16 v0, 0x150

    .line 28
    .line 29
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "The attribute position was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "The attribute controller was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "The attribute contentItem was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 5

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/j1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/j1;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/j1;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    move v3, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v3, v1

    .line 20
    :goto_0
    iget-object v4, p1, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    if-nez v4, :cond_2

    .line 23
    .line 24
    move v4, v2

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    move v4, v1

    .line 27
    :goto_1
    if-eq v3, v4, :cond_3

    .line 28
    .line 29
    const/16 v3, 0x5c

    .line 30
    .line 31
    invoke-virtual {p2, v3, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 35
    .line 36
    if-nez v0, :cond_4

    .line 37
    .line 38
    move v3, v2

    .line 39
    goto :goto_2

    .line 40
    :cond_4
    move v3, v1

    .line 41
    :goto_2
    iget-object v4, p1, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 42
    .line 43
    if-nez v4, :cond_5

    .line 44
    .line 45
    move v1, v2

    .line 46
    :cond_5
    if-eq v3, v1, :cond_6

    .line 47
    .line 48
    const/16 v1, 0x5f

    .line 49
    .line 50
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_6
    iget p0, p0, Lcom/apple/android/music/j1;->x:I

    .line 54
    .line 55
    iget p1, p1, Lcom/apple/android/music/j1;->x:I

    .line 56
    .line 57
    if-eq p0, p1, :cond_7

    .line 58
    .line 59
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const/16 p1, 0x150

    .line 64
    .line 65
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_7
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    const-string p2, "The model was changed during the bind call."

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    const-string p2, "The model was changed between being added to the controller and being bound."

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/j1;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    return v2

    .line 18
    :cond_2
    check-cast p1, Lcom/apple/android/music/j1;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    move v1, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_3
    move v1, v2

    .line 30
    :goto_0
    iget-object v3, p1, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    if-nez v3, :cond_4

    .line 33
    .line 34
    move v3, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_4
    move v3, v2

    .line 37
    :goto_1
    if-eq v1, v3, :cond_5

    .line 38
    .line 39
    return v2

    .line 40
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 41
    .line 42
    if-nez v1, :cond_6

    .line 43
    .line 44
    move v1, v0

    .line 45
    goto :goto_2

    .line 46
    :cond_6
    move v1, v2

    .line 47
    :goto_2
    iget-object v3, p1, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 48
    .line 49
    if-nez v3, :cond_7

    .line 50
    .line 51
    move v3, v0

    .line 52
    goto :goto_3

    .line 53
    :cond_7
    move v3, v2

    .line 54
    :goto_3
    if-eq v1, v3, :cond_8

    .line 55
    .line 56
    return v2

    .line 57
    :cond_8
    iget p0, p0, Lcom/apple/android/music/j1;->x:I

    .line 58
    .line 59
    iget p1, p1, Lcom/apple/android/music/j1;->x:I

    .line 60
    .line 61
    if-eq p0, p1, :cond_9

    .line 62
    .line 63
    return v2

    .line 64
    :cond_9
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x1b4d89f

    .line 6
    .line 7
    .line 8
    mul-int/2addr v0, v1

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    move v1, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v1, v2

    .line 18
    :goto_0
    add-int/2addr v0, v1

    .line 19
    mul-int/lit8 v0, v0, 0x1f

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    move v2, v3

    .line 26
    :cond_1
    add-int/2addr v0, v2

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 28
    .line 29
    iget p0, p0, Lcom/apple/android/music/j1;->x:I

    .line 30
    .line 31
    add-int/2addr v0, p0

    .line 32
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d074b

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final o(J)Lcom/airbnb/epoxy/w;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SmallListHItemBindingModel_{contentItem="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", controller="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", position="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lcom/apple/android/music/j1;->x:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "}"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public final bridge synthetic w(FFIILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p5, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic x(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    return-void
.end method
