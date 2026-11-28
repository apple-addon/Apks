.class public final Lׅ/rz;
.super Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;
.source "_"


# virtual methods
.method public final performLongClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/ww0;->d(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method
