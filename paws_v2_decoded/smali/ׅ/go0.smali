.class public final Lׅ/go0;
.super Lׅ/n22;
.source "_"

# interfaces
.implements Lׅ/vc;


# instance fields
.field public m:Z


# virtual methods
.method public final G()Lׅ/tc;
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

.method public final j(Lׅ/qd;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {v0, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lׅ/af;->m(Landroid/database/Cursor;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-super {p0, p1}, Lׅ/xc;->j(Lׅ/qd;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public final n(I)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public final o(I)I
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lׅ/a61;->x:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    const p1, 0x7f040065

    .line 10
    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    const p1, 0x7f040064

    .line 14
    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const/16 v0, -0x67

    .line 18
    .line 19
    if-ne p1, v0, :cond_2

    .line 20
    .line 21
    const p1, 0x7f0d0143

    .line 22
    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    invoke-super {p0, p1}, Lׅ/af;->o(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p4, :cond_7

    .line 3
    .line 4
    iget p1, p0, Lׅ/a61;->x:I

    .line 5
    .line 6
    const/4 p3, 0x1

    .line 7
    sub-int/2addr p1, p3

    .line 8
    if-ne p4, p1, :cond_3

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 11
    .line 12
    check-cast p1, Lׅ/fo0;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/fo0;->x()Lׅ/yn0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p1, Lׅ/yn0;->x:Lׅ/yo0;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object p1, v0

    .line 26
    :goto_0
    instance-of p3, p1, Lׅ/wo0;

    .line 27
    .line 28
    if-eqz p3, :cond_1

    .line 29
    .line 30
    check-cast p1, Lׅ/wo0;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object p1, v0

    .line 34
    :goto_1
    if-eqz p1, :cond_2

    .line 35
    .line 36
    iget-object v0, p1, Lׅ/wo0;->A:Ljava/lang/String;

    .line 37
    .line 38
    :cond_2
    const-string p1, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayout"

    .line 39
    .line 40
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 44
    .line 45
    const p1, 0x7f0d027f

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 53
    .line 54
    if-eqz p1, :cond_6

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    iget-object p1, p0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 61
    .line 62
    if-nez p1, :cond_4

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    instance-of v0, p2, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 66
    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    invoke-interface {p1, p4}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v1

    .line 80
    invoke-interface {p1, p3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p2, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 85
    .line 86
    iput-wide v1, p2, Lcom/maxmpz/widget/player/list/LyricsItemView;->w:J

    .line 87
    .line 88
    iput p4, p2, Lcom/maxmpz/widget/player/list/LyricsItemView;->v:I

    .line 89
    .line 90
    iget-object p3, p2, Lcom/maxmpz/widget/player/list/LyricsItemView;->z:Lcom/maxmpz/widget/base/FastTextView;

    .line 91
    .line 92
    if-eqz p3, :cond_5

    .line 93
    .line 94
    invoke-virtual {p3, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :cond_5
    invoke-virtual {p2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_6

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 104
    .line 105
    .line 106
    :cond_6
    :goto_2
    return-void

    .line 107
    :cond_7
    const/16 v1, -0x67

    .line 108
    .line 109
    if-ne p4, v1, :cond_b

    .line 110
    .line 111
    const-string p1, "null cannot be cast to non-null type com.maxmpz.widget.player.list.TextItemView"

    .line 112
    .line 113
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    move-object v1, p2

    .line 117
    check-cast v1, Lcom/maxmpz/widget/player/list/TextItemView;

    .line 118
    .line 119
    iget-object p1, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 120
    .line 121
    check-cast p1, Lׅ/fo0;

    .line 122
    .line 123
    if-eqz p1, :cond_8

    .line 124
    .line 125
    invoke-virtual {p1}, Lׅ/fo0;->x()Lׅ/yn0;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_8

    .line 130
    .line 131
    iget-object v0, p1, Lׅ/yn0;->x:Lׅ/yo0;

    .line 132
    .line 133
    :cond_8
    instance-of p1, v0, Lׅ/wo0;

    .line 134
    .line 135
    if-eqz p1, :cond_a

    .line 136
    .line 137
    check-cast v0, Lׅ/wo0;

    .line 138
    .line 139
    iget-object p1, v0, Lׅ/wo0;->B:Ljava/lang/String;

    .line 140
    .line 141
    if-nez p1, :cond_9

    .line 142
    .line 143
    iget-object p1, v0, Lׅ/wo0;->В:Ljava/lang/String;

    .line 144
    .line 145
    if-nez p1, :cond_9

    .line 146
    .line 147
    const-string p1, "?"

    .line 148
    .line 149
    :cond_9
    move-object v5, p1

    .line 150
    iget-object p1, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast p1, Landroid/content/Context;

    .line 153
    .line 154
    const p2, 0x7f0803bc

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    iget-object v7, v0, Lׅ/wo0;->А:Landroid/graphics/drawable/Drawable;

    .line 162
    .line 163
    const-wide/16 v2, 0x0

    .line 164
    .line 165
    move v4, p4

    .line 166
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/player/list/TextItemView;->B1(JILjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V

    .line 167
    .line 168
    .line 169
    return-void

    .line 170
    :cond_a
    move v4, p4

    .line 171
    const/4 v7, 0x0

    .line 172
    const/4 v8, 0x0

    .line 173
    const-wide/16 v2, 0x0

    .line 174
    .line 175
    move v6, v4

    .line 176
    const-string v4, "?"

    .line 177
    .line 178
    const-string v5, "?"

    .line 179
    .line 180
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/widget/player/list/TextItemView;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_b
    move v4, p4

    .line 185
    invoke-virtual {p0, p1, p2, p3, v4}, Lׅ/md;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 186
    .line 187
    .line 188
    return-void
.end method

.method public final С(Lׅ/s51;Landroid/view/View;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 2
    .line 3
    check-cast v0, Lׅ/fo0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    const/16 v2, -0xa

    .line 13
    .line 14
    if-eq p3, v2, :cond_1

    .line 15
    .line 16
    const/4 v3, -0x2

    .line 17
    if-eq p3, v3, :cond_1

    .line 18
    .line 19
    invoke-super {p0, p1, p2, p3}, Lׅ/xc;->С(Lׅ/s51;Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    if-eqz v0, :cond_5

    .line 24
    .line 25
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-lez v3, :cond_5

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-virtual {p0, p1, v3, v0, p2}, Lׅ/af;->e(Lׅ/s51;ILandroid/database/Cursor;Landroid/view/View;)Z

    .line 33
    .line 34
    .line 35
    instance-of p1, p2, Lׅ/d61;

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    move-object p1, p2

    .line 40
    check-cast p1, Lׅ/d61;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object p1, v1

    .line 44
    :goto_1
    if-eqz p1, :cond_3

    .line 45
    .line 46
    invoke-interface {p1, p3}, Lׅ/d61;->A(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    if-ne p3, v2, :cond_5

    .line 50
    .line 51
    instance-of p1, p2, Lׅ/f61;

    .line 52
    .line 53
    if-eqz p1, :cond_4

    .line 54
    .line 55
    move-object v1, p2

    .line 56
    check-cast v1, Lׅ/f61;

    .line 57
    .line 58
    :cond_4
    if-eqz v1, :cond_5

    .line 59
    .line 60
    iget-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 61
    .line 62
    check-cast p1, Lׅ/tc;

    .line 63
    .line 64
    iget p2, p1, Lׅ/ld;->A:I

    .line 65
    .line 66
    iget p1, p1, Lׅ/ld;->х:F

    .line 67
    .line 68
    check-cast v1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 69
    .line 70
    iput p2, v1, Lcom/maxmpz/widget/player/list/AAItemView;->g0:I

    .line 71
    .line 72
    iput p1, v1, Lcom/maxmpz/widget/player/list/AAItemView;->h0:F

    .line 73
    .line 74
    :cond_5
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
