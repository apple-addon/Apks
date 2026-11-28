.class public final Luf/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/appcompat/view/menu/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Luf/h$a;
    }
.end annotation


# instance fields
.field public a:Luf/g;

.field public b:Z

.field public c:I


# virtual methods
.method public final c(Landroidx/appcompat/view/menu/f;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(Landroidx/appcompat/view/menu/h;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final f(Landroid/os/Parcelable;)V
    .locals 7

    .line 1
    instance-of v0, p1, Luf/h$a;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    iget-object v0, p0, Luf/h;->a:Luf/g;

    .line 6
    .line 7
    check-cast p1, Luf/h$a;

    .line 8
    .line 9
    iget v1, p1, Luf/h$a;->a:I

    .line 10
    .line 11
    iget-object v2, v0, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 12
    .line 13
    iget-object v2, v2, Landroidx/appcompat/view/menu/f;->f:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    move v4, v3

    .line 21
    :goto_0
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    iget-object v5, v0, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 24
    .line 25
    invoke-virtual {v5, v4}, Landroidx/appcompat/view/menu/f;->getItem(I)Landroid/view/MenuItem;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-interface {v5}, Landroid/view/MenuItem;->getItemId()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-ne v1, v6, :cond_0

    .line 34
    .line 35
    iput v1, v0, Luf/g;->g:I

    .line 36
    .line 37
    iput v4, v0, Luf/g;->h:I

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-interface {v5, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    :goto_1
    iget-object v0, p0, Luf/h;->a:Luf/g;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object p1, p1, Luf/h$a;->b:Lrf/o;

    .line 54
    .line 55
    new-instance v1, Landroid/util/SparseArray;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-direct {v1, v2}, Landroid/util/SparseArray;-><init>(I)V

    .line 62
    .line 63
    .line 64
    move v2, v3

    .line 65
    :goto_2
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-ge v2, v4, :cond_3

    .line 70
    .line 71
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, LZe/b$a;

    .line 80
    .line 81
    if-eqz v5, :cond_2

    .line 82
    .line 83
    new-instance v6, LZe/a;

    .line 84
    .line 85
    invoke-direct {v6, v0, v5}, LZe/a;-><init>(Landroid/content/Context;LZe/b$a;)V

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_2
    const/4 v6, 0x0

    .line 90
    :goto_3
    invoke-virtual {v1, v4, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    iget-object p0, p0, Luf/h;->a:Luf/g;

    .line 97
    .line 98
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    move p1, v3

    .line 102
    :goto_4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iget-object v2, p0, Luf/g;->U:Landroid/util/SparseArray;

    .line 107
    .line 108
    if-ge p1, v0, :cond_5

    .line 109
    .line 110
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-gez v4, :cond_4

    .line 119
    .line 120
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, LZe/a;

    .line 125
    .line 126
    invoke-virtual {v2, v0, v4}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :cond_4
    add-int/lit8 p1, p1, 0x1

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_5
    iget-object p0, p0, Luf/g;->f:[Luf/d;

    .line 133
    .line 134
    if-eqz p0, :cond_7

    .line 135
    .line 136
    array-length p1, p0

    .line 137
    :goto_5
    if-ge v3, p1, :cond_7

    .line 138
    .line 139
    aget-object v0, p0, v3

    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    check-cast v1, LZe/a;

    .line 150
    .line 151
    if-eqz v1, :cond_6

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Luf/d;->setBadge(LZe/a;)V

    .line 154
    .line 155
    .line 156
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_7
    return-void
.end method

.method public final g(Landroidx/appcompat/view/menu/m;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getId()I
    .locals 0

    .line 1
    iget p0, p0, Luf/h;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final h()Landroid/os/Parcelable;
    .locals 5

    .line 1
    new-instance v0, Luf/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, Luf/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Luf/h;->a:Luf/g;

    .line 7
    .line 8
    invoke-virtual {v1}, Luf/g;->getSelectedItemId()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, v0, Luf/h$a;->a:I

    .line 13
    .line 14
    iget-object p0, p0, Luf/h;->a:Luf/g;

    .line 15
    .line 16
    invoke-virtual {p0}, Luf/g;->getBadgeDrawables()Landroid/util/SparseArray;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    new-instance v1, Lrf/o;

    .line 21
    .line 22
    invoke-direct {v1}, Lrf/o;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-ge v2, v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-virtual {p0, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    check-cast v4, LZe/a;

    .line 41
    .line 42
    if-eqz v4, :cond_0

    .line 43
    .line 44
    iget-object v4, v4, LZe/a;->e:LZe/b;

    .line 45
    .line 46
    iget-object v4, v4, LZe/b;->a:LZe/b$a;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    const/4 v4, 0x0

    .line 50
    :goto_1
    invoke-virtual {v1, v3, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v2, v2, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iput-object v1, v0, Luf/h$a;->b:Lrf/o;

    .line 57
    .line 58
    return-object v0
.end method

.method public final i(Landroidx/appcompat/view/menu/h;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j(Z)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Luf/h;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Luf/h;->a:Luf/g;

    .line 10
    .line 11
    invoke-virtual {p0}, Luf/g;->b()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    iget-object p0, p0, Luf/h;->a:Luf/g;

    .line 16
    .line 17
    iget-object p1, p0, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 18
    .line 19
    if-eqz p1, :cond_9

    .line 20
    .line 21
    iget-object v0, p0, Luf/g;->f:[Luf/d;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_2
    iget-object p1, p1, Landroidx/appcompat/view/menu/f;->f:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iget-object v0, p0, Luf/g;->f:[Luf/d;

    .line 34
    .line 35
    array-length v0, v0

    .line 36
    if-eq p1, v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Luf/g;->b()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    iget v0, p0, Luf/g;->g:I

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    move v2, v1

    .line 46
    :goto_0
    if-ge v2, p1, :cond_5

    .line 47
    .line 48
    iget-object v3, p0, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 49
    .line 50
    invoke-virtual {v3, v2}, Landroidx/appcompat/view/menu/f;->getItem(I)Landroid/view/MenuItem;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-interface {v3}, Landroid/view/MenuItem;->isChecked()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    invoke-interface {v3}, Landroid/view/MenuItem;->getItemId()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    iput v3, p0, Luf/g;->g:I

    .line 65
    .line 66
    iput v2, p0, Luf/g;->h:I

    .line 67
    .line 68
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_5
    iget v2, p0, Luf/g;->g:I

    .line 72
    .line 73
    if-eq v0, v2, :cond_6

    .line 74
    .line 75
    iget-object v0, p0, Luf/g;->a:Lv5/b;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    invoke-static {p0, v0}, Lv5/t;->a(Landroid/view/ViewGroup;Lv5/p;)V

    .line 80
    .line 81
    .line 82
    :cond_6
    iget v0, p0, Luf/g;->e:I

    .line 83
    .line 84
    iget-object v2, p0, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 85
    .line 86
    invoke-virtual {v2}, Landroidx/appcompat/view/menu/f;->l()Ljava/util/ArrayList;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    const/4 v3, -0x1

    .line 95
    const/4 v4, 0x1

    .line 96
    if-ne v0, v3, :cond_7

    .line 97
    .line 98
    const/4 v0, 0x3

    .line 99
    if-le v2, v0, :cond_8

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_7
    if-nez v0, :cond_8

    .line 103
    .line 104
    :goto_1
    move v0, v4

    .line 105
    goto :goto_2

    .line 106
    :cond_8
    move v0, v1

    .line 107
    :goto_2
    move v2, v1

    .line 108
    :goto_3
    if-ge v2, p1, :cond_9

    .line 109
    .line 110
    iget-object v3, p0, Luf/g;->i0:Luf/h;

    .line 111
    .line 112
    iput-boolean v4, v3, Luf/h;->b:Z

    .line 113
    .line 114
    iget-object v3, p0, Luf/g;->f:[Luf/d;

    .line 115
    .line 116
    aget-object v3, v3, v2

    .line 117
    .line 118
    iget v5, p0, Luf/g;->e:I

    .line 119
    .line 120
    invoke-virtual {v3, v5}, Luf/d;->setLabelVisibilityMode(I)V

    .line 121
    .line 122
    .line 123
    iget-object v3, p0, Luf/g;->f:[Luf/d;

    .line 124
    .line 125
    aget-object v3, v3, v2

    .line 126
    .line 127
    invoke-virtual {v3, v0}, Luf/d;->setShifting(Z)V

    .line 128
    .line 129
    .line 130
    iget-object v3, p0, Luf/g;->f:[Luf/d;

    .line 131
    .line 132
    aget-object v3, v3, v2

    .line 133
    .line 134
    iget-object v5, p0, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 135
    .line 136
    invoke-virtual {v5, v2}, Landroidx/appcompat/view/menu/f;->getItem(I)Landroid/view/MenuItem;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    check-cast v5, Landroidx/appcompat/view/menu/h;

    .line 141
    .line 142
    invoke-virtual {v3, v5}, Luf/d;->c(Landroidx/appcompat/view/menu/h;)V

    .line 143
    .line 144
    .line 145
    iget-object v3, p0, Luf/g;->i0:Luf/h;

    .line 146
    .line 147
    iput-boolean v1, v3, Luf/h;->b:Z

    .line 148
    .line 149
    add-int/lit8 v2, v2, 0x1

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_9
    :goto_4
    return-void
.end method

.method public final k()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final l(Landroid/content/Context;Landroidx/appcompat/view/menu/f;)V
    .locals 0

    .line 1
    iget-object p0, p0, Luf/h;->a:Luf/g;

    .line 2
    .line 3
    iput-object p2, p0, Luf/g;->j0:Landroidx/appcompat/view/menu/f;

    .line 4
    .line 5
    return-void
.end method
