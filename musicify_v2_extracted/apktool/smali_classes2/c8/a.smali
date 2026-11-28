.class public Lc8/a;
.super Lcom/airbnb/epoxy/w;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/N;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/w<",
        "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
        ">;",
        "Lcom/airbnb/epoxy/N<",
        "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
        ">;"
    }
.end annotation


# instance fields
.field public H:Ljava/lang/String;

.field public L:I

.field public M:I

.field public Q:I

.field public T:F

.field public U:I

.field public V:Lcom/airbnb/epoxy/Carousel$b;

.field public W:Ljava/util/ArrayList;

.field public final k:Ljava/util/BitSet;

.field public l:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lc8/a;",
            "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
            ">;"
        }
    .end annotation
.end field

.field public x:Lcom/airbnb/epoxy/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/g0<",
            "Lc8/a;",
            "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
            ">;"
        }
    .end annotation
.end field

.field public y:Lcom/airbnb/epoxy/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/i0<",
            "Lc8/a;",
            "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/w;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/BitSet;

    .line 5
    .line 6
    const/16 v1, 0xb

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/BitSet;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lc8/a;->H:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput v1, p0, Lc8/a;->L:I

    .line 18
    .line 19
    iput v1, p0, Lc8/a;->M:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput v1, p0, Lc8/a;->T:F

    .line 23
    .line 24
    const/4 v1, -0x1

    .line 25
    iput v1, p0, Lc8/a;->U:I

    .line 26
    .line 27
    iput-object v0, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    iget-object v0, p0, Lc8/a;->x:Lcom/airbnb/epoxy/g0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p1}, Lcom/airbnb/epoxy/g0;->d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final C(Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v2}, Lcom/airbnb/epoxy/Carousel;->setPaddingRes(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    iget v1, p0, Lc8/a;->U:I

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/Carousel;->setPaddingDp(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/16 v1, 0x9

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    iget-object v1, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/Carousel;->setPadding(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    iget v1, p0, Lc8/a;->U:I

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/Carousel;->setPaddingDp(I)V

    .line 46
    .line 47
    .line 48
    :goto_0
    iget v1, p0, Lc8/a;->M:I

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setPeek(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v2}, Lcom/airbnb/epoxy/Carousel;->setHasFixedSize(Z)V

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x5

    .line 57
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    iget v1, p0, Lc8/a;->T:F

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/Carousel;->setNumViewsToShowOnScreen(F)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const/4 v1, 0x6

    .line 70
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    invoke-virtual {p1, v2}, Lcom/airbnb/epoxy/Carousel;->setInitialPrefetchItemCount(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    iget v1, p0, Lc8/a;->T:F

    .line 81
    .line 82
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/Carousel;->setNumViewsToShowOnScreen(F)V

    .line 83
    .line 84
    .line 85
    :goto_1
    iget-object v1, p0, Lc8/a;->H:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setImpressionId(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget v1, p0, Lc8/a;->L:I

    .line 91
    .line 92
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setArtworkBGColor(I)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lc8/a;->W:Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/Carousel;->setModels(Ljava/util/List;)V

    .line 98
    .line 99
    .line 100
    const/4 v1, 0x3

    .line 101
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    iget p0, p0, Lc8/a;->Q:I

    .line 108
    .line 109
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setCarouselSpanCount(I)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_5
    const/4 p0, 0x1

    .line 114
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setCarouselSpanCount(I)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public final D(I)Lc8/a;
    .locals 2

    .line 1
    iget-object v0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 8
    .line 9
    .line 10
    iput p1, p0, Lc8/a;->Q:I

    .line 11
    .line 12
    return-object p0
.end method

.method public final E(Ljava/lang/String;)Lc8/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc8/a;->H:Ljava/lang/String;

    .line 5
    .line 6
    return-object p0
.end method

.method public final F(Ljava/util/ArrayList;)Lc8/a;
    .locals 2

    .line 1
    iget-object v0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lc8/a;->W:Ljava/util/ArrayList;

    .line 12
    .line 13
    return-object p0
.end method

.method public final G(F)Lc8/a;
    .locals 2

    .line 1
    iget-object v0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x6

    .line 8
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->clear(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 12
    .line 13
    .line 14
    iput p1, p0, Lc8/a;->T:F

    .line 15
    .line 16
    return-object p0
.end method

.method public final H(Lcom/airbnb/epoxy/b0;)Lc8/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc8/a;->l:Lcom/airbnb/epoxy/b0;

    .line 5
    .line 6
    return-object p0
.end method

.method public final I(Lcom/airbnb/epoxy/g0;)Lc8/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc8/a;->x:Lcom/airbnb/epoxy/g0;

    .line 5
    .line 6
    return-object p0
.end method

.method public final J(Lcom/airbnb/epoxy/i0;)Lc8/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc8/a;->y:Lcom/airbnb/epoxy/i0;

    .line 5
    .line 6
    return-object p0
.end method

.method public final K(Lcom/airbnb/epoxy/Carousel$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x7

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->clear(I)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x8

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->clear(I)V

    .line 15
    .line 16
    .line 17
    const/4 v0, -0x1

    .line 18
    iput v0, p0, Lc8/a;->U:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 24
    .line 25
    return-void
.end method

.method public final L(I)Lc8/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lc8/a;->M:I

    .line 5
    .line 6
    return-object p0
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    iget-object v0, p0, Lc8/a;->l:Lcom/airbnb/epoxy/b0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p2, p1}, Lcom/airbnb/epoxy/b0;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const-string p2, "The model was changed during the bind call."

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    const-string p2, "The model was changed between being added to the controller and being bound."

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 8
    .line 9
    const/16 p1, 0xa

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/util/BitSet;->get(I)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "A value is required for setModels"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_9

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lc8/a;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    goto/16 :goto_8

    .line 20
    .line 21
    :cond_2
    check-cast p1, Lc8/a;

    .line 22
    .line 23
    iget-object v1, p0, Lc8/a;->l:Lcom/airbnb/epoxy/b0;

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    move v1, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_3
    move v1, v2

    .line 30
    :goto_0
    iget-object v3, p1, Lc8/a;->l:Lcom/airbnb/epoxy/b0;

    .line 31
    .line 32
    if-nez v3, :cond_4

    .line 33
    .line 34
    move v3, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_4
    move v3, v2

    .line 37
    :goto_1
    if-eq v1, v3, :cond_5

    .line 38
    .line 39
    goto/16 :goto_8

    .line 40
    .line 41
    :cond_5
    iget-object v1, p0, Lc8/a;->x:Lcom/airbnb/epoxy/g0;

    .line 42
    .line 43
    if-nez v1, :cond_6

    .line 44
    .line 45
    move v1, v0

    .line 46
    goto :goto_2

    .line 47
    :cond_6
    move v1, v2

    .line 48
    :goto_2
    iget-object v3, p1, Lc8/a;->x:Lcom/airbnb/epoxy/g0;

    .line 49
    .line 50
    if-nez v3, :cond_7

    .line 51
    .line 52
    move v3, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_7
    move v3, v2

    .line 55
    :goto_3
    if-eq v1, v3, :cond_8

    .line 56
    .line 57
    goto/16 :goto_8

    .line 58
    .line 59
    :cond_8
    iget-object v1, p0, Lc8/a;->y:Lcom/airbnb/epoxy/i0;

    .line 60
    .line 61
    if-nez v1, :cond_9

    .line 62
    .line 63
    move v1, v0

    .line 64
    goto :goto_4

    .line 65
    :cond_9
    move v1, v2

    .line 66
    :goto_4
    iget-object v3, p1, Lc8/a;->y:Lcom/airbnb/epoxy/i0;

    .line 67
    .line 68
    if-nez v3, :cond_a

    .line 69
    .line 70
    move v3, v0

    .line 71
    goto :goto_5

    .line 72
    :cond_a
    move v3, v2

    .line 73
    :goto_5
    if-eq v1, v3, :cond_b

    .line 74
    .line 75
    goto/16 :goto_8

    .line 76
    .line 77
    :cond_b
    iget-object v1, p0, Lc8/a;->H:Ljava/lang/String;

    .line 78
    .line 79
    if-nez v1, :cond_c

    .line 80
    .line 81
    move v1, v0

    .line 82
    goto :goto_6

    .line 83
    :cond_c
    move v1, v2

    .line 84
    :goto_6
    iget-object v3, p1, Lc8/a;->H:Ljava/lang/String;

    .line 85
    .line 86
    if-nez v3, :cond_d

    .line 87
    .line 88
    move v3, v0

    .line 89
    goto :goto_7

    .line 90
    :cond_d
    move v3, v2

    .line 91
    :goto_7
    if-eq v1, v3, :cond_e

    .line 92
    .line 93
    goto :goto_8

    .line 94
    :cond_e
    iget v1, p0, Lc8/a;->L:I

    .line 95
    .line 96
    iget v3, p1, Lc8/a;->L:I

    .line 97
    .line 98
    if-eq v1, v3, :cond_f

    .line 99
    .line 100
    goto :goto_8

    .line 101
    :cond_f
    iget v1, p0, Lc8/a;->M:I

    .line 102
    .line 103
    iget v3, p1, Lc8/a;->M:I

    .line 104
    .line 105
    if-eq v1, v3, :cond_10

    .line 106
    .line 107
    goto :goto_8

    .line 108
    :cond_10
    iget v1, p0, Lc8/a;->Q:I

    .line 109
    .line 110
    iget v3, p1, Lc8/a;->Q:I

    .line 111
    .line 112
    if-eq v1, v3, :cond_11

    .line 113
    .line 114
    goto :goto_8

    .line 115
    :cond_11
    iget v1, p1, Lc8/a;->T:F

    .line 116
    .line 117
    iget v3, p0, Lc8/a;->T:F

    .line 118
    .line 119
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_12

    .line 124
    .line 125
    goto :goto_8

    .line 126
    :cond_12
    iget v1, p0, Lc8/a;->U:I

    .line 127
    .line 128
    iget v3, p1, Lc8/a;->U:I

    .line 129
    .line 130
    if-eq v1, v3, :cond_13

    .line 131
    .line 132
    goto :goto_8

    .line 133
    :cond_13
    iget-object v1, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 134
    .line 135
    if-eqz v1, :cond_14

    .line 136
    .line 137
    iget-object v3, p1, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 138
    .line 139
    invoke-virtual {v1, v3}, Lcom/airbnb/epoxy/Carousel$b;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_15

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_14
    iget-object v1, p1, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 147
    .line 148
    if-eqz v1, :cond_15

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_15
    iget-object p0, p0, Lc8/a;->W:Ljava/util/ArrayList;

    .line 152
    .line 153
    if-eqz p0, :cond_16

    .line 154
    .line 155
    iget-object p1, p1, Lc8/a;->W:Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-nez p0, :cond_17

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :cond_16
    iget-object p0, p1, Lc8/a;->W:Ljava/util/ArrayList;

    .line 165
    .line 166
    if-eqz p0, :cond_17

    .line 167
    .line 168
    :goto_8
    return v2

    .line 169
    :cond_17
    :goto_9
    return v0
.end method

.method public final h(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    instance-of v0, p1, Lc8/a;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lc8/a;->C(Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    check-cast p1, Lc8/a;

    .line 12
    .line 13
    iget-object v0, p0, Lc8/a;->k:Ljava/util/BitSet;

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v3, p1, Lc8/a;->k:Ljava/util/BitSet;

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/16 v2, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/util/BitSet;->get(I)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    iget v1, p0, Lc8/a;->U:I

    .line 34
    .line 35
    iget v2, p1, Lc8/a;->U:I

    .line 36
    .line 37
    if-eq v1, v2, :cond_7

    .line 38
    .line 39
    invoke-virtual {p2, v1}, Lcom/airbnb/epoxy/Carousel;->setPaddingDp(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const/16 v4, 0x9

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Ljava/util/BitSet;->get(I)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_5

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/util/BitSet;->get(I)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    iget-object v1, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 58
    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    iget-object v2, p1, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/Carousel$b;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_7

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    iget-object v1, p1, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 71
    .line 72
    if-eqz v1, :cond_7

    .line 73
    .line 74
    :cond_4
    :goto_0
    iget-object v1, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 75
    .line 76
    invoke-virtual {p2, v1}, Lcom/airbnb/epoxy/Carousel;->setPadding(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    invoke-virtual {v3, v1}, Ljava/util/BitSet;->get(I)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_6

    .line 85
    .line 86
    invoke-virtual {v3, v2}, Ljava/util/BitSet;->get(I)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_6

    .line 91
    .line 92
    invoke-virtual {v3, v4}, Ljava/util/BitSet;->get(I)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    :cond_6
    iget v1, p0, Lc8/a;->U:I

    .line 99
    .line 100
    invoke-virtual {p2, v1}, Lcom/airbnb/epoxy/Carousel;->setPaddingDp(I)V

    .line 101
    .line 102
    .line 103
    :cond_7
    :goto_1
    iget v1, p0, Lc8/a;->M:I

    .line 104
    .line 105
    iget v2, p1, Lc8/a;->M:I

    .line 106
    .line 107
    if-eq v1, v2, :cond_8

    .line 108
    .line 109
    invoke-virtual {p2, v1}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setPeek(I)V

    .line 110
    .line 111
    .line 112
    :cond_8
    const/4 v1, 0x5

    .line 113
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eqz v2, :cond_9

    .line 118
    .line 119
    iget v1, p1, Lc8/a;->T:F

    .line 120
    .line 121
    iget v2, p0, Lc8/a;->T:F

    .line 122
    .line 123
    invoke-static {v1, v2}, Ljava/lang/Float;->compare(FF)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-eqz v1, :cond_c

    .line 128
    .line 129
    iget v1, p0, Lc8/a;->T:F

    .line 130
    .line 131
    invoke-virtual {p2, v1}, Lcom/airbnb/epoxy/Carousel;->setNumViewsToShowOnScreen(F)V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_9
    const/4 v2, 0x6

    .line 136
    invoke-virtual {v0, v2}, Ljava/util/BitSet;->get(I)Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-eqz v4, :cond_a

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_a
    invoke-virtual {v3, v1}, Ljava/util/BitSet;->get(I)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-nez v1, :cond_b

    .line 148
    .line 149
    invoke-virtual {v3, v2}, Ljava/util/BitSet;->get(I)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_c

    .line 154
    .line 155
    :cond_b
    iget v1, p0, Lc8/a;->T:F

    .line 156
    .line 157
    invoke-virtual {p2, v1}, Lcom/airbnb/epoxy/Carousel;->setNumViewsToShowOnScreen(F)V

    .line 158
    .line 159
    .line 160
    :cond_c
    :goto_2
    iget-object v1, p0, Lc8/a;->H:Ljava/lang/String;

    .line 161
    .line 162
    const/4 v2, 0x0

    .line 163
    const/4 v4, 0x1

    .line 164
    if-nez v1, :cond_d

    .line 165
    .line 166
    move v5, v4

    .line 167
    goto :goto_3

    .line 168
    :cond_d
    move v5, v2

    .line 169
    :goto_3
    iget-object v6, p1, Lc8/a;->H:Ljava/lang/String;

    .line 170
    .line 171
    if-nez v6, :cond_e

    .line 172
    .line 173
    move v2, v4

    .line 174
    :cond_e
    if-eq v5, v2, :cond_f

    .line 175
    .line 176
    invoke-virtual {p2, v1}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setImpressionId(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    :cond_f
    iget v1, p0, Lc8/a;->L:I

    .line 180
    .line 181
    iget v2, p1, Lc8/a;->L:I

    .line 182
    .line 183
    if-eq v1, v2, :cond_10

    .line 184
    .line 185
    invoke-virtual {p2, v1}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setArtworkBGColor(I)V

    .line 186
    .line 187
    .line 188
    :cond_10
    iget-object v1, p0, Lc8/a;->W:Ljava/util/ArrayList;

    .line 189
    .line 190
    if-eqz v1, :cond_11

    .line 191
    .line 192
    iget-object v2, p1, Lc8/a;->W:Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-nez v1, :cond_12

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_11
    iget-object v1, p1, Lc8/a;->W:Ljava/util/ArrayList;

    .line 202
    .line 203
    if-eqz v1, :cond_12

    .line 204
    .line 205
    :goto_4
    iget-object v1, p0, Lc8/a;->W:Ljava/util/ArrayList;

    .line 206
    .line 207
    invoke-virtual {p2, v1}, Lcom/airbnb/epoxy/Carousel;->setModels(Ljava/util/List;)V

    .line 208
    .line 209
    .line 210
    :cond_12
    const/4 v1, 0x3

    .line 211
    invoke-virtual {v0, v1}, Ljava/util/BitSet;->get(I)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_13

    .line 216
    .line 217
    iget p0, p0, Lc8/a;->Q:I

    .line 218
    .line 219
    iget p1, p1, Lc8/a;->Q:I

    .line 220
    .line 221
    if-eq p0, p1, :cond_14

    .line 222
    .line 223
    invoke-virtual {p2, p0}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setCarouselSpanCount(I)V

    .line 224
    .line 225
    .line 226
    return-void

    .line 227
    :cond_13
    invoke-virtual {v3, v1}, Ljava/util/BitSet;->get(I)Z

    .line 228
    .line 229
    .line 230
    move-result p0

    .line 231
    if-eqz p0, :cond_14

    .line 232
    .line 233
    invoke-virtual {p2, v4}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;->setCarouselSpanCount(I)V

    .line 234
    .line 235
    .line 236
    :cond_14
    return-void
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-object v1, p0, Lc8/a;->l:Lcom/airbnb/epoxy/b0;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    move v1, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v3

    .line 16
    :goto_0
    add-int/2addr v0, v1

    .line 17
    mul-int/lit8 v0, v0, 0x1f

    .line 18
    .line 19
    iget-object v1, p0, Lc8/a;->x:Lcom/airbnb/epoxy/g0;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    move v1, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, v3

    .line 26
    :goto_1
    add-int/2addr v0, v1

    .line 27
    mul-int/lit8 v0, v0, 0x1f

    .line 28
    .line 29
    iget-object v1, p0, Lc8/a;->y:Lcom/airbnb/epoxy/i0;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    move v1, v2

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move v1, v3

    .line 36
    :goto_2
    add-int/2addr v0, v1

    .line 37
    mul-int/lit16 v0, v0, 0x3c1

    .line 38
    .line 39
    iget-object v1, p0, Lc8/a;->H:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_3
    move v2, v3

    .line 45
    :goto_3
    add-int/2addr v0, v2

    .line 46
    mul-int/lit8 v0, v0, 0x1f

    .line 47
    .line 48
    iget v1, p0, Lc8/a;->L:I

    .line 49
    .line 50
    add-int/2addr v0, v1

    .line 51
    mul-int/lit8 v0, v0, 0x1f

    .line 52
    .line 53
    iget v1, p0, Lc8/a;->M:I

    .line 54
    .line 55
    add-int/2addr v0, v1

    .line 56
    mul-int/lit8 v0, v0, 0x1f

    .line 57
    .line 58
    iget v1, p0, Lc8/a;->Q:I

    .line 59
    .line 60
    add-int/2addr v0, v1

    .line 61
    mul-int/lit16 v0, v0, 0x3c1

    .line 62
    .line 63
    iget v1, p0, Lc8/a;->T:F

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    cmpl-float v2, v1, v2

    .line 67
    .line 68
    if-eqz v2, :cond_4

    .line 69
    .line 70
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    goto :goto_4

    .line 75
    :cond_4
    move v1, v3

    .line 76
    :goto_4
    add-int/2addr v0, v1

    .line 77
    mul-int/lit16 v0, v0, 0x745f

    .line 78
    .line 79
    iget v1, p0, Lc8/a;->U:I

    .line 80
    .line 81
    add-int/2addr v0, v1

    .line 82
    mul-int/lit8 v0, v0, 0x1f

    .line 83
    .line 84
    iget-object v1, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 85
    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/airbnb/epoxy/Carousel$b;->hashCode()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    goto :goto_5

    .line 93
    :cond_5
    move v1, v3

    .line 94
    :goto_5
    add-int/2addr v0, v1

    .line 95
    mul-int/lit8 v0, v0, 0x1f

    .line 96
    .line 97
    iget-object p0, p0, Lc8/a;->W:Ljava/util/ArrayList;

    .line 98
    .line 99
    if-eqz p0, :cond_6

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/util/ArrayList;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    :cond_6
    add-int/2addr v0, v3

    .line 106
    return v0
.end method

.method public final bridge synthetic i(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc8/a;->C(Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    new-instance p0, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    const/4 v1, -0x2

    .line 14
    invoke-direct {p1, v0, v1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final l()I
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Layout resources are unsupported for views created programmatically."

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final m(III)I
    .locals 0

    .line 1
    return p1
.end method

.method public final n()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final o(J)Lcom/airbnb/epoxy/w;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AbsolutePeekCarouselModel_{impressionId_String="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lc8/a;->H:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", artworkBGColor_Int="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lc8/a;->L:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", peek_Int="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lc8/a;->M:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", carouselSpanCount_Int="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lc8/a;->Q:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", hasFixedSize_Boolean=false, numViewsToShowOnScreen_Float="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v1, p0, Lc8/a;->T:F

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", initialPrefetchItemCount_Int=0, paddingRes_Int=0, paddingDp_Int="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lc8/a;->U:I

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", padding_Padding="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lc8/a;->V:Lcom/airbnb/epoxy/Carousel$b;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", models_List="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lc8/a;->W:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, "}"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method

.method public final bridge synthetic w(FFIILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p5, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    return-void
.end method

.method public final x(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 2
    .line 3
    iget-object v0, p0, Lc8/a;->y:Lcom/airbnb/epoxy/i0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p2, p1}, Lcom/airbnb/epoxy/i0;->g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final y()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
