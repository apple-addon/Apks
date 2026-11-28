.class public final Lׅ/du0;
.super Lׅ/wx;
.source "_"


# instance fields
.field public o:Lׅ/tt0;

.field public о:Lׅ/eu0;


# virtual methods
.method public final onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/du0;->о:Lׅ/eu0;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Landroid/widget/HeaderViewListAdapter;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Landroid/widget/HeaderViewListAdapter;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/widget/HeaderViewListAdapter;->getHeadersCount()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0}, Landroid/widget/HeaderViewListAdapter;->getWrappedAdapter()Landroid/widget/ListAdapter;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lׅ/mt0;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    check-cast v0, Lׅ/mt0;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    const/16 v3, 0xa

    .line 34
    .line 35
    if-eq v2, v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    float-to-int v2, v2

    .line 42
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    float-to-int v3, v3

    .line 47
    invoke-virtual {p0, v2, v3}, Landroid/widget/AbsListView;->pointToPosition(II)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v3, -0x1

    .line 52
    if-eq v2, v3, :cond_1

    .line 53
    .line 54
    sub-int/2addr v2, v1

    .line 55
    if-ltz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/mt0;->getCount()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-ge v2, v1, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Lׅ/mt0;->B(I)Lׅ/tt0;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    :goto_1
    move-object v5, v1

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    const/4 v1, 0x0

    .line 70
    goto :goto_1

    .line 71
    :goto_2
    iget-object v1, p0, Lׅ/du0;->o:Lׅ/tt0;

    .line 72
    .line 73
    if-eq v1, v5, :cond_7

    .line 74
    .line 75
    iget-object v6, v0, Lׅ/mt0;->В:Lׅ/ot0;

    .line 76
    .line 77
    if-eqz v1, :cond_2

    .line 78
    .line 79
    iget-object v0, p0, Lׅ/du0;->о:Lׅ/eu0;

    .line 80
    .line 81
    iget-object v0, v0, Lׅ/eu0;->k:Lׅ/c5;

    .line 82
    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    iget-object v0, v0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v0, Lׅ/qj;

    .line 88
    .line 89
    iget-object v0, v0, Lׅ/qj;->K:Landroid/os/Handler;

    .line 90
    .line 91
    invoke-virtual {v0, v6}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    iput-object v5, p0, Lׅ/du0;->o:Lׅ/tt0;

    .line 95
    .line 96
    if-eqz v5, :cond_7

    .line 97
    .line 98
    iget-object v0, p0, Lׅ/du0;->о:Lׅ/eu0;

    .line 99
    .line 100
    iget-object v3, v0, Lׅ/eu0;->k:Lׅ/c5;

    .line 101
    .line 102
    if-eqz v3, :cond_7

    .line 103
    .line 104
    iget-object v0, v3, Lׅ/c5;->A:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v0, Lׅ/qj;

    .line 107
    .line 108
    iget-object v1, v0, Lׅ/qj;->K:Landroid/os/Handler;

    .line 109
    .line 110
    const/4 v2, 0x0

    .line 111
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, v0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    const/4 v7, 0x0

    .line 121
    :goto_3
    const/4 v8, -0x1

    .line 122
    if-ge v7, v4, :cond_4

    .line 123
    .line 124
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    check-cast v9, Lׅ/pj;

    .line 129
    .line 130
    iget-object v9, v9, Lׅ/pj;->B:Lׅ/ot0;

    .line 131
    .line 132
    if-ne v6, v9, :cond_3

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_4
    const/4 v7, -0x1

    .line 139
    :goto_4
    if-ne v7, v8, :cond_5

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    if-ge v7, v4, :cond_6

    .line 149
    .line 150
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    move-object v2, v0

    .line 155
    check-cast v2, Lׅ/pj;

    .line 156
    .line 157
    :cond_6
    move-object v4, v2

    .line 158
    new-instance v2, Lׅ/oj;

    .line 159
    .line 160
    const/4 v7, 0x0

    .line 161
    invoke-direct/range {v2 .. v7}, Lׅ/oj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 162
    .line 163
    .line 164
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 165
    .line 166
    .line 167
    move-result-wide v3

    .line 168
    const-wide/16 v7, 0xc8

    .line 169
    .line 170
    add-long/2addr v3, v7

    .line 171
    invoke-virtual {v1, v2, v6, v3, v4}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    :goto_5
    invoke-super {p0, p1}, Lׅ/wx;->onHoverEvent(Landroid/view/MotionEvent;)Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    return p1
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/AdapterView;->getSelectedView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroid/widget/ListView;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1
.end method
