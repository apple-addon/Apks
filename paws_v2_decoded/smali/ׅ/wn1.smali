.class public final Lׅ/wn1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public X:[I

.field public x:I

.field public y:I

.field public А:I

.field public final В:Lcom/maxmpz/widget/list/PowerList;

.field public final К:Lׅ/ul0;

.field public Х:I

.field public у:[Lׅ/s51;

.field public х:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/list/PowerList;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lׅ/wn1;->y:I

    .line 8
    .line 9
    new-instance p1, Lׅ/ul0;

    .line 10
    .line 11
    const/16 v0, 0x19

    .line 12
    .line 13
    invoke-direct {p1, v0, p0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lׅ/wn1;->К:Lׅ/ul0;

    .line 17
    .line 18
    return-void
.end method

.method public static B(Lׅ/wn1;)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v1, v0}, Lׅ/wn1;->В(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static y(Lׅ/aj0;ZZ)V
    .locals 3

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const/16 p2, 0xfa

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p2, 0x0

    .line 7
    :goto_0
    invoke-static {p0}, Lׅ/s21;->g(Lׅ/aj0;)Lׅ/d82;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_3

    .line 12
    .line 13
    iget-object p0, p0, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, [Lׅ/s51;

    .line 16
    .line 17
    array-length v0, p0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    if-ltz v0, :cond_3

    .line 21
    .line 22
    :goto_1
    add-int/lit8 v1, v0, -0x1

    .line 23
    .line 24
    aget-object v0, p0, v0

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-boolean v2, v0, Lׅ/s51;->x:Z

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    iget-object v0, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 33
    .line 34
    instance-of v2, v0, Lׅ/tk;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    check-cast v0, Lׅ/tk;

    .line 39
    .line 40
    invoke-interface {v0, p2, p1}, Lׅ/tk;->H(IZ)V

    .line 41
    .line 42
    .line 43
    :cond_1
    if-gez v1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move v0, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    :goto_2
    return-void
.end method


# virtual methods
.method public final A(Lׅ/s51;ZZZ)Z
    .locals 2

    .line 1
    iget v0, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lׅ/wn1;->X:[I

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lׅ/th;->р(Landroid/view/View;Z)Lcom/maxmpz/widget/list/PowerList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2, p3, p4}, Lׅ/wn1;->К(Lׅ/s51;ZZZ)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_1
    return v1

    .line 29
    :cond_2
    const/4 p4, 0x1

    .line 30
    invoke-virtual {p0, v1, p4}, Lׅ/wn1;->В(ZZ)Z

    .line 31
    .line 32
    .line 33
    move-result p4

    .line 34
    if-eqz p4, :cond_3

    .line 35
    .line 36
    iget-object p4, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 37
    .line 38
    invoke-static {p4, v1}, Lׅ/th;->р(Landroid/view/View;Z)Lcom/maxmpz/widget/list/PowerList;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    if-eqz p4, :cond_3

    .line 43
    .line 44
    iget-object p4, p4, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 45
    .line 46
    if-eqz p4, :cond_3

    .line 47
    .line 48
    invoke-virtual {p4, p1, p2, p3, v1}, Lׅ/wn1;->К(Lׅ/s51;ZZZ)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :cond_3
    :goto_0
    return v1
.end method

.method public final K()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_7

    .line 7
    .line 8
    iget v1, p0, Lׅ/wn1;->B:I

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-lt v1, v2, :cond_7

    .line 12
    .line 13
    iget v1, p0, Lׅ/wn1;->Х:I

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_4

    .line 18
    :cond_0
    iget-object v1, p0, Lׅ/wn1;->X:[I

    .line 19
    .line 20
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    array-length v2, v1

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    const/4 v4, -0x1

    .line 26
    if-ge v3, v2, :cond_2

    .line 27
    .line 28
    aget v5, v1, v3

    .line 29
    .line 30
    if-lez v5, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v3, -0x1

    .line 37
    :goto_1
    if-ne v3, v4, :cond_3

    .line 38
    .line 39
    goto :goto_4

    .line 40
    :cond_3
    array-length v2, v1

    .line 41
    add-int/2addr v2, v4

    .line 42
    if-ltz v2, :cond_6

    .line 43
    .line 44
    :goto_2
    add-int/lit8 v5, v2, -0x1

    .line 45
    .line 46
    aget v6, v1, v2

    .line 47
    .line 48
    if-lez v6, :cond_4

    .line 49
    .line 50
    move v4, v2

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    if-gez v5, :cond_5

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_5
    move v2, v5

    .line 56
    goto :goto_2

    .line 57
    :cond_6
    :goto_3
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->g()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v3, v4}, Lׅ/wn1;->Н(II)Z

    .line 61
    .line 62
    .line 63
    :cond_7
    :goto_4
    return-void
.end method

.method public final X()[J
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/wn1;->X:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget v0, p0, Lׅ/wn1;->B:I

    .line 7
    .line 8
    if-lez v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/ej0;->K()Lׅ/a61;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v2, v0, Lׅ/w51;

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/wn1;->X:[I

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget v3, p0, Lׅ/wn1;->B:I

    .line 27
    .line 28
    if-lez v3, :cond_1

    .line 29
    .line 30
    new-array v1, v3, [J

    .line 31
    .line 32
    array-length v3, v2

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    :goto_0
    if-ge v4, v3, :cond_1

    .line 36
    .line 37
    aget v6, v2, v4

    .line 38
    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    iget v6, p0, Lׅ/wn1;->B:I

    .line 42
    .line 43
    if-ge v5, v6, :cond_0

    .line 44
    .line 45
    add-int/lit8 v6, v5, 0x1

    .line 46
    .line 47
    int-to-long v7, v4

    .line 48
    aput-wide v7, v1, v5

    .line 49
    .line 50
    move v5, v6

    .line 51
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    if-eqz v1, :cond_2

    .line 55
    .line 56
    check-cast v0, Lׅ/w51;

    .line 57
    .line 58
    invoke-interface {v0, v1}, Lׅ/w51;->B([J)V

    .line 59
    .line 60
    .line 61
    :cond_2
    return-object v1
.end method

.method public final x()[I
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/wn1;->X:[I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v1, p0, Lׅ/wn1;->B:I

    .line 6
    .line 7
    if-lez v1, :cond_2

    .line 8
    .line 9
    new-array v1, v1, [I

    .line 10
    .line 11
    array-length v2, v0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    :goto_0
    if-ge v3, v2, :cond_1

    .line 15
    .line 16
    aget v5, v0, v3

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    iget v5, p0, Lׅ/wn1;->B:I

    .line 21
    .line 22
    if-ge v4, v5, :cond_0

    .line 23
    .line 24
    add-int/lit8 v5, v4, 0x1

    .line 25
    .line 26
    aput v3, v1, v4

    .line 27
    .line 28
    move v4, v5

    .line 29
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v1

    .line 33
    :cond_2
    const/4 v0, 0x0

    .line 34
    return-object v0
.end method

.method public final А()V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/wn1;->Х:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x2

    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    iget-object v2, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 11
    .line 12
    iget-object v3, v2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 13
    .line 14
    const/4 v4, 0x3

    .line 15
    const/4 v5, 0x1

    .line 16
    if-eq v0, v5, :cond_6

    .line 17
    .line 18
    if-eq v0, v4, :cond_2

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    invoke-virtual {v3}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v0, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 26
    .line 27
    instance-of v1, v0, Lׅ/ki0;

    .line 28
    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    check-cast v0, Lׅ/ki0;

    .line 32
    .line 33
    iget-object v0, v0, Lׅ/ki0;->B:Lׅ/rt;

    .line 34
    .line 35
    iget-object v1, v0, Lׅ/rt;->х:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Lׅ/d82;

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v1}, Lׅ/d82;->A()V

    .line 42
    .line 43
    .line 44
    :cond_3
    const/4 v1, 0x0

    .line 45
    const/4 v4, -0x1

    .line 46
    invoke-virtual {v0, v1, v4}, Lׅ/rt;->А(Lׅ/bh0;I)V

    .line 47
    .line 48
    .line 49
    :cond_4
    iget-object v0, v2, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 50
    .line 51
    iget-boolean v0, v0, Lׅ/cr;->А:Z

    .line 52
    .line 53
    if-nez v0, :cond_5

    .line 54
    .line 55
    invoke-virtual {v3, v5, v5}, Lׅ/ej0;->р(ZZ)V

    .line 56
    .line 57
    .line 58
    :cond_5
    const/4 v0, 0x0

    .line 59
    iput v0, p0, Lׅ/wn1;->Х:I

    .line 60
    .line 61
    return-void

    .line 62
    :cond_6
    iget v0, v3, Lׅ/ej0;->x:I

    .line 63
    .line 64
    if-ne v0, v4, :cond_7

    .line 65
    .line 66
    iput v1, p0, Lׅ/wn1;->Х:I

    .line 67
    .line 68
    :cond_7
    :goto_0
    return-void
.end method

.method public final В(ZZ)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget v1, p0, Lׅ/wn1;->Х:I

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    if-ne v1, v3, :cond_4

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/list/PowerList;->N(Z)V

    .line 24
    .line 25
    .line 26
    return v3

    .line 27
    :cond_2
    iget-object v1, p0, Lׅ/wn1;->X:[I

    .line 28
    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/list/PowerList;->N(Z)V

    .line 32
    .line 33
    .line 34
    return v3

    .line 35
    :cond_3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 36
    .line 37
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    instance-of v4, v1, Lׅ/yi0;

    .line 42
    .line 43
    if-nez v4, :cond_5

    .line 44
    .line 45
    :cond_4
    :goto_0
    return v2

    .line 46
    :cond_5
    invoke-static {v1}, Lׅ/s21;->o(Lׅ/aj0;)I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    new-array v4, v4, [I

    .line 51
    .line 52
    iput-object v4, p0, Lׅ/wn1;->X:[I

    .line 53
    .line 54
    iput v2, p0, Lׅ/wn1;->B:I

    .line 55
    .line 56
    iput-boolean p1, p0, Lׅ/wn1;->х:Z

    .line 57
    .line 58
    iget v2, p0, Lׅ/wn1;->А:I

    .line 59
    .line 60
    iput v2, p0, Lׅ/wn1;->A:I

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerList;->h(Z)V

    .line 63
    .line 64
    .line 65
    invoke-static {v1, v3, p2}, Lׅ/wn1;->y(Lׅ/aj0;ZZ)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/list/PowerList;->N(Z)V

    .line 69
    .line 70
    .line 71
    return v3
.end method

.method public final К(Lׅ/s51;ZZZ)Z
    .locals 8

    .line 1
    iget-object v0, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    iget-boolean v1, p1, Lׅ/s51;->x:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_14

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_5

    .line 11
    .line 12
    :cond_0
    iget p1, p1, Lׅ/s51;->В:I

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/wn1;->X:[I

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_1
    iget-object v3, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 21
    .line 22
    iget v4, v3, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    if-eq v4, v5, :cond_2

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_2
    iget v4, p0, Lׅ/wn1;->Х:I

    .line 30
    .line 31
    if-eqz v4, :cond_3

    .line 32
    .line 33
    goto/16 :goto_5

    .line 34
    .line 35
    :cond_3
    if-ltz p1, :cond_14

    .line 36
    .line 37
    array-length v4, v1

    .line 38
    if-lt p1, v4, :cond_4

    .line 39
    .line 40
    goto/16 :goto_5

    .line 41
    .line 42
    :cond_4
    invoke-virtual {v3}, Lcom/maxmpz/widget/list/PowerList;->g()V

    .line 43
    .line 44
    .line 45
    if-eqz p3, :cond_6

    .line 46
    .line 47
    aget p2, v1, p1

    .line 48
    .line 49
    if-nez p2, :cond_5

    .line 50
    .line 51
    const/4 p2, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_5
    const/4 p2, 0x0

    .line 54
    :cond_6
    :goto_0
    iget v4, p0, Lׅ/wn1;->y:I

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/maxmpz/widget/list/PowerList;->g()V

    .line 57
    .line 58
    .line 59
    if-eqz p3, :cond_8

    .line 60
    .line 61
    aget p3, v1, p1

    .line 62
    .line 63
    if-nez p3, :cond_7

    .line 64
    .line 65
    const/4 p3, 0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_7
    const/4 p3, 0x0

    .line 68
    goto :goto_1

    .line 69
    :cond_8
    move p3, p2

    .line 70
    :goto_1
    const/4 v6, -0x1

    .line 71
    if-eqz p3, :cond_a

    .line 72
    .line 73
    aget p3, v1, p1

    .line 74
    .line 75
    if-nez p3, :cond_9

    .line 76
    .line 77
    iget p3, p0, Lׅ/wn1;->B:I

    .line 78
    .line 79
    add-int/2addr p3, v5

    .line 80
    iput p3, p0, Lׅ/wn1;->B:I

    .line 81
    .line 82
    :cond_9
    aput v5, v1, p1

    .line 83
    .line 84
    iput p1, p0, Lׅ/wn1;->y:I

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_a
    aget p3, v1, p1

    .line 88
    .line 89
    if-eqz p3, :cond_b

    .line 90
    .line 91
    iget p3, p0, Lׅ/wn1;->B:I

    .line 92
    .line 93
    add-int/2addr p3, v6

    .line 94
    iput p3, p0, Lׅ/wn1;->B:I

    .line 95
    .line 96
    :cond_b
    aput v2, v1, p1

    .line 97
    .line 98
    iget p3, p0, Lׅ/wn1;->y:I

    .line 99
    .line 100
    if-ne p3, p1, :cond_c

    .line 101
    .line 102
    iput v6, p0, Lׅ/wn1;->y:I

    .line 103
    .line 104
    :cond_c
    :goto_2
    if-eqz p2, :cond_11

    .line 105
    .line 106
    if-eqz p4, :cond_11

    .line 107
    .line 108
    if-eq v4, v6, :cond_11

    .line 109
    .line 110
    if-eq v4, p1, :cond_11

    .line 111
    .line 112
    iget p3, v3, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 113
    .line 114
    if-ne p3, v5, :cond_11

    .line 115
    .line 116
    iget p3, p0, Lׅ/wn1;->Х:I

    .line 117
    .line 118
    if-eqz p3, :cond_d

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_d
    iget-object p3, p0, Lׅ/wn1;->X:[I

    .line 122
    .line 123
    if-nez p3, :cond_e

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_e
    if-eq v4, p1, :cond_11

    .line 127
    .line 128
    if-eq v4, v6, :cond_11

    .line 129
    .line 130
    if-ltz v4, :cond_11

    .line 131
    .line 132
    if-eq p1, v6, :cond_11

    .line 133
    .line 134
    if-ltz p1, :cond_11

    .line 135
    .line 136
    array-length p4, p3

    .line 137
    if-ge v4, p4, :cond_11

    .line 138
    .line 139
    array-length p3, p3

    .line 140
    if-lt p1, p3, :cond_f

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_f
    if-le v4, p1, :cond_10

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_10
    move v7, v4

    .line 147
    move v4, p1

    .line 148
    move p1, v7

    .line 149
    :goto_3
    invoke-virtual {p0, p1, v4}, Lׅ/wn1;->Н(II)Z

    .line 150
    .line 151
    .line 152
    :cond_11
    :goto_4
    instance-of p1, v0, Lׅ/tk;

    .line 153
    .line 154
    if-eqz p1, :cond_12

    .line 155
    .line 156
    check-cast v0, Lׅ/tk;

    .line 157
    .line 158
    invoke-interface {v0, p2, v5}, Lׅ/tk;->Q0(ZZ)Z

    .line 159
    .line 160
    .line 161
    :cond_12
    iget p1, p0, Lׅ/wn1;->B:I

    .line 162
    .line 163
    iget p2, p0, Lׅ/wn1;->A:I

    .line 164
    .line 165
    if-ne p1, p2, :cond_13

    .line 166
    .line 167
    const/4 v2, 0x1

    .line 168
    :cond_13
    invoke-virtual {v3, p2, p1, v2}, Lcom/maxmpz/widget/list/PowerList;->M(IIZ)V

    .line 169
    .line 170
    .line 171
    return v5

    .line 172
    :cond_14
    :goto_5
    return v2
.end method

.method public final Н(II)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/wn1;->X:[I

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-ltz p1, :cond_8

    .line 8
    .line 9
    if-ltz p2, :cond_8

    .line 10
    .line 11
    if-ge p1, p2, :cond_8

    .line 12
    .line 13
    array-length v2, v0

    .line 14
    if-ge p1, v2, :cond_8

    .line 15
    .line 16
    array-length v2, v0

    .line 17
    if-lt p2, v2, :cond_0

    .line 18
    .line 19
    goto/16 :goto_5

    .line 20
    .line 21
    :cond_0
    add-int/lit8 v2, p1, 0x1

    .line 22
    .line 23
    move v3, v2

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    :goto_0
    const/4 v6, 0x1

    .line 27
    if-ge v3, p2, :cond_2

    .line 28
    .line 29
    aget v7, v0, v3

    .line 30
    .line 31
    if-lez v7, :cond_1

    .line 32
    .line 33
    add-int/lit8 v4, v4, 0x1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    aput v6, v0, v3

    .line 37
    .line 38
    add-int/lit8 v5, v5, 0x1

    .line 39
    .line 40
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    sub-int p1, p2, p1

    .line 44
    .line 45
    sub-int/2addr p1, v6

    .line 46
    if-ne v4, p1, :cond_3

    .line 47
    .line 48
    invoke-static {v0, v2, p2, v1}, Ljava/util/Arrays;->fill([IIII)V

    .line 49
    .line 50
    .line 51
    iget p1, p0, Lׅ/wn1;->B:I

    .line 52
    .line 53
    sub-int/2addr p1, v4

    .line 54
    iput p1, p0, Lׅ/wn1;->B:I

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    iget p1, p0, Lׅ/wn1;->B:I

    .line 58
    .line 59
    add-int/2addr p1, v5

    .line 60
    iput p1, p0, Lׅ/wn1;->B:I

    .line 61
    .line 62
    :goto_2
    iget-object p1, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 63
    .line 64
    iget-object p2, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 65
    .line 66
    iget-object p2, p2, Lׅ/ej0;->B:Lׅ/rt;

    .line 67
    .line 68
    iget-object p2, p2, Lׅ/rt;->х:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p2, Lׅ/d82;

    .line 71
    .line 72
    if-eqz p2, :cond_6

    .line 73
    .line 74
    iget-object p2, p2, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p2, [Lׅ/s51;

    .line 77
    .line 78
    if-eqz p2, :cond_6

    .line 79
    .line 80
    array-length v2, p2

    .line 81
    const/4 v3, 0x0

    .line 82
    :goto_3
    if-ge v3, v2, :cond_6

    .line 83
    .line 84
    aget-object v4, p2, v3

    .line 85
    .line 86
    if-eqz v4, :cond_5

    .line 87
    .line 88
    iget-boolean v5, v4, Lׅ/s51;->x:Z

    .line 89
    .line 90
    if-nez v5, :cond_5

    .line 91
    .line 92
    iget-object v5, v4, Lׅ/s51;->A:Landroid/view/View;

    .line 93
    .line 94
    instance-of v7, v5, Lׅ/tk;

    .line 95
    .line 96
    if-eqz v7, :cond_5

    .line 97
    .line 98
    iget v4, v4, Lׅ/s51;->В:I

    .line 99
    .line 100
    if-ltz v4, :cond_4

    .line 101
    .line 102
    array-length v7, v0

    .line 103
    if-ge v4, v7, :cond_4

    .line 104
    .line 105
    aget v4, v0, v4

    .line 106
    .line 107
    if-lez v4, :cond_4

    .line 108
    .line 109
    const/4 v4, 0x1

    .line 110
    goto :goto_4

    .line 111
    :cond_4
    const/4 v4, 0x0

    .line 112
    :goto_4
    check-cast v5, Lׅ/tk;

    .line 113
    .line 114
    invoke-interface {v5, v4, v6}, Lׅ/tk;->Q0(ZZ)Z

    .line 115
    .line 116
    .line 117
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_6
    iget p2, p0, Lׅ/wn1;->A:I

    .line 121
    .line 122
    iget v0, p0, Lׅ/wn1;->B:I

    .line 123
    .line 124
    if-ne p2, v0, :cond_7

    .line 125
    .line 126
    const/4 v1, 0x1

    .line 127
    :cond_7
    invoke-virtual {p1, p2, v0, v1}, Lcom/maxmpz/widget/list/PowerList;->M(IIZ)V

    .line 128
    .line 129
    .line 130
    return v6

    .line 131
    :cond_8
    :goto_5
    return v1
.end method

.method public final Х()Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 4
    .line 5
    iget v2, v1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eq v2, v4, :cond_0

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_0
    iget-object v2, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 14
    .line 15
    iget v5, v2, Lׅ/ej0;->x:I

    .line 16
    .line 17
    if-eqz v5, :cond_1

    .line 18
    .line 19
    goto/16 :goto_8

    .line 20
    .line 21
    :cond_1
    iget-object v5, v0, Lׅ/wn1;->X:[I

    .line 22
    .line 23
    if-nez v5, :cond_2

    .line 24
    .line 25
    goto/16 :goto_8

    .line 26
    .line 27
    :cond_2
    iget v6, v0, Lׅ/wn1;->Х:I

    .line 28
    .line 29
    if-eqz v6, :cond_3

    .line 30
    .line 31
    goto/16 :goto_8

    .line 32
    .line 33
    :cond_3
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    iget-object v7, v6, Lׅ/aj0;->B:Lׅ/p9;

    .line 38
    .line 39
    instance-of v8, v7, Lׅ/ki0;

    .line 40
    .line 41
    const/4 v9, 0x0

    .line 42
    if-eqz v8, :cond_4

    .line 43
    .line 44
    move-object v8, v7

    .line 45
    check-cast v8, Lׅ/ki0;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    move-object v8, v9

    .line 49
    :goto_0
    if-eqz v8, :cond_5

    .line 50
    .line 51
    iget-object v8, v8, Lׅ/ki0;->B:Lׅ/rt;

    .line 52
    .line 53
    if-eqz v8, :cond_5

    .line 54
    .line 55
    iget-object v8, v8, Lׅ/rt;->x:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v8, Lׅ/bh0;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_5
    move-object v8, v9

    .line 61
    :goto_1
    if-eqz v8, :cond_6

    .line 62
    .line 63
    return v3

    .line 64
    :cond_6
    invoke-virtual {v7}, Lׅ/p9;->B()I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    iget-object v8, v6, Lׅ/aj0;->B:Lׅ/p9;

    .line 69
    .line 70
    invoke-virtual {v8}, Lׅ/p9;->А()I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    sub-int v10, v8, v7

    .line 75
    .line 76
    add-int/2addr v10, v4

    .line 77
    new-array v10, v10, [I

    .line 78
    .line 79
    const/4 v11, -0x1

    .line 80
    invoke-static {v10, v11}, Ljava/util/Arrays;->fill([II)V

    .line 81
    .line 82
    .line 83
    array-length v12, v5

    .line 84
    const/4 v13, 0x0

    .line 85
    const/4 v14, 0x0

    .line 86
    const/4 v15, 0x0

    .line 87
    :goto_2
    if-ge v13, v12, :cond_9

    .line 88
    .line 89
    aget v16, v5, v13

    .line 90
    .line 91
    if-nez v16, :cond_7

    .line 92
    .line 93
    aput v13, v5, v14

    .line 94
    .line 95
    add-int/lit8 v14, v14, 0x1

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_7
    if-gt v7, v13, :cond_8

    .line 99
    .line 100
    if-gt v13, v8, :cond_8

    .line 101
    .line 102
    add-int/lit8 v16, v15, 0x1

    .line 103
    .line 104
    aput v13, v10, v15

    .line 105
    .line 106
    move/from16 v15, v16

    .line 107
    .line 108
    :cond_8
    :goto_3
    add-int/lit8 v13, v13, 0x1

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_9
    move v7, v14

    .line 112
    :goto_4
    if-ge v7, v12, :cond_a

    .line 113
    .line 114
    aput v11, v5, v14

    .line 115
    .line 116
    add-int/lit8 v7, v7, 0x1

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_a
    array-length v7, v5

    .line 120
    iget v8, v0, Lׅ/wn1;->B:I

    .line 121
    .line 122
    sub-int/2addr v7, v8

    .line 123
    iget-object v8, v6, Lׅ/aj0;->B:Lׅ/p9;

    .line 124
    .line 125
    iget v8, v8, Lׅ/p9;->В:I

    .line 126
    .line 127
    instance-of v11, v6, Lׅ/si0;

    .line 128
    .line 129
    if-eqz v11, :cond_b

    .line 130
    .line 131
    move-object v11, v6

    .line 132
    check-cast v11, Lׅ/si0;

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_b
    move-object v11, v9

    .line 136
    :goto_5
    new-instance v12, Lׅ/ul0;

    .line 137
    .line 138
    const/16 v13, 0x18

    .line 139
    .line 140
    invoke-direct {v12, v13, v5}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v6}, Lׅ/s21;->g(Lׅ/aj0;)Lׅ/d82;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    if-nez v5, :cond_c

    .line 148
    .line 149
    goto/16 :goto_8

    .line 150
    .line 151
    :cond_c
    iget-object v5, v6, Lׅ/aj0;->B:Lׅ/p9;

    .line 152
    .line 153
    invoke-virtual {v5}, Lׅ/p9;->B()I

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    invoke-static {v6, v8}, Lׅ/s21;->h(Lׅ/aj0;I)[Lׅ/bj0;

    .line 158
    .line 159
    .line 160
    move-result-object v13

    .line 161
    if-nez v13, :cond_d

    .line 162
    .line 163
    goto/16 :goto_8

    .line 164
    .line 165
    :cond_d
    if-eqz v11, :cond_e

    .line 166
    .line 167
    invoke-static {v11, v10, v8}, Lׅ/s21;->F(Lׅ/si0;[II)[Lׅ/s51;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    iput-object v10, v0, Lׅ/wn1;->у:[Lׅ/s51;

    .line 172
    .line 173
    :cond_e
    iput v4, v0, Lׅ/wn1;->Х:I

    .line 174
    .line 175
    iget-object v10, v6, Lׅ/aj0;->B:Lׅ/p9;

    .line 176
    .line 177
    instance-of v14, v10, Lׅ/ki0;

    .line 178
    .line 179
    if-eqz v14, :cond_f

    .line 180
    .line 181
    check-cast v10, Lׅ/ki0;

    .line 182
    .line 183
    iget-object v10, v10, Lׅ/ki0;->B:Lׅ/rt;

    .line 184
    .line 185
    invoke-virtual {v10, v12, v7}, Lׅ/rt;->А(Lׅ/bh0;I)V

    .line 186
    .line 187
    .line 188
    :cond_f
    invoke-virtual {v2, v3}, Lׅ/ej0;->H(Z)V

    .line 189
    .line 190
    .line 191
    invoke-static {v6, v5, v13}, Lׅ/s21;->А(Lׅ/aj0;I[Lׅ/bj0;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2, v3, v4}, Lׅ/ej0;->р(ZZ)V

    .line 195
    .line 196
    .line 197
    invoke-static {v6, v3, v4}, Lׅ/wn1;->y(Lׅ/aj0;ZZ)V

    .line 198
    .line 199
    .line 200
    iget-object v2, v1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 201
    .line 202
    iget-object v5, v0, Lׅ/wn1;->К:Lׅ/ul0;

    .line 203
    .line 204
    invoke-virtual {v2, v4, v5}, Lׅ/l32;->B(ZLׅ/f32;)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_14

    .line 209
    .line 210
    const/16 v2, 0x20

    .line 211
    .line 212
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/list/PowerList;->S(I)V

    .line 213
    .line 214
    .line 215
    iput-object v9, v0, Lׅ/wn1;->X:[I

    .line 216
    .line 217
    instance-of v2, v6, Lׅ/ti0;

    .line 218
    .line 219
    if-eqz v2, :cond_10

    .line 220
    .line 221
    move-object v2, v6

    .line 222
    check-cast v2, Lׅ/ti0;

    .line 223
    .line 224
    invoke-interface {v2}, Lׅ/ti0;->у()V

    .line 225
    .line 226
    .line 227
    :cond_10
    iget-object v2, v0, Lׅ/wn1;->у:[Lׅ/s51;

    .line 228
    .line 229
    if-eqz v11, :cond_13

    .line 230
    .line 231
    if-eqz v2, :cond_13

    .line 232
    .line 233
    instance-of v5, v6, Lׅ/k0;

    .line 234
    .line 235
    if-eqz v5, :cond_11

    .line 236
    .line 237
    new-instance v5, Lׅ/un1;

    .line 238
    .line 239
    invoke-direct {v5, v6, v8}, Lׅ/un1;-><init>(Lׅ/aj0;I)V

    .line 240
    .line 241
    .line 242
    goto :goto_6

    .line 243
    :cond_11
    new-instance v5, Lׅ/vn1;

    .line 244
    .line 245
    invoke-direct {v5, v8}, Lׅ/vn1;-><init>(I)V

    .line 246
    .line 247
    .line 248
    :goto_6
    array-length v6, v2

    .line 249
    const/4 v7, 0x0

    .line 250
    :goto_7
    if-ge v7, v6, :cond_13

    .line 251
    .line 252
    aget-object v8, v2, v7

    .line 253
    .line 254
    if-eqz v8, :cond_12

    .line 255
    .line 256
    invoke-interface {v5, v8}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    :cond_12
    add-int/lit8 v7, v7, 0x1

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_13
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/list/PowerList;->r(Z)V

    .line 263
    .line 264
    .line 265
    iget-object v8, v1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 266
    .line 267
    const/high16 v13, 0x3f000000    # 0.5f

    .line 268
    .line 269
    const/4 v14, 0x0

    .line 270
    const/4 v9, 0x1

    .line 271
    const/4 v10, 0x1

    .line 272
    const/4 v11, 0x0

    .line 273
    const/4 v12, 0x0

    .line 274
    invoke-virtual/range {v8 .. v14}, Lׅ/l32;->х(ZZZZFF)V

    .line 275
    .line 276
    .line 277
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 278
    .line 279
    invoke-virtual {v1}, Lׅ/cr;->А()V

    .line 280
    .line 281
    .line 282
    return v4

    .line 283
    :cond_14
    :goto_8
    return v3
.end method

.method public final у(ZZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v1, v2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget v1, p0, Lׅ/wn1;->Х:I

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object v1, p0, Lׅ/wn1;->X:[I

    .line 15
    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    :goto_0
    return-void

    .line 19
    :cond_2
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->g()V

    .line 20
    .line 21
    .line 22
    iget-object v2, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 23
    .line 24
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lׅ/s21;->e(Lׅ/aj0;)Lׅ/a61;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    instance-of v4, v3, Lׅ/z51;

    .line 33
    .line 34
    if-eqz v4, :cond_3

    .line 35
    .line 36
    check-cast v3, Lׅ/z51;

    .line 37
    .line 38
    invoke-interface {v3, v1, p1}, Lׅ/z51;->x([IZ)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iput v1, p0, Lׅ/wn1;->B:I

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    if-eqz p1, :cond_4

    .line 46
    .line 47
    array-length v3, v1

    .line 48
    goto :goto_1

    .line 49
    :cond_4
    const/4 v3, 0x0

    .line 50
    :goto_1
    iput v3, p0, Lׅ/wn1;->B:I

    .line 51
    .line 52
    invoke-static {v1, p1}, Lkotlin/collections/ArraysKt;->H([II)V

    .line 53
    .line 54
    .line 55
    :goto_2
    invoke-static {v2, p1, p2}, Lׅ/s21;->Q(Lׅ/aj0;ZZ)V

    .line 56
    .line 57
    .line 58
    iget p2, p0, Lׅ/wn1;->A:I

    .line 59
    .line 60
    iget v1, p0, Lׅ/wn1;->B:I

    .line 61
    .line 62
    invoke-virtual {v0, p2, v1, p1}, Lcom/maxmpz/widget/list/PowerList;->M(IIZ)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final х(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget v1, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v1, v2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v1, p0, Lׅ/wn1;->X:[I

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget v1, p0, Lׅ/wn1;->Х:I

    .line 15
    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    :goto_0
    return-void

    .line 19
    :cond_2
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 20
    .line 21
    iget v2, v1, Lׅ/ej0;->x:I

    .line 22
    .line 23
    if-eqz v2, :cond_3

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/maxmpz/widget/list/PowerList;->b()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_3
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static {v1, v2, p1}, Lׅ/wn1;->y(Lׅ/aj0;ZZ)V

    .line 35
    .line 36
    .line 37
    iget-boolean p1, p0, Lׅ/wn1;->х:Z

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerList;->r(Z)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    iput-object p1, p0, Lׅ/wn1;->X:[I

    .line 44
    .line 45
    iput v2, p0, Lׅ/wn1;->B:I

    .line 46
    .line 47
    const/4 p1, -0x1

    .line 48
    iput p1, p0, Lׅ/wn1;->y:I

    .line 49
    .line 50
    iput v2, p0, Lׅ/wn1;->A:I

    .line 51
    .line 52
    iget-boolean p1, p0, Lׅ/wn1;->х:Z

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerList;->q(Z)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
