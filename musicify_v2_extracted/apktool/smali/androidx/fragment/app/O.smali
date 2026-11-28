.class public final Landroidx/fragment/app/O;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroidx/fragment/app/A;

.field public final b:Landroidx/fragment/app/Q;

.field public final c:Landroidx/fragment/app/o;

.field public d:Z

.field public e:I


# direct methods
.method public constructor <init>(Landroidx/fragment/app/A;Landroidx/fragment/app/Q;Landroidx/fragment/app/o;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/O;->d:Z

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Landroidx/fragment/app/O;->e:I

    .line 4
    iput-object p1, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 5
    iput-object p2, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 6
    iput-object p3, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/A;Landroidx/fragment/app/Q;Landroidx/fragment/app/o;Landroid/os/Bundle;)V
    .locals 2

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Landroidx/fragment/app/O;->d:Z

    const/4 v1, -0x1

    .line 22
    iput v1, p0, Landroidx/fragment/app/O;->e:I

    .line 23
    iput-object p1, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 24
    iput-object p2, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 25
    iput-object p3, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    const/4 p0, 0x0

    .line 26
    iput-object p0, p3, Landroidx/fragment/app/o;->mSavedViewState:Landroid/util/SparseArray;

    .line 27
    iput-object p0, p3, Landroidx/fragment/app/o;->mSavedViewRegistryState:Landroid/os/Bundle;

    .line 28
    iput v0, p3, Landroidx/fragment/app/o;->mBackStackNesting:I

    .line 29
    iput-boolean v0, p3, Landroidx/fragment/app/o;->mInLayout:Z

    .line 30
    iput-boolean v0, p3, Landroidx/fragment/app/o;->mAdded:Z

    .line 31
    iget-object p1, p3, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    if-eqz p1, :cond_0

    iget-object p1, p1, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, p0

    :goto_0
    iput-object p1, p3, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 32
    iput-object p0, p3, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 33
    iput-object p4, p3, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 34
    const-string p0, "arguments"

    invoke-virtual {p4, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    iput-object p0, p3, Landroidx/fragment/app/o;->mArguments:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/A;Landroidx/fragment/app/Q;Ljava/lang/ClassLoader;Landroidx/fragment/app/x;Landroid/os/Bundle;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Landroidx/fragment/app/O;->d:Z

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Landroidx/fragment/app/O;->e:I

    .line 10
    iput-object p1, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 11
    iput-object p2, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 12
    const-string p1, "state"

    invoke-virtual {p5, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/N;

    .line 13
    invoke-virtual {p1, p4, p3}, Landroidx/fragment/app/N;->a(Landroidx/fragment/app/x;Ljava/lang/ClassLoader;)Landroidx/fragment/app/o;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 14
    iput-object p5, p1, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 15
    const-string p0, "arguments"

    invoke-virtual {p5, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 16
    invoke-virtual {p0, p3}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 17
    :cond_0
    invoke-virtual {p1, p0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    const/4 p0, 0x2

    .line 18
    invoke-static {p0}, Landroidx/fragment/app/G;->M(I)Z

    move-result p0

    if-eqz p0, :cond_1

    .line 19
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    const/4 v0, -0x1

    .line 2
    iget-object v1, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 3
    .line 4
    iget-object v2, v1, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 5
    .line 6
    invoke-static {v2}, Landroidx/fragment/app/G;->F(Landroid/view/View;)Landroidx/fragment/app/o;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    iget v3, v1, Landroidx/fragment/app/o;->mContainerId:I

    .line 23
    .line 24
    sget-object v4, LW2/b;->a:LW2/b$b;

    .line 25
    .line 26
    new-instance v4, LW2/m;

    .line 27
    .line 28
    new-instance v5, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v6, "Attempting to nest fragment "

    .line 31
    .line 32
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v6, " within the view of parent fragment "

    .line 39
    .line 40
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, " via container with ID "

    .line 47
    .line 48
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, " without using parent\'s childFragmentManager"

    .line 52
    .line 53
    invoke-static {v3, v2, v5}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-direct {v4, v1, v2}, LW2/k;-><init>(Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v4}, LW2/b;->b(LW2/k;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v1}, LW2/b;->a(Landroidx/fragment/app/o;)LW2/b$b;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object p0, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    iget-object v2, v1, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 76
    .line 77
    if-nez v2, :cond_1

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    iget-object p0, p0, Landroidx/fragment/app/Q;->a:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    add-int/lit8 v4, v3, -0x1

    .line 87
    .line 88
    :goto_0
    if-ltz v4, :cond_3

    .line 89
    .line 90
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    check-cast v5, Landroidx/fragment/app/o;

    .line 95
    .line 96
    iget-object v6, v5, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 97
    .line 98
    if-ne v6, v2, :cond_2

    .line 99
    .line 100
    iget-object v5, v5, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 101
    .line 102
    if-eqz v5, :cond_2

    .line 103
    .line 104
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    add-int/lit8 v0, p0, 0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    add-int/2addr v4, v0

    .line 112
    goto :goto_0

    .line 113
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 114
    .line 115
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-ge v3, v4, :cond_4

    .line 120
    .line 121
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    check-cast v4, Landroidx/fragment/app/o;

    .line 126
    .line 127
    iget-object v5, v4, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 128
    .line 129
    if-ne v5, v2, :cond_3

    .line 130
    .line 131
    iget-object v4, v4, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 132
    .line 133
    if-eqz v4, :cond_3

    .line 134
    .line 135
    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    :cond_4
    :goto_1
    iget-object p0, v1, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 140
    .line 141
    iget-object v1, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 142
    .line 143
    invoke-virtual {p0, v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public final b()V
    .locals 7

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, " that does not belong to this FragmentManager!"

    .line 17
    .line 18
    const-string v4, " declared target fragment "

    .line 19
    .line 20
    const-string v5, "Fragment "

    .line 21
    .line 22
    iget-object v6, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v0, v0, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v6, v6, Landroidx/fragment/app/Q;->b:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {v6, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroidx/fragment/app/O;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v3, v1, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 39
    .line 40
    iget-object v3, v3, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 41
    .line 42
    iput-object v3, v1, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v2, v1, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 45
    .line 46
    move-object v2, v0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget-object v1, v1, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_2
    iget-object v0, v1, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    iget-object v2, v6, Landroidx/fragment/app/Q;->b:Ljava/util/HashMap;

    .line 82
    .line 83
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    move-object v2, v0

    .line 88
    check-cast v2, Landroidx/fragment/app/O;

    .line 89
    .line 90
    if-eqz v2, :cond_3

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    new-instance v0, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    iget-object v1, v1, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v0, v1, v3}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p0

    .line 116
    :cond_4
    :goto_0
    if-eqz v2, :cond_5

    .line 117
    .line 118
    invoke-virtual {v2}, Landroidx/fragment/app/O;->i()V

    .line 119
    .line 120
    .line 121
    :cond_5
    iget-object v0, v1, Landroidx/fragment/app/o;->mFragmentManager:Landroidx/fragment/app/G;

    .line 122
    .line 123
    iget-object v2, v0, Landroidx/fragment/app/G;->v:Landroidx/fragment/app/y;

    .line 124
    .line 125
    iput-object v2, v1, Landroidx/fragment/app/o;->mHost:Landroidx/fragment/app/y;

    .line 126
    .line 127
    iget-object v0, v0, Landroidx/fragment/app/G;->x:Landroidx/fragment/app/o;

    .line 128
    .line 129
    iput-object v0, v1, Landroidx/fragment/app/o;->mParentFragment:Landroidx/fragment/app/o;

    .line 130
    .line 131
    iget-object p0, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 132
    .line 133
    const/4 v0, 0x0

    .line 134
    invoke-virtual {p0, v1, v0}, Landroidx/fragment/app/A;->g(Landroidx/fragment/app/o;Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, Landroidx/fragment/app/o;->performAttach()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1, v0}, Landroidx/fragment/app/A;->b(Landroidx/fragment/app/o;Z)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method public final c()I
    .locals 13

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/fragment/app/o;->mFragmentManager:Landroidx/fragment/app/G;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget p0, v0, Landroidx/fragment/app/o;->mState:I

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    iget v1, p0, Landroidx/fragment/app/O;->e:I

    .line 11
    .line 12
    sget-object v2, Landroidx/fragment/app/O$b;->a:[I

    .line 13
    .line 14
    iget-object v3, v0, Landroidx/fragment/app/o;->mMaxState:Landroidx/lifecycle/u$b;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget v2, v2, v3

    .line 21
    .line 22
    const/4 v3, 0x5

    .line 23
    const/4 v4, 0x3

    .line 24
    const/4 v5, -0x1

    .line 25
    const/4 v6, 0x4

    .line 26
    const/4 v7, 0x2

    .line 27
    const/4 v8, 0x1

    .line 28
    if-eq v2, v8, :cond_4

    .line 29
    .line 30
    if-eq v2, v7, :cond_3

    .line 31
    .line 32
    if-eq v2, v4, :cond_2

    .line 33
    .line 34
    if-eq v2, v6, :cond_1

    .line 35
    .line 36
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v2, 0x0

    .line 42
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    :cond_4
    :goto_0
    iget-boolean v2, v0, Landroidx/fragment/app/o;->mFromLayout:Z

    .line 57
    .line 58
    if-eqz v2, :cond_7

    .line 59
    .line 60
    iget-boolean v2, v0, Landroidx/fragment/app/o;->mInLayout:Z

    .line 61
    .line 62
    if-eqz v2, :cond_5

    .line 63
    .line 64
    iget p0, p0, Landroidx/fragment/app/O;->e:I

    .line 65
    .line 66
    invoke-static {p0, v7}, Ljava/lang/Math;->max(II)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    iget-object p0, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 71
    .line 72
    if-eqz p0, :cond_7

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-nez p0, :cond_7

    .line 79
    .line 80
    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    goto :goto_1

    .line 85
    :cond_5
    iget p0, p0, Landroidx/fragment/app/O;->e:I

    .line 86
    .line 87
    if-ge p0, v6, :cond_6

    .line 88
    .line 89
    iget p0, v0, Landroidx/fragment/app/o;->mState:I

    .line 90
    .line 91
    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    goto :goto_1

    .line 96
    :cond_6
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    :cond_7
    :goto_1
    iget-boolean p0, v0, Landroidx/fragment/app/o;->mAdded:Z

    .line 101
    .line 102
    if-nez p0, :cond_8

    .line 103
    .line 104
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    :cond_8
    iget-object p0, v0, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 109
    .line 110
    const/4 v2, 0x0

    .line 111
    if-eqz p0, :cond_e

    .line 112
    .line 113
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-static {p0, v9}, Landroidx/fragment/app/d0;->f(Landroid/view/ViewGroup;Landroidx/fragment/app/G;)Landroidx/fragment/app/d0;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v0}, Landroidx/fragment/app/d0;->d(Landroidx/fragment/app/o;)Landroidx/fragment/app/d0$b;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    if-eqz v9, :cond_9

    .line 129
    .line 130
    iget-object v9, v9, Landroidx/fragment/app/d0$b;->b:Landroidx/fragment/app/d0$b$a;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_9
    move-object v9, v2

    .line 134
    :goto_2
    iget-object p0, p0, Landroidx/fragment/app/d0;->c:Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    :cond_a
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    if-eqz v10, :cond_b

    .line 145
    .line 146
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    move-object v11, v10

    .line 151
    check-cast v11, Landroidx/fragment/app/d0$b;

    .line 152
    .line 153
    iget-object v12, v11, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 154
    .line 155
    invoke-static {v12, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    if-eqz v12, :cond_a

    .line 160
    .line 161
    iget-boolean v11, v11, Landroidx/fragment/app/d0$b;->f:Z

    .line 162
    .line 163
    if-nez v11, :cond_a

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_b
    move-object v10, v2

    .line 167
    :goto_3
    check-cast v10, Landroidx/fragment/app/d0$b;

    .line 168
    .line 169
    if-eqz v10, :cond_c

    .line 170
    .line 171
    iget-object v2, v10, Landroidx/fragment/app/d0$b;->b:Landroidx/fragment/app/d0$b$a;

    .line 172
    .line 173
    :cond_c
    if-nez v9, :cond_d

    .line 174
    .line 175
    move p0, v5

    .line 176
    goto :goto_4

    .line 177
    :cond_d
    sget-object p0, Landroidx/fragment/app/d0$c;->a:[I

    .line 178
    .line 179
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    aget p0, p0, v10

    .line 184
    .line 185
    :goto_4
    if-eq p0, v5, :cond_e

    .line 186
    .line 187
    if-eq p0, v8, :cond_e

    .line 188
    .line 189
    move-object v2, v9

    .line 190
    :cond_e
    sget-object p0, Landroidx/fragment/app/d0$b$a;->ADDING:Landroidx/fragment/app/d0$b$a;

    .line 191
    .line 192
    if-ne v2, p0, :cond_f

    .line 193
    .line 194
    const/4 p0, 0x6

    .line 195
    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    goto :goto_5

    .line 200
    :cond_f
    sget-object p0, Landroidx/fragment/app/d0$b$a;->REMOVING:Landroidx/fragment/app/d0$b$a;

    .line 201
    .line 202
    if-ne v2, p0, :cond_10

    .line 203
    .line 204
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    goto :goto_5

    .line 209
    :cond_10
    iget-boolean p0, v0, Landroidx/fragment/app/o;->mRemoving:Z

    .line 210
    .line 211
    if-eqz p0, :cond_12

    .line 212
    .line 213
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isInBackStack()Z

    .line 214
    .line 215
    .line 216
    move-result p0

    .line 217
    if-eqz p0, :cond_11

    .line 218
    .line 219
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    goto :goto_5

    .line 224
    :cond_11
    invoke-static {v1, v5}, Ljava/lang/Math;->min(II)I

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    :cond_12
    :goto_5
    iget-boolean p0, v0, Landroidx/fragment/app/o;->mDeferStart:Z

    .line 229
    .line 230
    if-eqz p0, :cond_13

    .line 231
    .line 232
    iget p0, v0, Landroidx/fragment/app/o;->mState:I

    .line 233
    .line 234
    if-ge p0, v3, :cond_13

    .line 235
    .line 236
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    :cond_13
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    if-eqz p0, :cond_14

    .line 245
    .line 246
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    :cond_14
    return v1
.end method

.method public final d()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/fragment/app/o;->mFromLayout:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x3

    .line 9
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v2, v0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    const-string v4, "savedInstanceState"

    .line 24
    .line 25
    invoke-virtual {v2, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    move-object v2, v3

    .line 31
    :goto_0
    invoke-virtual {v0, v2}, Landroidx/fragment/app/o;->performGetLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    iget-object v5, v0, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 36
    .line 37
    if-eqz v5, :cond_3

    .line 38
    .line 39
    move-object v3, v5

    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_3
    iget v5, v0, Landroidx/fragment/app/o;->mContainerId:I

    .line 43
    .line 44
    if-eqz v5, :cond_7

    .line 45
    .line 46
    const/4 v3, -0x1

    .line 47
    if-eq v5, v3, :cond_6

    .line 48
    .line 49
    iget-object v3, v0, Landroidx/fragment/app/o;->mFragmentManager:Landroidx/fragment/app/G;

    .line 50
    .line 51
    iget-object v3, v3, Landroidx/fragment/app/G;->w:Landroidx/fragment/app/v;

    .line 52
    .line 53
    invoke-virtual {v3, v5}, Landroidx/fragment/app/v;->c(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Landroid/view/ViewGroup;

    .line 58
    .line 59
    if-nez v3, :cond_5

    .line 60
    .line 61
    iget-boolean v5, v0, Landroidx/fragment/app/o;->mRestored:Z

    .line 62
    .line 63
    if-eqz v5, :cond_4

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    :try_start_0
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iget v1, v0, Landroidx/fragment/app/o;->mContainerId:I

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    goto :goto_1

    .line 77
    :catch_0
    const-string p0, "unknown"

    .line 78
    .line 79
    :goto_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    new-instance v2, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    const-string v3, "No view found for id 0x"

    .line 84
    .line 85
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget v3, v0, Landroidx/fragment/app/o;->mContainerId:I

    .line 89
    .line 90
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v3, " ("

    .line 98
    .line 99
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string p0, ") for fragment "

    .line 106
    .line 107
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v1

    .line 121
    :cond_5
    instance-of v5, v3, Landroidx/fragment/app/FragmentContainerView;

    .line 122
    .line 123
    if-nez v5, :cond_7

    .line 124
    .line 125
    sget-object v5, LW2/b;->a:LW2/b$b;

    .line 126
    .line 127
    new-instance v5, LW2/l;

    .line 128
    .line 129
    new-instance v6, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    const-string v7, "Attempting to add fragment "

    .line 132
    .line 133
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v7, " to container "

    .line 140
    .line 141
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v7, " which is not a FragmentContainerView"

    .line 148
    .line 149
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    invoke-direct {v5, v0, v6}, LW2/k;-><init>(Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v5}, LW2/b;->b(LW2/k;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v0}, LW2/b;->a(Landroidx/fragment/app/o;)LW2/b$b;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 171
    .line 172
    const-string v1, "Cannot create fragment "

    .line 173
    .line 174
    const-string v2, " for a container view with no id"

    .line 175
    .line 176
    invoke-static {v1, v0, v2}, LA/b;->d(Ljava/lang/String;Landroidx/fragment/app/o;Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p0

    .line 184
    :cond_7
    :goto_2
    iput-object v3, v0, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 185
    .line 186
    invoke-virtual {v0, v4, v3, v2}, Landroidx/fragment/app/o;->performCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 187
    .line 188
    .line 189
    iget-object v4, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 190
    .line 191
    const/4 v5, 0x2

    .line 192
    if-eqz v4, :cond_d

    .line 193
    .line 194
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-eqz v1, :cond_8

    .line 199
    .line 200
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    :cond_8
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 204
    .line 205
    const/4 v4, 0x0

    .line 206
    invoke-virtual {v1, v4}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 207
    .line 208
    .line 209
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 210
    .line 211
    const v6, 0x7f0a03ff

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v6, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    if-eqz v3, :cond_9

    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/fragment/app/O;->a()V

    .line 220
    .line 221
    .line 222
    :cond_9
    iget-boolean v1, v0, Landroidx/fragment/app/o;->mHidden:Z

    .line 223
    .line 224
    if-eqz v1, :cond_a

    .line 225
    .line 226
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 227
    .line 228
    const/16 v3, 0x8

    .line 229
    .line 230
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 231
    .line 232
    .line 233
    :cond_a
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 234
    .line 235
    sget-object v3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 236
    .line 237
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_b

    .line 242
    .line 243
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 244
    .line 245
    invoke-static {v1}, Lx2/E$c;->b(Landroid/view/View;)V

    .line 246
    .line 247
    .line 248
    goto :goto_3

    .line 249
    :cond_b
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 250
    .line 251
    new-instance v3, Landroidx/fragment/app/O$a;

    .line 252
    .line 253
    invoke-direct {v3, v1}, Landroidx/fragment/app/O$a;-><init>(Landroid/view/View;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1, v3}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 257
    .line 258
    .line 259
    :goto_3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->performViewCreated()V

    .line 260
    .line 261
    .line 262
    iget-object p0, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 263
    .line 264
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 265
    .line 266
    invoke-virtual {p0, v0, v1, v2, v4}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;Z)V

    .line 267
    .line 268
    .line 269
    iget-object p0, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 270
    .line 271
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 272
    .line 273
    .line 274
    move-result p0

    .line 275
    iget-object v1, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 276
    .line 277
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->setPostOnViewCreatedAlpha(F)V

    .line 282
    .line 283
    .line 284
    iget-object v1, v0, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 285
    .line 286
    if-eqz v1, :cond_d

    .line 287
    .line 288
    if-nez p0, :cond_d

    .line 289
    .line 290
    iget-object p0, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 291
    .line 292
    invoke-virtual {p0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    if-eqz p0, :cond_c

    .line 297
    .line 298
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->setFocusedView(Landroid/view/View;)V

    .line 299
    .line 300
    .line 301
    invoke-static {v5}, Landroidx/fragment/app/G;->M(I)Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    if-eqz v1, :cond_c

    .line 306
    .line 307
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    :cond_c
    iget-object p0, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 314
    .line 315
    const/4 v1, 0x0

    .line 316
    invoke-virtual {p0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 317
    .line 318
    .line 319
    :cond_d
    iput v5, v0, Landroidx/fragment/app/o;->mState:I

    .line 320
    .line 321
    return-void
.end method

.method public final e()V
    .locals 10

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    iget-object v2, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-boolean v1, v2, Landroidx/fragment/app/o;->mRemoving:Z

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isInBackStack()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    move v1, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move v1, v4

    .line 28
    :goto_0
    const/4 v5, 0x0

    .line 29
    iget-object v6, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-boolean v7, v2, Landroidx/fragment/app/o;->mBeingSaved:Z

    .line 34
    .line 35
    if-nez v7, :cond_2

    .line 36
    .line 37
    iget-object v7, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v6, v7, v5}, Landroidx/fragment/app/Q;->i(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    :cond_2
    if-nez v1, :cond_7

    .line 43
    .line 44
    iget-object v7, v6, Landroidx/fragment/app/Q;->d:Landroidx/fragment/app/J;

    .line 45
    .line 46
    iget-object v8, v7, Landroidx/fragment/app/J;->a:Ljava/util/HashMap;

    .line 47
    .line 48
    iget-object v9, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v8, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-nez v8, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    iget-boolean v8, v7, Landroidx/fragment/app/J;->d:Z

    .line 58
    .line 59
    if-eqz v8, :cond_4

    .line 60
    .line 61
    iget-boolean v7, v7, Landroidx/fragment/app/J;->e:Z

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    :goto_1
    move v7, v3

    .line 65
    :goto_2
    if-eqz v7, :cond_5

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_5
    iget-object p0, v2, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 69
    .line 70
    if-eqz p0, :cond_6

    .line 71
    .line 72
    invoke-virtual {v6, p0}, Landroidx/fragment/app/Q;->b(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_6

    .line 77
    .line 78
    iget-boolean v0, p0, Landroidx/fragment/app/o;->mRetainInstance:Z

    .line 79
    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    iput-object p0, v2, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 83
    .line 84
    :cond_6
    iput v4, v2, Landroidx/fragment/app/o;->mState:I

    .line 85
    .line 86
    return-void

    .line 87
    :cond_7
    :goto_3
    iget-object v7, v2, Landroidx/fragment/app/o;->mHost:Landroidx/fragment/app/y;

    .line 88
    .line 89
    instance-of v8, v7, Landroidx/lifecycle/g0;

    .line 90
    .line 91
    if-eqz v8, :cond_8

    .line 92
    .line 93
    iget-object v3, v6, Landroidx/fragment/app/Q;->d:Landroidx/fragment/app/J;

    .line 94
    .line 95
    iget-boolean v3, v3, Landroidx/fragment/app/J;->e:Z

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_8
    iget-object v7, v7, Landroidx/fragment/app/y;->b:Landroidx/fragment/app/t;

    .line 99
    .line 100
    if-eqz v7, :cond_9

    .line 101
    .line 102
    invoke-virtual {v7}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    xor-int/2addr v3, v7

    .line 107
    :cond_9
    :goto_4
    if-eqz v1, :cond_a

    .line 108
    .line 109
    iget-boolean v1, v2, Landroidx/fragment/app/o;->mBeingSaved:Z

    .line 110
    .line 111
    if-eqz v1, :cond_b

    .line 112
    .line 113
    :cond_a
    if-eqz v3, :cond_d

    .line 114
    .line 115
    :cond_b
    iget-object v1, v6, Landroidx/fragment/app/Q;->d:Landroidx/fragment/app/J;

    .line 116
    .line 117
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_c

    .line 125
    .line 126
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    :cond_c
    iget-object v0, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v1, v0, v4}, Landroidx/fragment/app/J;->b(Ljava/lang/String;Z)V

    .line 132
    .line 133
    .line 134
    :cond_d
    invoke-virtual {v2}, Landroidx/fragment/app/o;->performDestroy()V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 138
    .line 139
    invoke-virtual {v0, v2, v4}, Landroidx/fragment/app/A;->d(Landroidx/fragment/app/o;Z)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v6}, Landroidx/fragment/app/Q;->d()Ljava/util/ArrayList;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    :cond_e
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_f

    .line 155
    .line 156
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Landroidx/fragment/app/O;

    .line 161
    .line 162
    if-eqz v1, :cond_e

    .line 163
    .line 164
    iget-object v3, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 165
    .line 166
    iget-object v1, v1, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 167
    .line 168
    iget-object v4, v1, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-eqz v3, :cond_e

    .line 175
    .line 176
    iput-object v2, v1, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 177
    .line 178
    iput-object v5, v1, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_f
    iget-object v0, v2, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 182
    .line 183
    if-eqz v0, :cond_10

    .line 184
    .line 185
    invoke-virtual {v6, v0}, Landroidx/fragment/app/Q;->b(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iput-object v0, v2, Landroidx/fragment/app/o;->mTarget:Landroidx/fragment/app/o;

    .line 190
    .line 191
    :cond_10
    invoke-virtual {v6, p0}, Landroidx/fragment/app/Q;->h(Landroidx/fragment/app/O;)V

    .line 192
    .line 193
    .line 194
    return-void
.end method

.method public final f()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, v1, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v2, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/o;->performDestroyView()V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, v1, v0}, Landroidx/fragment/app/A;->n(Landroidx/fragment/app/o;Z)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    iput-object p0, v1, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 35
    .line 36
    iput-object p0, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 37
    .line 38
    iput-object p0, v1, Landroidx/fragment/app/o;->mViewLifecycleOwner:Landroidx/fragment/app/Z;

    .line 39
    .line 40
    iget-object v2, v1, Landroidx/fragment/app/o;->mViewLifecycleOwnerLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 41
    .line 42
    invoke-virtual {v2, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-boolean v0, v1, Landroidx/fragment/app/o;->mInLayout:Z

    .line 46
    .line 47
    return-void
.end method

.method public final g()V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    iget-object v2, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {v2}, Landroidx/fragment/app/o;->performDetach()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v1, v2, v3}, Landroidx/fragment/app/A;->e(Landroidx/fragment/app/o;Z)V

    .line 20
    .line 21
    .line 22
    const/4 v1, -0x1

    .line 23
    iput v1, v2, Landroidx/fragment/app/o;->mState:I

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput-object v1, v2, Landroidx/fragment/app/o;->mHost:Landroidx/fragment/app/y;

    .line 27
    .line 28
    iput-object v1, v2, Landroidx/fragment/app/o;->mParentFragment:Landroidx/fragment/app/o;

    .line 29
    .line 30
    iput-object v1, v2, Landroidx/fragment/app/o;->mFragmentManager:Landroidx/fragment/app/G;

    .line 31
    .line 32
    iget-boolean v1, v2, Landroidx/fragment/app/o;->mRemoving:Z

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isInBackStack()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    iget-object p0, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 44
    .line 45
    iget-object p0, p0, Landroidx/fragment/app/Q;->d:Landroidx/fragment/app/J;

    .line 46
    .line 47
    iget-object v1, p0, Landroidx/fragment/app/J;->a:Ljava/util/HashMap;

    .line 48
    .line 49
    iget-object v3, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-boolean v1, p0, Landroidx/fragment/app/J;->d:Z

    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    iget-boolean p0, p0, Landroidx/fragment/app/J;->e:Z

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 66
    :goto_1
    if-eqz p0, :cond_5

    .line 67
    .line 68
    :goto_2
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-eqz p0, :cond_4

    .line 73
    .line 74
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    :cond_4
    invoke-virtual {v2}, Landroidx/fragment/app/o;->initState()V

    .line 78
    .line 79
    .line 80
    :cond_5
    return-void
.end method

.method public final h()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/fragment/app/o;->mFromLayout:Z

    .line 4
    .line 5
    if-eqz v1, :cond_3

    .line 6
    .line 7
    iget-boolean v1, v0, Landroidx/fragment/app/o;->mInLayout:Z

    .line 8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    iget-boolean v1, v0, Landroidx/fragment/app/o;->mPerformedCreateView:Z

    .line 12
    .line 13
    if-nez v1, :cond_3

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v1, v0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const-string v3, "savedInstanceState"

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v1, v2

    .line 38
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->performGetLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v0, v3, v2, v1}, Landroidx/fragment/app/o;->performCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 46
    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-virtual {v2, v3}, Landroid/view/View;->setSaveFromParentEnabled(Z)V

    .line 51
    .line 52
    .line 53
    iget-object v2, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 54
    .line 55
    const v4, 0x7f0a03ff

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v4, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-boolean v2, v0, Landroidx/fragment/app/o;->mHidden:Z

    .line 62
    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    iget-object v2, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 66
    .line 67
    const/16 v4, 0x8

    .line 68
    .line 69
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    :cond_2
    invoke-virtual {v0}, Landroidx/fragment/app/o;->performViewCreated()V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 76
    .line 77
    iget-object v2, v0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 78
    .line 79
    invoke-virtual {p0, v0, v2, v1, v3}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;Z)V

    .line 80
    .line 81
    .line 82
    const/4 p0, 0x2

    .line 83
    iput p0, v0, Landroidx/fragment/app/o;->mState:I

    .line 84
    .line 85
    :cond_3
    return-void
.end method

.method public final i()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/O;->d:Z

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    iget-object v2, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    const/4 v0, 0x1

    .line 19
    const/4 v3, 0x0

    .line 20
    :try_start_0
    iput-boolean v0, p0, Landroidx/fragment/app/O;->d:Z

    .line 21
    .line 22
    move v4, v3

    .line 23
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/O;->c()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    iget v6, v2, Landroidx/fragment/app/o;->mState:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    const/4 v7, 0x3

    .line 30
    iget-object v8, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 31
    .line 32
    if-eq v5, v6, :cond_13

    .line 33
    .line 34
    iget-object v4, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 35
    .line 36
    if-le v5, v6, :cond_a

    .line 37
    .line 38
    add-int/lit8 v6, v6, 0x1

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    const-string v8, "savedInstanceState"

    .line 42
    .line 43
    packed-switch v6, :pswitch_data_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :pswitch_0
    :try_start_1
    invoke-virtual {p0}, Landroidx/fragment/app/O;->k()V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :pswitch_1
    const/4 v4, 0x6

    .line 57
    iput v4, v2, Landroidx/fragment/app/o;->mState:I

    .line 58
    .line 59
    goto/16 :goto_2

    .line 60
    .line 61
    :pswitch_2
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_2

    .line 66
    .line 67
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-virtual {v2}, Landroidx/fragment/app/o;->performStart()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v2, v3}, Landroidx/fragment/app/A;->k(Landroidx/fragment/app/o;Z)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :pswitch_3
    iget-object v4, v2, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 79
    .line 80
    if-eqz v4, :cond_4

    .line 81
    .line 82
    iget-object v4, v2, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 83
    .line 84
    if-eqz v4, :cond_4

    .line 85
    .line 86
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-static {v4, v5}, Landroidx/fragment/app/d0;->f(Landroid/view/ViewGroup;Landroidx/fragment/app/G;)Landroidx/fragment/app/d0;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    iget-object v5, v2, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 95
    .line 96
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    sget-object v6, Landroidx/fragment/app/d0$b$b;->Companion:Landroidx/fragment/app/d0$b$b$a;

    .line 101
    .line 102
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    invoke-static {v5}, Landroidx/fragment/app/d0$b$b$a;->b(I)Landroidx/fragment/app/d0$b$b;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    const-string v6, "finalState"

    .line 113
    .line 114
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-eqz v6, :cond_3

    .line 122
    .line 123
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    :cond_3
    sget-object v6, Landroidx/fragment/app/d0$b$a;->ADDING:Landroidx/fragment/app/d0$b$a;

    .line 127
    .line 128
    invoke-virtual {v4, v5, v6, p0}, Landroidx/fragment/app/d0;->a(Landroidx/fragment/app/d0$b$b;Landroidx/fragment/app/d0$b$a;Landroidx/fragment/app/O;)V

    .line 129
    .line 130
    .line 131
    :cond_4
    const/4 v4, 0x4

    .line 132
    iput v4, v2, Landroidx/fragment/app/o;->mState:I

    .line 133
    .line 134
    goto/16 :goto_2

    .line 135
    .line 136
    :pswitch_4
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_5

    .line 141
    .line 142
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    :cond_5
    iget-object v6, v2, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 146
    .line 147
    if-eqz v6, :cond_6

    .line 148
    .line 149
    invoke-virtual {v6, v8}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    :cond_6
    invoke-virtual {v2, v5}, Landroidx/fragment/app/o;->performActivityCreated(Landroid/os/Bundle;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, v2, v5, v3}, Landroidx/fragment/app/A;->a(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_2

    .line 160
    .line 161
    :pswitch_5
    invoke-virtual {p0}, Landroidx/fragment/app/O;->h()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Landroidx/fragment/app/O;->d()V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_2

    .line 168
    .line 169
    :pswitch_6
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    if-eqz v6, :cond_7

    .line 174
    .line 175
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    :cond_7
    iget-object v6, v2, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 179
    .line 180
    if-eqz v6, :cond_8

    .line 181
    .line 182
    invoke-virtual {v6, v8}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    :cond_8
    iget-boolean v6, v2, Landroidx/fragment/app/o;->mIsCreated:Z

    .line 187
    .line 188
    if-nez v6, :cond_9

    .line 189
    .line 190
    invoke-virtual {v4, v3}, Landroidx/fragment/app/A;->h(Z)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2, v5}, Landroidx/fragment/app/o;->performCreate(Landroid/os/Bundle;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v4, v2, v5, v3}, Landroidx/fragment/app/A;->c(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_2

    .line 200
    .line 201
    :cond_9
    iput v0, v2, Landroidx/fragment/app/o;->mState:I

    .line 202
    .line 203
    invoke-virtual {v2}, Landroidx/fragment/app/o;->restoreChildFragmentState()V

    .line 204
    .line 205
    .line 206
    goto/16 :goto_2

    .line 207
    .line 208
    :pswitch_7
    invoke-virtual {p0}, Landroidx/fragment/app/O;->b()V

    .line 209
    .line 210
    .line 211
    goto/16 :goto_2

    .line 212
    .line 213
    :cond_a
    add-int/lit8 v6, v6, -0x1

    .line 214
    .line 215
    packed-switch v6, :pswitch_data_1

    .line 216
    .line 217
    .line 218
    goto/16 :goto_2

    .line 219
    .line 220
    :pswitch_8
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    if-eqz v5, :cond_b

    .line 225
    .line 226
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    :cond_b
    invoke-virtual {v2}, Landroidx/fragment/app/o;->performPause()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4, v2, v3}, Landroidx/fragment/app/A;->f(Landroidx/fragment/app/o;Z)V

    .line 233
    .line 234
    .line 235
    goto/16 :goto_2

    .line 236
    .line 237
    :pswitch_9
    const/4 v4, 0x5

    .line 238
    iput v4, v2, Landroidx/fragment/app/o;->mState:I

    .line 239
    .line 240
    goto/16 :goto_2

    .line 241
    .line 242
    :pswitch_a
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 243
    .line 244
    .line 245
    move-result v5

    .line 246
    if-eqz v5, :cond_c

    .line 247
    .line 248
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    :cond_c
    invoke-virtual {v2}, Landroidx/fragment/app/o;->performStop()V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v4, v2, v3}, Landroidx/fragment/app/A;->l(Landroidx/fragment/app/o;Z)V

    .line 255
    .line 256
    .line 257
    goto/16 :goto_2

    .line 258
    .line 259
    :pswitch_b
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    if-eqz v4, :cond_d

    .line 264
    .line 265
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    :cond_d
    iget-boolean v4, v2, Landroidx/fragment/app/o;->mBeingSaved:Z

    .line 269
    .line 270
    if-eqz v4, :cond_e

    .line 271
    .line 272
    iget-object v4, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 273
    .line 274
    invoke-virtual {p0}, Landroidx/fragment/app/O;->l()Landroid/os/Bundle;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    invoke-virtual {v8, v4, v5}, Landroidx/fragment/app/Q;->i(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 279
    .line 280
    .line 281
    goto :goto_1

    .line 282
    :cond_e
    iget-object v4, v2, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 283
    .line 284
    if-eqz v4, :cond_f

    .line 285
    .line 286
    iget-object v4, v2, Landroidx/fragment/app/o;->mSavedViewState:Landroid/util/SparseArray;

    .line 287
    .line 288
    if-nez v4, :cond_f

    .line 289
    .line 290
    invoke-virtual {p0}, Landroidx/fragment/app/O;->m()V

    .line 291
    .line 292
    .line 293
    :cond_f
    :goto_1
    iget-object v4, v2, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 294
    .line 295
    if-eqz v4, :cond_11

    .line 296
    .line 297
    iget-object v4, v2, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 298
    .line 299
    if-eqz v4, :cond_11

    .line 300
    .line 301
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    invoke-static {v4, v5}, Landroidx/fragment/app/d0;->f(Landroid/view/ViewGroup;Landroidx/fragment/app/G;)Landroidx/fragment/app/d0;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    .line 311
    .line 312
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 313
    .line 314
    .line 315
    move-result v5

    .line 316
    if-eqz v5, :cond_10

    .line 317
    .line 318
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    :cond_10
    sget-object v5, Landroidx/fragment/app/d0$b$b;->REMOVED:Landroidx/fragment/app/d0$b$b;

    .line 322
    .line 323
    sget-object v6, Landroidx/fragment/app/d0$b$a;->REMOVING:Landroidx/fragment/app/d0$b$a;

    .line 324
    .line 325
    invoke-virtual {v4, v5, v6, p0}, Landroidx/fragment/app/d0;->a(Landroidx/fragment/app/d0$b$b;Landroidx/fragment/app/d0$b$a;Landroidx/fragment/app/O;)V

    .line 326
    .line 327
    .line 328
    :cond_11
    iput v7, v2, Landroidx/fragment/app/o;->mState:I

    .line 329
    .line 330
    goto :goto_2

    .line 331
    :pswitch_c
    iput-boolean v3, v2, Landroidx/fragment/app/o;->mInLayout:Z

    .line 332
    .line 333
    iput v1, v2, Landroidx/fragment/app/o;->mState:I

    .line 334
    .line 335
    goto :goto_2

    .line 336
    :pswitch_d
    invoke-virtual {p0}, Landroidx/fragment/app/O;->f()V

    .line 337
    .line 338
    .line 339
    iput v0, v2, Landroidx/fragment/app/o;->mState:I

    .line 340
    .line 341
    goto :goto_2

    .line 342
    :pswitch_e
    iget-boolean v4, v2, Landroidx/fragment/app/o;->mBeingSaved:Z

    .line 343
    .line 344
    if-eqz v4, :cond_12

    .line 345
    .line 346
    iget-object v4, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 347
    .line 348
    iget-object v5, v8, Landroidx/fragment/app/Q;->c:Ljava/util/HashMap;

    .line 349
    .line 350
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    check-cast v4, Landroid/os/Bundle;

    .line 355
    .line 356
    if-nez v4, :cond_12

    .line 357
    .line 358
    iget-object v4, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 359
    .line 360
    invoke-virtual {p0}, Landroidx/fragment/app/O;->l()Landroid/os/Bundle;

    .line 361
    .line 362
    .line 363
    move-result-object v5

    .line 364
    invoke-virtual {v8, v4, v5}, Landroidx/fragment/app/Q;->i(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 365
    .line 366
    .line 367
    :cond_12
    invoke-virtual {p0}, Landroidx/fragment/app/O;->e()V

    .line 368
    .line 369
    .line 370
    goto :goto_2

    .line 371
    :pswitch_f
    invoke-virtual {p0}, Landroidx/fragment/app/O;->g()V

    .line 372
    .line 373
    .line 374
    :goto_2
    move v4, v0

    .line 375
    goto/16 :goto_0

    .line 376
    .line 377
    :cond_13
    if-nez v4, :cond_17

    .line 378
    .line 379
    const/4 v4, -0x1

    .line 380
    if-ne v6, v4, :cond_17

    .line 381
    .line 382
    iget-boolean v4, v2, Landroidx/fragment/app/o;->mRemoving:Z

    .line 383
    .line 384
    if-eqz v4, :cond_17

    .line 385
    .line 386
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isInBackStack()Z

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    if-nez v4, :cond_17

    .line 391
    .line 392
    iget-boolean v4, v2, Landroidx/fragment/app/o;->mBeingSaved:Z

    .line 393
    .line 394
    if-nez v4, :cond_17

    .line 395
    .line 396
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    if-eqz v4, :cond_14

    .line 401
    .line 402
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    :cond_14
    iget-object v4, v8, Landroidx/fragment/app/Q;->d:Landroidx/fragment/app/J;

    .line 406
    .line 407
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 408
    .line 409
    .line 410
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 411
    .line 412
    .line 413
    move-result v5

    .line 414
    if-eqz v5, :cond_15

    .line 415
    .line 416
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    :cond_15
    iget-object v5, v2, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 420
    .line 421
    invoke-virtual {v4, v5, v0}, Landroidx/fragment/app/J;->b(Ljava/lang/String;Z)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v8, p0}, Landroidx/fragment/app/Q;->h(Landroidx/fragment/app/O;)V

    .line 425
    .line 426
    .line 427
    invoke-static {v7}, Landroidx/fragment/app/G;->M(I)Z

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    if-eqz v4, :cond_16

    .line 432
    .line 433
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    :cond_16
    invoke-virtual {v2}, Landroidx/fragment/app/o;->initState()V

    .line 437
    .line 438
    .line 439
    :cond_17
    iget-boolean v4, v2, Landroidx/fragment/app/o;->mHiddenChanged:Z

    .line 440
    .line 441
    if-eqz v4, :cond_1d

    .line 442
    .line 443
    iget-object v4, v2, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 444
    .line 445
    if-eqz v4, :cond_1b

    .line 446
    .line 447
    iget-object v4, v2, Landroidx/fragment/app/o;->mContainer:Landroid/view/ViewGroup;

    .line 448
    .line 449
    if-eqz v4, :cond_1b

    .line 450
    .line 451
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    invoke-static {v4, v5}, Landroidx/fragment/app/d0;->f(Landroid/view/ViewGroup;Landroidx/fragment/app/G;)Landroidx/fragment/app/d0;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    iget-boolean v5, v2, Landroidx/fragment/app/o;->mHidden:Z

    .line 460
    .line 461
    if-eqz v5, :cond_19

    .line 462
    .line 463
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 464
    .line 465
    .line 466
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 467
    .line 468
    .line 469
    move-result v1

    .line 470
    if-eqz v1, :cond_18

    .line 471
    .line 472
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    :cond_18
    sget-object v1, Landroidx/fragment/app/d0$b$b;->GONE:Landroidx/fragment/app/d0$b$b;

    .line 476
    .line 477
    sget-object v5, Landroidx/fragment/app/d0$b$a;->NONE:Landroidx/fragment/app/d0$b$a;

    .line 478
    .line 479
    invoke-virtual {v4, v1, v5, p0}, Landroidx/fragment/app/d0;->a(Landroidx/fragment/app/d0$b$b;Landroidx/fragment/app/d0$b$a;Landroidx/fragment/app/O;)V

    .line 480
    .line 481
    .line 482
    goto :goto_3

    .line 483
    :cond_19
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 484
    .line 485
    .line 486
    invoke-static {v1}, Landroidx/fragment/app/G;->M(I)Z

    .line 487
    .line 488
    .line 489
    move-result v1

    .line 490
    if-eqz v1, :cond_1a

    .line 491
    .line 492
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    :cond_1a
    sget-object v1, Landroidx/fragment/app/d0$b$b;->VISIBLE:Landroidx/fragment/app/d0$b$b;

    .line 496
    .line 497
    sget-object v5, Landroidx/fragment/app/d0$b$a;->NONE:Landroidx/fragment/app/d0$b$a;

    .line 498
    .line 499
    invoke-virtual {v4, v1, v5, p0}, Landroidx/fragment/app/d0;->a(Landroidx/fragment/app/d0$b$b;Landroidx/fragment/app/d0$b$a;Landroidx/fragment/app/O;)V

    .line 500
    .line 501
    .line 502
    :cond_1b
    :goto_3
    iget-object v1, v2, Landroidx/fragment/app/o;->mFragmentManager:Landroidx/fragment/app/G;

    .line 503
    .line 504
    if-eqz v1, :cond_1c

    .line 505
    .line 506
    iget-boolean v4, v2, Landroidx/fragment/app/o;->mAdded:Z

    .line 507
    .line 508
    if-eqz v4, :cond_1c

    .line 509
    .line 510
    invoke-static {v2}, Landroidx/fragment/app/G;->N(Landroidx/fragment/app/o;)Z

    .line 511
    .line 512
    .line 513
    move-result v4

    .line 514
    if-eqz v4, :cond_1c

    .line 515
    .line 516
    iput-boolean v0, v1, Landroidx/fragment/app/G;->F:Z

    .line 517
    .line 518
    :cond_1c
    iput-boolean v3, v2, Landroidx/fragment/app/o;->mHiddenChanged:Z

    .line 519
    .line 520
    iget-boolean v0, v2, Landroidx/fragment/app/o;->mHidden:Z

    .line 521
    .line 522
    invoke-virtual {v2, v0}, Landroidx/fragment/app/o;->onHiddenChanged(Z)V

    .line 523
    .line 524
    .line 525
    iget-object v0, v2, Landroidx/fragment/app/o;->mChildFragmentManager:Landroidx/fragment/app/G;

    .line 526
    .line 527
    invoke-virtual {v0}, Landroidx/fragment/app/G;->o()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 528
    .line 529
    .line 530
    :cond_1d
    iput-boolean v3, p0, Landroidx/fragment/app/O;->d:Z

    .line 531
    .line 532
    return-void

    .line 533
    :goto_4
    iput-boolean v3, p0, Landroidx/fragment/app/O;->d:Z

    .line 534
    .line 535
    throw v0

    .line 536
    nop

    .line 537
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    :pswitch_data_1
    .packed-switch -0x1
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method

.method public final j(Ljava/lang/ClassLoader;)V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 12
    .line 13
    const-string v0, "savedInstanceState"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 22
    .line 23
    new-instance v1, Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object p1, p0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 32
    .line 33
    const-string v0, "viewState"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Landroidx/fragment/app/o;->mSavedViewState:Landroid/util/SparseArray;

    .line 40
    .line 41
    iget-object p1, p0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 42
    .line 43
    const-string v0, "viewRegistryState"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Landroidx/fragment/app/o;->mSavedViewRegistryState:Landroid/os/Bundle;

    .line 50
    .line 51
    iget-object p1, p0, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 52
    .line 53
    const-string v0, "state"

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroidx/fragment/app/N;

    .line 60
    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    iget-object v0, p1, Landroidx/fragment/app/N;->x:Ljava/lang/String;

    .line 64
    .line 65
    iput-object v0, p0, Landroidx/fragment/app/o;->mTargetWho:Ljava/lang/String;

    .line 66
    .line 67
    iget v0, p1, Landroidx/fragment/app/N;->y:I

    .line 68
    .line 69
    iput v0, p0, Landroidx/fragment/app/o;->mTargetRequestCode:I

    .line 70
    .line 71
    iget-object v0, p0, Landroidx/fragment/app/o;->mSavedUserVisibleHint:Ljava/lang/Boolean;

    .line 72
    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    iput-boolean p1, p0, Landroidx/fragment/app/o;->mUserVisibleHint:Z

    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    iput-object p1, p0, Landroidx/fragment/app/o;->mSavedUserVisibleHint:Ljava/lang/Boolean;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    iget-boolean p1, p1, Landroidx/fragment/app/N;->H:Z

    .line 86
    .line 87
    iput-boolean p1, p0, Landroidx/fragment/app/o;->mUserVisibleHint:Z

    .line 88
    .line 89
    :cond_3
    :goto_0
    iget-boolean p1, p0, Landroidx/fragment/app/o;->mUserVisibleHint:Z

    .line 90
    .line 91
    if-nez p1, :cond_4

    .line 92
    .line 93
    const/4 p1, 0x1

    .line 94
    iput-boolean p1, p0, Landroidx/fragment/app/o;->mDeferStart:Z

    .line 95
    .line 96
    :cond_4
    :goto_1
    return-void
.end method

.method public final k()V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getFocusedView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v2, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 20
    .line 21
    if-ne v0, v2, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :goto_0
    if-eqz v2, :cond_3

    .line 29
    .line 30
    iget-object v3, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 31
    .line 32
    if-ne v2, v3, :cond_2

    .line 33
    .line 34
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    invoke-static {v2}, Landroidx/fragment/app/G;->M(I)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    iget-object v0, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    :goto_2
    const/4 v0, 0x0

    .line 66
    invoke-virtual {v1, v0}, Landroidx/fragment/app/o;->setFocusedView(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Landroidx/fragment/app/o;->performResume()V

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    invoke-virtual {v2, v1, v3}, Landroidx/fragment/app/A;->i(Landroidx/fragment/app/o;Z)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Landroidx/fragment/app/O;->b:Landroidx/fragment/app/Q;

    .line 79
    .line 80
    iget-object v2, v1, Landroidx/fragment/app/o;->mWho:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p0, v2, v0}, Landroidx/fragment/app/Q;->i(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 83
    .line 84
    .line 85
    iput-object v0, v1, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 86
    .line 87
    iput-object v0, v1, Landroidx/fragment/app/o;->mSavedViewState:Landroid/util/SparseArray;

    .line 88
    .line 89
    iput-object v0, v1, Landroidx/fragment/app/o;->mSavedViewRegistryState:Landroid/os/Bundle;

    .line 90
    .line 91
    return-void
.end method

.method public final l()Landroid/os/Bundle;
    .locals 5

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    iget v2, v1, Landroidx/fragment/app/o;->mState:I

    .line 9
    .line 10
    const/4 v3, -0x1

    .line 11
    if-ne v2, v3, :cond_0

    .line 12
    .line 13
    iget-object v2, v1, Landroidx/fragment/app/o;->mSavedFragmentState:Landroid/os/Bundle;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    new-instance v2, Landroidx/fragment/app/N;

    .line 21
    .line 22
    invoke-direct {v2, v1}, Landroidx/fragment/app/N;-><init>(Landroidx/fragment/app/o;)V

    .line 23
    .line 24
    .line 25
    const-string v4, "state"

    .line 26
    .line 27
    invoke-virtual {v0, v4, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 28
    .line 29
    .line 30
    iget v2, v1, Landroidx/fragment/app/o;->mState:I

    .line 31
    .line 32
    if-le v2, v3, :cond_6

    .line 33
    .line 34
    new-instance v2, Landroid/os/Bundle;

    .line 35
    .line 36
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->performSaveInstanceState(Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_1

    .line 47
    .line 48
    const-string v3, "savedInstanceState"

    .line 49
    .line 50
    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v3, p0, Landroidx/fragment/app/O;->a:Landroidx/fragment/app/A;

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-virtual {v3, v1, v2, v4}, Landroidx/fragment/app/A;->j(Landroidx/fragment/app/o;Landroid/os/Bundle;Z)V

    .line 57
    .line 58
    .line 59
    new-instance v2, Landroid/os/Bundle;

    .line 60
    .line 61
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-object v3, v1, Landroidx/fragment/app/o;->mSavedStateRegistryController:Lk5/d;

    .line 65
    .line 66
    invoke-virtual {v3, v2}, Lk5/d;->b(Landroid/os/Bundle;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-nez v3, :cond_2

    .line 74
    .line 75
    const-string v3, "registryState"

    .line 76
    .line 77
    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    iget-object v2, v1, Landroidx/fragment/app/o;->mChildFragmentManager:Landroidx/fragment/app/G;

    .line 81
    .line 82
    invoke-virtual {v2}, Landroidx/fragment/app/G;->c0()Landroid/os/Bundle;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-nez v3, :cond_3

    .line 91
    .line 92
    const-string v3, "childFragmentManager"

    .line 93
    .line 94
    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    iget-object v2, v1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 98
    .line 99
    if-eqz v2, :cond_4

    .line 100
    .line 101
    invoke-virtual {p0}, Landroidx/fragment/app/O;->m()V

    .line 102
    .line 103
    .line 104
    :cond_4
    iget-object p0, v1, Landroidx/fragment/app/o;->mSavedViewState:Landroid/util/SparseArray;

    .line 105
    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    const-string v2, "viewState"

    .line 109
    .line 110
    invoke-virtual {v0, v2, p0}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 111
    .line 112
    .line 113
    :cond_5
    iget-object p0, v1, Landroidx/fragment/app/o;->mSavedViewRegistryState:Landroid/os/Bundle;

    .line 114
    .line 115
    if-eqz p0, :cond_6

    .line 116
    .line 117
    const-string v2, "viewRegistryState"

    .line 118
    .line 119
    invoke-virtual {v0, v2, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 120
    .line 121
    .line 122
    :cond_6
    iget-object p0, v1, Landroidx/fragment/app/o;->mArguments:Landroid/os/Bundle;

    .line 123
    .line 124
    if-eqz p0, :cond_7

    .line 125
    .line 126
    const-string v1, "arguments"

    .line 127
    .line 128
    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 129
    .line 130
    .line 131
    :cond_7
    return-object v0
.end method

.method public final m()V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 19
    .line 20
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    :cond_1
    new-instance v0, Landroid/util/SparseArray;

    .line 24
    .line 25
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-lez v1, :cond_2

    .line 38
    .line 39
    iput-object v0, p0, Landroidx/fragment/app/o;->mSavedViewState:Landroid/util/SparseArray;

    .line 40
    .line 41
    :cond_2
    new-instance v0, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Landroidx/fragment/app/o;->mViewLifecycleOwner:Landroidx/fragment/app/Z;

    .line 47
    .line 48
    iget-object v1, v1, Landroidx/fragment/app/Z;->f:Lk5/d;

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Lk5/d;->b(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_3

    .line 58
    .line 59
    iput-object v0, p0, Landroidx/fragment/app/o;->mSavedViewRegistryState:Landroid/os/Bundle;

    .line 60
    .line 61
    :cond_3
    :goto_0
    return-void
.end method
