.class public final LV8/c;
.super Lcom/bumptech/glide/l;
.source "MusicApp"


# virtual methods
.method public final c(Ljava/lang/Class;)Lcom/bumptech/glide/k;
    .locals 3

    .line 1
    new-instance v0, LV8/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/bumptech/glide/l;->a:Lcom/bumptech/glide/c;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/bumptech/glide/l;->b:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1, v2}, Lcom/bumptech/glide/k;-><init>(Lcom/bumptech/glide/c;Lcom/bumptech/glide/l;Ljava/lang/Class;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final j()Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/bumptech/glide/l;->j()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LV8/b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final l()Lcom/bumptech/glide/k;
    .locals 1

    .line 1
    const-class v0, Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LV8/c;->c(Ljava/lang/Class;)Lcom/bumptech/glide/k;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LV8/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public final m()Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/bumptech/glide/l;->m()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LV8/b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final p(Ljava/lang/String;)Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->p(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LV8/b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final q()Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/bumptech/glide/l;->q()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LV8/b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final r(Ljava/lang/Integer;)Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->r(Ljava/lang/Integer;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LV8/b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final s(Ljava/lang/String;)Lcom/bumptech/glide/k;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->s(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LV8/b;

    .line 6
    .line 7
    return-object p0
.end method

.method public final v(Lad/h;)V
    .locals 1

    .line 1
    instance-of v0, p1, LV8/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->v(Lad/h;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, LV8/a;

    .line 10
    .line 11
    invoke-direct {v0}, LV8/a;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, LV8/a;->I(Lad/a;)LV8/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-super {p0, p1}, Lcom/bumptech/glide/l;->v(Lad/h;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
