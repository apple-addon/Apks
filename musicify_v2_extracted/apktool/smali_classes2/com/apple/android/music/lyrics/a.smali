.class public final Lcom/apple/android/music/lyrics/a;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/lyrics/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Lcom/apple/android/music/lyrics/a$a;",
        ">;"
    }
.end annotation


# instance fields
.field public d:Landroid/view/LayoutInflater;

.field public e:Lcom/apple/android/music/model/PlaybackItem;

.field public f:Lcom/apple/android/music/lyrics/b;

.field public g:[Ljava/lang/String;

.field public h:[Ljava/lang/String;


# virtual methods
.method public final d()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/lyrics/b;->LOADING:Lcom/apple/android/music/lyrics/b;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    sget-object v1, Lcom/apple/android/music/lyrics/b;->SUCCESS:Lcom/apple/android/music/lyrics/b;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/lyrics/a;->g:[Ljava/lang/String;

    .line 14
    .line 15
    array-length p0, p0

    .line 16
    add-int/2addr p0, v2

    .line 17
    return p0

    .line 18
    :cond_1
    return v2
.end method

.method public final f(I)I
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/lyrics/a;->f:Lcom/apple/android/music/lyrics/b;

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/lyrics/b;->LOADING:Lcom/apple/android/music/lyrics/b;

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    return p0

    .line 13
    :cond_1
    sget-object v1, Lcom/apple/android/music/lyrics/b;->SUCCESS:Lcom/apple/android/music/lyrics/b;

    .line 14
    .line 15
    if-ne v0, v1, :cond_3

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/lyrics/a;->d()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    const/4 v0, 0x1

    .line 22
    sub-int/2addr p0, v0

    .line 23
    if-ge p1, p0, :cond_2

    .line 24
    .line 25
    return v0

    .line 26
    :cond_2
    const/4 p0, 0x4

    .line 27
    return p0

    .line 28
    :cond_3
    const/4 p0, 0x3

    .line 29
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/lyrics/a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/android/music/lyrics/a;->f(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/lyrics/a;->e:Lcom/apple/android/music/model/PlaybackItem;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/apple/android/music/lyrics/a$a;->u:Landroidx/databinding/ViewDataBinding;

    .line 10
    .line 11
    const/16 v2, 0x5c

    .line 12
    .line 13
    if-eqz v0, :cond_6

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    if-eq v0, v3, :cond_2

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    if-eq v0, v3, :cond_1

    .line 20
    .line 21
    const/4 v3, 0x3

    .line 22
    if-eq v0, v3, :cond_7

    .line 23
    .line 24
    const/4 v3, 0x4

    .line 25
    if-ne v0, v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    new-instance p0, Lcom/apple/android/music/common/actionsheet/e;

    .line 31
    .line 32
    iget-object p2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {p0, p2, v1}, Lcom/apple/android/music/common/actionsheet/e;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 39
    .line 40
    .line 41
    const/16 p2, 0x5f

    .line 42
    .line 43
    invoke-virtual {p1, p2, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    new-instance v0, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v1, "Undefined view type: "

    .line 52
    .line 53
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p2}, Lcom/apple/android/music/lyrics/a;->f(I)I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :cond_1
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 72
    .line 73
    const/4 p2, 0x0

    .line 74
    invoke-virtual {p0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/lyrics/a;->g:[Ljava/lang/String;

    .line 79
    .line 80
    sub-int/2addr p2, v3

    .line 81
    aget-object v0, v0, p2

    .line 82
    .line 83
    iget-object p0, p0, Lcom/apple/android/music/lyrics/a;->h:[Ljava/lang/String;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    if-eqz p0, :cond_3

    .line 87
    .line 88
    aget-object p0, p0, p2

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    move-object p0, v1

    .line 92
    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    if-nez p2, :cond_5

    .line 97
    .line 98
    invoke-static {}, Lja/i0;->g()Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-nez p2, :cond_4

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    move-object v1, p0

    .line 106
    :cond_5
    :goto_1
    const/16 p0, 0x116

    .line 107
    .line 108
    invoke-virtual {p1, p0, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    const/16 p0, 0x1c4

    .line 112
    .line 113
    invoke-virtual {p1, p0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_6
    invoke-virtual {p1, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    :cond_7
    :goto_2
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/a;->d:Landroid/view/LayoutInflater;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p2, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-eq p2, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-eq p2, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    if-eq p2, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    if-eq p2, v1, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 21
    .line 22
    const v1, 0x7f0d041b

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v1, p1, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lq8/A9;

    .line 30
    .line 31
    new-instance p1, Lcom/apple/android/music/lyrics/a$a;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/apple/android/music/lyrics/a$a;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_1
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 38
    .line 39
    const v1, 0x7f0d0410

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v1, p1, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Lq8/e9;

    .line 47
    .line 48
    new-instance p1, Lcom/apple/android/music/lyrics/a$a;

    .line 49
    .line 50
    invoke-direct {p1, p0}, Lcom/apple/android/music/lyrics/a$a;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 51
    .line 52
    .line 53
    return-object p1

    .line 54
    :cond_2
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 55
    .line 56
    const v1, 0x7f0d07a8

    .line 57
    .line 58
    .line 59
    invoke-static {p0, v1, p1, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Lq8/Vf;

    .line 64
    .line 65
    new-instance p1, Lcom/apple/android/music/lyrics/a$a;

    .line 66
    .line 67
    invoke-direct {p1, p0}, Lcom/apple/android/music/lyrics/a$a;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 68
    .line 69
    .line 70
    return-object p1

    .line 71
    :cond_3
    sget p2, Lq8/c9;->c0:I

    .line 72
    .line 73
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 74
    .line 75
    const v1, 0x7f0d040f

    .line 76
    .line 77
    .line 78
    invoke-static {p0, v1, p1, v0, p2}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Lq8/c9;

    .line 83
    .line 84
    new-instance p1, Lcom/apple/android/music/lyrics/a$a;

    .line 85
    .line 86
    invoke-direct {p1, p0}, Lcom/apple/android/music/lyrics/a$a;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 87
    .line 88
    .line 89
    return-object p1

    .line 90
    :cond_4
    sget p2, Lq8/g9;->c0:I

    .line 91
    .line 92
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 93
    .line 94
    const v1, 0x7f0d0411

    .line 95
    .line 96
    .line 97
    invoke-static {p0, v1, p1, v0, p2}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Lq8/g9;

    .line 102
    .line 103
    new-instance p1, Lcom/apple/android/music/lyrics/a$a;

    .line 104
    .line 105
    invoke-direct {p1, p0}, Lcom/apple/android/music/lyrics/a$a;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 106
    .line 107
    .line 108
    return-object p1
.end method
