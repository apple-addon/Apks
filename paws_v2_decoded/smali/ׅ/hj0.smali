.class public final Lׅ/hj0;
.super Lׅ/xc;
.source "_"


# instance fields
.field public j:Ljava/util/ArrayList;


# virtual methods
.method public final a(Lׅ/kl0;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/jj0;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/jj0;->O:Ljava/util/ArrayList;

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/hj0;->j:Ljava/util/ArrayList;

    .line 6
    .line 7
    return-void
.end method

.method public final o(I)I
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f0d0143

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lׅ/md;->o(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final В(JIIIZ)I
    .locals 2

    .line 1
    iget-object p4, p0, Lׅ/hj0;->j:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p4, :cond_2

    .line 4
    .line 5
    if-ltz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result p5

    .line 11
    if-ge p3, p5, :cond_0

    .line 12
    .line 13
    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p5

    .line 17
    check-cast p5, Lׅ/ij0;

    .line 18
    .line 19
    iget p5, p5, Lׅ/ij0;->х:I

    .line 20
    .line 21
    int-to-long p5, p5

    .line 22
    cmp-long v0, p5, p1

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    return p3

    .line 27
    :cond_0
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    const/4 p5, 0x0

    .line 32
    :goto_0
    if-ge p5, p3, :cond_2

    .line 33
    .line 34
    invoke-virtual {p4, p5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p6

    .line 38
    check-cast p6, Lׅ/ij0;

    .line 39
    .line 40
    iget p6, p6, Lׅ/ij0;->х:I

    .line 41
    .line 42
    int-to-long v0, p6

    .line 43
    cmp-long p6, p1, v0

    .line 44
    .line 45
    if-nez p6, :cond_1

    .line 46
    .line 47
    return p5

    .line 48
    :cond_1
    add-int/lit8 p5, p5, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/4 p1, -0x1

    .line 52
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 9

    .line 1
    if-ltz p4, :cond_4

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/hj0;->j:Ljava/util/ArrayList;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    instance-of p3, p2, Lׅ/i61;

    .line 9
    .line 10
    if-eqz p3, :cond_3

    .line 11
    .line 12
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lׅ/ij0;

    .line 17
    .line 18
    iget-object p3, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p3, Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    iget v0, p1, Lׅ/ij0;->B:I

    .line 27
    .line 28
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    move-object v1, p2

    .line 33
    check-cast v1, Lׅ/i61;

    .line 34
    .line 35
    iget p2, p1, Lׅ/ij0;->х:I

    .line 36
    .line 37
    const p3, 0x10000320

    .line 38
    .line 39
    .line 40
    if-ne p2, p3, :cond_1

    .line 41
    .line 42
    instance-of p2, v1, Lׅ/g61;

    .line 43
    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    move-object p2, v1

    .line 47
    check-cast p2, Lׅ/g61;

    .line 48
    .line 49
    const p3, 0x7f0d028e

    .line 50
    .line 51
    .line 52
    check-cast p2, Lcom/maxmpz/widget/player/list/TextItemView;

    .line 53
    .line 54
    invoke-virtual {p2, p3}, Lcom/maxmpz/widget/player/list/TextItemView;->A1(I)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    instance-of p2, v1, Lׅ/g61;

    .line 59
    .line 60
    if-eqz p2, :cond_2

    .line 61
    .line 62
    move-object p2, v1

    .line 63
    check-cast p2, Lׅ/g61;

    .line 64
    .line 65
    const/4 p3, -0x1

    .line 66
    check-cast p2, Lcom/maxmpz/widget/player/list/TextItemView;

    .line 67
    .line 68
    invoke-virtual {p2, p3}, Lcom/maxmpz/widget/player/list/TextItemView;->A1(I)V

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_0
    iget p2, p1, Lׅ/ij0;->A:I

    .line 72
    .line 73
    int-to-long v2, p2

    .line 74
    iget v7, p1, Lׅ/ij0;->А:I

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v5, 0x0

    .line 78
    move v6, p4

    .line 79
    invoke-interface/range {v1 .. v8}, Lׅ/i61;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 80
    .line 81
    .line 82
    :cond_3
    :goto_1
    return-void

    .line 83
    :cond_4
    move v6, p4

    .line 84
    invoke-virtual {p0, p1, p2, p3, v6}, Lׅ/md;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final с()Lׅ/ld;
    .locals 1

    .line 1
    new-instance v0, Lׅ/tc;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/tc;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final х(I)J
    .locals 4

    .line 1
    const/16 v0, -0xa

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x2

    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/hj0;->j:Ljava/util/ArrayList;

    .line 11
    .line 12
    if-ltz p1, :cond_0

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ge p1, v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lׅ/ij0;

    .line 27
    .line 28
    iget p1, p1, Lׅ/ij0;->х:I

    .line 29
    .line 30
    int-to-long v0, p1

    .line 31
    return-wide v0

    .line 32
    :cond_0
    return-wide v1
.end method
