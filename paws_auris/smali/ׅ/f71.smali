.class public abstract Lׅ/f71;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:Lׅ/js;

.field public X:Z

.field public x:I


# virtual methods
.method public H(Lׅ/js;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/f71;->A:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/f71;->B:Lׅ/js;

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/f71;->Р()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget p1, p0, Lׅ/f71;->A:I

    .line 11
    .line 12
    add-int/lit8 p1, p1, 0x1

    .line 13
    .line 14
    iput p1, p0, Lׅ/f71;->A:I

    .line 15
    .line 16
    return-void
.end method

.method public abstract K(ILׅ/x61;)Z
.end method

.method public P()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/f71;->A:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lׅ/f71;->A:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lׅ/f71;->B:Lׅ/js;

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/f71;->р()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final p(I)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/f71;->x:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_3

    .line 4
    .line 5
    iput p1, p0, Lׅ/f71;->x:I

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/f71;->B:Lׅ/js;

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/js;->В:Lcom/auris/widget/list/PowerList;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 14
    .line 15
    iget-object v1, v0, Lׅ/vj0;->B:Lׅ/ev;

    .line 16
    .line 17
    iget-object v2, v1, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Lׅ/f71;

    .line 20
    .line 21
    if-ne p0, v2, :cond_1

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iget-object v2, v1, Lׅ/ev;->x:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lׅ/sh0;

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput p1, v1, Lׅ/ev;->А:I

    .line 33
    .line 34
    :cond_1
    :goto_0
    iget-object v0, v0, Lׅ/vj0;->А:Lׅ/ev;

    .line 35
    .line 36
    iget-object v1, v0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lׅ/f71;

    .line 39
    .line 40
    if-ne p0, v1, :cond_3

    .line 41
    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    iget-object v1, v0, Lׅ/ev;->x:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Lׅ/sh0;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    iput p1, v0, Lׅ/ev;->А:I

    .line 52
    .line 53
    :cond_3
    :goto_1
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lׅ/f71;->x:I

    .line 6
    .line 7
    iget v2, p0, Lׅ/f71;->A:I

    .line 8
    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, " count="

    .line 18
    .line 19
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, " mAttachRefCount="

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public final y()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/f71;->B:Lׅ/js;

    .line 2
    .line 3
    iget v1, p0, Lׅ/f71;->A:I

    .line 4
    .line 5
    if-gtz v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lׅ/js;->В(Lׅ/f71;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 20
    :goto_1
    iput-boolean v0, p0, Lׅ/f71;->X:Z

    .line 21
    .line 22
    return v0
.end method

.method public final К()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/f71;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/f71;->B:Lׅ/js;

    .line 6
    .line 7
    iget v1, p0, Lׅ/f71;->A:I

    .line 8
    .line 9
    if-gtz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v1, p0

    .line 15
    check-cast v1, Lׅ/e4;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lׅ/js;->B(Lׅ/e4;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lׅ/f71;->X:Z

    .line 22
    .line 23
    :cond_2
    return-void
.end method

.method public Н(II)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public Р()V
    .locals 0

    .line 1
    return-void
.end method

.method public р()V
    .locals 0

    .line 1
    return-void
.end method

.method public final у()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/f71;->B:Lׅ/js;

    .line 2
    .line 3
    iget v1, p0, Lׅ/f71;->A:I

    .line 4
    .line 5
    if-gtz v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/js;->B:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 18
    return v0
.end method
