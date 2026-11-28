.class public final Lcom/maxmpz/widget/player/list/AASmallTransition;
.super Lcom/maxmpz/widget/list/PowerListTransitionBase;
.source "_"


# instance fields
.field public A:I

.field public X:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/list/PowerListTransitionBase;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->X:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/list/PowerList;Lׅ/k32;IIZZLׅ/f32;)Z
    .locals 0

    .line 1
    const/4 p2, -0x1

    .line 2
    iput p2, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->X:I

    .line 3
    .line 4
    iget-object p2, p1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget p3, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->A:I

    .line 13
    .line 14
    iget-boolean p4, p2, Lׅ/l32;->х:Z

    .line 15
    .line 16
    if-nez p4, :cond_0

    .line 17
    .line 18
    instance-of p4, p1, Lׅ/P;

    .line 19
    .line 20
    if-eqz p4, :cond_0

    .line 21
    .line 22
    check-cast p1, Lׅ/P;

    .line 23
    .line 24
    iget p4, p1, Lׅ/P;->w:I

    .line 25
    .line 26
    if-eq p4, p3, :cond_0

    .line 27
    .line 28
    iput p4, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->X:I

    .line 29
    .line 30
    invoke-virtual {p2, p6, p0}, Lׅ/l32;->B(ZLׅ/f32;)Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    iput p3, p1, Lׅ/P;->w:I

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    return p1

    .line 40
    :cond_0
    const/4 p1, 0x0

    .line 41
    return p1
.end method

.method public final g0(Lcom/maxmpz/widget/list/PowerList;Z)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lׅ/P;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lׅ/P;

    .line 14
    .line 15
    iget v1, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->X:I

    .line 16
    .line 17
    iput v1, v0, Lׅ/P;->w:I

    .line 18
    .line 19
    const/4 v0, -0x1

    .line 20
    iput v0, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->X:I

    .line 21
    .line 22
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerListTransitionBase;->g0(Lcom/maxmpz/widget/list/PowerList;Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final Х(Lcom/maxmpz/widget/list/PowerList;)Z
    .locals 6

    .line 1
    iget-object v0, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 10
    .line 11
    iget v2, p1, Lׅ/ej0;->x:I

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    const/4 v4, 0x1

    .line 15
    const/4 v5, 0x0

    .line 16
    if-ne v2, v3, :cond_1

    .line 17
    .line 18
    instance-of v2, v0, Lׅ/P;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v2, v1, Lׅ/l32;->у:Lׅ/x22;

    .line 23
    .line 24
    if-ne v2, p0, :cond_1

    .line 25
    .line 26
    check-cast v0, Lׅ/P;

    .line 27
    .line 28
    iget v0, v0, Lׅ/P;->w:I

    .line 29
    .line 30
    iget v2, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->A:I

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    if-ne v0, v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1, v4, v5, v5, v3}, Lׅ/l32;->A(ZZZF)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget v2, p0, Lcom/maxmpz/widget/player/list/AASmallTransition;->X:I

    .line 40
    .line 41
    if-ne v0, v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1, v5, v5, v5, v3}, Lׅ/l32;->A(ZZZF)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    iget p1, p1, Lׅ/ej0;->x:I

    .line 47
    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    return v4

    .line 51
    :cond_2
    return v5
.end method
