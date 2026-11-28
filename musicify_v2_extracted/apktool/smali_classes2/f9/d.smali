.class public final Lf9/d;
.super Lf9/b;
.source "MusicApp"


# instance fields
.field public final b0:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZLjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p5, p6}, Lf9/b;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;I)V

    const/4 p1, 0x0

    const/4 p5, 0x1

    if-eqz p2, :cond_0

    .line 2
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result p2

    if-lez p2, :cond_0

    move p2, p5

    goto :goto_0

    :cond_0
    move p2, p1

    :goto_0
    if-eqz p3, :cond_1

    if-eqz p2, :cond_1

    move p1, p5

    .line 3
    :cond_1
    iput p1, p0, Lf9/b;->W:I

    if-eqz p4, :cond_2

    .line 4
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 5
    invoke-virtual {p0}, Lf9/d;->v()V

    .line 6
    :cond_2
    iput-boolean p4, p0, Lf9/d;->b0:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;ZZLjava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;ZZ",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .line 7
    invoke-direct {p0, p6, p1, p5, p2}, Lf9/b;-><init>(ILandroid/content/Context;Ljava/lang/String;Ljava/util/List;)V

    const/4 p1, 0x0

    const/4 p5, 0x1

    if-eqz p2, :cond_0

    .line 8
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_0

    move p2, p5

    goto :goto_0

    :cond_0
    move p2, p1

    :goto_0
    if-eqz p3, :cond_1

    if-eqz p2, :cond_1

    move p1, p5

    .line 9
    :cond_1
    iput p1, p0, Lf9/b;->W:I

    if-eqz p4, :cond_2

    .line 10
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 11
    invoke-virtual {p0}, Lf9/d;->v()V

    .line 12
    :cond_2
    iput-boolean p4, p0, Lf9/d;->b0:Z

    return-void
.end method


# virtual methods
.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 4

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
    new-instance p1, Lg9/a;

    .line 9
    .line 10
    iget v0, p0, Lf9/b;->j:I

    .line 11
    .line 12
    iget-object v1, p0, Lf9/b;->x:Ljava/lang/String;

    .line 13
    .line 14
    iget p0, p0, Lf9/b;->l:I

    .line 15
    .line 16
    invoke-direct {p1, v1, p0, v0}, Lg9/a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object v0, p0, Lf9/b;->e:Ljava/util/List;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lf9/b;->V:Ljava/util/HashMap;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object p0, p0, Lf9/b;->V:Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_1
    iget-object v0, p0, Lf9/b;->U:Ljava/util/List;

    .line 52
    .line 53
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v0, v2}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-gez v0, :cond_2

    .line 62
    .line 63
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    sub-int/2addr v0, v1

    .line 68
    :cond_2
    sub-int v0, p1, v0

    .line 69
    .line 70
    iget v1, p0, Lf9/b;->W:I

    .line 71
    .line 72
    sub-int/2addr v0, v1

    .line 73
    invoke-super {p0, v0}, Lf9/b;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    const/4 p0, 0x0

    .line 80
    return-object p0

    .line 81
    :cond_3
    invoke-virtual {p0, v0}, Lf9/b;->r(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_4

    .line 86
    .line 87
    iget-boolean v1, p0, Lf9/b;->M:Z

    .line 88
    .line 89
    invoke-interface {v0, v1}, Lcom/apple/android/music/model/CollectionItemView;->setPlaying(Z)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    const/4 v1, 0x0

    .line 94
    invoke-interface {v0, v1}, Lcom/apple/android/music/model/CollectionItemView;->setPlaying(Z)V

    .line 95
    .line 96
    .line 97
    :goto_0
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 98
    .line 99
    .line 100
    move-result-wide v1

    .line 101
    iget-object v3, p0, Lf9/b;->Z:LF/a;

    .line 102
    .line 103
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v3, v1, v2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    iget-object p0, p0, Lf9/b;->a0:LF/a;

    .line 119
    .line 120
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p0, v1, p1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    return-object v0
.end method

.method public final getItemCount()I
    .locals 2

    .line 1
    invoke-super {p0}, Lf9/b;->getItemCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lf9/b;->T:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    iget p0, p0, Lf9/b;->W:I

    .line 9
    .line 10
    add-int/2addr v0, p0

    .line 11
    return v0
.end method

.method public final release()V
    .locals 1

    .line 1
    invoke-super {p0}, Lf9/b;->release()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lf9/b;->T:I

    .line 6
    .line 7
    return-void
.end method

.method public final t(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iget v1, p0, Lf9/b;->W:I

    .line 5
    .line 6
    if-eq v1, v0, :cond_1

    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lf9/b;->U:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    :cond_1
    return v0

    .line 21
    :cond_2
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lf9/d;->b0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Lf9/b;->n(Ljava/util/Vector;)Ljava/util/ArrayList;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lf9/b;->U:Ljava/util/List;

    .line 26
    .line 27
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p0, Lf9/b;->T:I

    .line 38
    .line 39
    :cond_0
    return-void
.end method
