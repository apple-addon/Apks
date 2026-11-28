.class public Lcom/maxmpz/widget/list/А;
.super Lׅ/ql0;
.source "_"

# interfaces
.implements Lׅ/s61;


# instance fields
.field public К:Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;

.field public у:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/list/ListWidget;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/ql0;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A()F
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v1, Lׅ/P;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    check-cast v1, Lׅ/P;

    .line 14
    .line 15
    iget v0, v1, Lׅ/P;->u:F

    .line 16
    .line 17
    return v0

    .line 18
    :cond_0
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lׅ/aj0;

    .line 25
    .line 26
    instance-of v1, v0, Lׅ/P;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    check-cast v0, Lׅ/P;

    .line 31
    .line 32
    iget v0, v0, Lׅ/P;->u:F

    .line 33
    .line 34
    return v0

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    return v0
.end method

.method public final B(F)F
    .locals 6

    .line 1
    float-to-double v0, p1

    .line 2
    const-wide v2, 0x3fd3333333333333L    # 0.3

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    const-wide v4, 0x3fd3333333333333L    # 0.3

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    invoke-static/range {v0 .. v5}, Lcom/maxmpz/utils/Utils;->О(DDD)D

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    double-to-float p1, v0

    .line 17
    return p1
.end method

.method public final H(FZ)Z
    .locals 1

    .line 1
    iget-object p2, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    invoke-virtual {p2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    instance-of v0, p2, Lׅ/P;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p2, Lׅ/P;

    .line 14
    .line 15
    iput p1, p2, Lׅ/P;->u:F

    .line 16
    .line 17
    neg-float p1, p1

    .line 18
    iput p1, p2, Lׅ/P;->T:F

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p2, Lׅ/P;->V:Z

    .line 22
    .line 23
    return p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public final K()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v1, Lׅ/P;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    check-cast v1, Lׅ/P;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    iput-boolean v2, v1, Lׅ/P;->V:Z

    .line 17
    .line 18
    :cond_0
    iget-boolean v1, p0, Lׅ/ql0;->Х:Z

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lcom/maxmpz/widget/list/А;->К:Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    iget-object v2, v1, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->x:Lcom/maxmpz/widget/base/FastButton;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v2, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 32
    .line 33
    iget-object v2, v2, Lׅ/ej0;->А:Lׅ/rt;

    .line 34
    .line 35
    iget-object v3, v2, Lׅ/rt;->X:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v3, Lׅ/aj0;

    .line 38
    .line 39
    iget-object v2, v2, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lׅ/a61;

    .line 42
    .line 43
    iget-object v4, v1, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->P:Lׅ/s51;

    .line 44
    .line 45
    iget-object v5, v1, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->A:Landroid/view/View;

    .line 46
    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    if-eqz v4, :cond_2

    .line 50
    .line 51
    iget-object v6, v4, Lׅ/s51;->A:Landroid/view/View;

    .line 52
    .line 53
    if-ne v6, v5, :cond_2

    .line 54
    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    invoke-static {v0, v4, v3, v2}, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->Х(Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/aj0;Lׅ/a61;)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, v1, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->A:Landroid/view/View;

    .line 64
    .line 65
    :cond_2
    :goto_0
    return-void
.end method

.method public O()Ljava/lang/Class;
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    const-class v0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveUpItemTransition;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_1
    const-class v0, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownItemTransition;

    .line 15
    .line 16
    return-object v0
.end method

.method public final p(FF)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v2, :cond_1

    .line 9
    .line 10
    cmpl-float v3, p2, v1

    .line 11
    .line 12
    if-gtz v3, :cond_2

    .line 13
    .line 14
    :cond_1
    const/4 v3, 0x2

    .line 15
    if-ne v0, v3, :cond_6

    .line 16
    .line 17
    cmpg-float v1, p2, v1

    .line 18
    .line 19
    if-gez v1, :cond_6

    .line 20
    .line 21
    :cond_2
    const/4 v1, 0x0

    .line 22
    if-ne v0, v2, :cond_3

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_3
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-virtual {p0, v0, v2}, Lׅ/ql0;->P(ZZ)Z

    .line 28
    .line 29
    .line 30
    iget-boolean v0, p0, Lׅ/ql0;->B:Z

    .line 31
    .line 32
    if-nez v0, :cond_5

    .line 33
    .line 34
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 37
    .line 38
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    instance-of p2, p1, Lׅ/P;

    .line 43
    .line 44
    if-eqz p2, :cond_4

    .line 45
    .line 46
    check-cast p1, Lׅ/P;

    .line 47
    .line 48
    iput-boolean v1, p1, Lׅ/P;->V:Z

    .line 49
    .line 50
    :cond_4
    :goto_1
    return-void

    .line 51
    :cond_5
    invoke-super {p0, p1, p2}, Lׅ/ql0;->p(FF)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_6
    invoke-super {p0, p1, p2}, Lׅ/ql0;->p(FF)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final x()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/ql0;->x()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, Lׅ/P;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v1, Lׅ/P;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    iput-boolean v2, v1, Lׅ/P;->V:Z

    .line 20
    .line 21
    :cond_0
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 22
    .line 23
    instance-of v1, v0, Lׅ/m0;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    check-cast v0, Lׅ/m0;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 30
    .line 31
    invoke-static {v0}, Lׅ/cz0;->х(Lׅ/r61;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v1, Lׅ/P;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    check-cast v1, Lׅ/P;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    iput-boolean v2, v1, Lׅ/P;->V:Z

    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Lׅ/ql0;->y()V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 22
    .line 23
    instance-of v1, v0, Lׅ/m0;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    check-cast v0, Lׅ/m0;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 30
    .line 31
    invoke-static {v0}, Lׅ/cz0;->х(Lׅ/r61;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final В(F)F
    .locals 4

    .line 1
    float-to-double v0, p1

    .line 2
    const-wide v2, 0x3fd3333333333333L    # 0.3

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    div-double/2addr v0, v2

    .line 8
    mul-double v0, v0, v0

    .line 9
    .line 10
    div-double/2addr v0, v2

    .line 11
    double-to-float p1, v0

    .line 12
    return p1
.end method

.method public final К(FFZ)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    cmpg-float p1, p2, p1

    .line 3
    .line 4
    if-gez p1, :cond_1

    .line 5
    .line 6
    neg-float p1, p2

    .line 7
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/А;->B(F)F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget p2, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 12
    .line 13
    const/4 p3, 0x2

    .line 14
    if-ne p2, p3, :cond_0

    .line 15
    .line 16
    neg-float p1, p1

    .line 17
    :cond_0
    const/4 p2, 0x1

    .line 18
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/list/А;->H(FZ)Z

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final Н(F)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float p1, p1, v0

    .line 3
    .line 4
    if-gez p1, :cond_2

    .line 5
    .line 6
    iget p1, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 14
    .line 15
    iget-boolean v1, v0, Lׅ/l32;->х:Z

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/l32;->у:Lׅ/x22;

    .line 20
    .line 21
    instance-of v1, v0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/maxmpz/widget/list/А;->К:Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;

    .line 28
    .line 29
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->x:Lcom/maxmpz/widget/base/FastButton;

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerListItemToHeaderTransition;->X(Lcom/maxmpz/widget/list/PowerList;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, Lׅ/ql0;->А:Z

    .line 39
    .line 40
    return p1

    .line 41
    :cond_2
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method public final О(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    iget v1, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    neg-float p1, p1

    .line 11
    :cond_0
    iget v1, v0, Lׅ/ej0;->Х:F

    .line 12
    .line 13
    iget-boolean v2, v0, Lׅ/ej0;->y:Z

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    neg-float p1, p1

    .line 19
    :goto_0
    add-float/2addr v1, p1

    .line 20
    invoke-virtual {v0, v1}, Lׅ/ej0;->О(F)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final р(Z)Z
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 4
    .line 5
    iget-boolean v2, v1, Lׅ/l32;->х:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget-object v1, v1, Lׅ/l32;->у:Lׅ/x22;

    .line 10
    .line 11
    instance-of v2, v1, Lcom/maxmpz/widget/player/list/AASmallTransition;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    check-cast v1, Lcom/maxmpz/widget/player/list/AASmallTransition;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/player/list/AASmallTransition;->Х(Lcom/maxmpz/widget/list/PowerList;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget v1, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x2

    .line 34
    :goto_0
    iput p1, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 35
    .line 36
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/А;->O()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_3

    .line 41
    .line 42
    iget-object v3, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 43
    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v7, -0x1

    .line 48
    const/4 v8, -0x1

    .line 49
    const/4 v9, 0x1

    .line 50
    const/4 v10, 0x1

    .line 51
    invoke-virtual/range {v3 .. v11}, Lׅ/l32;->X(Ljava/lang/Class;Lׅ/x22;Lׅ/k32;IIZZLׅ/f32;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    return v2

    .line 58
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 59
    return p1
.end method

.method public final у(FF)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/А;->у:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    neg-float p1, p1

    .line 7
    neg-float p2, p2

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 11
    .line 12
    iget-object v1, v0, Lׅ/l32;->у:Lׅ/x22;

    .line 13
    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    iget-boolean v2, v0, Lׅ/l32;->х:Z

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, v0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 22
    .line 23
    invoke-interface {v1, v0, p1, p2}, Lׅ/x22;->A(Lcom/maxmpz/widget/list/PowerList;FF)V

    .line 24
    .line 25
    .line 26
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lׅ/ql0;->X()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public х(Z)Z
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->N0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 10
    .line 11
    if-ne p1, p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    return p1
.end method
