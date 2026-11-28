.class public final LZ6/g;
.super LZ6/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LZ6/a<",
        "Ljava/util/List<",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;>;"
    }
.end annotation


# virtual methods
.method public final f(I)I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 5

    .line 1
    check-cast p1, LZ6/a$b;

    .line 2
    .line 3
    iget-object v0, p1, LZ6/a$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    const/16 v2, 0xd

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, LZ6/a$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    const/16 v2, 0xdb

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p2}, LT4/Y;->w(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    invoke-virtual {p0, p2, v3}, LZ6/a;->x(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p2, p0, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 46
    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    iget-object v2, p0, LZ6/a;->h:Lq8/w0;

    .line 50
    .line 51
    iget p0, p0, LZ6/a;->i:I

    .line 52
    .line 53
    const/16 v3, 0x55

    .line 54
    .line 55
    invoke-virtual {v0, v3, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_1

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 73
    .line 74
    iget-object v4, p1, LZ6/a$b;->v:Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    const/16 v1, 0x5f

    .line 85
    .line 86
    invoke-virtual {v0, v1, p2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const/16 p2, 0x150

    .line 98
    .line 99
    invoke-virtual {v0, p2, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    const/16 p1, 0x2d

    .line 103
    .line 104
    invoke-virtual {v0, p1, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    const/16 p1, 0x126

    .line 112
    .line 113
    invoke-virtual {v0, p1, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    const/16 p0, 0x1a4

    .line 117
    .line 118
    const/4 p1, 0x0

    .line 119
    invoke-virtual {v0, p0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_2
    new-instance p0, Ljava/lang/RuntimeException;

    .line 127
    .line 128
    const-string p1, "Dont let the view controller be null!"

    .line 129
    .line 130
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p0
.end method
