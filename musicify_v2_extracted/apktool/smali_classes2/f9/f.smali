.class public Lf9/f;
.super Lf9/b;
.source "MusicApp"


# instance fields
.field public final b0:Z

.field public c0:J

.field public d0:Ljava/lang/String;

.field public e0:Ljava/lang/String;

.field public f0:Lf9/e;

.field public g0:Lg9/a;

.field public final h0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;ZZZLjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p6, p7}, Lf9/b;-><init>(Landroid/content/Context;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;I)V

    .line 2
    iput-object p1, p0, Lf9/b;->h:Landroid/content/Context;

    const/4 p1, 0x0

    const/4 p7, 0x1

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result p2

    if-lez p2, :cond_0

    move p2, p7

    goto :goto_0

    :cond_0
    move p2, p1

    :goto_0
    if-eqz p3, :cond_1

    if-eqz p2, :cond_1

    move p1, p7

    .line 4
    :cond_1
    iput p1, p0, Lf9/b;->W:I

    .line 5
    iput-boolean p4, p0, Lf9/f;->b0:Z

    .line 6
    iput-object p6, p0, Lf9/f;->h0:Ljava/lang/String;

    if-eqz p5, :cond_2

    .line 7
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 8
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf9/b;->n(Ljava/util/Vector;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lf9/b;->U:Ljava/util/List;

    .line 9
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    move-result p1

    iput p1, p0, Lf9/b;->T:I

    :cond_2
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;ZZZLjava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;ZZZ",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .line 10
    invoke-direct {p0, p7, p1, p6, p2}, Lf9/b;-><init>(ILandroid/content/Context;Ljava/lang/String;Ljava/util/List;)V

    .line 11
    iput-object p1, p0, Lf9/b;->h:Landroid/content/Context;

    const/4 p1, 0x0

    const/4 p7, 0x1

    if-eqz p2, :cond_0

    .line 12
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_0

    move p2, p7

    goto :goto_0

    :cond_0
    move p2, p1

    :goto_0
    if-eqz p3, :cond_1

    if-eqz p2, :cond_1

    move p1, p7

    .line 13
    :cond_1
    iput p1, p0, Lf9/b;->W:I

    .line 14
    iput-boolean p4, p0, Lf9/f;->b0:Z

    .line 15
    iput-object p6, p0, Lf9/f;->h0:Ljava/lang/String;

    if-eqz p5, :cond_2

    .line 16
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 17
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    invoke-virtual {p0, p1}, Lf9/b;->n(Ljava/util/Vector;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lf9/b;->U:Ljava/util/List;

    .line 18
    iget-object p1, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->n()Ljava/util/Vector;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    move-result p1

    iput p1, p0, Lf9/b;->T:I

    :cond_2
    return-void
.end method


# virtual methods
.method public final getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 3

    .line 1
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lf9/b;->e:Ljava/util/List;

    .line 6
    .line 7
    if-eqz v1, :cond_8

    .line 8
    .line 9
    :cond_0
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget v0, p0, Lf9/b;->j:I

    .line 20
    .line 21
    :goto_0
    if-nez p1, :cond_3

    .line 22
    .line 23
    iget v1, p0, Lf9/b;->W:I

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    if-ne v1, v2, :cond_3

    .line 27
    .line 28
    iget-object p1, p0, Lf9/f;->g0:Lg9/a;

    .line 29
    .line 30
    if-nez p1, :cond_2

    .line 31
    .line 32
    new-instance p1, Lg9/a;

    .line 33
    .line 34
    iget v0, p0, Lf9/b;->j:I

    .line 35
    .line 36
    iget-object v1, p0, Lf9/b;->x:Ljava/lang/String;

    .line 37
    .line 38
    iget v2, p0, Lf9/b;->l:I

    .line 39
    .line 40
    invoke-direct {p1, v1, v2, v0}, Lg9/a;-><init>(Ljava/lang/String;II)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lf9/f;->g0:Lg9/a;

    .line 44
    .line 45
    :cond_2
    iget-object p0, p0, Lf9/f;->g0:Lg9/a;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_3
    iget v1, p0, Lf9/b;->W:I

    .line 49
    .line 50
    add-int/2addr v0, v1

    .line 51
    if-ge p1, v0, :cond_4

    .line 52
    .line 53
    sub-int/2addr p1, v1

    .line 54
    invoke-super {p0, p1}, Lf9/b;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_4
    if-ne p1, v0, :cond_8

    .line 60
    .line 61
    iget-object p1, p0, Lf9/f;->f0:Lf9/e;

    .line 62
    .line 63
    if-nez p1, :cond_7

    .line 64
    .line 65
    const/16 p1, 0x1b

    .line 66
    .line 67
    iget v0, p0, Lf9/b;->l:I

    .line 68
    .line 69
    if-eq v0, p1, :cond_6

    .line 70
    .line 71
    iget-object p1, p0, Lf9/b;->h:Landroid/content/Context;

    .line 72
    .line 73
    iget-object v0, p0, Lf9/f;->e0:Ljava/lang/String;

    .line 74
    .line 75
    if-nez v0, :cond_5

    .line 76
    .line 77
    iget-object v0, p0, Lf9/f;->h0:Ljava/lang/String;

    .line 78
    .line 79
    :cond_5
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const v1, 0x7f140905

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    goto :goto_1

    .line 91
    :cond_6
    iget-object p1, p0, Lf9/b;->h:Landroid/content/Context;

    .line 92
    .line 93
    const v0, 0x7f1409da

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    :goto_1
    new-instance v0, Lf9/e;

    .line 101
    .line 102
    invoke-direct {v0, p0, p1}, Lf9/e;-><init>(Lf9/f;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iput-object v0, p0, Lf9/f;->f0:Lf9/e;

    .line 106
    .line 107
    :cond_7
    iget-object p0, p0, Lf9/f;->f0:Lf9/e;

    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_8
    const/4 p0, 0x0

    .line 111
    return-object p0
.end method

.method public final getItemCount()I
    .locals 3

    .line 1
    iget-object v0, p0, Lf9/b;->c:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lf9/b;->e:Ljava/util/List;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    :cond_1
    iget v0, p0, Lf9/b;->j:I

    .line 17
    .line 18
    if-lez v0, :cond_3

    .line 19
    .line 20
    iget v2, p0, Lf9/b;->W:I

    .line 21
    .line 22
    add-int/2addr v0, v2

    .line 23
    iget-boolean v2, p0, Lf9/f;->b0:Z

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    iget-object v2, p0, Lf9/f;->d0:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    const-string v2, "0"

    .line 38
    .line 39
    iget-object p0, p0, Lf9/f;->d0:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-nez p0, :cond_2

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    :cond_2
    add-int/2addr v1, v0

    .line 49
    :cond_3
    return v1
.end method

.method public final isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public t(I)Z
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
    iget-boolean v0, p0, Lf9/f;->b0:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lf9/f;->d0:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-string v0, "0"

    .line 24
    .line 25
    iget-object v2, p0, Lf9/f;->d0:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lf9/f;->getItemCount()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    sub-int/2addr p0, v1

    .line 38
    if-ne p1, p0, :cond_1

    .line 39
    .line 40
    :goto_0
    return v1

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    return p0
.end method
