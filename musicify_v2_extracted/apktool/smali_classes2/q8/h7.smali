.class public final Lq8/h7;
.super Lq8/g7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final b0:Landroid/widget/ImageView;

.field public final c0:LU8/b;

.field public d0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    check-cast v2, Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    aget-object v3, v0, v3

    .line 14
    .line 15
    check-cast v3, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/g7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/AutosizeTextView;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lq8/h7;->d0:J

    .line 23
    .line 24
    iget-object p1, p0, Lq8/g7;->X:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/g7;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    aget-object v0, v0, p1

    .line 36
    .line 37
    check-cast v0, Landroid/widget/ImageView;

    .line 38
    .line 39
    iput-object v0, p0, Lq8/h7;->b0:Landroid/widget/ImageView;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const v0, 0x7f0a02dc

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p2, LU8/b;

    .line 51
    .line 52
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, Lq8/h7;->c0:LU8/b;

    .line 56
    .line 57
    invoke-virtual {p0}, Lq8/h7;->x()V

    .line 58
    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/h7;->d0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/h7;->d0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/g7;->Z:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/g7;->a0:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x5c

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/g7;->a0:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/h7;->d0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/h7;->d0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_0
    const/16 v2, 0x5f

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/g7;->Z:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/h7;->d0:J

    .line 43
    .line 44
    const-wide/16 v3, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v3

    .line 47
    iput-wide p1, p0, Lq8/h7;->d0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v1

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    return v0
.end method

.method public final l()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/h7;->d0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/h7;->d0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/g7;->a0:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x5

    .line 14
    .line 15
    and-long v8, v2, v6

    .line 16
    .line 17
    cmp-long v8, v8, v4

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    const/4 v10, 0x0

    .line 21
    if-eqz v8, :cond_9

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v11

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v12

    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getReason()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v0, v10

    .line 39
    move-object v11, v0

    .line 40
    move-object v12, v11

    .line 41
    :goto_0
    const/4 v13, 0x1

    .line 42
    if-nez v12, :cond_1

    .line 43
    .line 44
    move v14, v13

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v14, v9

    .line 47
    :goto_1
    sget-object v15, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->WARNING:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 48
    .line 49
    invoke-virtual {v15}, Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;->getDisplayStyle()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v15

    .line 53
    if-ne v0, v15, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    move v13, v9

    .line 57
    :goto_2
    if-eqz v8, :cond_4

    .line 58
    .line 59
    if-eqz v14, :cond_3

    .line 60
    .line 61
    const-wide/16 v15, 0x40

    .line 62
    .line 63
    :goto_3
    or-long/2addr v2, v15

    .line 64
    goto :goto_4

    .line 65
    :cond_3
    const-wide/16 v15, 0x20

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    :goto_4
    and-long v15, v2, v6

    .line 69
    .line 70
    cmp-long v0, v15, v4

    .line 71
    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    if-eqz v13, :cond_5

    .line 75
    .line 76
    const-wide/16 v15, 0x110

    .line 77
    .line 78
    :goto_5
    or-long/2addr v2, v15

    .line 79
    goto :goto_6

    .line 80
    :cond_5
    const-wide/16 v15, 0x88

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_6
    :goto_6
    iget-object v0, v1, Lq8/g7;->X:Landroid/widget/LinearLayout;

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v13, :cond_7

    .line 90
    .line 91
    const v8, 0x7f0803a4

    .line 92
    .line 93
    .line 94
    :goto_7
    invoke-static {v0, v8}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    goto :goto_8

    .line 99
    :cond_7
    const v8, 0x7f08084a

    .line 100
    .line 101
    .line 102
    goto :goto_7

    .line 103
    :goto_8
    if-eqz v13, :cond_8

    .line 104
    .line 105
    const/16 v9, 0x8

    .line 106
    .line 107
    :cond_8
    move v8, v9

    .line 108
    move v9, v14

    .line 109
    goto :goto_9

    .line 110
    :cond_9
    move v8, v9

    .line 111
    move-object v0, v10

    .line 112
    move-object v11, v0

    .line 113
    move-object v12, v11

    .line 114
    :goto_9
    and-long/2addr v6, v2

    .line 115
    cmp-long v6, v6, v4

    .line 116
    .line 117
    if-eqz v6, :cond_b

    .line 118
    .line 119
    if-eqz v9, :cond_a

    .line 120
    .line 121
    const-string v12, ""

    .line 122
    .line 123
    :cond_a
    invoke-static {v12}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    :cond_b
    if-eqz v6, :cond_c

    .line 128
    .line 129
    iget-object v6, v1, Lq8/g7;->X:Landroid/widget/LinearLayout;

    .line 130
    .line 131
    invoke-virtual {v6, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, v1, Lq8/g7;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 135
    .line 136
    invoke-virtual {v0, v11}, Lcom/apple/android/music/common/views/AutosizeTextView;->setCompactTextAlternative(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object v0, v1, Lq8/g7;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 140
    .line 141
    invoke-static {v0, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, v1, Lq8/h7;->b0:Landroid/widget/ImageView;

    .line 145
    .line 146
    invoke-virtual {v0, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    :cond_c
    const-wide/16 v6, 0x4

    .line 150
    .line 151
    and-long/2addr v2, v6

    .line 152
    cmp-long v0, v2, v4

    .line 153
    .line 154
    if-eqz v0, :cond_d

    .line 155
    .line 156
    iget-object v0, v1, Lq8/g7;->X:Landroid/widget/LinearLayout;

    .line 157
    .line 158
    iget-object v1, v1, Lq8/h7;->c0:LU8/b;

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 161
    .line 162
    .line 163
    :cond_d
    return-void

    .line 164
    :catchall_0
    move-exception v0

    .line 165
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/h7;->d0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x4

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/h7;->d0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method
