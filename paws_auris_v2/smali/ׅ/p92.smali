.class public Lׅ/p92;
.super Lׅ/s92;
.source "_"


# virtual methods
.method public A()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "4x2"

    .line 2
    .line 3
    return-object v0
.end method

.method public final X(Landroid/content/SharedPreferences$Editor;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/s92;->X(Landroid/content/SharedPreferences$Editor;I)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    const-string v1, "alt_scale"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p1, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 22
    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p2, "aa"

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/p92;->К()Lׅ/p92;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic В()Lׅ/s92;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/p92;->К()Lׅ/p92;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public К()Lׅ/p92;
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/s92;->В()Lׅ/s92;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/p92;

    .line 6
    .line 7
    return-object v0
.end method

.method public final Х(Landroid/content/Context;Landroid/content/SharedPreferences;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/s92;->Х(Landroid/content/Context;Landroid/content/SharedPreferences;I)V

    .line 2
    .line 3
    .line 4
    iget p1, p0, Lׅ/s92;->A:I

    .line 5
    .line 6
    or-int/lit16 p1, p1, 0x3000

    .line 7
    .line 8
    iput p1, p0, Lׅ/s92;->A:I

    .line 9
    .line 10
    return-void
.end method
