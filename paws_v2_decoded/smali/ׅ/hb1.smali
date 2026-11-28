.class public final Lׅ/hb1;
.super Lׅ/m1;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final Х:Ljava/lang/Object;

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/hb1;->A:I

    .line 1
    invoke-direct {p0}, Lׅ/m1;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 3
    iget-object p1, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    check-cast p1, Lׅ/hb1;

    if-eqz p1, :cond_0

    .line 4
    iput-object p1, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Lׅ/hb1;

    invoke-direct {p1, p0}, Lׅ/hb1;-><init>(Lׅ/hb1;)V

    iput-object p1, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public constructor <init>(Lׅ/hb1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/hb1;->A:I

    .line 6
    invoke-direct {p0}, Lׅ/m1;-><init>()V

    .line 7
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, Lׅ/hb1;->х:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;Lׅ/q1;)V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p2, Lׅ/q1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/m1;->В:Landroid/view/View$AccessibilityDelegate;

    .line 9
    .line 10
    invoke-virtual {v1, p1, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_4

    .line 22
    .line 23
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 24
    .line 25
    if-eqz p1, :cond_4

    .line 26
    .line 27
    iget-object v1, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/cb1;

    .line 30
    .line 31
    iget-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 32
    .line 33
    const/4 v4, -0x1

    .line 34
    invoke-virtual {v1, v4}, Landroid/view/View;->canScrollVertically(I)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v5, 0x1

    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    iget-object v1, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 42
    .line 43
    invoke-virtual {v1, v4}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    :cond_0
    const/16 v1, 0x2000

    .line 50
    .line 51
    invoke-virtual {p2, v1}, Lׅ/q1;->В(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget-object v1, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 58
    .line 59
    invoke-virtual {v1, v5}, Landroid/view/View;->canScrollVertically(I)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_2

    .line 64
    .line 65
    iget-object v1, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    invoke-virtual {v1, v5}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    :cond_2
    const/16 v1, 0x1000

    .line 74
    .line 75
    invoke-virtual {p2, v1}, Lׅ/q1;->В(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 79
    .line 80
    .line 81
    :cond_3
    invoke-virtual {p1, v2, v3}, Lׅ/za1;->g(Lׅ/cb1;Lׅ/eb1;)I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    invoke-virtual {p1, v2, v3}, Lׅ/za1;->С(Lׅ/cb1;Lׅ/eb1;)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    const/4 v1, 0x0

    .line 90
    invoke-static {p2, p1, v1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZI)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v0, p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    return-void

    .line 98
    :pswitch_0
    iget-object v0, p2, Lׅ/q1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 99
    .line 100
    iget-object v1, p0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v1, Lׅ/hb1;

    .line 103
    .line 104
    iget-object v2, v1, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 107
    .line 108
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->j()Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    iget-object v3, p0, Lׅ/m1;->В:Landroid/view/View$AccessibilityDelegate;

    .line 113
    .line 114
    if-nez v2, :cond_6

    .line 115
    .line 116
    iget-object v1, v1, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 119
    .line 120
    iget-object v1, v1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 121
    .line 122
    if-eqz v1, :cond_6

    .line 123
    .line 124
    invoke-virtual {v1, p1, p2}, Lׅ/za1;->t(Landroid/view/View;Lׅ/q1;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, Ljava/util/WeakHashMap;

    .line 130
    .line 131
    invoke-virtual {v1, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    check-cast v1, Lׅ/m1;

    .line 136
    .line 137
    if-eqz v1, :cond_5

    .line 138
    .line 139
    invoke-virtual {v1, p1, p2}, Lׅ/m1;->A(Landroid/view/View;Lׅ/q1;)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    invoke-virtual {v3, p1, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_6
    invoke-virtual {v3, p1, v0}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 148
    .line 149
    .line 150
    :goto_0
    return-void

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public B(Landroid/view/View;)Lׅ/z4;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lׅ/m1;->B(Landroid/view/View;)Lׅ/z4;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/util/WeakHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/m1;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lׅ/m1;->B(Landroid/view/View;)Lׅ/z4;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-super {p0, p1}, Lׅ/m1;->B(Landroid/view/View;)Lׅ/z4;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    return-object p1

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final X(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 3

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 p3, 0x1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_4

    .line 18
    .line 19
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->j()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v1, 0x0

    .line 24
    if-nez p1, :cond_7

    .line 25
    .line 26
    iget-object p1, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 27
    .line 28
    if-eqz p1, :cond_7

    .line 29
    .line 30
    iget-object v0, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/cb1;

    .line 33
    .line 34
    const/16 v2, 0x1000

    .line 35
    .line 36
    if-eq p2, v2, :cond_4

    .line 37
    .line 38
    const/16 v2, 0x2000

    .line 39
    .line 40
    if-eq p2, v2, :cond_1

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    const/4 v0, 0x0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    const/4 p2, -0x1

    .line 46
    invoke-virtual {v0, p2}, Landroid/view/View;->canScrollVertically(I)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget v0, p1, Lׅ/za1;->Р:I

    .line 53
    .line 54
    invoke-virtual {p1}, Lׅ/za1;->d()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    sub-int/2addr v0, v2

    .line 59
    invoke-virtual {p1}, Lׅ/za1;->с()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    sub-int/2addr v0, v2

    .line 64
    neg-int v0, v0

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 v0, 0x0

    .line 67
    :goto_0
    iget-object v2, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 68
    .line 69
    invoke-virtual {v2, p2}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_3

    .line 74
    .line 75
    iget p2, p1, Lׅ/za1;->H:I

    .line 76
    .line 77
    invoke-virtual {p1}, Lׅ/za1;->a()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    sub-int/2addr p2, v2

    .line 82
    invoke-virtual {p1}, Lׅ/za1;->b()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    sub-int/2addr p2, v2

    .line 87
    neg-int p2, p2

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    const/4 p2, 0x0

    .line 90
    goto :goto_2

    .line 91
    :cond_4
    invoke-virtual {v0, p3}, Landroid/view/View;->canScrollVertically(I)Z

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    if-eqz p2, :cond_5

    .line 96
    .line 97
    iget p2, p1, Lׅ/za1;->Р:I

    .line 98
    .line 99
    invoke-virtual {p1}, Lׅ/za1;->d()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    sub-int/2addr p2, v0

    .line 104
    invoke-virtual {p1}, Lׅ/za1;->с()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    sub-int/2addr p2, v0

    .line 109
    move v0, p2

    .line 110
    goto :goto_1

    .line 111
    :cond_5
    const/4 v0, 0x0

    .line 112
    :goto_1
    iget-object p2, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 113
    .line 114
    invoke-virtual {p2, p3}, Landroid/view/View;->canScrollHorizontally(I)Z

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    if-eqz p2, :cond_3

    .line 119
    .line 120
    iget p2, p1, Lׅ/za1;->H:I

    .line 121
    .line 122
    invoke-virtual {p1}, Lׅ/za1;->a()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    sub-int/2addr p2, v2

    .line 127
    invoke-virtual {p1}, Lׅ/za1;->b()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    sub-int/2addr p2, v2

    .line 132
    :goto_2
    if-nez v0, :cond_6

    .line 133
    .line 134
    if-nez p2, :cond_6

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_6
    iget-object p1, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 138
    .line 139
    invoke-virtual {p1, p2, v0, p3}, Landroidx/recyclerview/widget/RecyclerView;->M(IIZ)V

    .line 140
    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_7
    :goto_3
    const/4 p3, 0x0

    .line 144
    :goto_4
    return p3

    .line 145
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v0, Lׅ/hb1;

    .line 148
    .line 149
    iget-object v1, v0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 152
    .line 153
    iget-object v0, v0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 156
    .line 157
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->j()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-nez v1, :cond_a

    .line 162
    .line 163
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 164
    .line 165
    if-eqz v1, :cond_a

    .line 166
    .line 167
    iget-object v1, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v1, Ljava/util/WeakHashMap;

    .line 170
    .line 171
    invoke-virtual {v1, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Lׅ/m1;

    .line 176
    .line 177
    if-eqz v1, :cond_8

    .line 178
    .line 179
    invoke-virtual {v1, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    if-eqz p1, :cond_9

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_8
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_9

    .line 191
    .line 192
    :goto_5
    const/4 p1, 0x1

    .line 193
    goto :goto_6

    .line 194
    :cond_9
    iget-object p1, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 195
    .line 196
    iget-object p1, p1, Lׅ/za1;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 197
    .line 198
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/cb1;

    .line 199
    .line 200
    const/4 p1, 0x0

    .line 201
    goto :goto_6

    .line 202
    :cond_a
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    :goto_6
    return p1

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public x(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/m1;->x(Landroid/view/View;I)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/util/WeakHashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lׅ/m1;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lׅ/m1;->x(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-super {p0, p1, p2}, Lׅ/m1;->x(Landroid/view/View;I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public y(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/m1;->y(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/util/WeakHashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lׅ/m1;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lׅ/m1;->y(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-super {p0, p1, p2}, Lׅ/m1;->y(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/m1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 7
    .line 8
    .line 9
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/hb1;->х:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Lׅ/za1;->s(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Ljava/util/WeakHashMap;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lׅ/m1;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0, p1, p2}, Lׅ/m1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-super {p0, p1, p2}, Lׅ/m1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public В(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/m1;->В(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/util/WeakHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/m1;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2}, Lׅ/m1;->В(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lׅ/m1;->В:Landroid/view/View$AccessibilityDelegate;

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Landroid/view/View$AccessibilityDelegate;->dispatchPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    :goto_0
    return p1

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public Х(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->Х(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/util/WeakHashMap;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/m1;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2, p3}, Lׅ/m1;->Х(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lׅ/m1;->В:Landroid/view/View$AccessibilityDelegate;

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2, p3}, Landroid/view/View$AccessibilityDelegate;->onRequestSendAccessibilityEvent(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    :goto_0
    return p1

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public х(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/hb1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/m1;->х(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/hb1;->Х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ljava/util/WeakHashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lׅ/m1;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Lׅ/m1;->х(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-super {p0, p1, p2}, Lׅ/m1;->х(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
