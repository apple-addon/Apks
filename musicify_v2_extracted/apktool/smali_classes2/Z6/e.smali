.class public final LZ6/e;
.super LZ6/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LZ6/a<",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;"
    }
.end annotation


# static fields
.field public static final p:Ljava/lang/Object;


# instance fields
.field public o:Lcom/apple/android/music/player/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZ6/e;->p:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/x;)V
    .locals 1

    .line 1
    sget-object v0, Lf8/c;->a:Lf8/c;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, v0}, LZ6/a;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/x;Landroidx/recyclerview/widget/m$e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/music/player/a;->g:Lcom/apple/android/music/player/a;

    .line 7
    .line 8
    iput-object p1, p0, LZ6/e;->o:Lcom/apple/android/music/player/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final f(I)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LT4/Y;->w(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iget-object p0, p0, LZ6/a;->f:Lcom/apple/android/music/common/x;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/x;->d(ILcom/apple/android/music/model/CollectionItemView;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final bridge synthetic l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    check-cast p1, LZ6/a$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LZ6/e;->y(LZ6/a$b;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m(Landroidx/recyclerview/widget/RecyclerView$D;ILjava/util/List;)V
    .locals 3

    .line 1
    check-cast p1, LZ6/a$b;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LT4/Y;->w(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    :cond_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, LZ6/e;->p:Ljava/lang/Object;

    .line 33
    .line 34
    if-eq v1, v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object p2, p1, LZ6/a$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 38
    .line 39
    iget-object p0, p0, LZ6/e;->o:Lcom/apple/android/music/player/a;

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/a;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/16 p3, 0xf0

    .line 50
    .line 51
    invoke-virtual {p2, p3, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    iget-object p0, p1, LZ6/a$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    :goto_0
    invoke-virtual {p0, p1, p2}, LZ6/e;->y(LZ6/a$b;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final y(LZ6/a$b;I)V
    .locals 8

    .line 1
    iget-object v0, p1, LZ6/a$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    const/16 v2, 0xd

    .line 6
    .line 7
    invoke-virtual {v0, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, LZ6/a$b;->u:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    const/16 v2, 0xdb

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p2}, LT4/Y;->w(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    iget-object v2, p0, LZ6/e;->o:Lcom/apple/android/music/player/a;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player/a;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/16 v3, 0xf0

    .line 36
    .line 37
    invoke-virtual {v0, v3, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, LZ6/a;->g:Lcom/apple/android/music/common/R0;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    iget-object v3, p0, LZ6/a;->h:Lq8/w0;

    .line 45
    .line 46
    iget v4, p0, LZ6/a;->i:I

    .line 47
    .line 48
    const/16 v5, 0x5c

    .line 49
    .line 50
    invoke-virtual {v0, v5, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isGroupedCollection()Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    iget-object v6, p1, LZ6/a$b;->v:Ljava/util/ArrayList;

    .line 58
    .line 59
    if-eqz v5, :cond_0

    .line 60
    .line 61
    instance-of v5, v1, Lcom/apple/android/music/model/PageModule;

    .line 62
    .line 63
    if-eqz v5, :cond_0

    .line 64
    .line 65
    move-object v5, v1

    .line 66
    check-cast v5, Lcom/apple/android/music/model/PageModule;

    .line 67
    .line 68
    invoke-virtual {v5}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    if-eqz v7, :cond_0

    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_1

    .line 87
    .line 88
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    check-cast v7, Lcom/apple/android/music/model/CollectionItemView;

    .line 93
    .line 94
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    :cond_1
    const/16 v5, 0x5f

    .line 110
    .line 111
    invoke-virtual {v0, v5, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    const/16 v5, 0x150

    .line 123
    .line 124
    invoke-virtual {v0, v5, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    const/4 v2, -0x1

    .line 128
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    const/16 v5, 0xaf

    .line 133
    .line 134
    invoke-virtual {v0, v5, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    const/16 v2, 0x2d

    .line 138
    .line 139
    invoke-virtual {v0, v2, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    const/16 v3, 0x126

    .line 147
    .line 148
    invoke-virtual {v0, v3, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    const/16 v2, 0x1a4

    .line 152
    .line 153
    const/4 v3, 0x0

    .line 154
    invoke-virtual {v0, v2, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    const/16 v2, 0x165

    .line 158
    .line 159
    invoke-virtual {v0, v2, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, p2, v1}, LZ6/a;->x(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_2
    new-instance p0, Ljava/lang/RuntimeException;

    .line 170
    .line 171
    const-string p1, "Dont let the view controller be null!"

    .line 172
    .line 173
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :cond_3
    :goto_1
    if-eqz v1, :cond_4

    .line 178
    .line 179
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 180
    .line 181
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    instance-of p1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;

    .line 186
    .line 187
    if-eqz p1, :cond_4

    .line 188
    .line 189
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    check-cast p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;

    .line 194
    .line 195
    instance-of p1, v1, Lcom/apple/android/music/model/ConnectPost;

    .line 196
    .line 197
    if-nez p1, :cond_4

    .line 198
    .line 199
    const/4 p1, 0x1

    .line 200
    iput-boolean p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;->f:Z

    .line 201
    .line 202
    :cond_4
    return-void
.end method
