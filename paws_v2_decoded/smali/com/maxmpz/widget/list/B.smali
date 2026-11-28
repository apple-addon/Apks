.class public final Lcom/maxmpz/widget/list/B;
.super Lcom/maxmpz/widget/list/А;
.source "_"


# virtual methods
.method public final O()Ljava/lang/Class;
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const-class v0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownItemTransition;

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return-object v0
.end method

.method public final х(Z)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 4
    .line 5
    iget-boolean v0, p1, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 10
    .line 11
    if-ne p1, p0, :cond_1

    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    return p1
.end method
