.class public final Lf9/c;
.super Lf9/f;
.source "MusicApp"


# instance fields
.field public final i0:Z

.field public final j0:I

.field public k0:I

.field public l0:I

.field public final m0:Ljava/util/ArrayList;

.field public n0:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public final o0:Ljava/util/ArrayList;

.field public final p0:Ljava/util/ArrayList;


# direct methods
.method public varargs constructor <init>(Landroid/content/Context;ZLjava/lang/String;I[Lcom/apple/android/medialibrary/results/l;)V
    .locals 9

    const/4 v0, 0x0

    .line 1
    aget-object v3, p5, v0

    const/4 v6, 0x0

    const/4 v5, 0x1

    move-object v1, p0

    move-object v2, p1

    move v4, p2

    move-object v7, p3

    move v8, p4

    .line 2
    invoke-direct/range {v1 .. v8}, Lf9/f;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZZLjava/lang/String;I)V

    .line 3
    iput-boolean v5, v1, Lf9/c;->i0:Z

    .line 4
    iput-object v2, v1, Lf9/b;->h:Landroid/content/Context;

    .line 5
    aget-object p0, p5, v0

    .line 6
    array-length p1, p5

    move p2, v0

    :goto_0
    const/4 p3, 0x1

    if-ge p2, p1, :cond_3

    aget-object p4, p5, p2

    if-eqz p4, :cond_1

    .line 7
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->h()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_1

    .line 8
    :cond_0
    iget p0, v1, Lf9/c;->l0:I

    add-int/2addr p0, p3

    iput p0, v1, Lf9/c;->l0:I

    move-object p0, p4

    goto :goto_2

    :cond_1
    :goto_1
    if-eqz p4, :cond_2

    .line 9
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->release()V

    :cond_2
    :goto_2
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_3
    if-eqz p0, :cond_4

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result p1

    if-lez p1, :cond_4

    move p1, p3

    goto :goto_3

    :cond_4
    move p1, v0

    :goto_3
    if-eqz v4, :cond_5

    if-eqz p1, :cond_5

    move p1, p3

    goto :goto_4

    :cond_5
    move p1, v0

    .line 11
    :goto_4
    iput p1, v1, Lf9/b;->W:I

    .line 12
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, v1, Lf9/c;->o0:Ljava/util/ArrayList;

    .line 13
    iget p2, v1, Lf9/c;->l0:I

    const/4 p4, 0x0

    if-le p2, p3, :cond_8

    .line 14
    aget-object p0, p5, v0

    .line 15
    iget-object p1, v1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p1, :cond_6

    if-eq p1, p0, :cond_6

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 17
    :cond_6
    iput-object p0, v1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p0, :cond_7

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result p0

    iput p0, v1, Lf9/b;->j:I

    goto :goto_5

    .line 19
    :cond_7
    iput v0, v1, Lf9/b;->j:I

    .line 20
    iput-object p4, v1, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    :goto_5
    invoke-virtual {v1, p5}, Lf9/c;->v([Lcom/apple/android/medialibrary/results/l;)Ljava/util/ArrayList;

    move-result-object p0

    iput-object p0, v1, Lf9/c;->m0:Ljava/util/ArrayList;

    goto :goto_7

    .line 22
    :cond_8
    iget-object p2, v1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p2, :cond_9

    if-eq p2, p0, :cond_9

    .line 23
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 24
    :cond_9
    iput-object p0, v1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p0, :cond_a

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result p0

    iput p0, v1, Lf9/b;->j:I

    goto :goto_6

    .line 26
    :cond_a
    iput v0, v1, Lf9/b;->j:I

    .line 27
    iput-object p4, v1, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 28
    :goto_6
    invoke-virtual {v1, p5}, Lf9/c;->v([Lcom/apple/android/medialibrary/results/l;)Ljava/util/ArrayList;

    move-result-object p0

    iput-object p0, v1, Lf9/c;->m0:Ljava/util/ArrayList;

    .line 29
    iget-object p0, v1, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    :goto_7
    iget p0, v1, Lf9/c;->k0:I

    iget p1, v1, Lf9/b;->W:I

    add-int/2addr p0, p1

    iput p0, v1, Lf9/c;->j0:I

    return-void
.end method

.method public varargs constructor <init>(Landroid/content/Context;ZLjava/lang/String;I[Ljava/util/List;)V
    .locals 9

    const/4 v0, 0x0

    .line 31
    aget-object v3, p5, v0

    const/4 v6, 0x0

    const/4 v5, 0x1

    move-object v1, p0

    move-object v2, p1

    move v4, p2

    move-object v7, p3

    move v8, p4

    .line 32
    invoke-direct/range {v1 .. v8}, Lf9/f;-><init>(Landroid/content/Context;Ljava/util/List;ZZZLjava/lang/String;I)V

    .line 33
    iput-boolean v5, v1, Lf9/c;->i0:Z

    .line 34
    iput-object v2, v1, Lf9/b;->h:Landroid/content/Context;

    .line 35
    aget-object p0, p5, v0

    .line 36
    array-length p1, p5

    move p2, v0

    :goto_0
    const/4 p3, 0x1

    if-ge p2, p1, :cond_2

    aget-object p4, p5, p2

    if-eqz p4, :cond_1

    .line 37
    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_1

    .line 38
    :cond_0
    iget p0, v1, Lf9/c;->l0:I

    add-int/2addr p0, p3

    iput p0, v1, Lf9/c;->l0:I

    move-object p0, p4

    :cond_1
    :goto_1
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_2
    if-eqz p0, :cond_3

    .line 39
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_3

    move p1, p3

    goto :goto_2

    :cond_3
    move p1, v0

    :goto_2
    if-eqz v4, :cond_4

    if-eqz p1, :cond_4

    move p1, p3

    goto :goto_3

    :cond_4
    move p1, v0

    .line 40
    :goto_3
    iput p1, v1, Lf9/b;->W:I

    .line 41
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, v1, Lf9/c;->p0:Ljava/util/ArrayList;

    .line 42
    iget p2, v1, Lf9/c;->l0:I

    const/4 p4, 0x0

    if-le p2, p3, :cond_6

    .line 43
    aget-object p0, p5, v0

    .line 44
    iput-object p0, v1, Lf9/b;->e:Ljava/util/List;

    if-eqz p0, :cond_5

    .line 45
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    iput p0, v1, Lf9/b;->j:I

    goto :goto_4

    .line 46
    :cond_5
    iput v0, v1, Lf9/b;->j:I

    .line 47
    iput-object p4, v1, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 48
    :goto_4
    invoke-virtual {v1, p5}, Lf9/c;->w([Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p0

    iput-object p0, v1, Lf9/c;->m0:Ljava/util/ArrayList;

    goto :goto_6

    .line 49
    :cond_6
    iput-object p0, v1, Lf9/b;->e:Ljava/util/List;

    if-eqz p0, :cond_7

    .line 50
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    iput p0, v1, Lf9/b;->j:I

    goto :goto_5

    .line 51
    :cond_7
    iput v0, v1, Lf9/b;->j:I

    .line 52
    iput-object p4, v1, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    :goto_5
    invoke-virtual {v1, p5}, Lf9/c;->w([Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p0

    iput-object p0, v1, Lf9/c;->m0:Ljava/util/ArrayList;

    .line 54
    iget-object p0, v1, Lf9/b;->e:Ljava/util/List;

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    :goto_6
    iget p0, v1, Lf9/c;->k0:I

    iget p1, v1, Lf9/b;->W:I

    add-int/2addr p0, p1

    iput p0, v1, Lf9/c;->j0:I

    return-void
.end method


# virtual methods
.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 3

    .line 1
    iget-object v0, p0, Lf9/b;->e:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lf9/b;->W:I

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    new-instance p1, Lg9/a;

    .line 13
    .line 14
    iget v0, p0, Lf9/b;->j:I

    .line 15
    .line 16
    iget-object v1, p0, Lf9/b;->x:Ljava/lang/String;

    .line 17
    .line 18
    iget p0, p0, Lf9/b;->l:I

    .line 19
    .line 20
    invoke-direct {p1, v1, p0, v0}, Lg9/a;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object v0, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object p0, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    iget-object v0, p0, Lf9/c;->m0:Ljava/util/ArrayList;

    .line 44
    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    iget v2, p0, Lf9/c;->j0:I

    .line 48
    .line 49
    if-ge p1, v2, :cond_5

    .line 50
    .line 51
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v0, v2}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-gez v0, :cond_2

    .line 60
    .line 61
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    sub-int/2addr v0, v1

    .line 66
    :cond_2
    iget-object v2, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 67
    .line 68
    sub-int/2addr v0, v1

    .line 69
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    add-int/2addr v2, v1

    .line 74
    sub-int/2addr p1, v2

    .line 75
    iget-object v1, p0, Lf9/c;->p0:Ljava/util/ArrayList;

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    if-nez v1, :cond_3

    .line 79
    .line 80
    iget-object p0, p0, Lf9/c;->o0:Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-ge p1, v1, :cond_4

    .line 93
    .line 94
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_3
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    check-cast p0, Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-ge p1, p0, :cond_4

    .line 116
    .line 117
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    check-cast p0, Ljava/util/List;

    .line 122
    .line 123
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 128
    .line 129
    invoke-virtual {p0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :cond_4
    return-object v2

    .line 135
    :cond_5
    invoke-super {p0, p1}, Lf9/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0
.end method

.method public final release()V
    .locals 3

    .line 1
    invoke-super {p0}, Lf9/b;->release()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lf9/c;->o0:Ljava/util/ArrayList;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput v1, p0, Lf9/c;->l0:I

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/apple/android/medialibrary/results/l;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iput v1, p0, Lf9/c;->l0:I

    .line 33
    .line 34
    return-void
.end method

.method public final t(I)Z
    .locals 3

    .line 1
    iget v0, p0, Lf9/b;->W:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean v0, p0, Lf9/b;->Q:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lf9/c;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x2

    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v0, p0, Lf9/c;->m0:Ljava/util/ArrayList;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_3

    .line 38
    .line 39
    :cond_2
    iget-boolean v0, p0, Lf9/c;->i0:Z

    .line 40
    .line 41
    if-nez v0, :cond_4

    .line 42
    .line 43
    iget p0, p0, Lf9/c;->j0:I

    .line 44
    .line 45
    sub-int/2addr p0, v1

    .line 46
    if-ne p1, p0, :cond_4

    .line 47
    .line 48
    :cond_3
    :goto_0
    return v1

    .line 49
    :cond_4
    const/4 p0, 0x0

    .line 50
    return p0
.end method

.method public final varargs v([Lcom/apple/android/medialibrary/results/l;)Ljava/util/ArrayList;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 17
    .line 18
    :cond_0
    iget v1, p0, Lf9/b;->W:I

    .line 19
    .line 20
    array-length v2, p1

    .line 21
    const/4 v3, 0x0

    .line 22
    move v4, v3

    .line 23
    :goto_0
    if-ge v4, v2, :cond_4

    .line 24
    .line 25
    aget-object v5, p1, v4

    .line 26
    .line 27
    if-eqz v5, :cond_2

    .line 28
    .line 29
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-nez v6, :cond_2

    .line 34
    .line 35
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-nez v6, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object v6, p0, Lf9/c;->o0:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    iget v6, p0, Lf9/c;->k0:I

    .line 48
    .line 49
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    add-int/lit8 v7, v7, 0x1

    .line 54
    .line 55
    add-int/2addr v7, v6

    .line 56
    iput v7, p0, Lf9/c;->k0:I

    .line 57
    .line 58
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    iget-object v6, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 66
    .line 67
    invoke-virtual {v5, v3}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    invoke-virtual {p0, v7}, Lf9/c;->x(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    new-instance v8, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 80
    .line 81
    invoke-direct {v8, v7}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6, v1, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    add-int/2addr v5, v1

    .line 92
    add-int/lit8 v5, v5, 0x1

    .line 93
    .line 94
    move v1, v5

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    :goto_1
    if-eqz v5, :cond_3

    .line 97
    .line 98
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 99
    .line 100
    .line 101
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    iget p1, p0, Lf9/c;->k0:I

    .line 105
    .line 106
    iput p1, p0, Lf9/b;->j:I

    .line 107
    .line 108
    return-object v0
.end method

.method public final varargs w([Ljava/util/List;)Ljava/util/ArrayList;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 17
    .line 18
    :cond_0
    iget v1, p0, Lf9/b;->W:I

    .line 19
    .line 20
    array-length v2, p1

    .line 21
    const/4 v3, 0x0

    .line 22
    move v4, v3

    .line 23
    :goto_0
    if-ge v4, v2, :cond_3

    .line 24
    .line 25
    aget-object v5, p1, v4

    .line 26
    .line 27
    if-eqz v5, :cond_2

    .line 28
    .line 29
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-nez v6, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object v6, p0, Lf9/c;->p0:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget v6, p0, Lf9/c;->k0:I

    .line 42
    .line 43
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    add-int/lit8 v7, v7, 0x1

    .line 48
    .line 49
    add-int/2addr v7, v6

    .line 50
    iput v7, p0, Lf9/c;->k0:I

    .line 51
    .line 52
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    iget-object v6, p0, Lf9/c;->n0:Landroid/util/SparseArray;

    .line 60
    .line 61
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 66
    .line 67
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    invoke-virtual {p0, v7}, Lf9/c;->x(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    new-instance v8, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 76
    .line 77
    invoke-direct {v8, v7}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6, v1, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    add-int/2addr v5, v1

    .line 88
    add-int/lit8 v5, v5, 0x1

    .line 89
    .line 90
    move v1, v5

    .line 91
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    iget p1, p0, Lf9/c;->k0:I

    .line 95
    .line 96
    iput p1, p0, Lf9/b;->j:I

    .line 97
    .line 98
    return-object v0
.end method

.method public final x(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p1, v0, :cond_3

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p1, v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x5

    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const/16 v0, 0x1e

    .line 11
    .line 12
    if-eq p1, v0, :cond_1

    .line 13
    .line 14
    const/16 v0, 0x21

    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    const-string p0, ""

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    iget-object p0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 22
    .line 23
    const p1, 0x7f140a0b

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    iget-object p0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 32
    .line 33
    const p1, 0x7f140704

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_2
    iget-object p0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 42
    .line 43
    const p1, 0x7f14018d

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_3
    iget-object p0, p0, Lf9/b;->h:Landroid/content/Context;

    .line 52
    .line 53
    const p1, 0x7f140b04

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method
