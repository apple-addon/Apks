.class public final Lcom/apple/android/music/s0;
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
.field public k:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/s0;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/lang/String;

.field public x:Z

.field public y:Ljava/lang/Integer;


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
    const/16 v0, 0x1b9

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_4

    .line 10
    .line 11
    const/16 v0, 0x1af

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    const/16 v0, 0x26

    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-boolean v0, p0, Lcom/apple/android/music/s0;->x:Z

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/16 v1, 0x109

    .line 35
    .line 36
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const/16 v0, 0x198

    .line 43
    .line 44
    iget-object p0, p0, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_0

    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "The attribute sortOrdering was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "The attribute itemChecked was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string p1, "The attribute backgroundColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 72
    .line 73
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string p1, "The attribute textColor was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 80
    .line 81
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    const-string p1, "The attribute title was defined in your data binding model (com.airbnb.epoxy.DataBindingEpoxyModel) but a data variable of that name was not found in the layout."

    .line 88
    .line 89
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p0
.end method

.method public final L(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/s0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/s0;->K(Landroidx/databinding/ViewDataBinding;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/apple/android/music/s0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v1, p1, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p1, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :goto_0
    const/16 v0, 0x1b9

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-boolean v0, p0, Lcom/apple/android/music/s0;->x:Z

    .line 36
    .line 37
    iget-boolean v1, p1, Lcom/apple/android/music/s0;->x:Z

    .line 38
    .line 39
    if-eq v0, v1, :cond_3

    .line 40
    .line 41
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/16 v1, 0x109

    .line 46
    .line 47
    invoke-virtual {p2, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 51
    .line 52
    iget-object p1, p1, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_5

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    if-eqz p1, :cond_5

    .line 64
    .line 65
    :goto_1
    const/16 p1, 0x198

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-virtual {p2, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    :cond_5
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/s0;->k:Lcom/airbnb/epoxy/b0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p2, p1}, Lcom/airbnb/epoxy/b0;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const-string p2, "The model was changed during the bind call."

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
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
    instance-of v1, p1, Lcom/apple/android/music/s0;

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
    check-cast p1, Lcom/apple/android/music/s0;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/s0;->k:Lcom/airbnb/epoxy/b0;

    .line 21
    .line 22
    if-nez v1, :cond_3

    .line 23
    .line 24
    move v1, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_3
    move v1, v2

    .line 27
    :goto_0
    iget-object v3, p1, Lcom/apple/android/music/s0;->k:Lcom/airbnb/epoxy/b0;

    .line 28
    .line 29
    if-nez v3, :cond_4

    .line 30
    .line 31
    move v3, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_4
    move v3, v2

    .line 34
    :goto_1
    if-eq v1, v3, :cond_5

    .line 35
    .line 36
    return v2

    .line 37
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v1, :cond_6

    .line 40
    .line 41
    iget-object v3, p1, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_7

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_6
    iget-object v1, p1, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v1, :cond_7

    .line 53
    .line 54
    :goto_2
    return v2

    .line 55
    :cond_7
    iget-boolean v1, p0, Lcom/apple/android/music/s0;->x:Z

    .line 56
    .line 57
    iget-boolean v3, p1, Lcom/apple/android/music/s0;->x:Z

    .line 58
    .line 59
    if-eq v1, v3, :cond_8

    .line 60
    .line 61
    return v2

    .line 62
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 63
    .line 64
    if-eqz p0, :cond_9

    .line 65
    .line 66
    iget-object p1, p1, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_a

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_9
    iget-object p0, p1, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 76
    .line 77
    if-eqz p0, :cond_a

    .line 78
    .line 79
    :goto_3
    return v2

    .line 80
    :cond_a
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/s0;->k:Lcom/airbnb/epoxy/b0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v2

    .line 15
    :goto_0
    add-int/2addr v0, v1

    .line 16
    const v1, 0xe1781

    .line 17
    .line 18
    .line 19
    mul-int/2addr v0, v1

    .line 20
    iget-object v1, p0, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, v2

    .line 30
    :goto_1
    add-int/2addr v0, v1

    .line 31
    mul-int/lit16 v0, v0, 0x745f

    .line 32
    .line 33
    iget-boolean v1, p0, Lcom/apple/android/music/s0;->x:Z

    .line 34
    .line 35
    add-int/2addr v0, v1

    .line 36
    mul-int/lit8 v0, v0, 0x1f

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 39
    .line 40
    if-eqz p0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Integer;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    :cond_2
    add-int/2addr v0, v2

    .line 47
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d0400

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
    const-string v1, "ListItemActionsheetBindingModel_{title="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", textColor=null, backgroundColor=null, itemChecked="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/android/music/s0;->x:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", sortOrdering="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
