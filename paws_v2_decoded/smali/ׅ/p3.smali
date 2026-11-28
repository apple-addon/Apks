.class public final Lׅ/p3;
.super Lׅ/xc;
.source "_"


# virtual methods
.method public final b(Lׅ/s51;)V
    .locals 3

    .line 1
    iget v0, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    const/16 v1, -0x67

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 8
    .line 9
    instance-of v1, p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 16
    .line 17
    check-cast v1, Lׅ/tc;

    .line 18
    .line 19
    iget v1, v1, Lׅ/ld;->Х:I

    .line 20
    .line 21
    iget-object v2, p0, Lׅ/md;->О:Lׅ/j;

    .line 22
    .line 23
    invoke-virtual {p1, v2, v0, v1}, Lcom/maxmpz/widget/player/list/AAItemView;->w1(Lׅ/j;II)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :cond_1
    invoke-super {p0, p1}, Lׅ/md;->b(Lׅ/s51;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final c(Lׅ/s51;Landroid/view/View;II)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/16 v2, -0x67

    .line 6
    .line 7
    move/from16 v10, p4

    .line 8
    .line 9
    if-ne v10, v2, :cond_3

    .line 10
    .line 11
    iget-object v2, v0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 12
    .line 13
    check-cast v2, Lׅ/q3;

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    iget-object v3, v2, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/4 v5, 0x3

    .line 23
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 28
    .line 29
    .line 30
    move-result-wide v6

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-wide/16 v6, 0x0

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    :goto_0
    iget-object v3, v0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v3, Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    const/4 v9, 0x1

    .line 48
    new-array v9, v9, [Ljava/lang/Object;

    .line 49
    .line 50
    aput-object v8, v9, v4

    .line 51
    .line 52
    const v4, 0x7f130021

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, v4, v5, v9}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v13

    .line 59
    instance-of v3, v1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 60
    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    check-cast v1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 64
    .line 65
    :goto_1
    move-object v3, v1

    .line 66
    goto :goto_2

    .line 67
    :cond_1
    const/4 v1, 0x0

    .line 68
    goto :goto_1

    .line 69
    :goto_2
    if-eqz v3, :cond_2

    .line 70
    .line 71
    iget v5, v2, Lׅ/q3;->с:I

    .line 72
    .line 73
    iget-object v11, v2, Lׅ/q3;->c:Ljava/lang/String;

    .line 74
    .line 75
    iget v14, v0, Lׅ/xc;->a:I

    .line 76
    .line 77
    iget-object v1, v0, Lׅ/md;->O:Lׅ/ld;

    .line 78
    .line 79
    check-cast v1, Lׅ/tc;

    .line 80
    .line 81
    iget v15, v1, Lׅ/ld;->Х:I

    .line 82
    .line 83
    const/16 v23, 0x0

    .line 84
    .line 85
    const/16 v24, 0x0

    .line 86
    .line 87
    iget-object v4, v0, Lׅ/md;->О:Lׅ/j;

    .line 88
    .line 89
    const/4 v12, 0x0

    .line 90
    const/16 v16, 0x0

    .line 91
    .line 92
    const/16 v17, 0x0

    .line 93
    .line 94
    const/16 v18, 0x0

    .line 95
    .line 96
    const/16 v19, 0x0

    .line 97
    .line 98
    const/16 v20, 0x0

    .line 99
    .line 100
    const/16 v21, 0x0

    .line 101
    .line 102
    const/16 v22, 0x0

    .line 103
    .line 104
    move-wide v8, v6

    .line 105
    invoke-virtual/range {v3 .. v24}, Lcom/maxmpz/widget/player/list/AAItemView;->m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V

    .line 106
    .line 107
    .line 108
    :cond_2
    return-void

    .line 109
    :cond_3
    invoke-super/range {p0 .. p4}, Lׅ/md;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public final o(I)I
    .locals 2

    .line 1
    const v0, 0x7f0d0140

    .line 2
    .line 3
    .line 4
    if-ltz p1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    const/16 v1, -0x67

    .line 8
    .line 9
    if-ne p1, v1, :cond_1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_1
    invoke-super {p0, p1}, Lׅ/md;->o(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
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
