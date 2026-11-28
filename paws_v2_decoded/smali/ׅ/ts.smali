.class public final Lׅ/ts;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final B:Ljava/util/ArrayList;

.field public final А:Ljava/util/ArrayList;

.field public final В:Landroid/view/ViewGroup;

.field public Х:Z

.field public х:Z


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 24
    .line 25
    return-void
.end method

.method public static К(Ljava/util/ArrayList;)Z
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    if-ge v4, v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    add-int/lit8 v4, v4, 0x1

    .line 16
    .line 17
    check-cast v3, Lׅ/gw1;

    .line 18
    .line 19
    iget-object v5, v3, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-nez v5, :cond_3

    .line 26
    .line 27
    iget-object v3, v3, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 28
    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    const/4 v6, 0x0

    .line 43
    :cond_1
    if-ge v6, v5, :cond_2

    .line 44
    .line 45
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    add-int/lit8 v6, v6, 0x1

    .line 50
    .line 51
    check-cast v7, Lׅ/fw1;

    .line 52
    .line 53
    invoke-virtual {v7}, Lׅ/fw1;->В()Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-nez v7, :cond_1

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    :goto_1
    const/4 v3, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    :goto_2
    const/4 v3, 0x0

    .line 63
    goto :goto_0

    .line 64
    :cond_4
    if-eqz v3, :cond_6

    .line 65
    .line 66
    new-instance v0, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    const/4 v4, 0x0

    .line 76
    :goto_3
    if-ge v4, v3, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    add-int/lit8 v4, v4, 0x1

    .line 83
    .line 84
    check-cast v5, Lׅ/gw1;

    .line 85
    .line 86
    iget-object v5, v5, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-static {v0, v5}, Lkotlin/collections/CollectionsKt;->А(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-nez p0, :cond_6

    .line 97
    .line 98
    return v2

    .line 99
    :cond_6
    return v1
.end method

.method public static Х(Lׅ/h9;Landroid/view/View;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    invoke-static {p1}, Lׅ/a72;->Х(Landroid/view/View;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Lׅ/wu1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    check-cast p1, Landroid/view/ViewGroup;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-ge v1, v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    invoke-static {p0, v2}, Lׅ/ts;->Х(Lׅ/h9;Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return-void
.end method

.method public static final у(Landroid/view/ViewGroup;Landroidx/fragment/app/A;)Lׅ/ts;
    .locals 2

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fragmentManager"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/A;->j()Lׅ/qa0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "factory"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const p1, 0x7f0d04dc

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    instance-of v1, v0, Lׅ/ts;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    check-cast v0, Lׅ/ts;

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_0
    new-instance v0, Lׅ/ts;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lׅ/ts;-><init>(Landroid/view/ViewGroup;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method


# virtual methods
.method public final A(IILandroidx/fragment/app/х;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p3, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lׅ/ts;->X(Landroidx/fragment/app/B;)Lׅ/gw1;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    iget-object v1, p3, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 13
    .line 14
    iget-boolean v2, v1, Landroidx/fragment/app/B;->G0:Z

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    iget-boolean v2, v1, Landroidx/fragment/app/B;->F0:Z

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    goto :goto_1

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lׅ/ts;->x(Landroidx/fragment/app/B;)Lׅ/gw1;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :cond_2
    :goto_1
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v1, p1, p2}, Lׅ/gw1;->A(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :cond_3
    :try_start_1
    new-instance v1, Lׅ/gw1;

    .line 39
    .line 40
    invoke-direct {v1, p1, p2, p3}, Lׅ/gw1;-><init>(IILandroidx/fragment/app/х;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    new-instance p1, Lׅ/hs;

    .line 49
    .line 50
    const/4 p2, 0x1

    .line 51
    invoke-direct {p1, p0, v1, p2}, Lׅ/hs;-><init>(Lׅ/ts;Lׅ/gw1;I)V

    .line 52
    .line 53
    .line 54
    iget-object p2, v1, Lׅ/gw1;->A:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    new-instance p1, Lׅ/hs;

    .line 60
    .line 61
    const/4 p2, 0x2

    .line 62
    invoke-direct {p1, p0, v1, p2}, Lׅ/hs;-><init>(Lׅ/ts;Lׅ/gw1;I)V

    .line 63
    .line 64
    .line 65
    iget-object p2, v1, Lׅ/gw1;->A:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    .line 70
    monitor-exit v0

    .line 71
    return-void

    .line 72
    :goto_2
    monitor-exit v0

    .line 73
    throw p1
.end method

.method public final B(Ljava/util/ArrayList;Z)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v14, p2

    .line 6
    .line 7
    const/4 v15, 0x2

    .line 8
    invoke-static {v15}, Landroidx/fragment/app/A;->l(I)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const-string v3, "FragmentManager"

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const-string v2, "Collecting Effects"

    .line 17
    .line 18
    invoke-static {v3, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    :cond_1
    :goto_0
    const-string v6, "Unknown visibility "

    .line 28
    .line 29
    const/16 v7, 0x8

    .line 30
    .line 31
    const/4 v8, 0x4

    .line 32
    const/4 v9, 0x0

    .line 33
    if-ge v5, v2, :cond_5

    .line 34
    .line 35
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v11

    .line 39
    add-int/lit8 v5, v5, 0x1

    .line 40
    .line 41
    move-object v12, v11

    .line 42
    check-cast v12, Lׅ/gw1;

    .line 43
    .line 44
    iget-object v13, v12, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 45
    .line 46
    iget-object v13, v13, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {v13}, Landroid/view/View;->getAlpha()F

    .line 49
    .line 50
    .line 51
    move-result v16

    .line 52
    cmpg-float v16, v16, v9

    .line 53
    .line 54
    if-nez v16, :cond_2

    .line 55
    .line 56
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    .line 57
    .line 58
    .line 59
    move-result v16

    .line 60
    if-nez v16, :cond_2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    .line 64
    .line 65
    .line 66
    move-result v13

    .line 67
    if-eqz v13, :cond_4

    .line 68
    .line 69
    if-eq v13, v8, :cond_1

    .line 70
    .line 71
    if-ne v13, v7, :cond_3

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 75
    .line 76
    invoke-static {v13, v6}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw v1

    .line 84
    :cond_4
    iget v12, v12, Lׅ/gw1;->В:I

    .line 85
    .line 86
    if-eq v12, v15, :cond_1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    const/4 v11, 0x0

    .line 90
    :goto_1
    check-cast v11, Lׅ/gw1;

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    :cond_6
    invoke-interface {v2}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-eqz v5, :cond_a

    .line 105
    .line 106
    invoke-interface {v2}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    move-object v12, v5

    .line 111
    check-cast v12, Lׅ/gw1;

    .line 112
    .line 113
    iget-object v13, v12, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 114
    .line 115
    iget-object v13, v13, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 116
    .line 117
    invoke-virtual {v13}, Landroid/view/View;->getAlpha()F

    .line 118
    .line 119
    .line 120
    move-result v16

    .line 121
    cmpg-float v16, v16, v9

    .line 122
    .line 123
    if-nez v16, :cond_7

    .line 124
    .line 125
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    .line 126
    .line 127
    .line 128
    move-result v16

    .line 129
    if-nez v16, :cond_7

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_7
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    .line 133
    .line 134
    .line 135
    move-result v13

    .line 136
    if-eqz v13, :cond_6

    .line 137
    .line 138
    if-eq v13, v8, :cond_9

    .line 139
    .line 140
    if-ne v13, v7, :cond_8

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 144
    .line 145
    invoke-static {v13, v6}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v1

    .line 153
    :cond_9
    :goto_2
    iget v12, v12, Lׅ/gw1;->В:I

    .line 154
    .line 155
    if-ne v12, v15, :cond_6

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_a
    const/4 v5, 0x0

    .line 159
    :goto_3
    check-cast v5, Lׅ/gw1;

    .line 160
    .line 161
    invoke-static {v15}, Landroidx/fragment/app/A;->l(I)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_b

    .line 166
    .line 167
    new-instance v2, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    const-string v6, "Executing operations from "

    .line 170
    .line 171
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-string v6, " to "

    .line 178
    .line 179
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-static {v3, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    :cond_b
    new-instance v2, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 195
    .line 196
    .line 197
    new-instance v6, Ljava/util/ArrayList;

    .line 198
    .line 199
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 200
    .line 201
    .line 202
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->p(Ljava/util/List;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    check-cast v7, Lׅ/gw1;

    .line 207
    .line 208
    iget-object v7, v7, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 209
    .line 210
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 211
    .line 212
    .line 213
    move-result v8

    .line 214
    const/4 v9, 0x0

    .line 215
    :goto_4
    if-ge v9, v8, :cond_c

    .line 216
    .line 217
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v12

    .line 221
    add-int/lit8 v9, v9, 0x1

    .line 222
    .line 223
    check-cast v12, Lׅ/gw1;

    .line 224
    .line 225
    iget-object v12, v12, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 226
    .line 227
    iget-object v12, v12, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 228
    .line 229
    iget-object v13, v7, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 230
    .line 231
    const/16 v16, 0x2

    .line 232
    .line 233
    iget v15, v13, Lׅ/b60;->B:I

    .line 234
    .line 235
    iput v15, v12, Lׅ/b60;->B:I

    .line 236
    .line 237
    iget v15, v13, Lׅ/b60;->А:I

    .line 238
    .line 239
    iput v15, v12, Lׅ/b60;->А:I

    .line 240
    .line 241
    iget v15, v13, Lׅ/b60;->A:I

    .line 242
    .line 243
    iput v15, v12, Lׅ/b60;->A:I

    .line 244
    .line 245
    iget v13, v13, Lׅ/b60;->х:I

    .line 246
    .line 247
    iput v13, v12, Lׅ/b60;->х:I

    .line 248
    .line 249
    const/4 v15, 0x2

    .line 250
    goto :goto_4

    .line 251
    :cond_c
    const/16 v16, 0x2

    .line 252
    .line 253
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 254
    .line 255
    .line 256
    move-result v7

    .line 257
    const/4 v8, 0x0

    .line 258
    :goto_5
    if-ge v8, v7, :cond_f

    .line 259
    .line 260
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v9

    .line 264
    add-int/lit8 v8, v8, 0x1

    .line 265
    .line 266
    check-cast v9, Lׅ/gw1;

    .line 267
    .line 268
    new-instance v12, Lׅ/ks;

    .line 269
    .line 270
    invoke-direct {v12, v9, v14}, Lׅ/ks;-><init>(Lׅ/gw1;Z)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    new-instance v12, Lׅ/ss;

    .line 277
    .line 278
    if-eqz v14, :cond_e

    .line 279
    .line 280
    if-ne v9, v11, :cond_d

    .line 281
    .line 282
    :goto_6
    const/4 v15, 0x1

    .line 283
    goto :goto_7

    .line 284
    :cond_d
    const/4 v15, 0x0

    .line 285
    goto :goto_7

    .line 286
    :cond_e
    if-ne v9, v5, :cond_d

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :goto_7
    invoke-direct {v12, v9, v14, v15}, Lׅ/ss;-><init>(Lׅ/gw1;ZZ)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    new-instance v12, Lׅ/hs;

    .line 296
    .line 297
    invoke-direct {v12, v0, v9, v4}, Lׅ/hs;-><init>(Lׅ/ts;Lׅ/gw1;I)V

    .line 298
    .line 299
    .line 300
    iget-object v9, v9, Lׅ/gw1;->A:Ljava/util/ArrayList;

    .line 301
    .line 302
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_f
    new-instance v1, Ljava/util/ArrayList;

    .line 307
    .line 308
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 312
    .line 313
    .line 314
    move-result v7

    .line 315
    const/4 v8, 0x0

    .line 316
    :cond_10
    :goto_8
    if-ge v8, v7, :cond_11

    .line 317
    .line 318
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v9

    .line 322
    add-int/lit8 v8, v8, 0x1

    .line 323
    .line 324
    move-object v12, v9

    .line 325
    check-cast v12, Lׅ/ss;

    .line 326
    .line 327
    invoke-virtual {v12}, Lׅ/ps;->Х()Z

    .line 328
    .line 329
    .line 330
    move-result v12

    .line 331
    if-nez v12, :cond_10

    .line 332
    .line 333
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    goto :goto_8

    .line 337
    :cond_11
    new-instance v6, Ljava/util/ArrayList;

    .line 338
    .line 339
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 343
    .line 344
    .line 345
    move-result v7

    .line 346
    const/4 v8, 0x0

    .line 347
    :cond_12
    :goto_9
    if-ge v8, v7, :cond_13

    .line 348
    .line 349
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    add-int/lit8 v8, v8, 0x1

    .line 354
    .line 355
    move-object v12, v9

    .line 356
    check-cast v12, Lׅ/ss;

    .line 357
    .line 358
    invoke-virtual {v12}, Lׅ/ss;->x()Lׅ/k70;

    .line 359
    .line 360
    .line 361
    move-result-object v12

    .line 362
    if-eqz v12, :cond_12

    .line 363
    .line 364
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    goto :goto_9

    .line 368
    :cond_13
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    const/4 v7, 0x0

    .line 373
    const/4 v8, 0x0

    .line 374
    :goto_a
    if-ge v8, v1, :cond_16

    .line 375
    .line 376
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v9

    .line 380
    add-int/lit8 v8, v8, 0x1

    .line 381
    .line 382
    check-cast v9, Lׅ/ss;

    .line 383
    .line 384
    invoke-virtual {v9}, Lׅ/ss;->x()Lׅ/k70;

    .line 385
    .line 386
    .line 387
    move-result-object v12

    .line 388
    if-eqz v7, :cond_15

    .line 389
    .line 390
    if-ne v12, v7, :cond_14

    .line 391
    .line 392
    goto :goto_b

    .line 393
    :cond_14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 394
    .line 395
    const-string v2, "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "

    .line 396
    .line 397
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    iget-object v2, v9, Lׅ/ps;->В:Ljava/lang/Object;

    .line 401
    .line 402
    check-cast v2, Lׅ/gw1;

    .line 403
    .line 404
    iget-object v2, v2, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 405
    .line 406
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    const-string v2, " returned Transition "

    .line 410
    .line 411
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    iget-object v2, v9, Lׅ/ss;->B:Ljava/lang/Object;

    .line 415
    .line 416
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    const-string v2, " which uses a different Transition type than other Fragments."

    .line 420
    .line 421
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 429
    .line 430
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    throw v2

    .line 438
    :cond_15
    :goto_b
    move-object v7, v12

    .line 439
    goto :goto_a

    .line 440
    :cond_16
    if-nez v7, :cond_17

    .line 441
    .line 442
    move-object v15, v2

    .line 443
    move-object v0, v3

    .line 444
    const/16 v20, 0x1

    .line 445
    .line 446
    goto/16 :goto_1e

    .line 447
    .line 448
    :cond_17
    new-instance v1, Ljava/util/ArrayList;

    .line 449
    .line 450
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 451
    .line 452
    .line 453
    new-instance v8, Ljava/util/ArrayList;

    .line 454
    .line 455
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 456
    .line 457
    .line 458
    new-instance v9, Lׅ/h9;

    .line 459
    .line 460
    invoke-direct {v9, v4}, Lׅ/wu1;-><init>(I)V

    .line 461
    .line 462
    .line 463
    new-instance v12, Ljava/util/ArrayList;

    .line 464
    .line 465
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 466
    .line 467
    .line 468
    new-instance v13, Ljava/util/ArrayList;

    .line 469
    .line 470
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 471
    .line 472
    .line 473
    move-object/from16 v17, v12

    .line 474
    .line 475
    new-instance v12, Lׅ/h9;

    .line 476
    .line 477
    invoke-direct {v12, v4}, Lׅ/wu1;-><init>(I)V

    .line 478
    .line 479
    .line 480
    move-object/from16 v18, v13

    .line 481
    .line 482
    new-instance v13, Lׅ/h9;

    .line 483
    .line 484
    invoke-direct {v13, v4}, Lׅ/wu1;-><init>(I)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 488
    .line 489
    .line 490
    move-result v4

    .line 491
    const/4 v15, 0x0

    .line 492
    const/16 v19, 0x0

    .line 493
    .line 494
    const/16 v20, 0x1

    .line 495
    .line 496
    :goto_c
    if-ge v15, v4, :cond_2d

    .line 497
    .line 498
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v21

    .line 502
    add-int/lit8 v15, v15, 0x1

    .line 503
    .line 504
    move-object/from16 v10, v21

    .line 505
    .line 506
    check-cast v10, Lׅ/ss;

    .line 507
    .line 508
    iget-object v10, v10, Lׅ/ss;->A:Ljava/lang/Object;

    .line 509
    .line 510
    if-eqz v10, :cond_2c

    .line 511
    .line 512
    if-eqz v11, :cond_2c

    .line 513
    .line 514
    move-object/from16 p1, v1

    .line 515
    .line 516
    iget-object v1, v11, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 517
    .line 518
    move-object/from16 v21, v2

    .line 519
    .line 520
    if-eqz v5, :cond_2b

    .line 521
    .line 522
    iget-object v2, v5, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 523
    .line 524
    invoke-virtual {v7, v10}, Lׅ/k70;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v10

    .line 528
    invoke-virtual {v7, v10}, Lׅ/k70;->О(Ljava/lang/Object;)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v10

    .line 532
    move/from16 v22, v4

    .line 533
    .line 534
    iget-object v4, v2, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 535
    .line 536
    if-eqz v4, :cond_19

    .line 537
    .line 538
    iget-object v4, v4, Lׅ/b60;->X:Ljava/util/ArrayList;

    .line 539
    .line 540
    if-nez v4, :cond_18

    .line 541
    .line 542
    goto :goto_e

    .line 543
    :cond_18
    :goto_d
    move-object/from16 v23, v7

    .line 544
    .line 545
    goto :goto_f

    .line 546
    :cond_19
    :goto_e
    new-instance v4, Ljava/util/ArrayList;

    .line 547
    .line 548
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 549
    .line 550
    .line 551
    goto :goto_d

    .line 552
    :goto_f
    iget-object v7, v1, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 553
    .line 554
    if-eqz v7, :cond_1b

    .line 555
    .line 556
    iget-object v7, v7, Lׅ/b60;->X:Ljava/util/ArrayList;

    .line 557
    .line 558
    if-nez v7, :cond_1a

    .line 559
    .line 560
    goto :goto_11

    .line 561
    :cond_1a
    :goto_10
    move-object/from16 v24, v8

    .line 562
    .line 563
    goto :goto_12

    .line 564
    :cond_1b
    :goto_11
    new-instance v7, Ljava/util/ArrayList;

    .line 565
    .line 566
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 567
    .line 568
    .line 569
    goto :goto_10

    .line 570
    :goto_12
    iget-object v8, v1, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 571
    .line 572
    if-eqz v8, :cond_1c

    .line 573
    .line 574
    iget-object v8, v8, Lׅ/b60;->x:Ljava/util/ArrayList;

    .line 575
    .line 576
    if-nez v8, :cond_1d

    .line 577
    .line 578
    :cond_1c
    new-instance v8, Ljava/util/ArrayList;

    .line 579
    .line 580
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 581
    .line 582
    .line 583
    :cond_1d
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 584
    .line 585
    .line 586
    move-result v14

    .line 587
    move/from16 v25, v15

    .line 588
    .line 589
    const/4 v15, 0x0

    .line 590
    :goto_13
    const/4 v0, -0x1

    .line 591
    if-ge v15, v14, :cond_1f

    .line 592
    .line 593
    move/from16 v17, v14

    .line 594
    .line 595
    invoke-virtual {v8, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    move-result-object v14

    .line 599
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 600
    .line 601
    .line 602
    move-result v14

    .line 603
    if-eq v14, v0, :cond_1e

    .line 604
    .line 605
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    invoke-virtual {v4, v14, v0}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    :cond_1e
    add-int/lit8 v15, v15, 0x1

    .line 613
    .line 614
    move/from16 v14, v17

    .line 615
    .line 616
    goto :goto_13

    .line 617
    :cond_1f
    iget-object v7, v2, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 618
    .line 619
    if-eqz v7, :cond_20

    .line 620
    .line 621
    iget-object v7, v7, Lׅ/b60;->x:Ljava/util/ArrayList;

    .line 622
    .line 623
    if-nez v7, :cond_21

    .line 624
    .line 625
    :cond_20
    new-instance v7, Ljava/util/ArrayList;

    .line 626
    .line 627
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 628
    .line 629
    .line 630
    :cond_21
    if-nez p2, :cond_22

    .line 631
    .line 632
    new-instance v8, Lkotlin/Pair;

    .line 633
    .line 634
    const/4 v14, 0x0

    .line 635
    invoke-direct {v8, v14, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 636
    .line 637
    .line 638
    goto :goto_14

    .line 639
    :cond_22
    const/4 v14, 0x0

    .line 640
    new-instance v8, Lkotlin/Pair;

    .line 641
    .line 642
    invoke-direct {v8, v14, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 643
    .line 644
    .line 645
    :goto_14
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v15

    .line 649
    if-nez v15, :cond_2a

    .line 650
    .line 651
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object v8

    .line 655
    if-nez v8, :cond_29

    .line 656
    .line 657
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 658
    .line 659
    .line 660
    move-result v8

    .line 661
    const/4 v15, 0x0

    .line 662
    :goto_15
    if-ge v15, v8, :cond_23

    .line 663
    .line 664
    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v17

    .line 668
    move-object/from16 v14, v17

    .line 669
    .line 670
    check-cast v14, Ljava/lang/String;

    .line 671
    .line 672
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object v17

    .line 676
    move-object/from16 v0, v17

    .line 677
    .line 678
    check-cast v0, Ljava/lang/String;

    .line 679
    .line 680
    invoke-virtual {v9, v14, v0}, Lׅ/wu1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    add-int/lit8 v15, v15, 0x1

    .line 684
    .line 685
    const/4 v0, -0x1

    .line 686
    const/4 v14, 0x0

    .line 687
    goto :goto_15

    .line 688
    :cond_23
    invoke-static/range {v16 .. v16}, Landroidx/fragment/app/A;->l(I)Z

    .line 689
    .line 690
    .line 691
    move-result v0

    .line 692
    if-eqz v0, :cond_25

    .line 693
    .line 694
    const-string v0, ">>> entering view names <<<"

    .line 695
    .line 696
    invoke-static {v3, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 697
    .line 698
    .line 699
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 700
    .line 701
    .line 702
    move-result v0

    .line 703
    const/4 v8, 0x0

    .line 704
    :goto_16
    const-string v14, "Name: "

    .line 705
    .line 706
    if-ge v8, v0, :cond_24

    .line 707
    .line 708
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v15

    .line 712
    add-int/lit8 v8, v8, 0x1

    .line 713
    .line 714
    check-cast v15, Ljava/lang/String;

    .line 715
    .line 716
    move/from16 v17, v0

    .line 717
    .line 718
    new-instance v0, Ljava/lang/StringBuilder;

    .line 719
    .line 720
    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 721
    .line 722
    .line 723
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 724
    .line 725
    .line 726
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v0

    .line 730
    invoke-static {v3, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 731
    .line 732
    .line 733
    move/from16 v0, v17

    .line 734
    .line 735
    goto :goto_16

    .line 736
    :cond_24
    const-string v0, ">>> exiting view names <<<"

    .line 737
    .line 738
    invoke-static {v3, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 739
    .line 740
    .line 741
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 742
    .line 743
    .line 744
    move-result v0

    .line 745
    const/4 v8, 0x0

    .line 746
    :goto_17
    if-ge v8, v0, :cond_25

    .line 747
    .line 748
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 749
    .line 750
    .line 751
    move-result-object v15

    .line 752
    add-int/lit8 v8, v8, 0x1

    .line 753
    .line 754
    check-cast v15, Ljava/lang/String;

    .line 755
    .line 756
    move/from16 v17, v0

    .line 757
    .line 758
    new-instance v0, Ljava/lang/StringBuilder;

    .line 759
    .line 760
    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 764
    .line 765
    .line 766
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    invoke-static {v3, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 771
    .line 772
    .line 773
    move/from16 v0, v17

    .line 774
    .line 775
    goto :goto_17

    .line 776
    :cond_25
    iget-object v0, v1, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 777
    .line 778
    invoke-static {v12, v0}, Lׅ/ts;->Х(Lׅ/h9;Landroid/view/View;)V

    .line 779
    .line 780
    .line 781
    invoke-virtual {v12, v4}, Lׅ/h9;->K(Ljava/util/Collection;)Z

    .line 782
    .line 783
    .line 784
    invoke-virtual {v12}, Lׅ/h9;->keySet()Ljava/util/Set;

    .line 785
    .line 786
    .line 787
    move-result-object v0

    .line 788
    invoke-virtual {v9, v0}, Lׅ/h9;->K(Ljava/util/Collection;)Z

    .line 789
    .line 790
    .line 791
    iget-object v0, v2, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 792
    .line 793
    invoke-static {v13, v0}, Lׅ/ts;->Х(Lׅ/h9;Landroid/view/View;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v13, v7}, Lׅ/h9;->K(Ljava/util/Collection;)Z

    .line 797
    .line 798
    .line 799
    invoke-virtual {v9}, Lׅ/h9;->values()Ljava/util/Collection;

    .line 800
    .line 801
    .line 802
    move-result-object v0

    .line 803
    invoke-virtual {v13, v0}, Lׅ/h9;->K(Ljava/util/Collection;)Z

    .line 804
    .line 805
    .line 806
    sget-object v0, Lׅ/d70;->В:Lׅ/i70;

    .line 807
    .line 808
    iget v0, v9, Lׅ/wu1;->X:I

    .line 809
    .line 810
    add-int/lit8 v0, v0, -0x1

    .line 811
    .line 812
    const/4 v1, -0x1

    .line 813
    :goto_18
    if-ge v1, v0, :cond_27

    .line 814
    .line 815
    invoke-virtual {v9, v0}, Lׅ/wu1;->y(I)Ljava/lang/Object;

    .line 816
    .line 817
    .line 818
    move-result-object v2

    .line 819
    check-cast v2, Ljava/lang/String;

    .line 820
    .line 821
    invoke-virtual {v13, v2}, Lׅ/wu1;->containsKey(Ljava/lang/Object;)Z

    .line 822
    .line 823
    .line 824
    move-result v2

    .line 825
    if-nez v2, :cond_26

    .line 826
    .line 827
    invoke-virtual {v9, v0}, Lׅ/wu1;->X(I)Ljava/lang/Object;

    .line 828
    .line 829
    .line 830
    :cond_26
    add-int/lit8 v0, v0, -0x1

    .line 831
    .line 832
    goto :goto_18

    .line 833
    :cond_27
    invoke-virtual {v9}, Lׅ/h9;->keySet()Ljava/util/Set;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    invoke-virtual {v12}, Lׅ/h9;->entrySet()Ljava/util/Set;

    .line 838
    .line 839
    .line 840
    move-result-object v1

    .line 841
    new-instance v2, Lׅ/hy0;

    .line 842
    .line 843
    const/4 v8, 0x2

    .line 844
    invoke-direct {v2, v8, v0}, Lׅ/hy0;-><init>(ILjava/lang/Object;)V

    .line 845
    .line 846
    .line 847
    check-cast v1, Lׅ/c9;

    .line 848
    .line 849
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->С(Lׅ/c9;Lׅ/hy0;)V

    .line 850
    .line 851
    .line 852
    invoke-virtual {v9}, Lׅ/h9;->values()Ljava/util/Collection;

    .line 853
    .line 854
    .line 855
    move-result-object v0

    .line 856
    invoke-virtual {v13}, Lׅ/h9;->entrySet()Ljava/util/Set;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    new-instance v2, Lׅ/hy0;

    .line 861
    .line 862
    invoke-direct {v2, v8, v0}, Lׅ/hy0;-><init>(ILjava/lang/Object;)V

    .line 863
    .line 864
    .line 865
    check-cast v1, Lׅ/c9;

    .line 866
    .line 867
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->С(Lׅ/c9;Lׅ/hy0;)V

    .line 868
    .line 869
    .line 870
    invoke-virtual {v9}, Lׅ/wu1;->isEmpty()Z

    .line 871
    .line 872
    .line 873
    move-result v0

    .line 874
    if-eqz v0, :cond_28

    .line 875
    .line 876
    new-instance v0, Ljava/lang/StringBuilder;

    .line 877
    .line 878
    const-string v1, "Ignoring shared elements transition "

    .line 879
    .line 880
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 881
    .line 882
    .line 883
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 884
    .line 885
    .line 886
    const-string v1, " between "

    .line 887
    .line 888
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 889
    .line 890
    .line 891
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 892
    .line 893
    .line 894
    const-string v1, " and "

    .line 895
    .line 896
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 897
    .line 898
    .line 899
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 900
    .line 901
    .line 902
    const-string v1, " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element."

    .line 903
    .line 904
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 905
    .line 906
    .line 907
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v0

    .line 911
    invoke-static {v3, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 912
    .line 913
    .line 914
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->clear()V

    .line 915
    .line 916
    .line 917
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->clear()V

    .line 918
    .line 919
    .line 920
    move-object/from16 v0, p0

    .line 921
    .line 922
    move-object/from16 v1, p1

    .line 923
    .line 924
    move/from16 v14, p2

    .line 925
    .line 926
    move-object/from16 v18, v4

    .line 927
    .line 928
    move-object/from16 v17, v7

    .line 929
    .line 930
    move-object/from16 v2, v21

    .line 931
    .line 932
    move/from16 v4, v22

    .line 933
    .line 934
    move-object/from16 v7, v23

    .line 935
    .line 936
    move-object/from16 v8, v24

    .line 937
    .line 938
    move/from16 v15, v25

    .line 939
    .line 940
    const/16 v16, 0x2

    .line 941
    .line 942
    const/16 v19, 0x0

    .line 943
    .line 944
    goto/16 :goto_c

    .line 945
    .line 946
    :cond_28
    move-object/from16 v0, p0

    .line 947
    .line 948
    move-object/from16 v1, p1

    .line 949
    .line 950
    move/from16 v14, p2

    .line 951
    .line 952
    move-object/from16 v18, v4

    .line 953
    .line 954
    move-object/from16 v17, v7

    .line 955
    .line 956
    move-object/from16 v19, v10

    .line 957
    .line 958
    :goto_19
    move-object/from16 v2, v21

    .line 959
    .line 960
    move/from16 v4, v22

    .line 961
    .line 962
    move-object/from16 v7, v23

    .line 963
    .line 964
    move-object/from16 v8, v24

    .line 965
    .line 966
    move/from16 v15, v25

    .line 967
    .line 968
    const/16 v16, 0x2

    .line 969
    .line 970
    goto/16 :goto_c

    .line 971
    .line 972
    :cond_29
    new-instance v0, Ljava/lang/ClassCastException;

    .line 973
    .line 974
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 975
    .line 976
    .line 977
    throw v0

    .line 978
    :cond_2a
    new-instance v0, Ljava/lang/ClassCastException;

    .line 979
    .line 980
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 981
    .line 982
    .line 983
    throw v0

    .line 984
    :cond_2b
    :goto_1a
    move/from16 v22, v4

    .line 985
    .line 986
    move-object/from16 v23, v7

    .line 987
    .line 988
    move-object/from16 v24, v8

    .line 989
    .line 990
    move/from16 v25, v15

    .line 991
    .line 992
    goto :goto_1b

    .line 993
    :cond_2c
    move-object/from16 p1, v1

    .line 994
    .line 995
    move-object/from16 v21, v2

    .line 996
    .line 997
    goto :goto_1a

    .line 998
    :goto_1b
    move-object/from16 v0, p0

    .line 999
    .line 1000
    move-object/from16 v1, p1

    .line 1001
    .line 1002
    move/from16 v14, p2

    .line 1003
    .line 1004
    goto :goto_19

    .line 1005
    :cond_2d
    move-object/from16 p1, v1

    .line 1006
    .line 1007
    move-object/from16 v21, v2

    .line 1008
    .line 1009
    move-object/from16 v23, v7

    .line 1010
    .line 1011
    move-object/from16 v24, v8

    .line 1012
    .line 1013
    if-nez v19, :cond_30

    .line 1014
    .line 1015
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1016
    .line 1017
    .line 1018
    move-result v0

    .line 1019
    if-eqz v0, :cond_2f

    .line 1020
    .line 1021
    :cond_2e
    move-object v0, v3

    .line 1022
    move-object/from16 v15, v21

    .line 1023
    .line 1024
    goto :goto_1e

    .line 1025
    :cond_2f
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1026
    .line 1027
    .line 1028
    move-result v0

    .line 1029
    const/4 v1, 0x0

    .line 1030
    :goto_1c
    if-ge v1, v0, :cond_2e

    .line 1031
    .line 1032
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v2

    .line 1036
    add-int/lit8 v1, v1, 0x1

    .line 1037
    .line 1038
    check-cast v2, Lׅ/ss;

    .line 1039
    .line 1040
    iget-object v2, v2, Lׅ/ss;->B:Ljava/lang/Object;

    .line 1041
    .line 1042
    if-nez v2, :cond_30

    .line 1043
    .line 1044
    goto :goto_1c

    .line 1045
    :cond_30
    new-instance v1, Lׅ/rs;

    .line 1046
    .line 1047
    move-object/from16 v7, p1

    .line 1048
    .line 1049
    move/from16 v14, p2

    .line 1050
    .line 1051
    move-object v0, v3

    .line 1052
    move-object v4, v5

    .line 1053
    move-object v2, v6

    .line 1054
    move-object v3, v11

    .line 1055
    move-object/from16 v10, v17

    .line 1056
    .line 1057
    move-object/from16 v11, v18

    .line 1058
    .line 1059
    move-object/from16 v6, v19

    .line 1060
    .line 1061
    move-object/from16 v15, v21

    .line 1062
    .line 1063
    move-object/from16 v5, v23

    .line 1064
    .line 1065
    move-object/from16 v8, v24

    .line 1066
    .line 1067
    invoke-direct/range {v1 .. v14}, Lׅ/rs;-><init>(Ljava/util/ArrayList;Lׅ/gw1;Lׅ/gw1;Lׅ/k70;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Lׅ/h9;Ljava/util/ArrayList;Ljava/util/ArrayList;Lׅ/h9;Lׅ/h9;Z)V

    .line 1068
    .line 1069
    .line 1070
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1071
    .line 1072
    .line 1073
    move-result v3

    .line 1074
    const/4 v4, 0x0

    .line 1075
    :goto_1d
    if-ge v4, v3, :cond_31

    .line 1076
    .line 1077
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1078
    .line 1079
    .line 1080
    move-result-object v5

    .line 1081
    add-int/lit8 v4, v4, 0x1

    .line 1082
    .line 1083
    check-cast v5, Lׅ/ss;

    .line 1084
    .line 1085
    iget-object v5, v5, Lׅ/ps;->В:Ljava/lang/Object;

    .line 1086
    .line 1087
    check-cast v5, Lׅ/gw1;

    .line 1088
    .line 1089
    iget-object v5, v5, Lׅ/gw1;->у:Ljava/util/ArrayList;

    .line 1090
    .line 1091
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1092
    .line 1093
    .line 1094
    goto :goto_1d

    .line 1095
    :cond_31
    :goto_1e
    new-instance v1, Ljava/util/ArrayList;

    .line 1096
    .line 1097
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1098
    .line 1099
    .line 1100
    new-instance v2, Ljava/util/ArrayList;

    .line 1101
    .line 1102
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1103
    .line 1104
    .line 1105
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 1106
    .line 1107
    .line 1108
    move-result v3

    .line 1109
    const/4 v4, 0x0

    .line 1110
    :goto_1f
    if-ge v4, v3, :cond_32

    .line 1111
    .line 1112
    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v5

    .line 1116
    add-int/lit8 v4, v4, 0x1

    .line 1117
    .line 1118
    check-cast v5, Lׅ/ks;

    .line 1119
    .line 1120
    iget-object v5, v5, Lׅ/ps;->В:Ljava/lang/Object;

    .line 1121
    .line 1122
    check-cast v5, Lׅ/gw1;

    .line 1123
    .line 1124
    iget-object v5, v5, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 1125
    .line 1126
    invoke-static {v2, v5}, Lkotlin/collections/CollectionsKt;->А(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 1127
    .line 1128
    .line 1129
    goto :goto_1f

    .line 1130
    :cond_32
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1131
    .line 1132
    .line 1133
    move-result v2

    .line 1134
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 1135
    .line 1136
    .line 1137
    move-result v3

    .line 1138
    const/4 v4, 0x0

    .line 1139
    const/4 v5, 0x0

    .line 1140
    :cond_33
    :goto_20
    if-ge v5, v3, :cond_38

    .line 1141
    .line 1142
    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v6

    .line 1146
    add-int/lit8 v5, v5, 0x1

    .line 1147
    .line 1148
    check-cast v6, Lׅ/ks;

    .line 1149
    .line 1150
    move-object/from16 v7, p0

    .line 1151
    .line 1152
    iget-object v8, v7, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 1153
    .line 1154
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v8

    .line 1158
    iget-object v9, v6, Lׅ/ps;->В:Ljava/lang/Object;

    .line 1159
    .line 1160
    check-cast v9, Lׅ/gw1;

    .line 1161
    .line 1162
    invoke-virtual {v6, v8}, Lׅ/ks;->x(Landroid/content/Context;)Lׅ/g7;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v8

    .line 1166
    if-nez v8, :cond_34

    .line 1167
    .line 1168
    goto :goto_20

    .line 1169
    :cond_34
    iget-object v8, v8, Lׅ/g7;->X:Ljava/lang/Object;

    .line 1170
    .line 1171
    check-cast v8, Landroid/animation/AnimatorSet;

    .line 1172
    .line 1173
    if-nez v8, :cond_35

    .line 1174
    .line 1175
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1176
    .line 1177
    .line 1178
    goto :goto_20

    .line 1179
    :cond_35
    iget-object v8, v9, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 1180
    .line 1181
    iget-object v10, v9, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 1182
    .line 1183
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1184
    .line 1185
    .line 1186
    move-result v10

    .line 1187
    if-nez v10, :cond_36

    .line 1188
    .line 1189
    const/16 v16, 0x2

    .line 1190
    .line 1191
    invoke-static/range {v16 .. v16}, Landroidx/fragment/app/A;->l(I)Z

    .line 1192
    .line 1193
    .line 1194
    move-result v6

    .line 1195
    if-eqz v6, :cond_33

    .line 1196
    .line 1197
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1198
    .line 1199
    const-string v9, "Ignoring Animator set on "

    .line 1200
    .line 1201
    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1202
    .line 1203
    .line 1204
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1205
    .line 1206
    .line 1207
    const-string v8, " as this Fragment was involved in a Transition."

    .line 1208
    .line 1209
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1210
    .line 1211
    .line 1212
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v6

    .line 1216
    invoke-static {v0, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1217
    .line 1218
    .line 1219
    goto :goto_20

    .line 1220
    :cond_36
    iget v4, v9, Lׅ/gw1;->В:I

    .line 1221
    .line 1222
    const/4 v8, 0x3

    .line 1223
    if-ne v4, v8, :cond_37

    .line 1224
    .line 1225
    const/4 v8, 0x0

    .line 1226
    iput-boolean v8, v9, Lׅ/gw1;->y:Z

    .line 1227
    .line 1228
    goto :goto_21

    .line 1229
    :cond_37
    const/4 v8, 0x0

    .line 1230
    :goto_21
    new-instance v4, Lׅ/ms;

    .line 1231
    .line 1232
    invoke-direct {v4, v6}, Lׅ/ms;-><init>(Lׅ/ks;)V

    .line 1233
    .line 1234
    .line 1235
    iget-object v6, v9, Lׅ/gw1;->у:Ljava/util/ArrayList;

    .line 1236
    .line 1237
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1238
    .line 1239
    .line 1240
    const/4 v4, 0x1

    .line 1241
    goto :goto_20

    .line 1242
    :cond_38
    move-object/from16 v7, p0

    .line 1243
    .line 1244
    const/4 v8, 0x0

    .line 1245
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1246
    .line 1247
    .line 1248
    move-result v3

    .line 1249
    :cond_39
    :goto_22
    if-ge v8, v3, :cond_3c

    .line 1250
    .line 1251
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v5

    .line 1255
    add-int/lit8 v8, v8, 0x1

    .line 1256
    .line 1257
    check-cast v5, Lׅ/ks;

    .line 1258
    .line 1259
    iget-object v6, v5, Lׅ/ps;->В:Ljava/lang/Object;

    .line 1260
    .line 1261
    check-cast v6, Lׅ/gw1;

    .line 1262
    .line 1263
    iget-object v9, v6, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 1264
    .line 1265
    const-string v10, "Ignoring Animation set on "

    .line 1266
    .line 1267
    if-nez v2, :cond_3a

    .line 1268
    .line 1269
    const/16 v16, 0x2

    .line 1270
    .line 1271
    invoke-static/range {v16 .. v16}, Landroidx/fragment/app/A;->l(I)Z

    .line 1272
    .line 1273
    .line 1274
    move-result v5

    .line 1275
    if-eqz v5, :cond_39

    .line 1276
    .line 1277
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1278
    .line 1279
    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1280
    .line 1281
    .line 1282
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1283
    .line 1284
    .line 1285
    const-string v6, " as Animations cannot run alongside Transitions."

    .line 1286
    .line 1287
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1288
    .line 1289
    .line 1290
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v5

    .line 1294
    invoke-static {v0, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1295
    .line 1296
    .line 1297
    goto :goto_22

    .line 1298
    :cond_3a
    if-eqz v4, :cond_3b

    .line 1299
    .line 1300
    const/16 v16, 0x2

    .line 1301
    .line 1302
    invoke-static/range {v16 .. v16}, Landroidx/fragment/app/A;->l(I)Z

    .line 1303
    .line 1304
    .line 1305
    move-result v5

    .line 1306
    if-eqz v5, :cond_39

    .line 1307
    .line 1308
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1309
    .line 1310
    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1311
    .line 1312
    .line 1313
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1314
    .line 1315
    .line 1316
    const-string v6, " as Animations cannot run alongside Animators."

    .line 1317
    .line 1318
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1319
    .line 1320
    .line 1321
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v5

    .line 1325
    invoke-static {v0, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 1326
    .line 1327
    .line 1328
    goto :goto_22

    .line 1329
    :cond_3b
    const/16 v16, 0x2

    .line 1330
    .line 1331
    new-instance v9, Lׅ/js;

    .line 1332
    .line 1333
    invoke-direct {v9, v5}, Lׅ/js;-><init>(Lׅ/ks;)V

    .line 1334
    .line 1335
    .line 1336
    iget-object v5, v6, Lׅ/gw1;->у:Ljava/util/ArrayList;

    .line 1337
    .line 1338
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1339
    .line 1340
    .line 1341
    goto :goto_22

    .line 1342
    :cond_3c
    return-void
.end method

.method public final H()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_3

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/gw1;

    .line 17
    .line 18
    iget v4, v3, Lׅ/gw1;->B:I

    .line 19
    .line 20
    const/4 v5, 0x2

    .line 21
    if-ne v4, v5, :cond_0

    .line 22
    .line 23
    iget-object v4, v3, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 24
    .line 25
    invoke-virtual {v4}, Landroidx/fragment/app/B;->requireView()Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    if-eq v4, v5, :cond_2

    .line 37
    .line 38
    const/16 v5, 0x8

    .line 39
    .line 40
    if-ne v4, v5, :cond_1

    .line 41
    .line 42
    const/4 v5, 0x3

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    const-string v1, "Unknown visibility "

    .line 47
    .line 48
    invoke-static {v4, v1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_2
    :goto_1
    const/4 v4, 0x1

    .line 57
    invoke-virtual {v3, v5, v4}, Lׅ/gw1;->A(II)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    return-void
.end method

.method public final K()V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lׅ/ts;->H()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :cond_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    if-eqz v2, :cond_5

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    move-object v4, v2

    .line 29
    check-cast v4, Lׅ/gw1;

    .line 30
    .line 31
    iget-object v5, v4, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 32
    .line 33
    iget-object v5, v5, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 34
    .line 35
    invoke-virtual {v5}, Landroid/view/View;->getAlpha()F

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x2

    .line 41
    const/4 v9, 0x4

    .line 42
    cmpg-float v6, v6, v7

    .line 43
    .line 44
    if-nez v6, :cond_1

    .line 45
    .line 46
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-nez v6, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_3

    .line 58
    .line 59
    if-eq v5, v9, :cond_4

    .line 60
    .line 61
    const/16 v6, 0x8

    .line 62
    .line 63
    if-ne v5, v6, :cond_2

    .line 64
    .line 65
    const/4 v9, 0x3

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    const-string v3, "Unknown visibility "

    .line 72
    .line 73
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v1

    .line 87
    :cond_3
    const/4 v9, 0x2

    .line 88
    :cond_4
    :goto_0
    iget v4, v4, Lׅ/gw1;->В:I

    .line 89
    .line 90
    if-ne v4, v8, :cond_0

    .line 91
    .line 92
    if-eq v9, v8, :cond_0

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :catchall_0
    move-exception v1

    .line 96
    goto :goto_3

    .line 97
    :cond_5
    move-object v2, v3

    .line 98
    :goto_1
    check-cast v2, Lׅ/gw1;

    .line 99
    .line 100
    if-eqz v2, :cond_6

    .line 101
    .line 102
    iget-object v3, v2, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 103
    .line 104
    :cond_6
    const/4 v1, 0x0

    .line 105
    if-eqz v3, :cond_8

    .line 106
    .line 107
    iget-object v2, v3, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 108
    .line 109
    if-nez v2, :cond_7

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_7
    iget-boolean v1, v2, Lׅ/b60;->О:Z

    .line 113
    .line 114
    :cond_8
    :goto_2
    iput-boolean v1, p0, Lׅ/ts;->Х:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    .line 116
    monitor-exit v0

    .line 117
    return-void

    .line 118
    :goto_3
    monitor-exit v0

    .line 119
    throw v1
.end method

.method public final X(Landroidx/fragment/app/B;)Lׅ/gw1;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    move-object v4, v3

    .line 17
    check-cast v4, Lׅ/gw1;

    .line 18
    .line 19
    iget-object v5, v4, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 20
    .line 21
    invoke-static {v5, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    iget-boolean v4, v4, Lׅ/gw1;->х:Z

    .line 28
    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v3, 0x0

    .line 33
    :goto_0
    check-cast v3, Lׅ/gw1;

    .line 34
    .line 35
    return-object v3
.end method

.method public final x(Landroidx/fragment/app/B;)Lׅ/gw1;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :cond_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    move-object v4, v3

    .line 17
    check-cast v4, Lׅ/gw1;

    .line 18
    .line 19
    iget-object v5, v4, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 20
    .line 21
    invoke-static {v5, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    iget-boolean v4, v4, Lׅ/gw1;->х:Z

    .line 28
    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v3, 0x0

    .line 33
    :goto_0
    check-cast v3, Lׅ/gw1;

    .line 34
    .line 35
    return-object v3
.end method

.method public final y()V
    .locals 12

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const-string v1, "FragmentManager"

    .line 9
    .line 10
    const-string v2, "SpecialEffectsController: Forcing all operations to complete"

    .line 11
    .line 12
    invoke-static {v1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 22
    .line 23
    monitor-enter v2

    .line 24
    :try_start_0
    invoke-virtual {p0}, Lׅ/ts;->H()V

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Lׅ/ts;->Н(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->g(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    :goto_0
    if-ge v6, v4, :cond_1

    .line 45
    .line 46
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    add-int/lit8 v6, v6, 0x1

    .line 51
    .line 52
    check-cast v7, Lׅ/gw1;

    .line 53
    .line 54
    iput-boolean v5, v7, Lׅ/gw1;->X:Z

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    const/4 v6, 0x0

    .line 65
    :goto_1
    if-ge v6, v4, :cond_4

    .line 66
    .line 67
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    add-int/lit8 v6, v6, 0x1

    .line 72
    .line 73
    check-cast v7, Lׅ/gw1;

    .line 74
    .line 75
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_3

    .line 80
    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    const-string v8, ""

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_2
    new-instance v8, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v9, "Container "

    .line 92
    .line 93
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    iget-object v9, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 97
    .line 98
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v9, " is not attached to window. "

    .line 102
    .line 103
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    :goto_2
    const-string v9, "FragmentManager"

    .line 111
    .line 112
    new-instance v10, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v11, "SpecialEffectsController: "

    .line 118
    .line 119
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v8, "Cancelling running operation "

    .line 126
    .line 127
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-static {v9, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 138
    .line 139
    .line 140
    :cond_3
    iget-object v8, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 141
    .line 142
    invoke-virtual {v7, v8}, Lׅ/gw1;->В(Landroid/view/ViewGroup;)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_4
    iget-object v3, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->g(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    const/4 v6, 0x0

    .line 157
    :goto_3
    if-ge v6, v4, :cond_5

    .line 158
    .line 159
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    add-int/lit8 v6, v6, 0x1

    .line 164
    .line 165
    check-cast v7, Lׅ/gw1;

    .line 166
    .line 167
    iput-boolean v5, v7, Lׅ/gw1;->X:Z

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_5
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    :goto_4
    if-ge v5, v4, :cond_8

    .line 175
    .line 176
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    add-int/lit8 v5, v5, 0x1

    .line 181
    .line 182
    check-cast v6, Lׅ/gw1;

    .line 183
    .line 184
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    if-eqz v7, :cond_7

    .line 189
    .line 190
    if-eqz v1, :cond_6

    .line 191
    .line 192
    const-string v7, ""

    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_6
    new-instance v7, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    const-string v8, "Container "

    .line 201
    .line 202
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    iget-object v8, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 206
    .line 207
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    const-string v8, " is not attached to window. "

    .line 211
    .line 212
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    :goto_5
    const-string v8, "FragmentManager"

    .line 220
    .line 221
    new-instance v9, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 224
    .line 225
    .line 226
    const-string v10, "SpecialEffectsController: "

    .line 227
    .line 228
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v7, "Cancelling pending operation "

    .line 235
    .line 236
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    invoke-static {v8, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 247
    .line 248
    .line 249
    :cond_7
    iget-object v7, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 250
    .line 251
    invoke-virtual {v6, v7}, Lׅ/gw1;->В(Landroid/view/ViewGroup;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 252
    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_8
    monitor-exit v2

    .line 256
    return-void

    .line 257
    :goto_6
    monitor-exit v2

    .line 258
    throw v0
.end method

.method public final А(Ljava/util/List;)V
    .locals 6

    .line 1
    const-string v0, "operations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lׅ/gw1;

    .line 26
    .line 27
    iget-object v2, v2, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->А(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->h(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    const/4 v2, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    :goto_1
    if-ge v3, v1, :cond_1

    .line 48
    .line 49
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lׅ/fw1;

    .line 54
    .line 55
    iget-object v5, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Lׅ/fw1;->А(Landroid/view/ViewGroup;)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v3, v3, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const/4 v1, 0x0

    .line 68
    :goto_2
    if-ge v1, v0, :cond_2

    .line 69
    .line 70
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Lׅ/gw1;

    .line 75
    .line 76
    invoke-virtual {p0, v3}, Lׅ/ts;->В(Lׅ/gw1;)V

    .line 77
    .line 78
    .line 79
    add-int/lit8 v1, v1, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    :goto_3
    if-ge v2, v0, :cond_4

    .line 91
    .line 92
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    check-cast v1, Lׅ/gw1;

    .line 97
    .line 98
    iget-object v3, v1, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-eqz v3, :cond_3

    .line 105
    .line 106
    invoke-virtual {v1}, Lׅ/gw1;->B()V

    .line 107
    .line 108
    .line 109
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_4
    return-void
.end method

.method public final В(Lׅ/gw1;)V
    .locals 3

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p1, Lׅ/gw1;->y:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v0, p1, Lׅ/gw1;->В:I

    .line 11
    .line 12
    iget-object v1, p1, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroidx/fragment/app/B;->requireView()Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v2, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, Lׅ/cz0;->A(ILandroid/view/View;Landroid/view/ViewGroup;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p1, Lׅ/gw1;->y:Z

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final Н(Ljava/util/List;)V
    .locals 12

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    const/4 v3, 0x1

    .line 8
    if-ge v2, v0, :cond_b

    .line 9
    .line 10
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    check-cast v4, Lׅ/gw1;

    .line 15
    .line 16
    iget-object v5, v4, Lׅ/gw1;->K:Landroidx/fragment/app/х;

    .line 17
    .line 18
    iget-boolean v6, v4, Lׅ/gw1;->x:Z

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    iput-boolean v3, v4, Lׅ/gw1;->x:Z

    .line 25
    .line 26
    iget v3, v4, Lׅ/gw1;->B:I

    .line 27
    .line 28
    const/4 v6, 0x2

    .line 29
    const-string v7, " for Fragment "

    .line 30
    .line 31
    const-string v8, "FragmentManager"

    .line 32
    .line 33
    if-ne v3, v6, :cond_8

    .line 34
    .line 35
    iget-object v3, v5, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 36
    .line 37
    iget-object v9, v3, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {v9}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    if-eqz v9, :cond_1

    .line 44
    .line 45
    invoke-virtual {v3}, Landroidx/fragment/app/B;->А()Lׅ/b60;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    iput-object v9, v10, Lׅ/b60;->p:Landroid/view/View;

    .line 50
    .line 51
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 52
    .line 53
    .line 54
    move-result v10

    .line 55
    if-eqz v10, :cond_1

    .line 56
    .line 57
    new-instance v10, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v11, "requestFocus: Saved focused view "

    .line 60
    .line 61
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-static {v8, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    :cond_1
    iget-object v4, v4, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 81
    .line 82
    invoke-virtual {v4}, Landroidx/fragment/app/B;->requireView()Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    const/4 v9, 0x0

    .line 91
    if-nez v7, :cond_3

    .line 92
    .line 93
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-eqz v7, :cond_2

    .line 98
    .line 99
    new-instance v7, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string v10, "Adding fragment "

    .line 102
    .line 103
    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v10, " view "

    .line 110
    .line 111
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v10, " to container in onStart"

    .line 118
    .line 119
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-static {v8, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    :cond_2
    invoke-virtual {v5}, Landroidx/fragment/app/х;->B()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4, v9}, Landroid/view/View;->setAlpha(F)V

    .line 133
    .line 134
    .line 135
    :cond_3
    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    cmpg-float v5, v5, v9

    .line 140
    .line 141
    if-nez v5, :cond_5

    .line 142
    .line 143
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-nez v5, :cond_5

    .line 148
    .line 149
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-eqz v5, :cond_4

    .line 154
    .line 155
    new-instance v5, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    const-string v7, "Making view "

    .line 158
    .line 159
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v7, " INVISIBLE in onStart"

    .line 166
    .line 167
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-static {v8, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 175
    .line 176
    .line 177
    :cond_4
    const/4 v5, 0x4

    .line 178
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 179
    .line 180
    .line 181
    :cond_5
    iget-object v5, v3, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 182
    .line 183
    const/high16 v7, 0x3f800000    # 1.0f

    .line 184
    .line 185
    if-nez v5, :cond_6

    .line 186
    .line 187
    const/high16 v5, 0x3f800000    # 1.0f

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_6
    iget v5, v5, Lׅ/b60;->р:F

    .line 191
    .line 192
    :goto_1
    invoke-virtual {v4, v5}, Landroid/view/View;->setAlpha(F)V

    .line 193
    .line 194
    .line 195
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-eqz v4, :cond_a

    .line 200
    .line 201
    new-instance v4, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    const-string v5, "Setting view alpha to "

    .line 204
    .line 205
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    iget-object v3, v3, Landroidx/fragment/app/B;->f1:Lׅ/b60;

    .line 209
    .line 210
    if-nez v3, :cond_7

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_7
    iget v7, v3, Lׅ/b60;->р:F

    .line 214
    .line 215
    :goto_2
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    const-string v3, " in onStart"

    .line 219
    .line 220
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-static {v8, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    const/4 v4, 0x3

    .line 232
    if-ne v3, v4, :cond_a

    .line 233
    .line 234
    iget-object v3, v5, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 235
    .line 236
    invoke-virtual {v3}, Landroidx/fragment/app/B;->requireView()Landroid/view/View;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    if-eqz v5, :cond_9

    .line 245
    .line 246
    new-instance v5, Ljava/lang/StringBuilder;

    .line 247
    .line 248
    const-string v6, "Clearing focus "

    .line 249
    .line 250
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v4}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    const-string v6, " on view "

    .line 261
    .line 262
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-static {v8, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 279
    .line 280
    .line 281
    :cond_9
    invoke-virtual {v4}, Landroid/view/View;->clearFocus()V

    .line 282
    .line 283
    .line 284
    :cond_a
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 285
    .line 286
    goto/16 :goto_0

    .line 287
    .line 288
    :cond_b
    new-instance v0, Ljava/util/ArrayList;

    .line 289
    .line 290
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 291
    .line 292
    .line 293
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 298
    .line 299
    .line 300
    move-result v2

    .line 301
    if-eqz v2, :cond_c

    .line 302
    .line 303
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    check-cast v2, Lׅ/gw1;

    .line 308
    .line 309
    iget-object v2, v2, Lׅ/gw1;->К:Ljava/util/ArrayList;

    .line 310
    .line 311
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->А(Ljava/util/Collection;Ljava/lang/Iterable;)V

    .line 312
    .line 313
    .line 314
    goto :goto_4

    .line 315
    :cond_c
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->h(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Iterable;)Ljava/util/List;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    :goto_5
    if-ge v1, v0, :cond_e

    .line 328
    .line 329
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    check-cast v2, Lׅ/fw1;

    .line 334
    .line 335
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    .line 337
    .line 338
    const-string v4, "container"

    .line 339
    .line 340
    iget-object v5, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 341
    .line 342
    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    iget-boolean v4, v2, Lׅ/fw1;->В:Z

    .line 346
    .line 347
    if-nez v4, :cond_d

    .line 348
    .line 349
    invoke-virtual {v2, v5}, Lׅ/fw1;->х(Landroid/view/ViewGroup;)V

    .line 350
    .line 351
    .line 352
    :cond_d
    iput-boolean v3, v2, Lׅ/fw1;->В:Z

    .line 353
    .line 354
    add-int/lit8 v1, v1, 0x1

    .line 355
    .line 356
    goto :goto_5

    .line 357
    :cond_e
    return-void
.end method

.method public final х()V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lׅ/ts;->Х:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/ts;->y()V

    .line 16
    .line 17
    .line 18
    iput-boolean v1, p0, Lׅ/ts;->х:Z

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v0, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 22
    .line 23
    monitor-enter v0

    .line 24
    :try_start_0
    iget-object v2, p0, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->g(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_0
    const/4 v5, 0x1

    .line 41
    if-ge v4, v3, :cond_3

    .line 42
    .line 43
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    add-int/lit8 v4, v4, 0x1

    .line 48
    .line 49
    check-cast v6, Lׅ/gw1;

    .line 50
    .line 51
    iget-object v7, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-nez v7, :cond_2

    .line 58
    .line 59
    iget-object v7, v6, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 60
    .line 61
    iget-boolean v7, v7, Landroidx/fragment/app/B;->G0:Z

    .line 62
    .line 63
    if-eqz v7, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catchall_0
    move-exception v1

    .line 67
    goto/16 :goto_8

    .line 68
    .line 69
    :cond_2
    const/4 v5, 0x0

    .line 70
    :goto_1
    iput-boolean v5, v6, Lׅ/gw1;->X:Z

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    const/4 v4, 0x0

    .line 78
    :cond_4
    :goto_2
    const/4 v6, 0x2

    .line 79
    if-ge v4, v3, :cond_8

    .line 80
    .line 81
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    add-int/lit8 v4, v4, 0x1

    .line 86
    .line 87
    check-cast v7, Lׅ/gw1;

    .line 88
    .line 89
    iget-boolean v8, p0, Lׅ/ts;->A:Z

    .line 90
    .line 91
    if-eqz v8, :cond_6

    .line 92
    .line 93
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_5

    .line 98
    .line 99
    const-string v6, "FragmentManager"

    .line 100
    .line 101
    new-instance v8, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v9, "SpecialEffectsController: Completing non-seekable operation "

    .line 107
    .line 108
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    :cond_5
    invoke-virtual {v7}, Lׅ/gw1;->B()V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_6
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_7

    .line 130
    .line 131
    const-string v6, "FragmentManager"

    .line 132
    .line 133
    new-instance v8, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v9, "SpecialEffectsController: Cancelling operation "

    .line 139
    .line 140
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    invoke-static {v6, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    :cond_7
    iget-object v6, p0, Lׅ/ts;->В:Landroid/view/ViewGroup;

    .line 154
    .line 155
    invoke-virtual {v7, v6}, Lׅ/gw1;->В(Landroid/view/ViewGroup;)V

    .line 156
    .line 157
    .line 158
    :goto_3
    iput-boolean v1, p0, Lׅ/ts;->A:Z

    .line 159
    .line 160
    iget-boolean v6, v7, Lׅ/gw1;->Х:Z

    .line 161
    .line 162
    if-nez v6, :cond_4

    .line 163
    .line 164
    iget-object v6, p0, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_8
    iget-object v2, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-nez v2, :cond_11

    .line 177
    .line 178
    invoke-virtual {p0}, Lׅ/ts;->H()V

    .line 179
    .line 180
    .line 181
    iget-object v2, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 182
    .line 183
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->g(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 188
    .line 189
    .line 190
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 191
    if-eqz v3, :cond_9

    .line 192
    .line 193
    monitor-exit v0

    .line 194
    return-void

    .line 195
    :cond_9
    :try_start_1
    iget-object v3, p0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 198
    .line 199
    .line 200
    iget-object v3, p0, Lׅ/ts;->А:Ljava/util/ArrayList;

    .line 201
    .line 202
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 203
    .line 204
    .line 205
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    if-eqz v3, :cond_a

    .line 210
    .line 211
    const-string v3, "FragmentManager"

    .line 212
    .line 213
    const-string v4, "SpecialEffectsController: Executing pending operations"

    .line 214
    .line 215
    invoke-static {v3, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 216
    .line 217
    .line 218
    :cond_a
    iget-boolean v3, p0, Lׅ/ts;->х:Z

    .line 219
    .line 220
    invoke-virtual {p0, v2, v3}, Lׅ/ts;->B(Ljava/util/ArrayList;Z)V

    .line 221
    .line 222
    .line 223
    invoke-static {v2}, Lׅ/ts;->К(Ljava/util/ArrayList;)Z

    .line 224
    .line 225
    .line 226
    move-result v3

    .line 227
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 228
    .line 229
    .line 230
    move-result v4

    .line 231
    const/4 v7, 0x1

    .line 232
    const/4 v8, 0x0

    .line 233
    :cond_b
    :goto_4
    if-ge v8, v4, :cond_c

    .line 234
    .line 235
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    add-int/lit8 v8, v8, 0x1

    .line 240
    .line 241
    check-cast v9, Lׅ/gw1;

    .line 242
    .line 243
    iget-object v9, v9, Lׅ/gw1;->А:Landroidx/fragment/app/B;

    .line 244
    .line 245
    iget-boolean v9, v9, Landroidx/fragment/app/B;->G0:Z

    .line 246
    .line 247
    if-nez v9, :cond_b

    .line 248
    .line 249
    const/4 v7, 0x0

    .line 250
    goto :goto_4

    .line 251
    :cond_c
    if-eqz v7, :cond_d

    .line 252
    .line 253
    if-nez v3, :cond_d

    .line 254
    .line 255
    goto :goto_5

    .line 256
    :cond_d
    const/4 v5, 0x0

    .line 257
    :goto_5
    iput-boolean v5, p0, Lׅ/ts;->A:Z

    .line 258
    .line 259
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    if-eqz v4, :cond_e

    .line 264
    .line 265
    const-string v4, "FragmentManager"

    .line 266
    .line 267
    new-instance v5, Ljava/lang/StringBuilder;

    .line 268
    .line 269
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 270
    .line 271
    .line 272
    const-string v8, "SpecialEffectsController: Operation seekable = "

    .line 273
    .line 274
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    const-string v8, " \ntransition = "

    .line 281
    .line 282
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    invoke-static {v4, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 293
    .line 294
    .line 295
    :cond_e
    if-nez v7, :cond_f

    .line 296
    .line 297
    invoke-virtual {p0, v2}, Lׅ/ts;->Н(Ljava/util/List;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0, v2}, Lׅ/ts;->А(Ljava/util/List;)V

    .line 301
    .line 302
    .line 303
    goto :goto_7

    .line 304
    :cond_f
    if-eqz v3, :cond_10

    .line 305
    .line 306
    invoke-virtual {p0, v2}, Lׅ/ts;->Н(Ljava/util/List;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    const/4 v4, 0x0

    .line 314
    :goto_6
    if-ge v4, v3, :cond_10

    .line 315
    .line 316
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    check-cast v5, Lׅ/gw1;

    .line 321
    .line 322
    invoke-virtual {p0, v5}, Lׅ/ts;->В(Lׅ/gw1;)V

    .line 323
    .line 324
    .line 325
    add-int/lit8 v4, v4, 0x1

    .line 326
    .line 327
    goto :goto_6

    .line 328
    :cond_10
    :goto_7
    iput-boolean v1, p0, Lׅ/ts;->х:Z

    .line 329
    .line 330
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-eqz v1, :cond_11

    .line 335
    .line 336
    const-string v1, "FragmentManager"

    .line 337
    .line 338
    const-string v2, "SpecialEffectsController: Finished executing pending operations"

    .line 339
    .line 340
    invoke-static {v1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 341
    .line 342
    .line 343
    :cond_11
    monitor-exit v0

    .line 344
    return-void

    .line 345
    :goto_8
    monitor-exit v0

    .line 346
    throw v1
.end method
