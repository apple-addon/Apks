.class public final Lׅ/q92;
.super Lׅ/s92;
.source "_"


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "4x4"

    .line 2
    .line 3
    return-object v0
.end method

.method public final X(Landroid/content/SharedPreferences$Editor;I)V
    .locals 1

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
    const-string p2, "alt_scale"

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/s92;->В()Lׅ/s92;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/q92;

    .line 6
    .line 7
    return-object v0
.end method

.method public final В()Lׅ/s92;
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/s92;->В()Lׅ/s92;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/q92;

    .line 6
    .line 7
    return-object v0
.end method
