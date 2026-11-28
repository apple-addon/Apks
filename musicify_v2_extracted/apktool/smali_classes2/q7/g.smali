.class public final Lq7/g;
.super Lq7/f;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/N;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq7/f;",
        "Lcom/airbnb/epoxy/N<",
        "Lq7/f$a;",
        ">;"
    }
.end annotation


# instance fields
.field public U:Lo7/I;


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/f$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lc8/h;->I(Lcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final D(Landroid/view/ViewGroup;)Lcom/airbnb/epoxy/u;
    .locals 0

    .line 1
    new-instance p0, Lq7/f$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lq7/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic G(FFIILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p5, Lq7/f$a;

    .line 2
    .line 3
    return-void
.end method

.method public final H(ILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/f$a;

    .line 2
    .line 3
    invoke-super {p0, p1, p2}, Lc8/h;->H(ILcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/f$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lc8/h;->I(Lcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final L()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/f;->Q:Z

    .line 2
    .line 3
    return p0
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lq7/f$a;

    .line 2
    .line 3
    iget-object v0, p0, Lq7/g;->U:Lo7/I;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lo7/I;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    check-cast p2, Lq7/f$a;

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
    goto/16 :goto_3

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lq7/g;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_2
    check-cast p1, Lq7/g;

    .line 20
    .line 21
    iget-object v1, p0, Lq7/g;->U:Lo7/I;

    .line 22
    .line 23
    if-nez v1, :cond_3

    .line 24
    .line 25
    move v1, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_3
    move v1, v2

    .line 28
    :goto_0
    iget-object v3, p1, Lq7/g;->U:Lo7/I;

    .line 29
    .line 30
    if-nez v3, :cond_4

    .line 31
    .line 32
    move v3, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_4
    move v3, v2

    .line 35
    :goto_1
    if-eq v1, v3, :cond_5

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_5
    iget-object v1, p0, Lq7/f;->y:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v1, :cond_6

    .line 41
    .line 42
    iget-object v3, p1, Lq7/f;->y:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_7

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_6
    iget-object v1, p1, Lq7/f;->y:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz v1, :cond_7

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_7
    iget-object v1, p0, Lq7/f;->H:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v1, :cond_8

    .line 59
    .line 60
    iget-object v3, p1, Lq7/f;->H:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_9

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_8
    iget-object v1, p1, Lq7/f;->H:Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v1, :cond_9

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_9
    iget-boolean v1, p0, Lq7/f;->L:Z

    .line 75
    .line 76
    iget-boolean v3, p1, Lq7/f;->L:Z

    .line 77
    .line 78
    if-eq v1, v3, :cond_a

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_a
    iget v1, p0, Lq7/f;->M:I

    .line 82
    .line 83
    iget v3, p1, Lq7/f;->M:I

    .line 84
    .line 85
    if-eq v1, v3, :cond_b

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_b
    iget-boolean p0, p0, Lq7/f;->Q:Z

    .line 89
    .line 90
    iget-boolean p1, p1, Lq7/f;->Q:Z

    .line 91
    .line 92
    if-eq p0, p1, :cond_c

    .line 93
    .line 94
    :goto_2
    return v2

    .line 95
    :cond_c
    :goto_3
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
    iget-object v1, p0, Lq7/g;->U:Lo7/I;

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
    iget-object v1, p0, Lq7/f;->y:Ljava/lang/String;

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
    mul-int/lit8 v0, v0, 0x1f

    .line 32
    .line 33
    iget-object v1, p0, Lq7/f;->H:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    :cond_2
    add-int/2addr v0, v2

    .line 42
    mul-int/lit8 v0, v0, 0x1f

    .line 43
    .line 44
    iget-boolean v1, p0, Lq7/f;->L:Z

    .line 45
    .line 46
    add-int/2addr v0, v1

    .line 47
    mul-int/lit8 v0, v0, 0x1f

    .line 48
    .line 49
    iget v1, p0, Lq7/f;->M:I

    .line 50
    .line 51
    add-int/2addr v0, v1

    .line 52
    mul-int/lit8 v0, v0, 0x1f

    .line 53
    .line 54
    iget-boolean p0, p0, Lq7/f;->Q:Z

    .line 55
    .line 56
    add-int/2addr v0, p0

    .line 57
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d020a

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
    const-string v1, "EditPlaylistItemViewHolder_{itemTitle="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lq7/f;->y:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", itemSubTitle="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lq7/f;->H:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", isExplicit="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lq7/f;->L:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", position="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lq7/f;->M:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", isSelected="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lq7/f;->Q:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, "}"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public final bridge synthetic w(FFIILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p5, Lq7/f$a;

    .line 2
    .line 3
    return-void
.end method

.method public final x(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/f$a;

    .line 2
    .line 3
    invoke-super {p0, p1, p2}, Lc8/h;->H(ILcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
